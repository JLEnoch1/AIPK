package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes4.dex */
class tb extends gl<AppCompatActivity> {
    public tb(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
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

    @Override // defpackage.gl
    public FragmentManager i() {
        return b().getSupportFragmentManager();
    }
}
