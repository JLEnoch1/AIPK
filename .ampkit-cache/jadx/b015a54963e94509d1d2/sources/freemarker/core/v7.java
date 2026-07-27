package freemarker.core;

import defpackage.ap2;
import defpackage.fq2;
import freemarker.template.Template;
import freemarker.template.Version;
import freemarker.template.utility.NullArgumentException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class v7 extends Configurable implements fq2 {
    private boolean N;
    private Integer O;
    private Integer P;
    private Integer Q;
    private Boolean R;
    private Boolean S;
    private Integer T;
    private Boolean U;
    private ap2 V;
    private String W;
    private Integer X;

    public v7() {
        super(freemarker.template.a.U1());
    }

    private void M1() {
        if (!this.N) {
            throw new IllegalStateException("The TemplateConfiguration wasn't associated with a Configuration yet.");
        }
    }

    private freemarker.template.a O1() {
        M1();
        return (freemarker.template.a) a0();
    }

    private boolean P1() {
        return s0() || t0() || v0() || w0() || x0() || y0() || A0() || C0() || D0() || E0() || F0() || H0() || G0() || I0() || J0() || V0() || K0() || T0() || L0() || M0() || N0() || P0() || O0() || Q0() || u0() || R0() || S0() || U0();
    }

    private List<String> b2(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        if (list2.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        return arrayList;
    }

    private Map c2(Map map, Map map2, boolean z) {
        if (map == null) {
            return map2;
        }
        if (map2 == null) {
            return map;
        }
        if (map.isEmpty()) {
            return map2;
        }
        if (map2.isEmpty()) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap((((map.size() + map2.size()) * 4) / 3) + 1, 0.75f);
        linkedHashMap.putAll(map);
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    @Override // freemarker.core.Configurable
    public void B1(boolean z) {
        throw new UnsupportedOperationException("Setting strictBeanModels on " + v7.class.getSimpleName() + " level isn't supported.");
    }

    public void L1(Template template) {
        if (template.R1() != O1()) {
            throw new IllegalArgumentException("The argument Template doesn't belong to the same Configuration as the TemplateConfiguration");
        }
        if (s0() && !template.s0()) {
            template.a1(r0());
        }
        if (t0() && !template.t0()) {
            template.b1(q());
        }
        if (v0() && !template.v0()) {
            template.d1(u());
        }
        if (y0() && !template.y0()) {
            template.g1(z());
        }
        if (A0() && !template.A0()) {
            template.i1(A());
        }
        if (C0()) {
            template.l1(c2(E(), template.F(), false));
        }
        if (D0()) {
            template.m1(c2(H(), template.I(), false));
        }
        if (E0() && !template.E0()) {
            template.n1(J());
        }
        if (F0() && !template.F0()) {
            template.o1(K());
        }
        if (R1() && template.U1() == null) {
            template.i2(N1());
        }
        if (I0() && !template.I0()) {
            template.r1(P());
        }
        if (J0() && !template.J0()) {
            template.s1(Q());
        }
        if (V0() && !template.V0()) {
            template.H1(m0());
        }
        if (K0() && !template.K0()) {
            template.t1(R());
        }
        if (T0() && !template.T0()) {
            template.F1(k0());
        }
        if (L0() && !template.L0()) {
            template.u1(X());
        }
        if (M0() && !template.M0()) {
            template.v1(Y());
        }
        if (N0() && !template.N0()) {
            template.w1(Z());
        }
        if (P0() && !template.P0()) {
            template.A1(f0());
        }
        if (O0() && !template.O0()) {
            template.y1(c0());
        }
        if (Q0() && !template.Q0()) {
            template.C1(g0());
        }
        if (u0() && !template.u0()) {
            template.c1(t());
        }
        if (R0() && !template.R0()) {
            template.D1(h0());
        }
        if (S0() && !template.S0()) {
            template.E1(i0());
        }
        if (U0() && !template.U0()) {
            template.G1(l0());
        }
        if (H0() && !template.H0()) {
            template.q1(O());
        }
        if (G0() && !template.G0()) {
            template.p1(N());
        }
        if (w0()) {
            template.e1(c2(v(), template.w(), true));
        }
        if (x0()) {
            template.f1(b2(x(), template.y()));
        }
        d(template, false);
    }

    public String N1() {
        String str = this.W;
        return str != null ? str : O1().W1();
    }

    public boolean Q1() {
        return this.T != null;
    }

    public boolean R1() {
        return this.W != null;
    }

    public boolean S1() {
        return this.P != null;
    }

    public boolean T1() {
        return this.Q != null;
    }

    public boolean U1() {
        return this.V != null;
    }

    public boolean V1() {
        return this.U != null;
    }

    public boolean W1() {
        return this.S != null;
    }

    public boolean X1() {
        return this.X != null;
    }

    public boolean Y1() {
        return this.O != null;
    }

    public boolean Z1() {
        return this.R != null;
    }

    public void a2(v7 v7Var) {
        if (v7Var.s0()) {
            a1(v7Var.r0());
        }
        if (v7Var.t0()) {
            b1(v7Var.q());
        }
        if (v7Var.Q1()) {
            d2(v7Var.l());
        }
        if (v7Var.v0()) {
            d1(v7Var.u());
        }
        if (v7Var.y0()) {
            g1(v7Var.z());
        }
        if (v7Var.A0()) {
            i1(v7Var.A());
        }
        if (v7Var.C0()) {
            l1(c2(E(), v7Var.E(), false));
        }
        if (v7Var.D0()) {
            m1(c2(H(), v7Var.H(), false));
        }
        if (v7Var.E0()) {
            n1(v7Var.J());
        }
        if (v7Var.F0()) {
            o1(v7Var.K());
        }
        if (v7Var.R1()) {
            e2(v7Var.N1());
        }
        if (v7Var.I0()) {
            r1(v7Var.P());
        }
        if (v7Var.J0()) {
            s1(v7Var.Q());
        }
        if (v7Var.V0()) {
            H1(v7Var.m0());
        }
        if (v7Var.T1()) {
            g2(v7Var.p());
        }
        if (v7Var.K0()) {
            t1(v7Var.R());
        }
        if (v7Var.T0()) {
            F1(v7Var.k0());
        }
        if (v7Var.L0()) {
            u1(v7Var.X());
        }
        if (v7Var.M0()) {
            v1(v7Var.Y());
        }
        if (v7Var.N0()) {
            w1(v7Var.Z());
        }
        if (v7Var.U1()) {
            h2(v7Var.f());
        }
        if (v7Var.V1()) {
            j2(v7Var.g());
        }
        if (v7Var.P0()) {
            A1(v7Var.f0());
        }
        if (v7Var.O0()) {
            y1(v7Var.c0());
        }
        if (v7Var.W1()) {
            k2(v7Var.k());
        }
        if (v7Var.Y1()) {
            m2(v7Var.s());
        }
        if (v7Var.S1()) {
            f2(v7Var.o());
        }
        if (v7Var.Q0()) {
            C1(v7Var.g0());
        }
        if (v7Var.u0()) {
            c1(v7Var.t());
        }
        if (v7Var.R0()) {
            D1(v7Var.h0());
        }
        if (v7Var.S0()) {
            E1(v7Var.i0());
        }
        if (v7Var.U0()) {
            G1(v7Var.l0());
        }
        if (v7Var.Z1()) {
            n2(v7Var.h());
        }
        if (v7Var.X1()) {
            l2(v7Var.i());
        }
        if (v7Var.H0()) {
            q1(v7Var.O());
        }
        if (v7Var.G0()) {
            p1(v7Var.N());
        }
        if (v7Var.w0()) {
            e1(c2(w(), v7Var.w(), true));
        }
        if (v7Var.x0()) {
            f1(b2(y(), v7Var.y()));
        }
        v7Var.d(this, true);
    }

    public void d2(int i) {
        freemarker.template.n.n(i);
        this.T = Integer.valueOf(i);
    }

    public void e2(String str) {
        NullArgumentException.check("encoding", str);
        this.W = str;
    }

    @Override // defpackage.fq2
    public ap2 f() {
        ap2 ap2Var = this.V;
        return ap2Var != null ? ap2Var : O1().f();
    }

    public void f2(int i) {
        freemarker.template.n.p(i);
        this.P = Integer.valueOf(i);
    }

    @Override // defpackage.fq2
    public boolean g() {
        Boolean bool = this.U;
        return bool != null ? bool.booleanValue() : O1().g();
    }

    public void g2(int i) {
        freemarker.template.n.o(i);
        this.Q = Integer.valueOf(i);
    }

    @Override // defpackage.fq2
    public boolean h() {
        Boolean bool = this.R;
        return bool != null ? bool.booleanValue() : O1().h();
    }

    public void h2(ap2 ap2Var) {
        NullArgumentException.check("outputFormat", ap2Var);
        this.V = ap2Var;
    }

    @Override // defpackage.fq2
    public int i() {
        Integer num = this.X;
        return num != null ? num.intValue() : O1().i();
    }

    public void i2(freemarker.template.a aVar) {
        x1(aVar);
    }

    public void j2(boolean z) {
        this.U = Boolean.valueOf(z);
    }

    @Override // defpackage.fq2
    public boolean k() {
        Boolean bool = this.S;
        return bool != null ? bool.booleanValue() : O1().k();
    }

    public void k2(boolean z) {
        this.S = Boolean.valueOf(z);
    }

    @Override // defpackage.fq2
    public int l() {
        Integer num = this.T;
        return num != null ? num.intValue() : O1().l();
    }

    public void l2(int i) {
        this.X = Integer.valueOf(i);
    }

    public void m2(int i) {
        freemarker.template.n.q(i);
        this.O = Integer.valueOf(i);
    }

    @Override // defpackage.fq2
    public Version n() {
        return O1().n();
    }

    public void n2(boolean z) {
        this.R = Boolean.valueOf(z);
    }

    @Override // defpackage.fq2
    public int o() {
        Integer num = this.P;
        return num != null ? num.intValue() : O1().o();
    }

    @Override // defpackage.fq2
    public int p() {
        Integer num = this.Q;
        return num != null ? num.intValue() : O1().p();
    }

    @Override // defpackage.fq2
    public int s() {
        Integer num = this.O;
        return num != null ? num.intValue() : O1().s();
    }

    @Override // freemarker.core.Configurable
    void x1(Configurable configurable) {
        NullArgumentException.check(com.umeng.ccg.a.o, configurable);
        if (!(configurable instanceof freemarker.template.a)) {
            throw new IllegalArgumentException("The parent of a TemplateConfiguration can only be a Configuration");
        }
        if (this.N) {
            if (a0() != configurable) {
                throw new IllegalStateException("This TemplateConfiguration is already associated with a different Configuration instance.");
            }
        } else {
            if (((freemarker.template.a) configurable).n().intValue() < freemarker.template.n.e && P1()) {
                throw new IllegalStateException("This TemplateConfiguration can't be associated to a Configuration that has incompatibleImprovements less than 2.3.22, because it changes non-parser settings.");
            }
            super.x1(configurable);
            this.N = true;
        }
    }
}
