package defpackage;

import java.lang.ref.SoftReference;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class xk2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SoftReference<T> f27785a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SoftReference<T> f27786b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SoftReference<T> f27787c = null;

    public void a() {
        SoftReference<T> softReference = this.f27785a;
        if (softReference != null) {
            softReference.clear();
            this.f27785a = null;
        }
        SoftReference<T> softReference2 = this.f27786b;
        if (softReference2 != null) {
            softReference2.clear();
            this.f27786b = null;
        }
        SoftReference<T> softReference3 = this.f27787c;
        if (softReference3 != null) {
            softReference3.clear();
            this.f27787c = null;
        }
    }

    @Nullable
    public T b() {
        SoftReference<T> softReference = this.f27785a;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public void c(@Nonnull T t) {
        this.f27785a = new SoftReference<>(t);
        this.f27786b = new SoftReference<>(t);
        this.f27787c = new SoftReference<>(t);
    }
}
