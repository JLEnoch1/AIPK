package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class rk5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile rk5 f25940b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f25941a = null;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25942a;

        a(String str) {
            this.f25942a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(3, ij5.getContext(), null, "下载失败，请重试！", null, 0);
            hi5 hi5VarE = b65.c().e(this.f25942a);
            if (hi5VarE != null) {
                hi5VarE.h();
            }
        }
    }

    public static rk5 a() {
        if (f25940b == null) {
            synchronized (rk5.class) {
                if (f25940b == null) {
                    f25940b = new rk5();
                }
            }
        }
        return f25940b;
    }

    public void b(Context context, cw cwVar) {
        if (c() && cwVar != null) {
            try {
                File file = new File(cwVar.qv(), cwVar.tl());
                if (file.isFile() && file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                vl.j(e);
            }
            if (this.f25941a == null) {
                this.f25941a = new Handler(Looper.getMainLooper());
            }
            String strOq = cwVar.oq();
            ae.xt(context).oq(cwVar.ae());
            this.f25941a.post(new a(strOq));
        }
    }

    public boolean c() {
        return ij5.f().optInt("forbid_invalidte_download_file_install", 0) == 1;
    }
}
