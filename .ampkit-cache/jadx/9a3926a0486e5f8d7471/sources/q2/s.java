package q2;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13084b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f13085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f13086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l f13087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l f13088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f13089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f13090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f13091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f13092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l f13093k;

    public s(Context context, l lVar) {
        this.f13083a = context.getApplicationContext();
        this.f13085c = (l) com.google.android.exoplayer2.util.a.e(lVar);
    }

    private void q(l lVar) {
        for (int i6 = 0; i6 < this.f13084b.size(); i6++) {
            lVar.i((i0) this.f13084b.get(i6));
        }
    }

    private l r() {
        if (this.f13087e == null) {
            c cVar = new c(this.f13083a);
            this.f13087e = cVar;
            q(cVar);
        }
        return this.f13087e;
    }

    private l s() {
        if (this.f13088f == null) {
            g gVar = new g(this.f13083a);
            this.f13088f = gVar;
            q(gVar);
        }
        return this.f13088f;
    }

    private l t() {
        if (this.f13091i == null) {
            i iVar = new i();
            this.f13091i = iVar;
            q(iVar);
        }
        return this.f13091i;
    }

    private l u() {
        if (this.f13086d == null) {
            z zVar = new z();
            this.f13086d = zVar;
            q(zVar);
        }
        return this.f13086d;
    }

    private l v() {
        if (this.f13092j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f13083a);
            this.f13092j = rawResourceDataSource;
            q(rawResourceDataSource);
        }
        return this.f13092j;
    }

    private l w() {
        if (this.f13089g == null) {
            try {
                l lVar = (l) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f13089g = lVar;
                q(lVar);
            } catch (ClassNotFoundException unused) {
                com.google.android.exoplayer2.util.n.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e6) {
                throw new RuntimeException("Error instantiating RTMP extension", e6);
            }
            if (this.f13089g == null) {
                this.f13089g = this.f13085c;
            }
        }
        return this.f13089g;
    }

    private l x() {
        if (this.f13090h == null) {
            j0 j0Var = new j0();
            this.f13090h = j0Var;
            q(j0Var);
        }
        return this.f13090h;
    }

    private void y(l lVar, i0 i0Var) {
        if (lVar != null) {
            lVar.i(i0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    @Override // q2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long b(o oVar) {
        l lVarS;
        com.google.android.exoplayer2.util.a.g(this.f13093k == null);
        String scheme = oVar.f13022a.getScheme();
        if (s0.p0(oVar.f13022a)) {
            String path = oVar.f13022a.getPath();
            lVarS = (path == null || !path.startsWith("/android_asset/")) ? u() : r();
        } else if (!"asset".equals(scheme)) {
            lVarS = "content".equals(scheme) ? s() : "rtmp".equals(scheme) ? w() : "udp".equals(scheme) ? x() : "data".equals(scheme) ? t() : ("rawresource".equals(scheme) || "android.resource".equals(scheme)) ? v() : this.f13085c;
        }
        this.f13093k = lVarS;
        return this.f13093k.b(oVar);
    }

    @Override // q2.l
    public void close() {
        l lVar = this.f13093k;
        if (lVar != null) {
            try {
                lVar.close();
            } finally {
                this.f13093k = null;
            }
        }
    }

    @Override // q2.l
    public Map f() {
        l lVar = this.f13093k;
        return lVar == null ? Collections.emptyMap() : lVar.f();
    }

    @Override // q2.l
    public void i(i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        this.f13085c.i(i0Var);
        this.f13084b.add(i0Var);
        y(this.f13086d, i0Var);
        y(this.f13087e, i0Var);
        y(this.f13088f, i0Var);
        y(this.f13089g, i0Var);
        y(this.f13090h, i0Var);
        y(this.f13091i, i0Var);
        y(this.f13092j, i0Var);
    }

    @Override // q2.l
    public Uri k() {
        l lVar = this.f13093k;
        if (lVar == null) {
            return null;
        }
        return lVar.k();
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) {
        return ((l) com.google.android.exoplayer2.util.a.e(this.f13093k)).read(bArr, i6, i7);
    }
}
