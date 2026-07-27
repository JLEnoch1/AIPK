package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(28)
public class lt4 implements ho4 {
    @Override // defpackage.ho4
    public void a(Activity activity) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
        window.getDecorView().setSystemUiVisibility(1280);
    }

    @Override // defpackage.ho4
    public boolean b(Activity activity) {
        return true;
    }
}
