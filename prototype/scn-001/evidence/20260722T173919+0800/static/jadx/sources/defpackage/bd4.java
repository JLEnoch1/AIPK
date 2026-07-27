package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.util.TriState;
import java.io.InputStream;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class bd4 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dy2 f2072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b13<io0> f2073c;

    class a extends hp3<io0> {
        final /* synthetic */ io0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w20 w20Var, f13 f13Var, String str, String str2, io0 io0Var) {
            super(w20Var, f13Var, str, str2);
            this.f = io0Var;
        }

        @Override // defpackage.hp3, defpackage.ip3
        protected void d() {
            io0.q(this.f);
            super.d();
        }

        @Override // defpackage.hp3, defpackage.ip3
        protected void e(Exception exc) {
            io0.q(this.f);
            super.e(exc);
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
            fy2 fy2VarC = bd4.this.f2072b.c();
            try {
                bd4.f(this.f, fy2VarC);
                yx yxVarH = yx.H(fy2VarC.h());
                try {
                    io0 io0Var = new io0((yx<PooledByteBuffer>) yxVarH);
                    io0Var.r(this.f);
                    return io0Var;
                } finally {
                    yx.w(yxVarH);
                }
            } finally {
                fy2VarC.close();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.hp3, defpackage.ip3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void f(io0 io0Var) {
            io0.q(this.f);
            super.f(io0Var);
        }
    }

    private class b extends oh0<io0, io0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c13 f2074c;
        private TriState d;

        public b(w20<io0> w20Var, c13 c13Var) {
            super(w20Var);
            this.f2074c = c13Var;
            this.d = TriState.UNSET;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(@Nullable io0 io0Var, int i) {
            if (this.d == TriState.UNSET && io0Var != null) {
                this.d = bd4.g(io0Var);
            }
            if (this.d == TriState.NO) {
                o().b(io0Var, i);
                return;
            }
            if (pk.d(i)) {
                if (this.d != TriState.YES || io0Var == null) {
                    o().b(io0Var, i);
                } else {
                    bd4.this.h(io0Var, o(), this.f2074c);
                }
            }
        }
    }

    public bd4(Executor executor, dy2 dy2Var, b13<io0> b13Var) {
        this.f2071a = (Executor) kz2.g(executor);
        this.f2072b = (dy2) kz2.g(dy2Var);
        this.f2073c = (b13) kz2.g(b13Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(io0 io0Var, fy2 fy2Var) throws Exception {
        InputStream inputStream = io0Var.getInputStream();
        si1 si1VarC = ti1.c(inputStream);
        if (si1VarC == jf0.f || si1VarC == jf0.h) {
            dd4.a().c(inputStream, fy2Var, 80);
            io0Var.v0(jf0.f23052a);
        } else {
            if (si1VarC != jf0.g && si1VarC != jf0.i) {
                throw new IllegalArgumentException("Wrong image format");
            }
            dd4.a().a(inputStream, fy2Var);
            io0Var.v0(jf0.f23053b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TriState g(io0 io0Var) {
        kz2.g(io0Var);
        si1 si1VarC = ti1.c(io0Var.getInputStream());
        if (!jf0.a(si1VarC)) {
            return si1VarC == si1.f26209c ? TriState.UNSET : TriState.NO;
        }
        return dd4.a() == null ? TriState.NO : TriState.valueOf(!r0.b(si1VarC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(io0 io0Var, w20<io0> w20Var, c13 c13Var) {
        kz2.g(io0Var);
        this.f2071a.execute(new a(w20Var, c13Var.e(), "WebpTranscodeProducer", c13Var.getId(), io0.m(io0Var)));
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        this.f2073c.a(new b(w20Var, c13Var), c13Var);
    }
}
