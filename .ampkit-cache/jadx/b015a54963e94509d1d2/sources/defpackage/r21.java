package defpackage;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
class r21 extends tk<Fragment> {
    public r21(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override // defpackage.as2
    @SuppressLint({"NewApi"})
    public void a(int i, @NonNull String... strArr) {
        b().requestPermissions(strArr, i);
    }

    @Override // defpackage.as2
    @SuppressLint({"NewApi"})
    public boolean g(@NonNull String str) {
        return b().shouldShowRequestPermissionRationale(str);
    }

    @Override // defpackage.as2
    public Context getContext() {
        return b().getActivity();
    }

    @Override // defpackage.tk
    @RequiresApi(api = 17)
    public FragmentManager i() {
        return b().getChildFragmentManager();
    }
}
