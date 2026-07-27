package defpackage;

import android.content.ComponentName;
import android.content.Context;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;

/* JADX INFO: loaded from: classes5.dex */
public interface uj {
    List<String> a();

    void b(Context context, ComponentName componentName, int i) throws ShortcutBadgeException;
}
