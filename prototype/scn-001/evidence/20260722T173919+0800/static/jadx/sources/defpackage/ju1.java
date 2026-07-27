package defpackage;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes3.dex */
public class ju1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23164a;

    public ju1(@NonNull Activity activity) {
        mz2.l(activity, "Activity must not be null");
        this.f23164a = activity;
    }

    @NonNull
    public final Activity a() {
        return (Activity) this.f23164a;
    }

    @NonNull
    public final FragmentActivity b() {
        return (FragmentActivity) this.f23164a;
    }

    public final boolean c() {
        return this.f23164a instanceof Activity;
    }

    public final boolean d() {
        return this.f23164a instanceof FragmentActivity;
    }
}
