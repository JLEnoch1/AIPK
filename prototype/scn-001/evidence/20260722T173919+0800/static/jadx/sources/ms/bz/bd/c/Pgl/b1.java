package ms.bz.bd.c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.ei;
import ms.bz.bd.c.Pgl.pblk;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1 f24318c;
    ServiceConnection d;

    final class pgla implements ServiceConnection {
        pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b1.this.f24318c = new c1(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            b1.this.f24318c = null;
        }
    }

    public b1(Context context) {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c4be4c", new byte[]{93, 3, 56, 53});
        this.d = new pgla();
        this.f24316a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(ms.bz.bd.c.Pgl.c1 r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.b1.a(ms.bz.bd.c.Pgl.c1, java.lang.String):java.lang.String");
    }

    public final void c(pblk.pblb pblbVar) {
        boolean z;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0444b4", new byte[]{2, 55, 73, 78, 82, 55, 115, 7, 112, 106, 97, 57, 73, 0, 112, 34, 58, 27, 81, 108, 51, 51, 70, 68}));
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "549818", new byte[]{39, 57, 71, 2, 6, 42, 47, 1, 105, Framer.EXIT_FRAME_PREFIX, 106, 57, 90, 73, 0, 38, Framer.STDERR_FRAME_PREFIX}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0bf234", new byte[]{34, 111, 24, 8, 4, 38, 42, 87, 54, 114, 111, 111, 5, 67, 2, 42, 55, ei.k, 30, 102, 36, 110, 1, 79, 10, 58, 0, 70, 37, 116, 40, 99, 16})));
        intent.setAction((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e59a2", new byte[]{35, 100, 82, 68, 81, 43, 126, 71, 107, 100, 108, 111, 67, 84, 74, 36, 32, 10, 107, 121, 39, 105, 79, 73, 16, 10, 0, 97, 74, 86, 11, 67, 121, 126, 123, 23, 6, 109, 71, 76}));
        boolean z2 = false;
        try {
            if (this.f24316a.bindService(intent, this.d, 1)) {
                try {
                    try {
                        SystemClock.sleep(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
                    } catch (Exception unused) {
                    }
                    c1 c1Var = this.f24318c;
                    if (c1Var != null) {
                        String strA = a(c1Var, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c527fe", new byte[]{93, 2, 104, 103}));
                        if (pblbVar != null) {
                            pblbVar.j(strA);
                        }
                    }
                    z2 = true;
                } catch (Throwable unused2) {
                    z = true;
                    try {
                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3a140b", new byte[]{Framer.STDIN_FRAME_PREFIX, 115});
                        if (!z) {
                            return;
                        }
                    } finally {
                        if (z) {
                            this.f24316a.unbindService(this.d);
                        }
                    }
                }
            }
            if (!z2) {
            }
        } catch (Throwable unused3) {
            z = false;
        }
    }
}
