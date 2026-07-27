package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.eb2;
import defpackage.mf;
import defpackage.o21;
import defpackage.or;
import defpackage.p54;
import defpackage.qx2;
import defpackage.r34;
import defpackage.yy1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(18)
public class DefaultDrmSessionManager implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UUID f9370c;
    private final m.c d;
    private final p e;
    private final HashMap<String, String> f;
    private final boolean g;
    private final int[] h;
    private final boolean i;
    private final f j;
    private final com.google.android.exoplayer2.upstream.c k;
    private final g l;
    private final long m;
    private final List<DefaultDrmSession> n;
    private final Set<e> o;
    private final Set<DefaultDrmSession> p;
    private int q;

    @Nullable
    private m r;

    @Nullable
    private DefaultDrmSession s;

    @Nullable
    private DefaultDrmSession t;
    private Looper u;
    private Handler v;
    private int w;

    @Nullable
    private byte[] x;
    private qx2 y;

    @Nullable
    volatile d z;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public static final class b {
        private boolean d;
        private boolean f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f9371a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f9372b = or.d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m.c f9373c = n.d;
        private com.google.android.exoplayer2.upstream.c g = new com.google.android.exoplayer2.upstream.b();
        private int[] e = new int[0];
        private long h = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

        public DefaultDrmSessionManager a(p pVar) {
            return new DefaultDrmSessionManager(this.f9372b, this.f9373c, pVar, this.f9371a, this.d, this.e, this.f, this.g, this.h);
        }

        @CanIgnoreReturnValue
        public b b(boolean z) {
            this.d = z;
            return this;
        }

        @CanIgnoreReturnValue
        public b c(boolean z) {
            this.f = z;
            return this;
        }

        @CanIgnoreReturnValue
        public b d(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                mf.a(z);
            }
            this.e = (int[]) iArr.clone();
            return this;
        }

        @CanIgnoreReturnValue
        public b e(UUID uuid, m.c cVar) {
            this.f9372b = (UUID) mf.e(uuid);
            this.f9373c = (m.c) mf.e(cVar);
            return this;
        }
    }

    private class c implements m.b {
        private c() {
        }

        @Override // com.google.android.exoplayer2.drm.m.b
        public void a(m mVar, @Nullable byte[] bArr, int i, int i2, @Nullable byte[] bArr2) {
            ((d) mf.e(DefaultDrmSessionManager.this.z)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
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
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.n) {
                if (defaultDrmSession.p(bArr)) {
                    defaultDrmSession.x(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements i.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final h.a f9376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private DrmSession f9377c;
        private boolean d;

        public e(@Nullable h.a aVar) {
            this.f9376b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(v0 v0Var) {
            if (DefaultDrmSessionManager.this.q == 0 || this.d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f9377c = defaultDrmSessionManager.s((Looper) mf.e(defaultDrmSessionManager.u), this.f9376b, v0Var, false);
            DefaultDrmSessionManager.this.o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            if (this.d) {
                return;
            }
            DrmSession drmSession = this.f9377c;
            if (drmSession != null) {
                drmSession.b(this.f9376b);
            }
            DefaultDrmSessionManager.this.o.remove(this);
            this.d = true;
        }

        public void c(final v0 v0Var) {
            ((Handler) mf.e(DefaultDrmSessionManager.this.v)).post(new Runnable() { // from class: com.google.android.exoplayer2.drm.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9390a.d(v0Var);
                }
            });
        }

        @Override // com.google.android.exoplayer2.drm.i.b
        public void release() {
            p54.N0((Handler) mf.e(DefaultDrmSessionManager.this.v), new Runnable() { // from class: com.google.android.exoplayer2.drm.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9389a.e();
                }
            });
        }
    }

    private class f implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DefaultDrmSession> f9378a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private DefaultDrmSession f9379b;

        public f(DefaultDrmSessionManager defaultDrmSessionManager) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void a(Exception exc, boolean z) {
            this.f9379b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f9378a);
            this.f9378a.clear();
            r34 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).z(exc, z);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void b(DefaultDrmSession defaultDrmSession) {
            this.f9378a.add(defaultDrmSession);
            if (this.f9379b != null) {
                return;
            }
            this.f9379b = defaultDrmSession;
            defaultDrmSession.D();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void c() {
            this.f9379b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f9378a);
            this.f9378a.clear();
            r34 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).y();
            }
        }

        public void d(DefaultDrmSession defaultDrmSession) {
            this.f9378a.remove(defaultDrmSession);
            if (this.f9379b == defaultDrmSession) {
                this.f9379b = null;
                if (this.f9378a.isEmpty()) {
                    return;
                }
                DefaultDrmSession next = this.f9378a.iterator().next();
                this.f9379b = next;
                next.D();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.b
        public void a(DefaultDrmSession defaultDrmSession, int i) {
            if (DefaultDrmSessionManager.this.m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.p.remove(defaultDrmSession);
                ((Handler) mf.e(DefaultDrmSessionManager.this.v)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.b
        public void b(final DefaultDrmSession defaultDrmSession, int i) {
            if (i == 1 && DefaultDrmSessionManager.this.q > 0 && DefaultDrmSessionManager.this.m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.p.add(defaultDrmSession);
                ((Handler) mf.e(DefaultDrmSessionManager.this.v)).postAtTime(new Runnable() { // from class: com.google.android.exoplayer2.drm.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.b(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.m);
            } else if (i == 0) {
                DefaultDrmSessionManager.this.n.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.s = null;
                }
                if (DefaultDrmSessionManager.this.t == defaultDrmSession) {
                    DefaultDrmSessionManager.this.t = null;
                }
                DefaultDrmSessionManager.this.j.d(defaultDrmSession);
                if (DefaultDrmSessionManager.this.m != -9223372036854775807L) {
                    ((Handler) mf.e(DefaultDrmSessionManager.this.v)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.p.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.B();
        }
    }

    private void A(Looper looper) {
        if (this.z == null) {
            this.z = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (this.r != null && this.q == 0 && this.n.isEmpty() && this.o.isEmpty()) {
            ((m) mf.e(this.r)).release();
            this.r = null;
        }
    }

    private void C() {
        r34 it = ImmutableSet.copyOf((Collection) this.p).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).b(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void D() {
        r34 it = ImmutableSet.copyOf((Collection) this.o).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    private void F(DrmSession drmSession, @Nullable h.a aVar) {
        drmSession.b(aVar);
        if (this.m != -9223372036854775807L) {
            drmSession.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Nullable
    public DrmSession s(Looper looper, @Nullable h.a aVar, v0 v0Var, boolean z) {
        List<DrmInitData.SchemeData> listX;
        A(looper);
        DrmInitData drmInitData = v0Var.o;
        if (drmInitData == null) {
            return z(eb2.k(v0Var.l), z);
        }
        DefaultDrmSession defaultDrmSessionW = null;
        Object[] objArr = 0;
        if (this.x == null) {
            listX = x((DrmInitData) mf.e(drmInitData), this.f9370c, false);
            if (listX.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f9370c);
                yy1.d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.l(missingSchemeDataException);
                }
                return new l(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listX = null;
        }
        if (this.g) {
            Iterator<DefaultDrmSession> it = this.n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (p54.c(next.f9361a, listX)) {
                    defaultDrmSessionW = next;
                    break;
                }
            }
        } else {
            defaultDrmSessionW = this.t;
        }
        if (defaultDrmSessionW == null) {
            defaultDrmSessionW = w(listX, false, aVar, z);
            if (!this.g) {
                this.t = defaultDrmSessionW;
            }
            this.n.add(defaultDrmSessionW);
        } else {
            defaultDrmSessionW.a(aVar);
        }
        return defaultDrmSessionW;
    }

    private static boolean t(DrmSession drmSession) {
        return drmSession.getState() == 1 && (p54.f25124a < 19 || (((DrmSession.DrmSessionException) mf.e(drmSession.getError())).getCause() instanceof ResourceBusyException));
    }

    private boolean u(DrmInitData drmInitData) {
        if (this.x != null) {
            return true;
        }
        if (x(drmInitData, this.f9370c, true).isEmpty()) {
            if (drmInitData.d != 1 || !drmInitData.e(0).d(or.f24913b)) {
                return false;
            }
            yy1.i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f9370c);
        }
        String str = drmInitData.f9383c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? p54.f25124a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession v(@Nullable List<DrmInitData.SchemeData> list, boolean z, @Nullable h.a aVar) {
        mf.e(this.r);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f9370c, this.r, this.j, this.l, list, this.w, this.i | z, z, this.x, this.f, this.e, (Looper) mf.e(this.u), this.k, (qx2) mf.e(this.y));
        defaultDrmSession.a(aVar);
        if (this.m != -9223372036854775807L) {
            defaultDrmSession.a(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession w(@Nullable List<DrmInitData.SchemeData> list, boolean z, @Nullable h.a aVar, boolean z2) {
        DefaultDrmSession defaultDrmSessionV = v(list, z, aVar);
        if (t(defaultDrmSessionV) && !this.p.isEmpty()) {
            C();
            F(defaultDrmSessionV, aVar);
            defaultDrmSessionV = v(list, z, aVar);
        }
        if (!t(defaultDrmSessionV) || !z2 || this.o.isEmpty()) {
            return defaultDrmSessionV;
        }
        D();
        if (!this.p.isEmpty()) {
            C();
        }
        F(defaultDrmSessionV, aVar);
        return v(list, z, aVar);
    }

    private static List<DrmInitData.SchemeData> x(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.d);
        for (int i = 0; i < drmInitData.d; i++) {
            DrmInitData.SchemeData schemeDataE = drmInitData.e(i);
            if ((schemeDataE.d(uuid) || (or.f24914c.equals(uuid) && schemeDataE.d(or.f24913b))) && (schemeDataE.e != null || z)) {
                arrayList.add(schemeDataE);
            }
        }
        return arrayList;
    }

    @EnsuresNonNull({"this.playbackLooper", "this.playbackHandler"})
    private synchronized void y(Looper looper) {
        Looper looper2 = this.u;
        if (looper2 == null) {
            this.u = looper;
            this.v = new Handler(looper);
        } else {
            mf.g(looper2 == looper);
            mf.e(this.v);
        }
    }

    @Nullable
    private DrmSession z(int i, boolean z) {
        m mVar = (m) mf.e(this.r);
        if ((mVar.g() == 2 && o21.d) || p54.B0(this.h, i) == -1 || mVar.g() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.s;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionW = w(ImmutableList.of(), true, null, z);
            this.n.add(defaultDrmSessionW);
            this.s = defaultDrmSessionW;
        } else {
            defaultDrmSession.a(null);
        }
        return this.s;
    }

    public void E(int i, @Nullable byte[] bArr) {
        mf.g(this.n.isEmpty());
        if (i == 1 || i == 3) {
            mf.e(bArr);
        }
        this.w = i;
        this.x = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.i
    public int a(v0 v0Var) {
        int iG = ((m) mf.e(this.r)).g();
        DrmInitData drmInitData = v0Var.o;
        if (drmInitData != null) {
            if (u(drmInitData)) {
                return iG;
            }
            return 1;
        }
        if (p54.B0(this.h, eb2.k(v0Var.l)) != -1) {
            return iG;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.drm.i
    public void b(Looper looper, qx2 qx2Var) {
        y(looper);
        this.y = qx2Var;
    }

    @Override // com.google.android.exoplayer2.drm.i
    @Nullable
    public DrmSession c(@Nullable h.a aVar, v0 v0Var) {
        mf.g(this.q > 0);
        mf.i(this.u);
        return s(this.u, aVar, v0Var, true);
    }

    @Override // com.google.android.exoplayer2.drm.i
    public i.b d(@Nullable h.a aVar, v0 v0Var) {
        mf.g(this.q > 0);
        mf.i(this.u);
        e eVar = new e(aVar);
        eVar.c(v0Var);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.drm.i
    public final void prepare() {
        int i = this.q;
        this.q = i + 1;
        if (i != 0) {
            return;
        }
        if (this.r == null) {
            m mVarA = this.d.a(this.f9370c);
            this.r = mVarA;
            mVarA.e(new c());
        } else if (this.m != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.n.size(); i2++) {
                this.n.get(i2).a(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.i
    public final void release() {
        int i = this.q - 1;
        this.q = i;
        if (i != 0) {
            return;
        }
        if (this.m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.n);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((DefaultDrmSession) arrayList.get(i2)).b(null);
            }
        }
        D();
        B();
    }

    private DefaultDrmSessionManager(UUID uuid, m.c cVar, p pVar, HashMap<String, String> map, boolean z, int[] iArr, boolean z2, com.google.android.exoplayer2.upstream.c cVar2, long j) {
        mf.e(uuid);
        mf.b(!or.f24913b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f9370c = uuid;
        this.d = cVar;
        this.e = pVar;
        this.f = map;
        this.g = z;
        this.h = iArr;
        this.i = z2;
        this.k = cVar2;
        this.j = new f(this);
        this.l = new g();
        this.w = 0;
        this.n = new ArrayList();
        this.o = Sets.h();
        this.p = Sets.h();
        this.m = j;
    }
}
