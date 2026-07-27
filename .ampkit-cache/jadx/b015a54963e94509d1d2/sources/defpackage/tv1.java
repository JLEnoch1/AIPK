package defpackage;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.o;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class tv1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o<?, ?, ?> f26599c = new o<>(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.emptyList(), new o34(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayMap<qc2, o<?, ?, ?>> f26600a = new ArrayMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<qc2> f26601b = new AtomicReference<>();

    private qc2 b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        qc2 andSet = this.f26601b.getAndSet(null);
        if (andSet == null) {
            andSet = new qc2();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    @Nullable
    public <Data, TResource, Transcode> o<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        o<Data, TResource, Transcode> oVar;
        qc2 qc2VarB = b(cls, cls2, cls3);
        synchronized (this.f26600a) {
            oVar = (o) this.f26600a.get(qc2VarB);
        }
        this.f26601b.set(qc2VarB);
        return oVar;
    }

    public boolean c(@Nullable o<?, ?, ?> oVar) {
        return f26599c.equals(oVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable o<?, ?, ?> oVar) {
        synchronized (this.f26600a) {
            ArrayMap<qc2, o<?, ?, ?>> arrayMap = this.f26600a;
            qc2 qc2Var = new qc2(cls, cls2, cls3);
            if (oVar == null) {
                oVar = f26599c;
            }
            arrayMap.put(qc2Var, oVar);
        }
    }
}
