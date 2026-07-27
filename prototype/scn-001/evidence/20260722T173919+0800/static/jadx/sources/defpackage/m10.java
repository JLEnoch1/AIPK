package defpackage;

import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.source.b0;

/* JADX INFO: loaded from: classes3.dex */
public class m10 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final b0[] f24073a;

    public m10(b0[] b0VarArr) {
        this.f24073a = b0VarArr;
    }

    @Override // com.google.android.exoplayer2.source.b0
    public boolean b() {
        for (b0 b0Var : this.f24073a) {
            if (b0Var.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.b0
    public final long c() {
        long jMin = Long.MAX_VALUE;
        for (b0 b0Var : this.f24073a) {
            long jC = b0Var.c();
            if (jC != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jC);
            }
        }
        if (jMin == LocationRequestCompat.PASSIVE_INTERVAL) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        boolean zE;
        boolean z = false;
        do {
            long jC = c();
            if (jC == Long.MIN_VALUE) {
                break;
            }
            zE = false;
            for (b0 b0Var : this.f24073a) {
                long jC2 = b0Var.c();
                boolean z2 = jC2 != Long.MIN_VALUE && jC2 <= j;
                if (jC2 == jC || z2) {
                    zE |= b0Var.e(j);
                }
            }
            z |= zE;
        } while (zE);
        return z;
    }

    @Override // com.google.android.exoplayer2.source.b0
    public final long g() {
        long jMin = Long.MAX_VALUE;
        for (b0 b0Var : this.f24073a) {
            long jG = b0Var.g();
            if (jG != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jG);
            }
        }
        if (jMin == LocationRequestCompat.PASSIVE_INTERVAL) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.b0
    public final void h(long j) {
        for (b0 b0Var : this.f24073a) {
            b0Var.h(j);
        }
    }
}
