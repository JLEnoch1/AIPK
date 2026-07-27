package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.Window;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public class mo4 implements ho4 {
    @Override // defpackage.ho4
    public void a(Activity activity) {
        try {
            Window.class.getMethod("addExtraFlags", Integer.TYPE).invoke(activity.getWindow(), 1792);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.ho4
    public boolean b(Activity activity) {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "ro.miui.notch", 0)).intValue() == 1;
        } catch (Throwable unused) {
            return false;
        }
    }
}
