package kozy.client;

public class Module {

    public final String name;
    public final boolean real;
    public boolean on;

    public Module(String name, boolean real) {
        this.name = name;
        this.real = real;
    }
}
