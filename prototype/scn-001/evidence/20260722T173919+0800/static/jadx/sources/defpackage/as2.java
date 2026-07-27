package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes4.dex */
public abstract class as2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f1902a;

    public as2(@NonNull T t) {
        this.f1902a = t;
    }

    @NonNull
    public static as2<? extends Activity> c(Activity activity) {
        return Build.VERSION.SDK_INT < 23 ? new d02(activity) : activity instanceof AppCompatActivity ? new tb((AppCompatActivity) activity) : new w4(activity);
    }

    @NonNull
    public static as2<Fragment> d(Fragment fragment) {
        return Build.VERSION.SDK_INT < 23 ? new d02(fragment) : new r21(fragment);
    }

    @NonNull
    public static as2<androidx.fragment.app.Fragment> e(androidx.fragment.app.Fragment fragment) {
        return Build.VERSION.SDK_INT < 23 ? new d02(fragment) : new gr3(fragment);
    }

    private boolean f(@NonNull String... strArr) {
        for (String str : strArr) {
            if (g(str)) {
                return true;
            }
        }
        return false;
    }

    public abstract void a(int i, @NonNull String... strArr);

    @NonNull
    public T b() {
        return this.f1902a;
    }

    public abstract boolean g(@NonNull String str);

    public abstract Context getContext();

    public abstract void h(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr);

    public void requestPermissions(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        if (f(strArr)) {
            h(str, str2, str3, i, i2, strArr);
        } else {
            a(i2, strArr);
        }
    }
}
