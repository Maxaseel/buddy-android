package app.buddy.assistant;

import android.content.Context;
import android.net.Uri;

/** Bridge for the keyboard settings UI to use Buddy's unified backup (one file for keyboard + Buddy). */
public final class BackupBridge {
    private BackupBridge() {}

    public static String create(Context c) throws Exception {
        return Backup.create(c);
    }

    public static boolean restore(Context c, Uri uri) throws Exception {
        return Backup.restore(c, uri);
    }

    public static void restart(Context c) {
        Backup.restart(c);
    }
}
