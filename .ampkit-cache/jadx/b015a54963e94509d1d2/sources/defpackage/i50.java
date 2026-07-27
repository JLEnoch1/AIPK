package defpackage;

import java.util.LinkedHashMap;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class i50<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e64<V> f22100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy
    private final LinkedHashMap<K, V> f22101b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy
    private int f22102c = 0;

    public i50(e64<V> e64Var) {
        this.f22100a = e64Var;
    }

    private int e(V v) {
        if (v == null) {
            return 0;
        }
        return this.f22100a.a(v);
    }

    @Nullable
    public synchronized V a(K k) {
        return this.f22101b.get(k);
    }

    public synchronized int b() {
        return this.f22101b.size();
    }

    @Nullable
    public synchronized K c() {
        return this.f22101b.isEmpty() ? null : this.f22101b.keySet().iterator().next();
    }

    public synchronized int d() {
        return this.f22102c;
    }

    @Nullable
    public synchronized V f(K k, V v) {
        V vRemove;
        vRemove = this.f22101b.remove(k);
        this.f22102c -= e(vRemove);
        this.f22101b.put(k, v);
        this.f22102c += e(v);
        return vRemove;
    }

    @Nullable
    public synchronized V g(K k) {
        V vRemove;
        vRemove = this.f22101b.remove(k);
        this.f22102c -= e(vRemove);
        return vRemove;
    }
}
