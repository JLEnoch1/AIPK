package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cw1 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dy2 f19953b;

    class a extends hp3<io0> {
        final /* synthetic */ ImageRequest f;
        final /* synthetic */ f13 g;
        final /* synthetic */ String h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w20 w20Var, f13 f13Var, String str, String str2, ImageRequest imageRequest, f13 f13Var2, String str3) {
            super(w20Var, f13Var, str, str2);
            this.f = imageRequest;
            this.g = f13Var2;
            this.h = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.ip3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(io0 io0Var) {
            io0.q(io0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.ip3
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public io0 c() throws Exception {
            io0 io0VarC = cw1.this.c(this.f);
            if (io0VarC == null) {
                this.g.h(this.h, cw1.this.e(), false);
                return null;
            }
            io0VarC.V();
            this.g.h(this.h, cw1.this.e(), true);
            return io0VarC;
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hp3 f19954a;

        b(hp3 hp3Var) {
            this.f19954a = hp3Var;
        }

        @Override // defpackage.d13
        public void b() {
            this.f19954a.a();
        }
    }

    protected cw1(Executor executor, dy2 dy2Var) {
        this.f19952a = executor;
        this.f19953b = dy2Var;
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        f13 f13VarE = c13Var.e();
        String id = c13Var.getId();
        a aVar = new a(w20Var, f13VarE, e(), id, c13Var.c(), f13VarE, id);
        c13Var.g(new b(aVar));
        this.f19952a.execute(aVar);
    }

    protected io0 b(InputStream inputStream, int i) throws IOException {
        yx yxVarH = null;
        try {
            yxVarH = i <= 0 ? yx.H(this.f19953b.a(inputStream)) : yx.H(this.f19953b.b(inputStream, i));
            return new io0((yx<PooledByteBuffer>) yxVarH);
        } finally {
            ay.b(inputStream);
            yx.w(yxVarH);
        }
    }

    protected abstract io0 c(ImageRequest imageRequest) throws IOException;

    protected io0 d(InputStream inputStream, int i) throws IOException {
        return b(inputStream, i);
    }

    protected abstract String e();
}
