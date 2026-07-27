package defpackage;

import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import defpackage.b6;
import defpackage.jx2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class cg0 implements jx2 {
    public static final dr3<String> h = new dr3() { // from class: bg0
        @Override // defpackage.dr3
        public final Object get() {
            return cg0.k();
        }
    };
    private static final Random i = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2.d f2481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.b f2482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, a> f2483c;
    private final dr3<String> d;
    private jx2.a e;
    private h2 f;

    @Nullable
    private String g;

    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f2486c;
        private o.b d;
        private boolean e;
        private boolean f;

        public a(String str, int i, @Nullable o.b bVar) {
            this.f2484a = str;
            this.f2485b = i;
            this.f2486c = bVar == null ? -1L : bVar.d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.d = bVar;
        }

        private int l(h2 h2Var, h2 h2Var2, int i) {
            if (i >= h2Var.t()) {
                if (i < h2Var2.t()) {
                    return i;
                }
                return -1;
            }
            h2Var.r(i, cg0.this.f2481a);
            for (int i2 = cg0.this.f2481a.o; i2 <= cg0.this.f2481a.p; i2++) {
                int iF = h2Var2.f(h2Var.q(i2));
                if (iF != -1) {
                    return h2Var2.j(iF, cg0.this.f2482b).f9460c;
                }
            }
            return -1;
        }

        public boolean i(int i, @Nullable o.b bVar) {
            if (bVar == null) {
                return i == this.f2485b;
            }
            o.b bVar2 = this.d;
            return bVar2 == null ? !bVar.b() && bVar.d == this.f2486c : bVar.d == bVar2.d && bVar.f23245b == bVar2.f23245b && bVar.f23246c == bVar2.f23246c;
        }

        public boolean j(b6.a aVar) {
            o.b bVar = aVar.d;
            if (bVar == null) {
                return this.f2485b != aVar.f2007c;
            }
            long j = this.f2486c;
            if (j == -1) {
                return false;
            }
            if (bVar.d > j) {
                return true;
            }
            if (this.d == null) {
                return false;
            }
            int iF = aVar.f2006b.f(bVar.f23244a);
            int iF2 = aVar.f2006b.f(this.d.f23244a);
            o.b bVar2 = aVar.d;
            if (bVar2.d < this.d.d || iF < iF2) {
                return false;
            }
            if (iF > iF2) {
                return true;
            }
            if (!bVar2.b()) {
                int i = aVar.d.e;
                return i == -1 || i > this.d.f23245b;
            }
            o.b bVar3 = aVar.d;
            int i2 = bVar3.f23245b;
            int i3 = bVar3.f23246c;
            o.b bVar4 = this.d;
            int i4 = bVar4.f23245b;
            if (i2 <= i4) {
                return i2 == i4 && i3 > bVar4.f23246c;
            }
            return true;
        }

        public void k(int i, @Nullable o.b bVar) {
            if (this.f2486c == -1 && i == this.f2485b && bVar != null) {
                this.f2486c = bVar.d;
            }
        }

        public boolean m(h2 h2Var, h2 h2Var2) {
            int iL = l(h2Var, h2Var2, this.f2485b);
            this.f2485b = iL;
            if (iL == -1) {
                return false;
            }
            o.b bVar = this.d;
            return bVar == null || h2Var2.f(bVar.f23244a) != -1;
        }
    }

    public cg0() {
        this(h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k() {
        byte[] bArr = new byte[12];
        i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private a l(int i2, @Nullable o.b bVar) {
        a aVar = null;
        long j = LocationRequestCompat.PASSIVE_INTERVAL;
        for (a aVar2 : this.f2483c.values()) {
            aVar2.k(i2, bVar);
            if (aVar2.i(i2, bVar)) {
                long j2 = aVar2.f2486c;
                if (j2 == -1 || j2 < j) {
                    aVar = aVar2;
                    j = j2;
                } else if (j2 == j && ((a) p54.j(aVar)).d != null && aVar2.d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.d.get();
        a aVar3 = new a(str, i2, bVar);
        this.f2483c.put(str, aVar3);
        return aVar3;
    }

    @RequiresNonNull({"listener"})
    private void m(b6.a aVar) {
        if (aVar.f2006b.u()) {
            this.g = null;
            return;
        }
        a aVar2 = this.f2483c.get(this.g);
        a aVarL = l(aVar.f2007c, aVar.d);
        this.g = aVarL.f2484a;
        c(aVar);
        o.b bVar = aVar.d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f2486c == aVar.d.d && aVar2.d != null && aVar2.d.f23245b == aVar.d.f23245b && aVar2.d.f23246c == aVar.d.f23246c) {
            return;
        }
        o.b bVar2 = aVar.d;
        this.e.w(aVar, l(aVar.f2007c, new o.b(bVar2.f23244a, bVar2.d)).f2484a, aVarL.f2484a);
    }

    @Override // defpackage.jx2
    @Nullable
    public synchronized String a() {
        return this.g;
    }

    @Override // defpackage.jx2
    public synchronized void b(b6.a aVar) {
        mf.e(this.e);
        h2 h2Var = this.f;
        this.f = aVar.f2006b;
        Iterator<a> it = this.f2483c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!next.m(h2Var, this.f) || next.j(aVar)) {
                it.remove();
                if (next.e) {
                    if (next.f2484a.equals(this.g)) {
                        this.g = null;
                    }
                    this.e.J(aVar, next.f2484a, false);
                }
            }
        }
        m(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0014, B:11:0x0025, B:13:0x0030, B:16:0x003a, B:23:0x004b, B:25:0x0057, B:26:0x005d, B:28:0x0061, B:30:0x0067, B:32:0x0080, B:34:0x00db, B:36:0x00e1, B:38:0x00f7, B:40:0x0103, B:42:0x0109), top: B:48:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    @Override // defpackage.jx2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void c(b6.a aVar) {
        a aVar2;
        b6.a aVar3;
        a aVar4;
        mf.e(this.e);
        if (aVar.f2006b.u()) {
            return;
        }
        a aVar5 = this.f2483c.get(this.g);
        if (aVar.d != null && aVar5 != null) {
            boolean z = false;
            if (aVar5.f2486c != -1 ? aVar.d.d < aVar5.f2486c : aVar5.f2485b != aVar.f2007c) {
                z = true;
            }
            if (z) {
                return;
            }
        }
        a aVarL = l(aVar.f2007c, aVar.d);
        if (this.g == null) {
            this.g = aVarL.f2484a;
        }
        o.b bVar = aVar.d;
        if (bVar == null || !bVar.b()) {
            aVar2 = aVarL;
            if (aVar2.e) {
                aVar4 = aVar2;
                aVar4.e = true;
                aVar3 = aVar;
                this.e.G(aVar3, aVar4.f2484a);
            } else {
                aVar3 = aVar;
                aVar4 = aVar2;
            }
            if (aVar4.f2484a.equals(this.g) && !aVar4.f) {
                aVar4.f = true;
                this.e.o(aVar3, aVar4.f2484a);
            }
            return;
        }
        o.b bVar2 = aVar.d;
        o.b bVar3 = new o.b(bVar2.f23244a, bVar2.d, bVar2.f23245b);
        a aVarL2 = l(aVar.f2007c, bVar3);
        if (!aVarL2.e) {
            aVarL2.e = true;
            aVar.f2006b.l(aVar.d.f23244a, this.f2482b);
            aVar2 = aVarL;
            this.e.G(new b6.a(aVar.f2005a, aVar.f2006b, aVar.f2007c, bVar3, Math.max(0L, p54.i1(this.f2482b.i(aVar.d.f23245b)) + this.f2482b.p()), aVar.f, aVar.g, aVar.h, aVar.i, aVar.j), aVarL2.f2484a);
        }
        if (aVar2.e) {
        }
        if (aVar4.f2484a.equals(this.g)) {
            aVar4.f = true;
            this.e.o(aVar3, aVar4.f2484a);
        }
        return;
    }

    @Override // defpackage.jx2
    public synchronized void d(b6.a aVar, int i2) {
        mf.e(this.e);
        boolean z = i2 == 0;
        Iterator<a> it = this.f2483c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.j(aVar)) {
                it.remove();
                if (next.e) {
                    boolean zEquals = next.f2484a.equals(this.g);
                    boolean z2 = z && zEquals && next.f;
                    if (zEquals) {
                        this.g = null;
                    }
                    this.e.J(aVar, next.f2484a, z2);
                }
            }
        }
        m(aVar);
    }

    @Override // defpackage.jx2
    public synchronized void e(b6.a aVar) {
        jx2.a aVar2;
        this.g = null;
        Iterator<a> it = this.f2483c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            it.remove();
            if (next.e && (aVar2 = this.e) != null) {
                aVar2.J(aVar, next.f2484a, false);
            }
        }
    }

    @Override // defpackage.jx2
    public synchronized String f(h2 h2Var, o.b bVar) {
        return l(h2Var.l(bVar.f23244a, this.f2482b).f9460c, bVar).f2484a;
    }

    @Override // defpackage.jx2
    public void g(jx2.a aVar) {
        this.e = aVar;
    }

    public cg0(dr3<String> dr3Var) {
        this.d = dr3Var;
        this.f2481a = new h2.d();
        this.f2482b = new h2.b();
        this.f2483c = new HashMap<>();
        this.f = h2.f9455a;
    }
}
