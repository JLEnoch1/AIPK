package defpackage;

import android.util.Pair;
import com.facebook.imagepipeline.common.Priority;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public abstract class ad2<K, T extends Closeable> implements b13<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    final Map<K, ad2<K, T>.b> f1238a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b13<T> f1239b;

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f1240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArraySet<Pair<w20<T>, c13>> f1241b = ei3.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @GuardedBy
        @Nullable
        private T f1242c;

        @GuardedBy
        private float d;

        @GuardedBy
        private int e;

        @GuardedBy
        @Nullable
        private cl f;

        @GuardedBy
        @Nullable
        private ad2<K, T>.b.C0000b g;

        class a extends dl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f1243a;

            a(Pair pair) {
                this.f1243a = pair;
            }

            @Override // defpackage.dl, defpackage.d13
            public void a() {
                cl.i(b.this.r());
            }

            @Override // defpackage.d13
            public void b() {
                boolean zRemove;
                List list;
                cl clVar;
                List listT;
                List listR;
                synchronized (b.this) {
                    zRemove = b.this.f1241b.remove(this.f1243a);
                    list = null;
                    if (!zRemove) {
                        clVar = null;
                        listT = null;
                    } else if (b.this.f1241b.isEmpty()) {
                        clVar = b.this.f;
                        listT = null;
                    } else {
                        List listS = b.this.s();
                        listT = b.this.t();
                        listR = b.this.r();
                        clVar = null;
                        list = listS;
                    }
                    listR = listT;
                }
                cl.j(list);
                cl.k(listT);
                cl.i(listR);
                if (clVar != null) {
                    clVar.l();
                }
                if (zRemove) {
                    ((w20) this.f1243a.first).a();
                }
            }

            @Override // defpackage.dl, defpackage.d13
            public void c() {
                cl.k(b.this.t());
            }

            @Override // defpackage.dl, defpackage.d13
            public void d() {
                cl.j(b.this.s());
            }
        }

        /* JADX INFO: renamed from: ad2$b$b, reason: collision with other inner class name */
        private class C0000b extends pk<T> {
            private C0000b() {
            }

            @Override // defpackage.pk
            protected void f() {
                try {
                    if (z21.d()) {
                        z21.a("MultiplexProducer#onCancellation");
                    }
                    b.this.m(this);
                } finally {
                    if (z21.d()) {
                        z21.b();
                    }
                }
            }

            @Override // defpackage.pk
            protected void g(Throwable th) {
                try {
                    if (z21.d()) {
                        z21.a("MultiplexProducer#onFailure");
                    }
                    b.this.n(this, th);
                } finally {
                    if (z21.d()) {
                        z21.b();
                    }
                }
            }

            @Override // defpackage.pk
            protected void i(float f) {
                try {
                    if (z21.d()) {
                        z21.a("MultiplexProducer#onProgressUpdate");
                    }
                    b.this.p(this, f);
                } finally {
                    if (z21.d()) {
                        z21.b();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // defpackage.pk
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public void h(T t, int i) {
                try {
                    if (z21.d()) {
                        z21.a("MultiplexProducer#onNewResult");
                    }
                    b.this.o(this, t, i);
                } finally {
                    if (z21.d()) {
                        z21.b();
                    }
                }
            }
        }

        public b(K k) {
            this.f1240a = k;
        }

        private void g(Pair<w20<T>, c13> pair, c13 c13Var) {
            c13Var.g(new a(pair));
        }

        private void i(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        private synchronized boolean j() {
            Iterator<Pair<w20<T>, c13>> it = this.f1241b.iterator();
            while (it.hasNext()) {
                if (((c13) it.next().second).b()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized boolean k() {
            Iterator<Pair<w20<T>, c13>> it = this.f1241b.iterator();
            while (it.hasNext()) {
                if (!((c13) it.next().second).d()) {
                    return false;
                }
            }
            return true;
        }

        private synchronized Priority l() {
            Priority higherPriority;
            higherPriority = Priority.LOW;
            Iterator<Pair<w20<T>, c13>> it = this.f1241b.iterator();
            while (it.hasNext()) {
                higherPriority = Priority.getHigherPriority(higherPriority, ((c13) it.next().second).getPriority());
            }
            return higherPriority;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q() {
            synchronized (this) {
                boolean z = true;
                kz2.b(this.f == null);
                if (this.g != null) {
                    z = false;
                }
                kz2.b(z);
                if (this.f1241b.isEmpty()) {
                    ad2.this.i(this.f1240a, this);
                    return;
                }
                c13 c13Var = (c13) this.f1241b.iterator().next().second;
                this.f = new cl(c13Var.c(), c13Var.getId(), c13Var.e(), c13Var.a(), c13Var.f(), k(), j(), l());
                ad2<K, T>.b.C0000b c0000b = new C0000b();
                this.g = c0000b;
                ad2.this.f1239b.a(c0000b, this.f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        public synchronized List<d13> r() {
            cl clVar = this.f;
            if (clVar == null) {
                return null;
            }
            return clVar.n(j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        public synchronized List<d13> s() {
            cl clVar = this.f;
            if (clVar == null) {
                return null;
            }
            return clVar.o(k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        public synchronized List<d13> t() {
            cl clVar = this.f;
            if (clVar == null) {
                return null;
            }
            return clVar.p(l());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean h(w20<T> w20Var, c13 c13Var) {
            Pair<w20<T>, c13> pairCreate = Pair.create(w20Var, c13Var);
            synchronized (this) {
                if (ad2.this.g(this.f1240a) != this) {
                    return false;
                }
                this.f1241b.add(pairCreate);
                List<d13> listS = s();
                List<d13> listT = t();
                List<d13> listR = r();
                Closeable closeableE = this.f1242c;
                float f = this.d;
                int i = this.e;
                cl.j(listS);
                cl.k(listT);
                cl.i(listR);
                synchronized (pairCreate) {
                    synchronized (this) {
                        if (closeableE != this.f1242c) {
                            closeableE = null;
                        } else if (closeableE != null) {
                            closeableE = ad2.this.e(closeableE);
                        }
                    }
                    if (closeableE != null) {
                        if (f > 0.0f) {
                            w20Var.c(f);
                        }
                        w20Var.b(closeableE, i);
                        i(closeableE);
                    }
                }
                g(pairCreate, c13Var);
                return true;
            }
        }

        public void m(ad2<K, T>.b.C0000b c0000b) {
            synchronized (this) {
                if (this.g != c0000b) {
                    return;
                }
                this.g = null;
                this.f = null;
                i(this.f1242c);
                this.f1242c = null;
                q();
            }
        }

        public void n(ad2<K, T>.b.C0000b c0000b, Throwable th) {
            synchronized (this) {
                if (this.g != c0000b) {
                    return;
                }
                this.f1241b.clear();
                ad2.this.i(this.f1240a, this);
                i(this.f1242c);
                this.f1242c = null;
                for (Pair<w20<T>, c13> pair : this.f1241b) {
                    synchronized (pair) {
                        ((w20) pair.first).onFailure(th);
                    }
                }
            }
        }

        public void o(ad2<K, T>.b.C0000b c0000b, T t, int i) {
            synchronized (this) {
                if (this.g != c0000b) {
                    return;
                }
                i(this.f1242c);
                this.f1242c = null;
                if (pk.e(i)) {
                    this.f1242c = (T) ad2.this.e(t);
                    this.e = i;
                } else {
                    this.f1241b.clear();
                    ad2.this.i(this.f1240a, this);
                }
                for (Pair<w20<T>, c13> pair : this.f1241b) {
                    synchronized (pair) {
                        ((w20) pair.first).b(t, i);
                    }
                }
            }
        }

        public void p(ad2<K, T>.b.C0000b c0000b, float f) {
            synchronized (this) {
                if (this.g != c0000b) {
                    return;
                }
                this.d = f;
                for (Pair<w20<T>, c13> pair : this.f1241b) {
                    synchronized (pair) {
                        ((w20) pair.first).c(f);
                    }
                }
            }
        }
    }

    protected ad2(b13<T> b13Var) {
        this.f1239b = b13Var;
    }

    private synchronized ad2<K, T>.b f(K k) {
        ad2<K, T>.b bVar;
        bVar = new b(k);
        this.f1238a.put(k, bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ad2<K, T>.b g(K k) {
        return this.f1238a.get(k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i(K k, ad2<K, T>.b bVar) {
        if (this.f1238a.get(k) == bVar) {
            this.f1238a.remove(k);
        }
    }

    @Override // defpackage.b13
    public void a(w20<T> w20Var, c13 c13Var) {
        ad2<K, T>.b bVarG;
        boolean z;
        try {
            if (z21.d()) {
                z21.a("MultiplexProducer#produceResults");
            }
            K kH = h(c13Var);
            do {
                synchronized (this) {
                    bVarG = g(kH);
                    if (bVarG == null) {
                        bVarG = f(kH);
                        z = true;
                    } else {
                        z = false;
                    }
                }
            } while (!bVarG.h(w20Var, c13Var));
            if (z) {
                bVarG.q();
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    protected abstract T e(T t);

    protected abstract K h(c13 c13Var);
}
