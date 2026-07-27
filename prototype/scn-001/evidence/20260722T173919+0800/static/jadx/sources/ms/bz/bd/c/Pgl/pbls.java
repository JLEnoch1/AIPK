package ms.bz.bd.c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import ms.bz.bd.c.Pgl.pblk;

/* JADX INFO: loaded from: classes5.dex */
public final class pbls {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    pblt f24370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f24371c = new pgla();

    final class pgla implements ServiceConnection {
        pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            pbls.this.f24370b = new pblt(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public pbls(Context context) {
        this.f24369a = context;
    }

    public final void a(pblk.pblb pblbVar) {
        Intent intent = new Intent();
        intent.setClassName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "abbaa0", new byte[]{115, 111, 28, 91, 68, Framer.STDERR_FRAME_PREFIX, 107, ei.k, 55, 52, 102, 105, 18, 16, 87, 35, 113, 70, Framer.ENTER_FRAME_PREFIX, 39, 121, 99, 20}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "eee3bb", new byte[]{119, 104, 27, 9, 71, 96, 111, 10, 48, 102, 98, 110, 21, 66, 84, 113, 117, 65, 38, 117, 125, 100, 19, 9, 121, 112, 112, 77, 55, 102, 125, 99, 37, 66, 79, 99, 111, 71, Framer.STDOUT_FRAME_PREFIX}));
        if (this.f24369a.bindService(intent, this.f24371c, 1)) {
            try {
                pblt pbltVar = this.f24370b;
                if (pbltVar != null) {
                    String strJ = pbltVar.j();
                    if (pblbVar != null) {
                        pblbVar.j(strJ);
                    }
                }
            } catch (Throwable unused) {
            }
            this.f24369a.unbindService(this.f24371c);
        }
    }
}
