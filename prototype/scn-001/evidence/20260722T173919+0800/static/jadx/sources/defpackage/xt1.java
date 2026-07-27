package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class xt1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile T f27863a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<T> f27864b;

    public interface a<T> {
        T a();
    }

    public xt1(a<T> aVar) {
        this.f27864b = aVar;
    }

    public T a() {
        if (this.f27863a == null) {
            synchronized (this) {
                if (this.f27863a == null) {
                    this.f27863a = this.f27864b.a();
                }
            }
        }
        return this.f27863a;
    }

    public void b() {
        synchronized (this) {
            this.f27863a = null;
        }
    }

    public void c(T t) {
        synchronized (this) {
            this.f27863a = t;
        }
    }
}
