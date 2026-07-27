package ms.bz.bd.c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bz.bd.c.Pgl.pblk;

/* JADX INFO: loaded from: classes5.dex */
public final class pgla {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f24385b = new LinkedBlockingQueue<>(1024);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f24386c = new ServiceConnectionC0708pgla();

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.pgla$pgla, reason: collision with other inner class name */
    final class ServiceConnectionC0708pgla implements ServiceConnection {
        ServiceConnectionC0708pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                pgla.this.f24385b.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public pgla(Context context) {
        this.f24384a = context;
    }

    public final void a(pblk.pblb pblbVar) {
        try {
            this.f24384a.getPackageManager().getPackageInfo((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "de219c", new byte[]{118, 104, 76, 11, 7, 103, 114, 87, Framer.STDIN_FRAME_PREFIX, 108, 102, 102, ei.m, 118, 19, 100, 119, 72, 102, 108, 112, 105, 85, 68, 20, 109, 67, 109, 71}), 0);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.setAction((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "cc6ac1", new byte[]{113, 110, 72, 91, 93, 53, 117, 81, 41, 60, 97, 96, 11, 20, Framer.STDIN_REQUEST_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 105, 77, 105, 127, 83, 66, 102, 48, 111, 21, Framer.STDIN_REQUEST_FRAME_PREFIX, 102, 78, 21}));
        intent.setComponent(new ComponentName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ce5541", new byte[]{113, 104, 75, ei.m, 10, 53, 117, 87, 42, 104, 97, 102, 8, 114, 30, 54, 112, 72, 97, 104, 119, 105, 82, 64, 25, 63, 68, 109, 64}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ace329", new byte[]{115, 110, 27, 9, 12, 61, 119, 81, 122, 110, 99, 96, 88, 116, 24, 62, 114, 78, Framer.STDOUT_FRAME_PREFIX, 110, 117, 111, 2, 70, 31, 55, 70, 107, 16, Framer.STDIN_FRAME_PREFIX, 67, 116, 6, 87, 1, 43, 111, 71, 58, 119, 113, 115, ei.m, 99, 36, 10, 81, 71, 38, 117, 121, 98, 19})));
        if (this.f24384a.bindService(intent, this.f24386c, 1)) {
            try {
                String strJ = new pblb(this.f24385b.take()).j();
                if (pblbVar != null) {
                    pblbVar.j(strJ);
                }
            } catch (Exception unused2) {
            } catch (Throwable th) {
                this.f24384a.unbindService(this.f24386c);
                throw th;
            }
            this.f24384a.unbindService(this.f24386c);
        }
    }
}
