package defpackage;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;

/* JADX INFO: loaded from: classes5.dex */
public class yk2 implements uj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28435a = -1;

    @TargetApi(11)
    private void c(Context context, int i) throws ShortcutBadgeException {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        context.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
    }

    @Override // defpackage.uj
    public List<String> a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // defpackage.uj
    public void b(Context context, ComponentName componentName, int i) throws ShortcutBadgeException {
        if (this.f28435a == i) {
            return;
        }
        this.f28435a = i;
        c(context, i);
    }
}
