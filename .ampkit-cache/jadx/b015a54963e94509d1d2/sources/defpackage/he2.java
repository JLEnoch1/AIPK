package defpackage;

import android.os.SystemClock;
import com.facebook.common.memory.PooledByteBuffer;
import defpackage.ie2;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class he2 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dy2 f21842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wq f21843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ie2 f21844c;

    class a implements ie2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cv0 f21845a;

        a(cv0 cv0Var) {
            this.f21845a = cv0Var;
        }

        @Override // ie2.a
        public void a() {
            he2.this.i(this.f21845a);
        }

        @Override // ie2.a
        public void b(InputStream inputStream, int i) throws IOException {
            if (z21.d()) {
                z21.a("NetworkFetcher->onResponse");
            }
            he2.this.k(this.f21845a, inputStream, i);
            if (z21.d()) {
                z21.b();
            }
        }

        @Override // ie2.a
        public void onFailure(Throwable th) {
            he2.this.j(this.f21845a, th);
        }
    }

    public he2(dy2 dy2Var, wq wqVar, ie2 ie2Var) {
        this.f21842a = dy2Var;
        this.f21843b = wqVar;
        this.f21844c = ie2Var;
    }

    protected static float d(int i, int i2) {
        return i2 > 0 ? i / i2 : 1.0f - ((float) Math.exp(((double) (-i)) / 50000.0d));
    }

    @Nullable
    private Map<String, String> e(cv0 cv0Var, int i) {
        if (cv0Var.d().d(cv0Var.b())) {
            return this.f21844c.c(cv0Var, i);
        }
        return null;
    }

    protected static void h(fy2 fy2Var, int i, @Nullable lr lrVar, w20<io0> w20Var) throws Throwable {
        io0 io0Var;
        yx yxVarH = yx.H(fy2Var.h());
        io0 io0Var2 = null;
        try {
            io0Var = new io0((yx<PooledByteBuffer>) yxVarH);
        } catch (Throwable th) {
            th = th;
        }
        try {
            io0Var.o0(lrVar);
            io0Var.V();
            w20Var.b(io0Var, i);
            io0.q(io0Var);
            yx.w(yxVarH);
        } catch (Throwable th2) {
            th = th2;
            io0Var2 = io0Var;
            io0.q(io0Var2);
            yx.w(yxVarH);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(cv0 cv0Var) {
        cv0Var.d().g(cv0Var.b(), "NetworkFetchProducer", null);
        cv0Var.a().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(cv0 cv0Var, Throwable th) {
        cv0Var.d().f(cv0Var.b(), "NetworkFetchProducer", th, null);
        cv0Var.d().h(cv0Var.b(), "NetworkFetchProducer", false);
        cv0Var.a().onFailure(th);
    }

    private boolean l(cv0 cv0Var) {
        if (cv0Var.getContext().b()) {
            return this.f21844c.b(cv0Var);
        }
        return false;
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        c13Var.e().b(c13Var.getId(), "NetworkFetchProducer");
        cv0 cv0VarA = this.f21844c.a(w20Var, c13Var);
        this.f21844c.d(cv0VarA, new a(cv0VarA));
    }

    protected void f(fy2 fy2Var, cv0 cv0Var) throws Throwable {
        Map<String, String> mapE = e(cv0Var, fy2Var.size());
        f13 f13VarD = cv0Var.d();
        f13VarD.e(cv0Var.b(), "NetworkFetchProducer", mapE);
        f13VarD.h(cv0Var.b(), "NetworkFetchProducer", true);
        h(fy2Var, cv0Var.e() | 1, cv0Var.f(), cv0Var.a());
    }

    protected void g(fy2 fy2Var, cv0 cv0Var) throws Throwable {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!l(cv0Var) || jUptimeMillis - cv0Var.c() < 100) {
            return;
        }
        cv0Var.h(jUptimeMillis);
        cv0Var.d().j(cv0Var.b(), "NetworkFetchProducer", "intermediate_result");
        h(fy2Var, cv0Var.e(), cv0Var.f(), cv0Var.a());
    }

    protected void k(cv0 cv0Var, InputStream inputStream, int i) throws IOException {
        fy2 fy2VarE = i > 0 ? this.f21842a.e(i) : this.f21842a.c();
        byte[] bArr = this.f21843b.get(16384);
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    this.f21844c.e(cv0Var, fy2VarE.size());
                    f(fy2VarE, cv0Var);
                    return;
                } else if (i2 > 0) {
                    fy2VarE.write(bArr, 0, i2);
                    g(fy2VarE, cv0Var);
                    cv0Var.a().c(d(fy2VarE.size(), i));
                }
            } finally {
                this.f21843b.release(bArr);
                fy2VarE.close();
            }
        }
    }
}
