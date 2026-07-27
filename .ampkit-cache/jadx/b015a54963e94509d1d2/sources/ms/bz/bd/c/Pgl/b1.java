package ms.bz.bd.c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.ei;
import java.security.MessageDigest;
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
    */
    private String a(c1 c1Var, String str) {
        Signature[] signatureArr;
        String string;
        String string2;
        String packageName = this.f24316a.getPackageName();
        if (this.f24317b == null) {
            try {
                signatureArr = this.f24316a.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception unused) {
                signatureArr = null;
            }
            if (signatureArr == null || signatureArr.length <= 0) {
                string = null;
                this.f24317b = string;
            } else {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "23c2aa", new byte[]{16, 25, Framer.STDOUT_FRAME_PREFIX, 23}));
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (Exception unused2) {
                }
                this.f24317b = string;
            }
        }
        String str2 = this.f24317b;
        c1Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "db40f4", new byte[]{118, 111, 74, 10, 81, 38, 126, 87, 100, 112, 59, 111, 87, 65, 87, 42, 99, ei.k, 76, 79, 101, 101, 73, 109, 125}));
                parcelObtain.writeString(packageName);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str);
                c1Var.f24320a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string2 = parcelObtain2.readString();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (Exception unused3) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "dc4b3e", new byte[]{122, 113, 78});
            string2 = null;
        }
        return string2;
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
