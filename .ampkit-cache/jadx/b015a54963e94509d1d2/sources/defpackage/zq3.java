package defpackage;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zq3 extends ba0 implements uq3 {

    @Nullable
    private uq3 d;
    private long e;

    @Override // defpackage.uq3
    public int a(long j) {
        return ((uq3) mf.e(this.d)).a(j - this.e);
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        return ((uq3) mf.e(this.d)).c(j - this.e);
    }

    @Override // defpackage.uq3
    public long d(int i) {
        return ((uq3) mf.e(this.d)).d(i) + this.e;
    }

    @Override // defpackage.uq3
    public int e() {
        return ((uq3) mf.e(this.d)).e();
    }

    @Override // defpackage.yp
    public void g() {
        super.g();
        this.d = null;
    }

    public void q(long j, uq3 uq3Var, long j2) {
        this.f2049b = j;
        this.d = uq3Var;
        if (j2 != LocationRequestCompat.PASSIVE_INTERVAL) {
            j = j2;
        }
        this.e = j;
    }
}
