package kozy.client;

import java.util.ArrayList;
import java.util.List;

public final class Modules {

    public static final List<Module> ALL = new ArrayList<Module>();

    static {
        ALL.add(new Module("Sprint", true));
        ALL.add(new Module("Fullbright", true));
        ALL.add(new Module("Fly", false));
        ALL.add(new Module("Reach", false));
        ALL.add(new Module("Velocity", false));
        ALL.add(new Module("NoFall", false));
        ALL.add(new Module("ESP", false));
    }

    private Modules() {}

    public static Module get(String name) {
        for (Module m : ALL) {
            if (m.name.equals(name)) return m;
        }
        return new Module(name, false);
    }

    public static boolean on(String name) {
        return get(name).on;
    }
}
