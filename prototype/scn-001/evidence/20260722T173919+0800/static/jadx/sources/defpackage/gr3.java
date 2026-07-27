package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes4.dex */
class gr3 extends gl<Fragment> {
    public gr3(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override // defpackage.as2
    public void a(int i, @NonNull String... strArr) {
        b().requestPermissions(strArr, i);
    }

    @Override // defpackage.as2
    public boolean g(@NonNull String str) {
        return b().shouldShowRequestPermissionRationale(str);
    }

    @Override // defpackage.as2
    public Context getContext() {
        return b().getActivity();
    }

    @Override // defpackage.gl
    public FragmentManager i() {
        return b().getChildFragmentManager();
    }
}
