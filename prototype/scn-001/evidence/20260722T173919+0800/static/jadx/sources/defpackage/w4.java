package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

/* JADX INFO: loaded from: classes4.dex */
class w4 extends tk<Activity> {
    public w4(Activity activity) {
        super(activity);
    }

    @Override // defpackage.as2
    public void a(int i, @NonNull String... strArr) {
        ActivityCompat.requestPermissions(b(), strArr, i);
    }

    @Override // defpackage.as2
    public boolean g(@NonNull String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(b(), str);
    }

    @Override // defpackage.as2
    public Context getContext() {
        return b();
    }

    @Override // defpackage.tk
    public FragmentManager i() {
        return b().getFragmentManager();
    }
}
