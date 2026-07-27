package q2;

import android.net.Uri;
import com.google.android.exoplayer2.util.s0;
import java.io.InputStream;
import java.util.Map;
import q2.d0;
import q2.o;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements d0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f12983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f12985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f12986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f12987f;

    public interface a {
        Object a(Uri uri, InputStream inputStream);
    }

    public f0(l lVar, Uri uri, int i6, a aVar) {
        this(lVar, new o.b().i(uri).b(1).a(), i6, aVar);
    }

    @Override // q2.d0.e
    public final void a() {
        this.f12985d.t();
        n nVar = new n(this.f12985d, this.f12983b);
        try {
            nVar.b();
            this.f12987f = this.f12986e.a((Uri) com.google.android.exoplayer2.util.a.e(this.f12985d.k()), nVar);
        } finally {
            s0.n(nVar);
        }
    }

    public long b() {
        return this.f12985d.q();
    }

    @Override // q2.d0.e
    public final void c() {
    }

    public Map d() {
        return this.f12985d.s();
    }

    public final Object e() {
        return this.f12987f;
    }

    public Uri f() {
        return this.f12985d.r();
    }

    public f0(l lVar, o oVar, int i6, a aVar) {
        this.f12985d = new g0(lVar);
        this.f12983b = oVar;
        this.f12984c = i6;
        this.f12986e = aVar;
        this.f12982a = w1.p.a();
    }
}
