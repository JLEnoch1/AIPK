package com.secret.prettyhezi.View;

import com.secret.prettyhezi.EkHbSOqG;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.NT2hO;
import com.secret.prettyhezi.NoVpG;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.d;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.secret.prettyhezi.Server.h f8066m;

    class a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8067a;

        /* JADX INFO: renamed from: com.secret.prettyhezi.View.i$a$a, reason: collision with other inner class name */
        class C0125a implements t.f {
            C0125a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                MainApplication.f6868r.m().f(i.this.f8066m.f7303t);
                t tVarJ = i.this.j();
                i iVar = i.this;
                tVarJ.z(iVar.f8165i, iVar);
            }
        }

        a(Yclh4J3zF yclh4J3zF) {
            this.f8067a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f8067a.J0();
            com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + com.secret.prettyhezi.g.b(i.this.f8066m.f7303t) + "/unlock/destory/json?id=" + i.this.f8165i.id, true, new t.e(this.f8067a, new C0125a()));
        }
    }

    public i(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, i6);
    }

    @Override // com.secret.prettyhezi.View.u
    public void k() {
        Yclh4J3zF yclh4J3zF = (Yclh4J3zF) getContext();
        if ((yclh4J3zF instanceof NT2hO) || (yclh4J3zF instanceof NoVpG)) {
            super.k();
        } else {
            yclh4J3zF.C("移除后再次观看需要重新解锁，确定移除？", new a(yclh4J3zF), true);
        }
    }

    public void p() {
        com.secret.prettyhezi.Server.a0 a0VarR = MainApplication.f6868r.r();
        com.secret.prettyhezi.Server.h hVar = this.f8066m;
        int i6 = hVar.f7303t;
        if (a0VarR.grade == 0) {
            boolean z5 = i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7;
            if (z5 || hVar.fc >= 999) {
                com.secret.prettyhezi.User.g.k(g4.h.j(), z5 ? 1 : 2);
                return;
            }
        } else if (hVar.fc >= 999 && !MainApplication.f6868r.r().permission.f7298p1 && (i6 == 1 || i6 == 3)) {
            EkHbSOqG.t1(g4.h.j(), false);
            return;
        }
        Class clsA1 = EkHbSOqG.a1(this.f8066m.f7303t);
        if (clsA1 != null) {
            Yclh4J3zF yclh4J3zF = (Yclh4J3zF) getContext();
            com.secret.prettyhezi.Server.h hVar2 = this.f8066m;
            yclh4J3zF.P0(clsA1, hVar2.id, hVar2.f7303t);
        }
        d.a aVarGetModeItems = com.secret.prettyhezi.d.GetModeItems(this.f8066m.f7303t);
        if (aVarGetModeItems != null) {
            aVarGetModeItems.addItem((com.secret.prettyhezi.Server.h) com.secret.prettyhezi.f.a(this.f8066m, com.secret.prettyhezi.Server.h.class));
        }
    }
}
