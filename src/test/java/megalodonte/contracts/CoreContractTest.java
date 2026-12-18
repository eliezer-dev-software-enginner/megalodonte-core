package megalodonte.contracts;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import megalodonte.config.RuntimeEnvironment;
import megalodonte.base.scale.ScaleProvider;
import megalodonte.base.state.State;
import megalodonte.base.state.Subscription;
import megalodonte.base.theme.ThemeTypography;

public final class CoreContractTest {
    static void require(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
    public static void main(String[] args) throws Exception {
        State<Integer> renderState = State.of(10);
        List<Integer> rendered = new ArrayList<>();
        var render = megalodonte.base.state.SubscriptionScope.capture(() -> {
            renderState.map(value -> value * 2).subscribe(rendered::add);
            return "view";
        });
        renderState.set(11);
        render.scope().close();
        render.scope().close();
        renderState.set(12);
        require(rendered.equals(List.of(20, 22)), "Render cleanup must stop mapped notifications without resetting State");
        require(renderState.get() == 12, "Render scope must not own State values");
        try {
            megalodonte.base.state.SubscriptionScope.capture(() -> {
                renderState.subscribe(rendered::add);
                throw new IllegalStateException("failed render");
            });
            throw new AssertionError("Expected render failure");
        } catch (IllegalStateException expected) { }
        renderState.set(13);
        require(rendered.equals(List.of(20, 22, 12)), "Failed render must clean up its subscriptions");
        var configFile=java.nio.file.Files.createTempFile("megalodonte-runtime-",".env");
        try {
            java.nio.file.Files.writeString(configFile,"# local\nMEGALODONTE_CONTRACT_VALUE='local value'\n");
            require(new RuntimeEnvironment(configFile).require("MEGALODONTE_CONTRACT_VALUE").equals("local value"),
                    "Runtime .env must be read without embedding values in a launcher");
            require(new RuntimeEnvironment(configFile,java.util.Map.of("MEGALODONTE_CONTRACT_VALUE","process value"))
                    .require("MEGALODONTE_CONTRACT_VALUE").equals("process value"),
                    "Process environment must override the private .env");
            java.nio.file.Files.writeString(configFile,"invalid-secret-line\n");
            try { new RuntimeEnvironment(configFile).get("MEGALODONTE_CONTRACT_VALUE");throw new AssertionError("Invalid .env accepted"); }
            catch(java.io.IOException expected) { require(!expected.getMessage().contains("invalid-secret-line"),"Do not reveal .env values"); }
        } finally { java.nio.file.Files.deleteIfExists(configFile); }
        State<Integer> source = State.of(0);
        List<Integer> seen = new ArrayList<>();
        Subscription binding = source.map(value -> value % 2).observe(seen::add);
        source.set(2); source.set(3);
        require(seen.equals(List.of(0, 1)), "Mapped state must skip equal mapped values");
        binding.close(); binding.close(); source.set(4);
        require(seen.equals(List.of(0, 1)), "Disposable mapping must stop notifications");
        require(source.map(Object::toString).get().equals("4"), "Unobserved derived state must read current value");
        State<Integer> nested = State.of(0);
        List<Integer> nestedSeen = new ArrayList<>();
        nested.subscribe(value -> { if (value == 1) nested.set(2); });
        nested.subscribe(nestedSeen::add);
        nested.set(1);
        require(nestedSeen.equals(List.of(0, 2, 1)), "Each notification must carry the value that triggered it");
        State<Boolean> visible = State.of(false);
        ConditionalContent<String> conditional = new ConditionalContent<>() {
            @Override public megalodonte.base.state.ReadableState<Boolean> condition() { return visible; }
            @Override public String trueContent() { return "yes"; }
            @Override public java.util.Optional<String> falseContent() { return java.util.Optional.of("no"); }
        };
        require(conditional.activeContent().equals(List.of("no")), "False branch must be selected");
        visible.set(true);
        require(conditional.activeContent().equals(List.of("yes")), "True branch must be selected");
        int[] placeholders = {0};
        java.util.function.Supplier<String> emptyCard = () -> "vazio" + (++placeholders[0]);
        require(EmptyStateContract.visibleContent(List.of("a", "b"), emptyCard).equals(List.of("a", "b"))
                && placeholders[0] == 0, "Items must be shown without building the placeholder");
        require(EmptyStateContract.visibleContent(List.of(), emptyCard).equals(List.of("vazio1")),
                "An empty list must show the placeholder");
        require(EmptyStateContract.visibleContent(List.of(), emptyCard).equals(List.of("vazio2")),
                "The placeholder must be built again each time the list is empty");
        require(EmptyStateContract.visibleContent(List.<String>of(), null).isEmpty(),
                "Without a factory an empty list must show nothing");
        try {
            EmptyStateContract.visibleContent(List.<String>of(), () -> null);
            throw new AssertionError("A null placeholder must be rejected");
        } catch (NullPointerException expected) { }
        final class FakeClickable implements ClickableContract<String, FakeClickable> {
            Runnable action; boolean enabled = true;
            @Override public String content() { return "icon"; }
            @Override public FakeClickable onClick(Runnable value) { action = value; return this; }
            @Override public void setOnClick(Runnable value) { action = value; }
            @Override public Runnable getOnClick() { return action; }
            @Override public void setEnabled(boolean value) { enabled = value; }
            @Override public boolean isEnabled() { return enabled; }
        }
        int[] clicks = {0};
        FakeClickable clickable = new FakeClickable().onClick(() -> clicks[0]++);
        clickable.performClick();
        clickable.setEnabled(false);
        clickable.performClick();
        require(clicks[0] == 1 && clickable.content().equals("icon"),
                "Clickable must run its callback only while enabled");
        new FakeClickable().performClick();
        final class FakeGradientProps implements GradientBackgroundContract<FakeGradientProps> {
            megalodonte.common_platform.LinearGradient gradient;
            @Override public FakeGradientProps bgGradient(megalodonte.common_platform.LinearGradient value) { gradient = value; return this; }
            @Override public megalodonte.common_platform.LinearGradient getBgGradient() { return gradient; }
        }
        FakeGradientProps gradientProps = new FakeGradientProps();
        require(!gradientProps.hasBgGradient(), "Props start without a gradient");
        gradientProps.bgGradient(-90, "#07529B", "#00345F");
        require(gradientProps.hasBgGradient() && gradientProps.getBgGradient().angle() == 270
                        && gradientProps.getBgGradient().colors().equals(List.of("#07529B", "#00345F"))
                        && gradientProps.getBgGradient().equals(megalodonte.common_platform.LinearGradient.vertical("#07529B", "#00345F")),
                "Gradient must normalize its angle and keep its colors");
        boolean rejected = false;
        try { megalodonte.common_platform.LinearGradient.of(30, "#000", "#FFF"); } catch (IllegalArgumentException expected) { rejected = true; }
        require(rejected, "Gradient angle must be a multiple of 45");
        rejected = false;
        try { megalodonte.common_platform.LinearGradient.horizontal("#000"); } catch (IllegalArgumentException expected) { rejected = true; }
        require(rejected, "Gradient needs at least two colors");
        final class FakeShapeProps implements ShapePropsContract<FakeShapeProps> {
            String bg, border; int width, radius; megalodonte.common_platform.LinearGradient gradient;
            @Override public FakeShapeProps bgColor(String value) { bg = value; return this; }
            @Override public FakeShapeProps borderColor(String value) { border = value; return this; }
            @Override public FakeShapeProps borderWidth(int value) { width = value; return this; }
            @Override public FakeShapeProps borderRadius(int value) { radius = value; return this; }
            @Override public FakeShapeProps bgGradient(megalodonte.common_platform.LinearGradient value) { gradient = value; return this; }
            @Override public megalodonte.common_platform.LinearGradient getBgGradient() { return gradient; }
            @Override public String getBgColor() { return bg; }
            @Override public String getBorderColor() { return border; }
            @Override public int getBorderWidth() { return width; }
            @Override public int getBorderRadius() { return radius; }
        }
        FakeShapeProps shape = new FakeShapeProps().bgColor("#EEF2F7").borderRadius(14).bgGradient("#FFF", "#000");
        require(shape.getBgColor().equals("#EEF2F7") && shape.getBorderRadius() == 14 && shape.hasBgGradient(),
                "Shape props must keep fill, radius and gradient");
        List<String> visited = new ArrayList<>();
        ScreenContextContract screenContext = new ScreenContextContract() {
            @Override public void navigate(String path) { visited.add(path); }
            @Override public void navigateAndCloseOthers(String path) { visited.clear(); visited.add(path); }
            @Override public java.util.Map<String, String> getParams() { return java.util.Map.of("id", "42"); }
        };
        screenContext.navigate("HOME");
        screenContext.navigate("DETAILS/42");
        screenContext.navigateAndCloseOthers("SYNC");
        require(visited.equals(List.of("SYNC")) && screenContext.getParams().get("id").equals("42"),
                "Screen context contract must expose navigation and route params");
        RefContract<String> reference = new RefContract<>() {
            private String current;
            @Override public String current() { return current; }
            @Override public void setCurrent(String value) { current = value; }
        };
        ComponentContract<String> component = new ComponentContract<>() {
            @Override public <T extends String> String ref(RefContract<T> target) {
                @SuppressWarnings("unchecked") T self = (T) "component";
                target.setCurrent(self);
                return self;
            }
        };
        require(component.ref(reference).equals("component"), "Component binding must return the component");
        require(reference.current().equals("component"), "Shared Ref contract must expose the bound component");
        ScreenComponentContract<String> screen = () -> "screen";
        require(screen.render().equals("screen"), "Shared screen contract must expose its component tree");
        MenuBarPropsContract<?> menuBarProps = new MenuBarPropsContract<MenuBarPropsContract<?>>() {
            @Override public MenuBarPropsContract<?> paddingAll(int units) { return this; }
            @Override public MenuBarPropsContract<?> paddingTop(int units) { return this; }
            @Override public MenuBarPropsContract<?> paddingRight(int units) { return this; }
            @Override public MenuBarPropsContract<?> paddingDown(int units) { return this; }
            @Override public MenuBarPropsContract<?> paddingLeft(int units) { return this; }
        };
        require(menuBarProps.paddingLeft(0) == menuBarProps,
                "Shared MenuBar props must preserve the fluent platform contract");
        require(ContainerPropsContract.class.getMethod("fillWidth").getReturnType() == Object.class,
                "Shared Container props must expose explicit horizontal filling");
        ScaleProvider.setDetector(() -> 2.0);
        require(new ThemeTypography(18,16,14,12).body() == 28, "Shared tokens must use platform scale");
        ScaleProvider.setScale(1.0);
        require(new ThemeTypography(18,16,14,12).body() == 14, "Android logical units must avoid density double scaling");
        ScaleProvider.setDetector(() -> Double.NaN);
        require(ScaleProvider.factor() == 1.0, "Invalid platform scale must have deterministic fallback");
        BackendContract backend = new BackendContract("test", 1, Set.of(Capability.TEXT));
        backend.require(Capability.TEXT);
        try { backend.require(Capability.DESKTOP_WINDOWS); throw new AssertionError("Unsupported capability accepted"); }
        catch (UnsupportedOperationException expected) { }
        try { new BackendContract("test", 2, Set.of()); throw new AssertionError("Incompatible version accepted"); }
        catch (IllegalArgumentException expected) { }
        RouteMatcher<String> routes = new RouteMatcher<>(List.of("users/${id}", "users/new"), value -> value);
        require(routes.resolve("users/new").orElseThrow().route().equals("users/new"), "Literal route must precede parameter route");
        require(routes.resolve("users/42").orElseThrow().params().equals(java.util.Map.of("id", "42")), "Route parameters must be shared");
        require(routes.resolve("missing").isEmpty(), "Unknown route must not match");
        try {
            new RouteMatcher<>(List.of("${a}/detail", "users/${b}"), value -> value).resolve("users/detail");
            throw new AssertionError("Ambiguous route accepted");
        } catch (IllegalArgumentException expected) { }
        System.out.println("Shared state, theme and capability contract tests passed");
    }
}
