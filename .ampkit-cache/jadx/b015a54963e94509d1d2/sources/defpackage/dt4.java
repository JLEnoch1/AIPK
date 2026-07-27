package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class dt4 implements cy4 {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ bf1 f20271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f20272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s70 f20273c;

        a(bf1 bf1Var, Context context, s70 s70Var) {
            this.f20271a = bf1Var;
            this.f20272b = context;
            this.f20273c = s70Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20271a.processMessage(this.f20272b, this.f20273c);
        }
    }

    @Override // defpackage.cy4
    public void a(Context context, zk zkVar, bf1 bf1Var) {
        if (zkVar != null && zkVar.getType() == 4103) {
            s70 s70Var = (s70) zkVar;
            if (bf1Var != null) {
                h55.b(new a(bf1Var, context, s70Var));
            }
        }
    }
}
