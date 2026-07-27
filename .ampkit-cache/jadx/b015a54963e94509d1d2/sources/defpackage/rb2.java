package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class rb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wc2 f25867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f25868b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0719a<?>> f25869a = new HashMap();

        /* JADX INFO: renamed from: rb2$a$a, reason: collision with other inner class name */
        private static class C0719a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<pb2<Model, ?>> f25870a;

            public C0719a(List<pb2<Model, ?>> list) {
                this.f25870a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f25869a.clear();
        }

        @Nullable
        public <Model> List<pb2<Model, ?>> b(Class<Model> cls) {
            C0719a<?> c0719a = this.f25869a.get(cls);
            if (c0719a == null) {
                return null;
            }
            return (List<pb2<Model, ?>>) c0719a.f25870a;
        }

        public <Model> void c(Class<Model> cls, List<pb2<Model, ?>> list) {
            if (this.f25869a.put(cls, new C0719a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public rb2(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new wc2(pool));
    }

    @NonNull
    private static <A> Class<A> b(@NonNull A a2) {
        return (Class<A>) a2.getClass();
    }

    @NonNull
    private synchronized <A> List<pb2<A, ?>> e(@NonNull Class<A> cls) {
        List<pb2<A, ?>> listB;
        listB = this.f25868b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f25867a.e(cls));
            this.f25868b.c(cls, listB);
        }
        return listB;
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull qb2<? extends Model, ? extends Data> qb2Var) {
        this.f25867a.b(cls, cls2, qb2Var);
        this.f25868b.a();
    }

    @NonNull
    public synchronized List<Class<?>> c(@NonNull Class<?> cls) {
        return this.f25867a.g(cls);
    }

    @NonNull
    public <A> List<pb2<A, ?>> d(@NonNull A a2) {
        List<pb2<A, ?>> listE = e(b(a2));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a2);
        }
        int size = listE.size();
        List<pb2<A, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            pb2<A, ?> pb2Var = listE.get(i);
            if (pb2Var.a(a2)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(pb2Var);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a2, listE);
        }
        return listEmptyList;
    }

    private rb2(@NonNull wc2 wc2Var) {
        this.f25868b = new a();
        this.f25867a = wc2Var;
    }
}
