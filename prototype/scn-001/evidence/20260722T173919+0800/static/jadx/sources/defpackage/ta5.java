package defpackage;

import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.r.mi;
import com.ss.android.socialbase.downloader.r.w;

/* JADX INFO: loaded from: classes5.dex */
public class ta5 implements mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26438a;

    private void a() throws Throwable {
        ij5.b();
        kz4.a();
        kz4.e();
    }

    private void c(long j, long j2, long j3, long j4, long j5) {
        cw cwVarTl = ae.xt(ij5.getContext()).tl(this.f26438a);
        if (cwVarTl == null) {
            return;
        }
        try {
            k95.e().k(cwVarTl, j, j2, j3, j4, j5, j2 > j3);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private boolean d(j jVar) {
        if (jVar.j("clear_space_use_disk_handler", 0) != 1) {
            return false;
        }
        return System.currentTimeMillis() - wf5.b().h() >= jVar.j("clear_space_min_time_interval", TTAdConstant.AD_MAX_EVENT_TIME);
    }

    private long e(j jVar) {
        long j = jVar.j("clear_space_sleep_time", 0L);
        if (j <= 0) {
            return 0L;
        }
        if (j > PushUIConfig.dismissTime) {
            j = 5000;
        }
        bf5.e("AppDownloadDiskSpaceHandler", "waiting for space clear, sleepTime = ".concat(String.valueOf(j)), null);
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            vl.j(e);
        }
        bf5.e("AppDownloadDiskSpaceHandler", "waiting end!", null);
        return j;
    }

    public void b(int i) {
        this.f26438a = i;
    }

    @Override // com.ss.android.socialbase.downloader.r.mi
    public boolean j(long j, long j2, w wVar) throws Throwable {
        long j3;
        j jVarJ = j.j(this.f26438a);
        if (!d(jVarJ)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        wf5.b().a();
        long jH = wa5.H(0L);
        a();
        long jH2 = wa5.H(0L);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jH2 < j2) {
            long jE = e(jVarJ);
            if (jE > 0) {
                jH2 = wa5.H(0L);
            }
            j3 = jE;
        } else {
            j3 = 0;
        }
        bf5.e("AppDownloadDiskSpaceHandler", "cleanUpDisk, byteRequired = " + j2 + ", byteAvailableAfter = " + jH2 + ", cleaned = " + (jH2 - jH), null);
        long j4 = jH2;
        c(jH, jH2, j2, jCurrentTimeMillis2, j3);
        if (j4 < j2) {
            return false;
        }
        if (wVar == null) {
            return true;
        }
        wVar.j();
        return true;
    }
}
