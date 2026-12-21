package megalodonte.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/** Runtime-only configuration: process environment first, then a private per-app .env.
 *
 * <p>Meant for secrets and per-installation settings (tokens, URLs) that must not be
 * packaged with the application. A non-blank process environment variable always wins; the
 * {@code .env} file is read again on every lookup, so edits take effect without a restart.
 * A missing file simply yields no values. */
public final class RuntimeEnvironment {
    private final Path file;
    private final Map<String,String> environment;

    /**
     * Uses the given {@code .env} file and the current process environment.
     *
     * @param file path of the {@code .env} file; it does not need to exist
     */
    public RuntimeEnvironment(Path file) { this(file,System.getenv()); }
    /**
     * Uses the given {@code .env} file and an explicit environment, for tests or embedding.
     *
     * @param file        path of the {@code .env} file, stored absolute and normalized; it does not need to exist
     * @param environment variables that take precedence over the file; copied, must not contain null keys or values
     * @throws NullPointerException if {@code file} or {@code environment} is null, or the map holds nulls
     */
    public RuntimeEnvironment(Path file,Map<String,String> environment) {
        this.file=file.toAbsolutePath().normalize();
        this.environment=Map.copyOf(environment);
    }

    /**
     * Locates the per-user file of an application: {@code %APPDATA%/Megalodonte/<app>/.env}
     * on Windows, otherwise {@code $XDG_CONFIG_HOME/megalodonte/<app>/.env}, falling back to
     * {@code ~/.config/megalodonte/<app>/.env}. Blank variables count as unset.
     *
     * @param app application id: lowercase letters, digits and hyphens, not starting with a hyphen
     *            (for example {@code "meu-app"}); restricting it keeps the id from escaping the config directory
     * @return an environment backed by that file; the file is not created
     * @throws IllegalArgumentException if {@code app} is null or does not match the allowed pattern
     */
    public static RuntimeEnvironment forApp(String app) {
        if(app==null || !app.matches("[a-z0-9][a-z0-9-]*"))
            throw new IllegalArgumentException("Nome de aplicativo inválido.");
        String appData=System.getenv("APPDATA");
        String xdg=System.getenv("XDG_CONFIG_HOME");
        Path base=appData!=null && !appData.isBlank() ? Path.of(appData,"Megalodonte")
                : xdg!=null && !xdg.isBlank() ? Path.of(xdg,"megalodonte")
                : Path.of(System.getProperty("user.home"),".config","megalodonte");
        return new RuntimeEnvironment(base.resolve(app).resolve(".env"));
    }

    /** Development fallback; never loads an arbitrary working-directory .env.
     *
     * <p>Prefers the per-user file of {@link #forApp(String)} when it exists. Otherwise it uses
     * {@code .env} in the working directory only when that directory also has a
     * {@code packaging.toml}, i.e. it is a Megalodonte project checkout. When neither file
     * exists the per-user path is returned, so error messages point to where the file belongs.
     *
     * @param app application id, validated as in {@link #forApp(String)}
     * @return the environment backed by the chosen file
     * @throws IllegalArgumentException if {@code app} is invalid
     */
    public static RuntimeEnvironment forAppOrProject(String app) {
        RuntimeEnvironment user=forApp(app);
        if(Files.isRegularFile(user.path())) return user;
        Path project=Path.of(System.getProperty("user.dir")).toAbsolutePath().normalize();
        if(Files.isRegularFile(project.resolve("packaging.toml")) && Files.isRegularFile(project.resolve(".env")))
            return new RuntimeEnvironment(project.resolve(".env"));
        return user;
    }

    /**
     * Path of the backing {@code .env} file.
     *
     * @return the absolute, normalized path; the file may not exist
     */
    public Path path() { return file; }

    /**
     * Looks up a setting: a non-blank process variable wins, otherwise the value from the
     * {@code .env} file, which is read and parsed again on each call.
     *
     * @param key variable name, {@code [A-Za-z_][A-Za-z0-9_]*}
     * @return the value, or an empty string when it is not configured anywhere
     * @throws IllegalArgumentException if {@code key} is null or not a valid name
     * @throws IOException if the file exists but cannot be read or has a malformed line
     */
    public String get(String key) throws IOException {
        if(key==null || !key.matches("[A-Za-z_][A-Za-z0-9_]*"))
            throw new IllegalArgumentException("Nome de configuração inválido.");
        String process=environment.get(key);
        if(process!=null && !process.isBlank()) return process;
        return values().getOrDefault(key,"");
    }

    /**
     * Like {@link #get(String)} but fails when the value is missing or blank, with a message
     * naming the file to edit.
     *
     * @param key variable name, {@code [A-Za-z_][A-Za-z0-9_]*}
     * @return the non-blank value
     * @throws IllegalArgumentException if {@code key} is not a valid name
     * @throws IOException if the value is missing or blank, or the file cannot be read or parsed
     */
    public String require(String key) throws IOException {
        String value=get(key);
        if(value.isBlank()) throw new IOException("Configure "+key+" em "+file+" ou no ambiente.");
        return value;
    }

    /**
     * Parses the {@code .env} file. Blank lines and lines starting with {@code #} are
     * skipped, an optional leading {@code export } is accepted, and one pair of matching
     * single or double quotes around the value is removed. No escape sequences or inline
     * comments are processed: {@code A=x # note} yields {@code "x # note"}. A later
     * duplicate key replaces an earlier one.
     *
     * @return a new mutable map of the file's values; empty when the file does not exist
     * @throws IOException if the file cannot be read, or a line has no key before {@code =} or an invalid key
     *                     (the message gives the 1-based line number but not the line, which may hold a secret)
     */
    private Map<String,String> values() throws IOException {
        var result=new HashMap<String,String>();
        if(!Files.isRegularFile(file)) return result;
        int number=0;
        for(String raw:Files.readAllLines(file,StandardCharsets.UTF_8)) {
            number++;
            String line=raw.strip();
            if(line.isEmpty() || line.startsWith("#")) continue;
            if(line.startsWith("export ")) line=line.substring(7).strip();
            int separator=line.indexOf('=');
            if(separator<1) throw new IOException("Linha inválida no .env: "+number);
            String key=line.substring(0,separator).strip();
            if(!key.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new IOException("Chave inválida no .env: "+number);
            String value=line.substring(separator+1).strip();
            if(value.length()>=2 && ((value.startsWith("\"") && value.endsWith("\"")) ||
                    (value.startsWith("'") && value.endsWith("'")))) value=value.substring(1,value.length()-1);
            result.put(key,value);
        }
        return result;
    }
}
