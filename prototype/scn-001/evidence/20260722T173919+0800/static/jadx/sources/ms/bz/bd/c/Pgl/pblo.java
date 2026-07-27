package ms.bz.bd.c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bz.bd.c.Pgl.pblk;

/* JADX INFO: loaded from: classes5.dex */
public final class pblo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f24364b = new LinkedBlockingQueue<>(1024);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f24365c = new pgla();

    final class pgla implements ServiceConnection {
        pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                pblo.this.f24364b.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public pblo(Context context) {
        this.f24363a = context;
    }

    public final void a(pblk.pblb pblbVar) {
        int i = Build.VERSION.SDK_INT;
        if (i != 28 && i < 33) {
            try {
                this.f24363a.getPackageManager().getPackageInfo((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f8dffb", new byte[]{116, 53, 26, 92, 81, 96, 100, ei.l, 48, 63, 57, Framer.STDERR_FRAME_PREFIX, 0, 27, 93}), 0);
            } catch (Exception unused) {
            }
            Intent intent = new Intent((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "61cd07", new byte[]{36, 60, 29, 94, 26, 47, Framer.STDOUT_FRAME_PREFIX, 25, Framer.ENTER_FRAME_PREFIX, 122, 40, 35, 21, 30, 11, 37, 35, 25, Framer.STDOUT_FRAME_PREFIX, Framer.STDOUT_FRAME_PREFIX, 105, 28, 32, 53, Framer.ENTER_FRAME_PREFIX, 9, 17, 35, ei.k, 7, 2, 1, 38, 57, 44, 5}));
            intent.setPackage((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c0f2f2", new byte[]{113, 61, 24, 8, 81, 48, 97, 6, Framer.STDERR_FRAME_PREFIX, 107, 60, 58, 2, 79, 93}));
            if (this.f24363a.bindService(intent, this.f24365c, 1)) {
                try {
                    String strJ = new pblp(this.f24364b.take()).j();
                    if (pblbVar != null) {
                        pblbVar.j(strJ);
                    }
                } catch (Exception unused2) {
                } catch (Throwable th) {
                    this.f24363a.unbindService(this.f24365c);
                    throw th;
                }
                this.f24363a.unbindService(this.f24365c);
            }
        }
    }
}
