package defpackage;

import android.content.SharedPreferences;
import android.util.SparseArray;
import com.bytedance.sdk.component.oq.r.up;
import com.bytedance.sdk.openadsdk.ats.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.vl;
import com.ss.android.socialbase.downloader.impls.r;
import com.ss.android.socialbase.downloader.ws.j;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class mc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f24167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f24168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduledExecutorService f24169c;
    private ExecutorService d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (mc5.class) {
                try {
                    String[] strArr = {"sp_ad_download_event", "sp_download_finish_cache", "sp_delay_operation_info", "sp_ttdownloader_md5", "sp_name_installed_app", "misc_config", "sp_ad_install_back_dialog", "sp_ttdownloader_clean", "sp_order_download", "sp_a_b_c", "sp_ah_config", "sp_download_info", "sp_appdownloader"};
                    for (int i = 0; i < 13; i++) {
                        SharedPreferences sharedPreferencesJ = cw.j(ij5.getContext(), strArr[i], 0);
                        if (sharedPreferencesJ != null) {
                            sharedPreferencesJ.edit().clear().apply();
                        }
                    }
                    vl vlVarX = com.ss.android.socialbase.downloader.downloader.cw.x();
                    if (!(vlVarX instanceof r)) {
                        return;
                    }
                    SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArrayJ = ((r) vlVarX).j().j();
                    for (int size = sparseArrayJ.size() - 1; size >= 0; size--) {
                        com.ss.android.socialbase.downloader.ae.cw cwVar = sparseArrayJ.get(sparseArrayJ.keyAt(size));
                        if (cwVar != null) {
                            ae.xt(ij5.getContext()).oq(cwVar.ae());
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static mc5 f24171a = new mc5(null);
    }

    /* synthetic */ mc5(a aVar) {
        this();
    }

    public static mc5 c() {
        return b.f24171a;
    }

    public ExecutorService a() {
        if (this.f24168b == null) {
            synchronized (mc5.class) {
                if (this.f24168b == null) {
                    this.f24168b = new com.bytedance.sdk.component.oq.r.r(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new j(ze5.class.getName() + "-IOThreadPool"));
                }
            }
        }
        return this.f24168b;
    }

    public void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        i().execute(runnable);
    }

    public void d(Runnable runnable) {
        f(runnable, false);
    }

    public void e(Runnable runnable, long j) {
        try {
            h().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void f(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (!z || wa5.J()) {
            j().execute(runnable);
        } else {
            runnable.run();
        }
    }

    public void g() {
        d(new a());
    }

    public ScheduledExecutorService h() {
        if (this.f24169c == null) {
            synchronized (mc5.class) {
                if (this.f24169c == null) {
                    this.f24169c = new up(0, new j(ze5.class.getName() + "-ScheduledThreadPool"));
                }
            }
        }
        return this.f24169c;
    }

    public ExecutorService i() {
        if (this.d == null) {
            synchronized (mc5.class) {
                if (this.d == null) {
                    this.d = new com.bytedance.sdk.component.oq.r.r(5, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new j(ze5.class.getName() + "-InstallFinishCheckCPUThreadPool"));
                }
            }
        }
        return this.d;
    }

    public ExecutorService j() {
        if (this.f24167a == null) {
            synchronized (mc5.class) {
                if (this.f24167a == null) {
                    this.f24167a = new com.bytedance.sdk.component.oq.r.r(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new j(ze5.class.getName() + "-CPUThreadPool"));
                }
            }
        }
        return this.f24167a;
    }

    public void k(Runnable runnable) {
        l(runnable, false);
    }

    public void l(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (!z || wa5.J()) {
            a().execute(runnable);
        } else {
            runnable.run();
        }
    }

    private mc5() {
    }
}
