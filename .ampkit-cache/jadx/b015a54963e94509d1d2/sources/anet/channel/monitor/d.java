package anet.channel.monitor;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f1615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f1616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f1617c;
    final /* synthetic */ b d;

    d(b bVar, long j, long j2, long j3) {
        this.d = bVar;
        this.f1615a = j;
        this.f1616b = j2;
        this.f1617c = j3;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.f1610a++;
        b.e += this.f1615a;
        if (b.f1610a == 1) {
            b.d = this.f1616b - this.f1617c;
        }
        int i = b.f1610a;
        if (i >= 2 && i <= 3) {
            long j = this.f1617c;
            long j2 = b.f1612c;
            if (j >= j2) {
                b.d += this.f1616b - j;
            } else if (j < j2) {
                long j3 = this.f1616b;
                if (j3 >= j2) {
                    long j4 = b.d + (j3 - j);
                    b.d = j4;
                    b.d = j4 - (b.f1612c - j);
                }
            }
        }
        b.f1611b = this.f1617c;
        b.f1612c = this.f1616b;
        if (b.f1610a == 3) {
            b.i = (long) this.d.n.a(b.e, b.d);
            b.f++;
            b.b(this.d);
            if (b.f > 30) {
                this.d.n.a();
                b.f = 3L;
            }
            double d = (b.i * 0.68d) + (b.h * 0.27d) + (b.g * 0.05d);
            b.g = b.h;
            b.h = b.i;
            if (b.i < b.g * 0.65d || b.i > b.g * 2.0d) {
                b.i = d;
            }
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(b.e), "mKalmanTimeUsed", Long.valueOf(b.d), "speed", Double.valueOf(b.i), "mSpeedKalmanCount", Long.valueOf(b.f));
            }
            if (this.d.m > 5 || b.f == 2) {
                a.a().a(b.i);
                this.d.m = 0;
                this.d.l = b.i < b.j ? 1 : 5;
                ALog.i("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
            }
            b.d = 0L;
            b.e = 0L;
            b.f1610a = 0;
        }
    }
}
