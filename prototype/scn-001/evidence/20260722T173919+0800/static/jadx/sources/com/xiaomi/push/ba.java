package com.xiaomi.push;

import android.os.IBinder;
import com.xiaomi.push.ay;

/* JADX INFO: loaded from: classes5.dex */
class ba implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IBinder f19299a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ay.b f290a;

    ba(ay.b bVar, IBinder iBinder) {
        this.f290a = bVar;
        this.f19299a = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String packageName = ay.this.f283a.getPackageName();
            String strE = ay.this.e();
            ay.a aVar = new ay.a();
            aVar.f287a = ay.c.a(this.f19299a, packageName, strE, "GUID");
            aVar.f19293b = ay.c.a(this.f19299a, packageName, strE, "OUID");
            aVar.f19294c = ay.c.a(this.f19299a, packageName, strE, "DUID");
            aVar.d = ay.c.a(this.f19299a, packageName, strE, "AUID");
            ay.this.f285a = aVar;
            ay.this.b();
            ay.this.f282a = 2;
            synchronized (ay.this.f286a) {
                try {
                    ay.this.f286a.notifyAll();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            ay.this.b();
            ay.this.f282a = 2;
            synchronized (ay.this.f286a) {
                try {
                    ay.this.f286a.notifyAll();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            ay.this.b();
            ay.this.f282a = 2;
            synchronized (ay.this.f286a) {
                try {
                    ay.this.f286a.notifyAll();
                } catch (Exception unused4) {
                }
                throw th;
            }
        }
    }
}
