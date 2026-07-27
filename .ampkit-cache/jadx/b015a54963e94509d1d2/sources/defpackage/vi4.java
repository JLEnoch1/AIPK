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
public class vi4 implements uj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f27129a = Uri.parse("content://com.android.badge/badge");

    @Override // defpackage.uj
    public List<String> a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // defpackage.uj
    @TargetApi(11)
    public void b(Context context, ComponentName componentName, int i) throws ShortcutBadgeException {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        context.getContentResolver().call(this.f27129a, "setAppBadgeCount", (String) null, bundle);
    }
}
