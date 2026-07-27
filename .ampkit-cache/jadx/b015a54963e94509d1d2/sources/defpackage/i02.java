package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i02<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f22056a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f22058c;
    private long d;

    static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Y f22059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f22060b;

        a(Y y, int i) {
            this.f22059a = y;
            this.f22060b = i;
        }
    }

    public i02(long j) {
        this.f22057b = j;
        this.f22058c = j;
    }

    private void f() {
        m(this.f22058c);
    }

    public void b() {
        m(0L);
    }

    @Nullable
    public synchronized Y g(@NonNull T t) {
        a<Y> aVar;
        aVar = this.f22056a.get(t);
        return aVar != null ? aVar.f22059a : null;
    }

    public synchronized long h() {
        return this.f22058c;
    }

    protected int i(@Nullable Y y) {
        return 1;
    }

    protected void j(@NonNull T t, @Nullable Y y) {
    }

    @Nullable
    public synchronized Y k(@NonNull T t, @Nullable Y y) {
        int i = i(y);
        long j = i;
        if (j >= this.f22058c) {
            j(t, y);
            return null;
        }
        if (y != null) {
            this.d += j;
        }
        a<Y> aVarPut = this.f22056a.put(t, y == null ? null : new a<>(y, i));
        if (aVarPut != null) {
            this.d -= (long) aVarPut.f22060b;
            if (!aVarPut.f22059a.equals(y)) {
                j(t, aVarPut.f22059a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f22059a : null;
    }

    @Nullable
    public synchronized Y l(@NonNull T t) {
        a<Y> aVarRemove = this.f22056a.remove(t);
        if (aVarRemove == null) {
            return null;
        }
        this.d -= (long) aVarRemove.f22060b;
        return aVarRemove.f22059a;
    }

    protected synchronized void m(long j) {
        while (this.d > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f22056a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.d -= (long) value.f22060b;
            T key = next.getKey();
            it.remove();
            j(key, value.f22059a);
        }
    }
}
