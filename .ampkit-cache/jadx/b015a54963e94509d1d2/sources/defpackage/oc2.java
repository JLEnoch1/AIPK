package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class oc2 implements fs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f24795c;
    private final ReferenceQueue d;
    private final int e;
    private final int f;
    private int g;
    private int h;

    private static class b extends SoftReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f24799a;

        b(a aVar, ReferenceQueue referenceQueue) {
            super(aVar.c(), referenceQueue);
            this.f24799a = aVar.a();
        }

        Object a() {
            return this.f24799a;
        }
    }

    public oc2(int i, int i2) {
        a aVar = new a();
        this.f24793a = aVar;
        a aVar2 = new a();
        this.f24794b = aVar2;
        aVar2.d(aVar);
        this.f24795c = new HashMap();
        this.d = new ReferenceQueue();
        this.g = 0;
        this.h = 0;
        if (i < 0) {
            throw new IllegalArgumentException("strongSizeLimit < 0");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("softSizeLimit < 0");
        }
        this.e = i;
        this.f = i2;
    }

    private void b(a aVar) {
        aVar.d(this.f24793a);
        int i = this.g;
        if (i != this.e) {
            this.g = i + 1;
            return;
        }
        a aVarB = this.f24794b.b();
        if (aVarB != this.f24793a) {
            aVarB.g();
            if (this.f <= 0) {
                this.f24795c.remove(aVarB.a());
                return;
            }
            aVarB.d(this.f24794b);
            aVarB.f(new b(aVarB, this.d));
            int i2 = this.h;
            if (i2 != this.f) {
                this.h = i2 + 1;
                return;
            }
            a aVarB2 = this.f24793a.b();
            aVarB2.g();
            this.f24795c.remove(aVarB2.a());
        }
    }

    private void c(a aVar, Object obj) {
        if (!f(aVar) || obj != null) {
            if (obj != null) {
                aVar.f(obj);
            }
            b(aVar);
            return;
        }
        b bVar = (b) aVar.c();
        Object obj2 = bVar.get();
        if (obj2 == null) {
            this.f24795c.remove(bVar.a());
        } else {
            aVar.f(obj2);
            b(aVar);
        }
    }

    private void d() {
        while (true) {
            b bVar = (b) this.d.poll();
            if (bVar == null) {
                return;
            } else {
                e(bVar.a());
            }
        }
    }

    private void e(Object obj) {
        a aVar = (a) this.f24795c.remove(obj);
        if (aVar != null) {
            f(aVar);
        }
    }

    private boolean f(a aVar) {
        aVar.g();
        if (aVar.c() instanceof b) {
            this.h--;
            return true;
        }
        this.g--;
        return false;
    }

    @Override // defpackage.fs
    public void clear() {
        this.f24793a.e();
        this.f24794b.d(this.f24793a);
        this.f24795c.clear();
        this.h = 0;
        this.g = 0;
        while (this.d.poll() != null) {
        }
    }

    @Override // defpackage.fs
    public Object get(Object obj) {
        d();
        a aVar = (a) this.f24795c.get(obj);
        if (aVar == null) {
            return null;
        }
        c(aVar, null);
        Object objC = aVar.c();
        return objC instanceof b ? ((b) objC).get() : objC;
    }

    @Override // defpackage.fs
    public void put(Object obj, Object obj2) {
        d();
        a aVar = (a) this.f24795c.get(obj);
        if (aVar != null) {
            c(aVar, obj2);
            return;
        }
        a aVar2 = new a(obj, obj2);
        this.f24795c.put(obj, aVar2);
        b(aVar2);
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f24796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f24797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f24798c;
        private Object d;

        a() {
            e();
            this.d = null;
            this.f24798c = null;
        }

        Object a() {
            return this.f24798c;
        }

        a b() {
            return this.f24796a;
        }

        Object c() {
            return this.d;
        }

        void d(a aVar) {
            this.f24797b = aVar.f24797b;
            aVar.f24797b = this;
            this.f24796a = aVar;
            this.f24797b.f24796a = this;
        }

        void e() {
            this.f24797b = this;
            this.f24796a = this;
        }

        void f(Object obj) {
            this.d = obj;
        }

        void g() {
            a aVar = this.f24797b;
            aVar.f24796a = this.f24796a;
            this.f24796a.f24797b = aVar;
            this.f24796a = null;
            this.f24797b = null;
        }

        a(Object obj, Object obj2) {
            this.f24798c = obj;
            this.d = obj2;
        }
    }
}
