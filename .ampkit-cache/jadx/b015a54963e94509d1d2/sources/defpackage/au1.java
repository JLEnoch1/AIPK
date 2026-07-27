package defpackage;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class au1<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("instances")
    private final Map f1912a = new HashMap();

    @NonNull
    protected abstract V a(@NonNull K k);

    @NonNull
    public V b(@NonNull K k) {
        synchronized (this.f1912a) {
            if (this.f1912a.containsKey(k)) {
                return (V) this.f1912a.get(k);
            }
            V vA = a(k);
            this.f1912a.put(k, vA);
            return vA;
        }
    }
}
