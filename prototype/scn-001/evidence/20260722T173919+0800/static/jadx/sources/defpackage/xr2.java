package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.haoge.easyandroid.easy.PermissionFragment;

/* JADX INFO: loaded from: classes4.dex */
public abstract class xr2 {
    public final void a(Activity activity) {
        pn1.g(activity, "activity");
        PermissionFragment.d.a(activity).a();
    }

    protected Intent b(Activity activity) {
        pn1.g(activity, "activity");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
        return intent;
    }

    public final void c(Activity activity) {
        pn1.g(activity, "activity");
        PermissionFragment.d.a(activity).b(b(activity));
    }

    public abstract void d(String[] strArr, Activity activity);
}
