package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class yp1 extends iq1 implements j00 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28481b;

    public yp1(wp1 wp1Var) {
        super(true);
        d0(wp1Var);
        this.f28481b = F0();
    }

    private final boolean F0() {
        iq1 iq1VarQ;
        nw nwVarZ = Z();
        ow owVar = nwVarZ instanceof ow ? (ow) nwVarZ : null;
        if (owVar != null && (iq1VarQ = owVar.Q()) != null) {
            while (!iq1VarQ.W()) {
                nw nwVarZ2 = iq1VarQ.Z();
                ow owVar2 = nwVarZ2 instanceof ow ? (ow) nwVarZ2 : null;
                if (owVar2 == null || (iq1VarQ = owVar2.Q()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.iq1
    public boolean W() {
        return this.f28481b;
    }

    @Override // defpackage.iq1
    public boolean X() {
        return true;
    }
}
