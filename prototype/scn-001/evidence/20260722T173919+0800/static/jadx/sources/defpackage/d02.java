package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes4.dex */
class d02<T> extends as2<T> {
    public d02(@NonNull T t) {
        super(t);
    }

    @Override // defpackage.as2
    public void a(int i, @NonNull String... strArr) {
        throw new IllegalStateException("Should never be requesting permissions on API < 23!");
    }

    @Override // defpackage.as2
    public boolean g(@NonNull String str) {
        return false;
    }

    @Override // defpackage.as2
    public Context getContext() {
        if (b() instanceof Activity) {
            return (Context) b();
        }
        if (b() instanceof Fragment) {
            return ((Fragment) b()).getContext();
        }
        if (b() instanceof android.app.Fragment) {
            return ((android.app.Fragment) b()).getActivity();
        }
        throw new IllegalStateException("Unknown host: " + b());
    }

    @Override // defpackage.as2
    public void h(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        throw new IllegalStateException("Should never be requesting permissions on API < 23!");
    }
}
