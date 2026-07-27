package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import defpackage.pb2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class wc2 {
    private static final c e = new c();
    private static final pb2<Object, Object> f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f27369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f27370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f27371c;
    private final Pools.Pool<List<Throwable>> d;

    private static class a implements pb2<Object, Object> {
        a() {
        }

        @Override // defpackage.pb2
        public boolean a(@NonNull Object obj) {
            return false;
        }

        @Override // defpackage.pb2
        @Nullable
        public pb2.a<Object> b(@NonNull Object obj, int i, int i2, @NonNull po2 po2Var) {
            return null;
        }
    }

    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f27372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f27373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb2<? extends Model, ? extends Data> f27374c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull qb2<? extends Model, ? extends Data> qb2Var) {
            this.f27372a = cls;
            this.f27373b = cls2;
            this.f27374c = qb2Var;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f27372a.isAssignableFrom(cls);
        }

        public boolean b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return a(cls) && this.f27373b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> vc2<Model, Data> a(@NonNull List<pb2<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            return new vc2<>(list, pool);
        }
    }

    public wc2(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(pool, e);
    }

    private <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull qb2<? extends Model, ? extends Data> qb2Var, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, qb2Var);
        List<b<?, ?>> list = this.f27369a;
        list.add(z ? list.size() : 0, bVar);
    }

    @NonNull
    private <Model, Data> pb2<Model, Data> c(@NonNull b<?, ?> bVar) {
        return (pb2) pz2.d(bVar.f27374c.c(this));
    }

    @NonNull
    private static <Model, Data> pb2<Model, Data> f() {
        return (pb2<Model, Data>) f;
    }

    synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull qb2<? extends Model, ? extends Data> qb2Var) {
        a(cls, cls2, qb2Var, true);
    }

    @NonNull
    public synchronized <Model, Data> pb2<Model, Data> d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f27369a) {
                if (this.f27371c.contains(bVar)) {
                    z = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f27371c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f27371c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f27370b.a(arrayList, this.d);
            }
            if (arrayList.size() == 1) {
                return (pb2) arrayList.get(0);
            }
            if (!z) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f27371c.clear();
            throw th;
        }
    }

    @NonNull
    synchronized <Model> List<pb2<Model, ?>> e(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f27369a) {
                if (!this.f27371c.contains(bVar) && bVar.a(cls)) {
                    this.f27371c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f27371c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f27371c.clear();
            throw th;
        }
        return arrayList;
    }

    @NonNull
    synchronized List<Class<?>> g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f27369a) {
            if (!arrayList.contains(bVar.f27373b) && bVar.a(cls)) {
                arrayList.add(bVar.f27373b);
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    wc2(@NonNull Pools.Pool<List<Throwable>> pool, @NonNull c cVar) {
        this.f27369a = new ArrayList();
        this.f27371c = new HashSet();
        this.d = pool;
        this.f27370b = cVar;
    }
}
