package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class w90 implements r83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j43 f27329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<q83> f27330b = new ArrayList();

    public w90(j43 j43Var) {
        this.f27329a = j43Var;
    }

    @Override // defpackage.r83
    public void a(q83 q83Var) {
        this.f27330b.add(q83Var);
    }

    protected g83 b(vl vlVar) {
        this.f27330b.clear();
        try {
            j43 j43Var = this.f27329a;
            if (j43Var instanceof sc2) {
                g83 g83VarD = ((sc2) j43Var).d(vlVar);
                this.f27329a.reset();
                return g83VarD;
            }
            g83 g83VarB = j43Var.b(vlVar);
            this.f27329a.reset();
            return g83VarB;
        } catch (Exception unused) {
            this.f27329a.reset();
            return null;
        } catch (Throwable th) {
            this.f27329a.reset();
            throw th;
        }
    }

    public g83 c(m02 m02Var) {
        return b(e(m02Var));
    }

    public List<q83> d() {
        return new ArrayList(this.f27330b);
    }

    protected vl e(m02 m02Var) {
        return new vl(new qe1(m02Var));
    }
}
