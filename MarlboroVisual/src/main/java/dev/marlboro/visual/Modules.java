package dev.marlboro.visual;

import java.util.List;

public final class Modules {
    public static final Module WATERMARK = new Module("Watermark", true);
    public static final Module ARRAYLIST = new Module("ArrayList", true);
    public static final Module COORDS = new Module("Coords", true);
    public static final Module FPS = new Module("FPS", true);
    public static final Module RAINBOW = new Module("Rainbow", true);

    public static final List<Module> ALL = List.of(WATERMARK, ARRAYLIST, COORDS, FPS, RAINBOW);

    private Modules() {}
}
