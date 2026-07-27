package defpackage;

import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h02<T> implements wx2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<T> f21706a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wp<T> f21707b = new wp<>();

    private T b(@Nullable T t) {
        if (t != null) {
            synchronized (this) {
                this.f21706a.remove(t);
            }
        }
        return t;
    }

    @Override // defpackage.wx2
    @Nullable
    public T get(int i) {
        return b(this.f21707b.a(i));
    }

    @Override // defpackage.wx2
    @Nullable
    public T pop() {
        return b(this.f21707b.f());
    }

    @Override // defpackage.wx2
    public void put(T t) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.f21706a.add(t);
        }
        if (zAdd) {
            this.f21707b.e(a(t), t);
        }
    }
}
