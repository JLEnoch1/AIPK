package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class tb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<qc2> f26445a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap<qc2, List<Class<?>>> f26446b = new ArrayMap<>();

    @Nullable
    public List<Class<?>> a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        qc2 andSet = this.f26445a.getAndSet(null);
        if (andSet == null) {
            andSet = new qc2(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f26446b) {
            list = this.f26446b.get(andSet);
        }
        this.f26445a.set(andSet);
        return list;
    }

    public void b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f26446b) {
            this.f26446b.put(new qc2(cls, cls2, cls3), list);
        }
    }
}
