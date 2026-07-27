package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public class bx4 implements ho4 {
    @Override // defpackage.ho4
    @Deprecated
    public void a(Activity activity) {
    }

    @Override // defpackage.ho4
    public boolean b(Activity activity) {
        try {
            return activity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Throwable unused) {
            return false;
        }
    }
}
