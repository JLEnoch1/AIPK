package com.secret.prettyhezi;

import android.os.Bundle;
import android.view.View;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.e0;
import com.secret.prettyhezi.Upload.Ze2FK;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class VOGkBN extends WV6yEmE {
    static HashSet Q = new HashSet();
    boolean P = false;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            VOGkBN.this.L1();
        }
    }

    class c extends Yclh4J3zF.s {
        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            VOGkBN.this.finish();
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            if (!VOGkBN.this.E1()) {
                VOGkBN vOGkBN = VOGkBN.this;
                vOGkBN.G("兑换了年或永久热门视频权限即可获取下载权限", null, vOGkBN.t0(R.string.IKnow), null, true);
                return;
            }
            String strB1 = VOGkBN.this.B1();
            if (strB1 != null) {
                VOGkBN.this.Z0(strB1);
            }
            com.secret.prettyhezi.Cache.c cVarL = MainApplication.f6868r.l();
            VOGkBN vOGkBN2 = VOGkBN.this;
            cVarL.b(vOGkBN2.f6263r, vOGkBN2.N);
            VOGkBN vOGkBN3 = VOGkBN.this;
            vOGkBN3.Z0(vOGkBN3.t0(R.string.downloading));
        }
    }

    public static class e extends com.secret.prettyhezi.Server.w {
        public a data;

        public static class a implements Serializable {

            /* JADX INFO: renamed from: me, reason: collision with root package name */
            public e0 f7864me;
            public boolean st;
        }
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public boolean D1() {
        return true;
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public boolean E1() {
        a0 a0VarR = MainApplication.f6868r.r();
        return a0VarR.f7294p2 || a0VarR.py2 > 0;
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    boolean F1() {
        if (!this.P) {
            return true;
        }
        if (this.N.f7317p2) {
            return MainApplication.f6868r.r().permission.f7299p2;
        }
        return false;
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public void H1() {
        e0 e0Var = this.N.f7301me;
        if (e0Var != null) {
            G1(e0Var);
        } else {
            L1();
        }
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public void I1() {
        String strB1;
        if (!F1()) {
            Z0("试看").setOnClickListener(new b());
            return;
        }
        if (this.N.f7301me == null) {
            if (this.P) {
                p1();
                return;
            } else {
                E("该内容不存在", new c(), false);
                return;
            }
        }
        if (!A1() || (strB1 = B1()) == null) {
            K1();
        } else {
            Z0(strB1);
        }
    }

    void K1() {
        Z0(t0(R.string.Download)).setOnClickListener(new d());
    }

    void L1() {
        if (!Q.contains(new Long(this.f6264s))) {
            j.o(com.secret.prettyhezi.Server.v.f7323a + "rrvideo/play/json?id=" + this.f6264s, true, new a(this));
            Q.add(new Long(this.f6264s));
        }
        Ze2FK.S0(this, this.f6264s, this.N.ps, e1());
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    String f1() {
        return "观看本内容";
    }

    @Override // com.secret.prettyhezi.WV6yEmE, com.secret.prettyhezi.EkHbSOqG
    protected void i1(String str) {
        v vVar = (v) f.d(str, v.class);
        if (vVar.code != 200) {
            x0(vVar);
            return;
        }
        this.N = vVar.detail();
        this.P = !vVar.data.st;
        J1();
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void l1(String str) {
        e eVar = (e) f.d(str, e.class);
        if (eVar.code != 200) {
            t.d(this, eVar.err);
            return;
        }
        if (eVar.data.st) {
            y1();
            this.N.f7301me = eVar.data.f7864me;
            this.P = false;
            I1();
            H1();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Q == null) {
            Q = new HashSet();
        }
    }
}
