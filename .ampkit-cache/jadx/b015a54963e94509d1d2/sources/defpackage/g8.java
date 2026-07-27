package defpackage;

import android.content.Context;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class g8<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile T f21480a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<T> f21481b;

    public interface a<T> {
        T a(Context context);
    }

    public g8(a<T> aVar) {
        this.f21481b = aVar;
    }

    public T a(Context context) {
        if (this.f21480a == null) {
            synchronized (this) {
                if (this.f21480a == null) {
                    this.f21480a = this.f21481b.a(context);
                }
            }
        }
        return this.f21480a;
    }
}
