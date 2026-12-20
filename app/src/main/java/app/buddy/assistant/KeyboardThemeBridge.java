package app.buddy.assistant;

import android.app.Activity;
import android.content.Context;

/** Public bridge for the BayanKeys keyboard settings UI (different package) to follow Buddy's theme. */
public final class KeyboardThemeBridge {
    private KeyboardThemeBridge() {}

    public static void apply(Activity a) { Theme.apply(a); }

    public static void load(Context c) { Theme.load(c); }

    public static boolean isDark() { return Ui.DARK; }
    public static int accent() { return Ui.ACCENT; }
    public static int onAccent() { return Ui.ON_ACCENT; }
    public static int bg() { return Ui.BG; }
    public static int card() { return Ui.CARD; }
    public static int card2() { return Ui.CARD2; }
    public static int text() { return Ui.TEXT; }
    public static int text2() { return Ui.TEXT2; }
    public static int muted() { return Ui.MUTED; }
    public static int outline() { return Ui.OUTLINE; }
    public static int line() { return Ui.LINE; }
    public static int err() { return Ui.ERR; }
    public static int errSoft() { return Ui.ERR_SOFT; }
    public static int accentSoft() { return Ui.ACCENT_SOFT; }
}
