package com.handsome.client.render;
public final class Theme {
    public static final int PURPLE = 0xFF8B00FF, PURPLE_BRIGHT = 0xFF9F00FF, BLACK = 0xFF0A0A0A, PANEL = 0xEE121212, TEXT = 0xFFEDE7F6;
    private Theme() {} public static void init() {}
    public static int alpha(int rgb, int a) { return (a << 24) | (rgb & 0x00FFFFFF); }
}
