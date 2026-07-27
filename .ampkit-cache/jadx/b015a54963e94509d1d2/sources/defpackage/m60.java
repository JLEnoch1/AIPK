package defpackage;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class m60 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m60 f24106b = new m60();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private WeakReference<Activity> f24107a;

    private m60() {
    }

    @NonNull
    public static m60 b() {
        return f24106b;
    }

    public void a() {
        this.f24107a = null;
    }

    public void c(@NonNull Activity activity) {
        WeakReference<Activity> weakReference = this.f24107a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f24107a = new WeakReference<>(activity);
        }
    }

    @Nullable
    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.f24107a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
