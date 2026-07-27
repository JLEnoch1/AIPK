package androidx.lifecycle;

import androidx.lifecycle.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class g extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference f1988d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k.a f1986b = new k.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1989e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1990f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1991g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f1992h = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.b f1987c = c.b.INITIALIZED;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1994b;

        static {
            int[] iArr = new int[c.b.values().length];
            f1994b = iArr;
            try {
                iArr[c.b.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1994b[c.b.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1994b[c.b.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1994b[c.b.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1994b[c.b.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[c.a.values().length];
            f1993a = iArr2;
            try {
                iArr2[c.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1993a[c.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1993a[c.a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1993a[c.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1993a[c.a.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1993a[c.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1993a[c.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c.b f1995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d f1996b;

        b(e eVar, c.b bVar) {
            this.f1996b = h.f(eVar);
            this.f1995a = bVar;
        }

        void a(f fVar, c.a aVar) {
            c.b bVarH = g.h(aVar);
            this.f1995a = g.l(this.f1995a, bVarH);
            this.f1996b.a(fVar, aVar);
            this.f1995a = bVarH;
        }
    }

    public g(f fVar) {
        this.f1988d = new WeakReference(fVar);
    }

    private void d(f fVar) {
        Iterator itDescendingIterator = this.f1986b.descendingIterator();
        while (itDescendingIterator.hasNext() && !this.f1991g) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            b bVar = (b) entry.getValue();
            while (bVar.f1995a.compareTo(this.f1987c) > 0 && !this.f1991g && this.f1986b.contains(entry.getKey())) {
                c.a aVarF = f(bVar.f1995a);
                o(h(aVarF));
                bVar.a(fVar, aVarF);
                n();
            }
        }
    }

    private c.b e(e eVar) {
        Map.Entry entryG = this.f1986b.g(eVar);
        c.b bVar = null;
        c.b bVar2 = entryG != null ? ((b) entryG.getValue()).f1995a : null;
        if (!this.f1992h.isEmpty()) {
            bVar = (c.b) this.f1992h.get(r0.size() - 1);
        }
        return l(l(this.f1987c, bVar2), bVar);
    }

    private static c.a f(c.b bVar) {
        int i6 = a.f1994b[bVar.ordinal()];
        if (i6 == 1) {
            throw new IllegalArgumentException();
        }
        if (i6 == 2) {
            return c.a.ON_DESTROY;
        }
        if (i6 == 3) {
            return c.a.ON_STOP;
        }
        if (i6 == 4) {
            return c.a.ON_PAUSE;
        }
        if (i6 == 5) {
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Unexpected state value " + bVar);
    }

    private void g(f fVar) {
        b.d dVarC = this.f1986b.c();
        while (dVarC.hasNext() && !this.f1991g) {
            Map.Entry entry = (Map.Entry) dVarC.next();
            b bVar = (b) entry.getValue();
            while (bVar.f1995a.compareTo(this.f1987c) < 0 && !this.f1991g && this.f1986b.contains(entry.getKey())) {
                o(bVar.f1995a);
                bVar.a(fVar, r(bVar.f1995a));
                n();
            }
        }
    }

    static c.b h(c.a aVar) {
        switch (a.f1993a[aVar.ordinal()]) {
            case 1:
            case 2:
                return c.b.CREATED;
            case 3:
            case 4:
                return c.b.STARTED;
            case 5:
                return c.b.RESUMED;
            case 6:
                return c.b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + aVar);
        }
    }

    private boolean j() {
        if (this.f1986b.size() == 0) {
            return true;
        }
        c.b bVar = ((b) this.f1986b.a().getValue()).f1995a;
        c.b bVar2 = ((b) this.f1986b.d().getValue()).f1995a;
        return bVar == bVar2 && this.f1987c == bVar2;
    }

    static c.b l(c.b bVar, c.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    private void m(c.b bVar) {
        if (this.f1987c == bVar) {
            return;
        }
        this.f1987c = bVar;
        if (this.f1990f || this.f1989e != 0) {
            this.f1991g = true;
            return;
        }
        this.f1990f = true;
        q();
        this.f1990f = false;
    }

    private void n() {
        this.f1992h.remove(r0.size() - 1);
    }

    private void o(c.b bVar) {
        this.f1992h.add(bVar);
    }

    private void q() {
        f fVar = (f) this.f1988d.get();
        if (fVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            boolean zJ = j();
            this.f1991g = false;
            if (zJ) {
                return;
            }
            if (this.f1987c.compareTo(((b) this.f1986b.a().getValue()).f1995a) < 0) {
                d(fVar);
            }
            Map.Entry entryD = this.f1986b.d();
            if (!this.f1991g && entryD != null && this.f1987c.compareTo(((b) entryD.getValue()).f1995a) > 0) {
                g(fVar);
            }
        }
    }

    private static c.a r(c.b bVar) {
        int i6 = a.f1994b[bVar.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return c.a.ON_START;
            }
            if (i6 == 3) {
                return c.a.ON_RESUME;
            }
            if (i6 == 4) {
                throw new IllegalArgumentException();
            }
            if (i6 != 5) {
                throw new IllegalArgumentException("Unexpected state value " + bVar);
            }
        }
        return c.a.ON_CREATE;
    }

    @Override // androidx.lifecycle.c
    public void a(e eVar) {
        f fVar;
        c.b bVar = this.f1987c;
        c.b bVar2 = c.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = c.b.INITIALIZED;
        }
        b bVar3 = new b(eVar, bVar2);
        if (((b) this.f1986b.h(eVar, bVar3)) == null && (fVar = (f) this.f1988d.get()) != null) {
            boolean z5 = this.f1989e != 0 || this.f1990f;
            c.b bVarE = e(eVar);
            this.f1989e++;
            while (bVar3.f1995a.compareTo(bVarE) < 0 && this.f1986b.contains(eVar)) {
                o(bVar3.f1995a);
                bVar3.a(fVar, r(bVar3.f1995a));
                n();
                bVarE = e(eVar);
            }
            if (!z5) {
                q();
            }
            this.f1989e--;
        }
    }

    @Override // androidx.lifecycle.c
    public c.b b() {
        return this.f1987c;
    }

    @Override // androidx.lifecycle.c
    public void c(e eVar) {
        this.f1986b.f(eVar);
    }

    public void i(c.a aVar) {
        m(h(aVar));
    }

    public void k(c.b bVar) {
        p(bVar);
    }

    public void p(c.b bVar) {
        m(bVar);
    }
}
