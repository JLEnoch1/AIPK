package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class am3<T> implements g73<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f1314a;

    public am3(@NonNull T t) {
        this.f1314a = (T) pz2.d(t);
    }

    @Override // defpackage.g73
    public void a() {
    }

    @Override // defpackage.g73
    @NonNull
    public Class<T> b() {
        return (Class<T>) this.f1314a.getClass();
    }

    @Override // defpackage.g73
    @NonNull
    public final T get() {
        return this.f1314a;
    }

    @Override // defpackage.g73
    public final int getSize() {
        return 1;
    }
}
