package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import defpackage.pb2;
import defpackage.q70;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class vc2<Model, Data> implements pb2<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<pb2<Model, Data>> f27051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f27052b;

    static class a<Data> implements q70<Data>, q70.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<q70<Data>> f27053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pools.Pool<List<Throwable>> f27054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27055c;
        private Priority d;
        private q70.a<? super Data> e;

        @Nullable
        private List<Throwable> f;
        private boolean g;

        a(@NonNull List<q70<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.f27054b = pool;
            pz2.c(list);
            this.f27053a = list;
            this.f27055c = 0;
        }

        private void f() {
            if (this.g) {
                return;
            }
            if (this.f27055c < this.f27053a.size() - 1) {
                this.f27055c++;
                d(this.d, this.e);
            } else {
                pz2.d(this.f);
                this.e.c(new GlideException("Fetch failed", new ArrayList(this.f)));
            }
        }

        @Override // defpackage.q70
        @NonNull
        public Class<Data> a() {
            return this.f27053a.get(0).a();
        }

        @Override // defpackage.q70
        public void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.f27054b.release(list);
            }
            this.f = null;
            Iterator<q70<Data>> it = this.f27053a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // q70.a
        public void c(@NonNull Exception exc) {
            ((List) pz2.d(this.f)).add(exc);
            f();
        }

        @Override // defpackage.q70
        public void cancel() {
            this.g = true;
            Iterator<q70<Data>> it = this.f27053a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super Data> aVar) {
            this.d = priority;
            this.e = aVar;
            this.f = this.f27054b.acquire();
            this.f27053a.get(this.f27055c).d(priority, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // q70.a
        public void e(@Nullable Data data) {
            if (data != null) {
                this.e.e(data);
            } else {
                f();
            }
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return this.f27053a.get(0).getDataSource();
        }
    }

    vc2(@NonNull List<pb2<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.f27051a = list;
        this.f27052b = pool;
    }

    @Override // defpackage.pb2
    public boolean a(@NonNull Model model) {
        Iterator<pb2<Model, Data>> it = this.f27051a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pb2
    public pb2.a<Data> b(@NonNull Model model, int i, int i2, @NonNull po2 po2Var) {
        pb2.a<Data> aVarB;
        int size = this.f27051a.size();
        ArrayList arrayList = new ArrayList(size);
        ct1 ct1Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            pb2<Model, Data> pb2Var = this.f27051a.get(i3);
            if (pb2Var.a(model) && (aVarB = pb2Var.b(model, i, i2, po2Var)) != null) {
                ct1Var = aVarB.f25205a;
                arrayList.add(aVarB.f25207c);
            }
        }
        if (arrayList.isEmpty() || ct1Var == null) {
            return null;
        }
        return new pb2.a<>(ct1Var, new a(arrayList, this.f27052b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f27051a.toArray()) + '}';
    }
}
