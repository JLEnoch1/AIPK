package com.google.android.exoplayer2.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.z;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.m1;
import com.google.common.collect.s1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f3793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z.c f3794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f3795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f3796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f3798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f3799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f3800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final q2.c0 f3801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f3802k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f3803l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f3804m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f3805n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f3806o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3807p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private z f3808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f3809r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h f3810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f3811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f3812u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f3814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    volatile d f3815x;

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3819d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3821f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f3816a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f3817b = com.google.android.exoplayer2.p.f4079d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private z.c f3818c = d0.f3754d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private q2.c0 f3822g = new q2.w();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f3820e = new int[0];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f3823h = 300000;

        public i a(g0 g0Var) {
            return new i(this.f3817b, this.f3818c, g0Var, this.f3816a, this.f3819d, this.f3820e, this.f3821f, this.f3822g, this.f3823h);
        }

        public b b(boolean z5) {
            this.f3819d = z5;
            return this;
        }

        public b c(boolean z5) {
            this.f3821f = z5;
            return this;
        }

        public b d(int... iArr) {
            for (int i6 : iArr) {
                boolean z5 = true;
                if (i6 != 2 && i6 != 1) {
                    z5 = false;
                }
                com.google.android.exoplayer2.util.a.a(z5);
            }
            this.f3820e = (int[]) iArr.clone();
            return this;
        }

        public b e(UUID uuid, z.c cVar) {
            this.f3817b = (UUID) com.google.android.exoplayer2.util.a.e(uuid);
            this.f3818c = (z.c) com.google.android.exoplayer2.util.a.e(cVar);
            return this;
        }
    }

    private class c implements z.b {
        private c() {
        }

        @Override // com.google.android.exoplayer2.drm.z.b
        public void a(z zVar, byte[] bArr, int i6, int i7, byte[] bArr2) {
            ((d) com.google.android.exoplayer2.util.a.e(i.this.f3815x)).obtainMessage(i6, bArr).sendToTarget();
        }
    }

    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (h hVar : i.this.f3804m) {
                if (hVar.n(bArr)) {
                    hVar.u(message.what);
                    return;
                }
            }
        }
    }

    public static final class e extends Exception {
        private e(UUID uuid) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
            sb.append("Media does not support uuid: ");
            sb.append(strValueOf);
            super(sb.toString());
        }
    }

    private class f implements h.a {
        private f() {
        }

        @Override // com.google.android.exoplayer2.drm.h.a
        public void a(h hVar) {
            if (i.this.f3805n.contains(hVar)) {
                return;
            }
            i.this.f3805n.add(hVar);
            if (i.this.f3805n.size() == 1) {
                hVar.A();
            }
        }

        @Override // com.google.android.exoplayer2.drm.h.a
        public void b(Exception exc) {
            Iterator it = i.this.f3805n.iterator();
            while (it.hasNext()) {
                ((h) it.next()).w(exc);
            }
            i.this.f3805n.clear();
        }

        @Override // com.google.android.exoplayer2.drm.h.a
        public void c() {
            Iterator it = i.this.f3805n.iterator();
            while (it.hasNext()) {
                ((h) it.next()).v();
            }
            i.this.f3805n.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements h.b {
        private g() {
        }

        @Override // com.google.android.exoplayer2.drm.h.b
        public void a(final h hVar, int i6) {
            if (i6 == 1 && i.this.f3803l != -9223372036854775807L) {
                i.this.f3806o.add(hVar);
                ((Handler) com.google.android.exoplayer2.util.a.e(i.this.f3812u)).postAtTime(new Runnable() { // from class: com.google.android.exoplayer2.drm.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        hVar.d(null);
                    }
                }, hVar, SystemClock.uptimeMillis() + i.this.f3803l);
                return;
            }
            if (i6 == 0) {
                i.this.f3804m.remove(hVar);
                if (i.this.f3809r == hVar) {
                    i.this.f3809r = null;
                }
                if (i.this.f3810s == hVar) {
                    i.this.f3810s = null;
                }
                if (i.this.f3805n.size() > 1 && i.this.f3805n.get(0) == hVar) {
                    ((h) i.this.f3805n.get(1)).A();
                }
                i.this.f3805n.remove(hVar);
                if (i.this.f3803l != -9223372036854775807L) {
                    ((Handler) com.google.android.exoplayer2.util.a.e(i.this.f3812u)).removeCallbacksAndMessages(hVar);
                    i.this.f3806o.remove(hVar);
                }
            }
        }

        @Override // com.google.android.exoplayer2.drm.h.b
        public void b(h hVar, int i6) {
            if (i.this.f3803l != -9223372036854775807L) {
                i.this.f3806o.remove(hVar);
                ((Handler) com.google.android.exoplayer2.util.a.e(i.this.f3812u)).removeCallbacksAndMessages(hVar);
            }
        }
    }

    private i(UUID uuid, z.c cVar, g0 g0Var, HashMap map, boolean z5, int[] iArr, boolean z6, q2.c0 c0Var, long j6) {
        com.google.android.exoplayer2.util.a.e(uuid);
        com.google.android.exoplayer2.util.a.b(!com.google.android.exoplayer2.p.f4077b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f3793b = uuid;
        this.f3794c = cVar;
        this.f3795d = g0Var;
        this.f3796e = map;
        this.f3797f = z5;
        this.f3798g = iArr;
        this.f3799h = z6;
        this.f3801j = c0Var;
        this.f3800i = new f();
        this.f3802k = new g();
        this.f3813v = 0;
        this.f3804m = new ArrayList();
        this.f3805n = new ArrayList();
        this.f3806o = m1.c();
        this.f3803l = j6;
    }

    private boolean n(k kVar) {
        if (this.f3814w != null) {
            return true;
        }
        if (q(kVar, this.f3793b, true).isEmpty()) {
            if (kVar.f3832d != 1 || !kVar.i(0).h(com.google.android.exoplayer2.p.f4077b)) {
                return false;
            }
            String strValueOf = String.valueOf(this.f3793b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 72);
            sb.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb.append(strValueOf);
            com.google.android.exoplayer2.util.n.h("DefaultDrmSessionMgr", sb.toString());
        }
        String str = kVar.f3831c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? s0.f4801a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private h o(List list, boolean z5, t.a aVar) {
        com.google.android.exoplayer2.util.a.e(this.f3808q);
        h hVar = new h(this.f3793b, this.f3808q, this.f3800i, this.f3802k, list, this.f3813v, this.f3799h | z5, z5, this.f3814w, this.f3796e, this.f3795d, (Looper) com.google.android.exoplayer2.util.a.e(this.f3811t), this.f3801j);
        hVar.b(aVar);
        if (this.f3803l != -9223372036854775807L) {
            hVar.b(null);
        }
        return hVar;
    }

    private h p(List list, boolean z5, t.a aVar) {
        h hVarO = o(list, z5, aVar);
        if (hVarO.getState() != 1) {
            return hVarO;
        }
        if ((s0.f4801a >= 19 && !(((m.a) com.google.android.exoplayer2.util.a.e(hVarO.f())).getCause() instanceof ResourceBusyException)) || this.f3806o.isEmpty()) {
            return hVarO;
        }
        s1 it = com.google.common.collect.y.copyOf((Collection) this.f3806o).iterator();
        while (it.hasNext()) {
            ((m) it.next()).d(null);
        }
        hVarO.d(aVar);
        if (this.f3803l != -9223372036854775807L) {
            hVarO.d(null);
        }
        return o(list, z5, aVar);
    }

    private static List q(k kVar, UUID uuid, boolean z5) {
        ArrayList arrayList = new ArrayList(kVar.f3832d);
        for (int i6 = 0; i6 < kVar.f3832d; i6++) {
            k.b bVarI = kVar.i(i6);
            if ((bVarI.h(uuid) || (com.google.android.exoplayer2.p.f4078c.equals(uuid) && bVarI.h(com.google.android.exoplayer2.p.f4077b))) && (bVarI.f3837e != null || z5)) {
                arrayList.add(bVarI);
            }
        }
        return arrayList;
    }

    private void r(Looper looper) {
        Looper looper2 = this.f3811t;
        if (looper2 != null) {
            com.google.android.exoplayer2.util.a.g(looper2 == looper);
        } else {
            this.f3811t = looper;
            this.f3812u = new Handler(looper);
        }
    }

    private m s(int i6) {
        z zVar = (z) com.google.android.exoplayer2.util.a.e(this.f3808q);
        if ((a0.class.equals(zVar.b()) && a0.f3748d) || s0.s0(this.f3798g, i6) == -1 || j0.class.equals(zVar.b())) {
            return null;
        }
        h hVar = this.f3809r;
        if (hVar == null) {
            h hVarP = p(com.google.common.collect.y.of(), true, null);
            this.f3804m.add(hVarP);
            this.f3809r = hVarP;
        } else {
            hVar.b(null);
        }
        return this.f3809r;
    }

    private void t(Looper looper) {
        if (this.f3815x == null) {
            this.f3815x = new d(looper);
        }
    }

    @Override // com.google.android.exoplayer2.drm.v
    public final void a() {
        int i6 = this.f3807p - 1;
        this.f3807p = i6;
        if (i6 != 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f3804m);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((h) arrayList.get(i7)).d(null);
        }
        ((z) com.google.android.exoplayer2.util.a.e(this.f3808q)).a();
        this.f3808q = null;
    }

    @Override // com.google.android.exoplayer2.drm.v
    public final void b() {
        int i6 = this.f3807p;
        this.f3807p = i6 + 1;
        if (i6 != 0) {
            return;
        }
        com.google.android.exoplayer2.util.a.g(this.f3808q == null);
        z zVarA = this.f3794c.a(this.f3793b);
        this.f3808q = zVarA;
        zVarA.f(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.drm.v
    public m c(Looper looper, t.a aVar, com.google.android.exoplayer2.s0 s0Var) {
        List listQ;
        r(looper);
        t(looper);
        k kVar = s0Var.f4187q;
        if (kVar == null) {
            return s(com.google.android.exoplayer2.util.q.j(s0Var.f4184n));
        }
        h hVarP = null;
        Object[] objArr = 0;
        if (this.f3814w == null) {
            listQ = q((k) com.google.android.exoplayer2.util.a.e(kVar), this.f3793b, false);
            if (listQ.isEmpty()) {
                e eVar = new e(this.f3793b);
                if (aVar != null) {
                    aVar.l(eVar);
                }
                return new x(new m.a(eVar));
            }
        } else {
            listQ = null;
        }
        if (this.f3797f) {
            Iterator it = this.f3804m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                h hVar = (h) it.next();
                if (s0.c(hVar.f3763a, listQ)) {
                    hVarP = hVar;
                    break;
                }
            }
        } else {
            hVarP = this.f3810s;
        }
        if (hVarP == null) {
            hVarP = p(listQ, false, aVar);
            if (!this.f3797f) {
                this.f3810s = hVarP;
            }
            this.f3804m.add(hVarP);
        } else {
            hVarP.b(aVar);
        }
        return hVarP;
    }

    @Override // com.google.android.exoplayer2.drm.v
    public Class d(com.google.android.exoplayer2.s0 s0Var) {
        Class clsB = ((z) com.google.android.exoplayer2.util.a.e(this.f3808q)).b();
        k kVar = s0Var.f4187q;
        if (kVar != null) {
            return n(kVar) ? clsB : j0.class;
        }
        if (s0.s0(this.f3798g, com.google.android.exoplayer2.util.q.j(s0Var.f4184n)) != -1) {
            return clsB;
        }
        return null;
    }

    public void u(int i6, byte[] bArr) {
        com.google.android.exoplayer2.util.a.g(this.f3804m.isEmpty());
        if (i6 == 1 || i6 == 3) {
            com.google.android.exoplayer2.util.a.e(bArr);
        }
        this.f3813v = i6;
        this.f3814w = bArr;
    }
}
