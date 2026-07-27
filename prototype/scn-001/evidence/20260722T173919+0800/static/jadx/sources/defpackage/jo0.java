package defpackage;

import com.facebook.common.memory.PooledByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class jo0 {

    static class a implements v62<xr> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ uh1 f23134a;

        a(uh1 uh1Var) {
            this.f23134a = uh1Var;
        }

        @Override // defpackage.v62
        public void b() {
            this.f23134a.b();
        }

        @Override // defpackage.v62
        public void c() {
            this.f23134a.m();
        }

        @Override // defpackage.v62
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(xr xrVar) {
            this.f23134a.c(xrVar);
        }
    }

    public static yl1<xr, PooledByteBuffer> a(j50<xr, PooledByteBuffer> j50Var, uh1 uh1Var) {
        uh1Var.i(j50Var);
        return new yl1<>(j50Var, new a(uh1Var));
    }
}
