package o2;

import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q1[] f12690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f12691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12692d;

    public n(q1[] q1VarArr, j[] jVarArr, Object obj) {
        this.f12690b = q1VarArr;
        this.f12691c = new k(jVarArr);
        this.f12692d = obj;
        this.f12689a = q1VarArr.length;
    }

    public boolean a(n nVar) {
        if (nVar == null || nVar.f12691c.f12672a != this.f12691c.f12672a) {
            return false;
        }
        for (int i6 = 0; i6 < this.f12691c.f12672a; i6++) {
            if (!b(nVar, i6)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(n nVar, int i6) {
        return nVar != null && s0.c(this.f12690b[i6], nVar.f12690b[i6]) && s0.c(this.f12691c.a(i6), nVar.f12691c.a(i6));
    }

    public boolean c(int i6) {
        return this.f12690b[i6] != null;
    }
}
