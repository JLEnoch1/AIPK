package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.bytedance.sdk.component.utils.vl;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class pblr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24368a = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "024908", new byte[]{ei.k, 3, 119, 66, 28, 42, 55});

    /* JADX WARN: Removed duplicated region for block: B:40:0x019f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context) {
        boolean z;
        boolean z2;
        byte[] bArr;
        Bundle bundle;
        PackageManager packageManager = context.getPackageManager();
        IBinder iBinder = null;
        if (packageManager == null) {
            z = false;
        } else {
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e3a78d", new byte[]{117, 63, 22, 81, 8, 122, 98, 92, 57, 105, 96, 52, 28, 87, 73, 114, 101, 6, 57, 104, 122, 127, 63, 98, 46, 93}), (Uri) null), 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.applicationInfo.metaData) != null && bundle.get((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2368a1", new byte[]{59, Framer.ENTER_FRAME_PREFIX, 74, Framer.STDIN_REQUEST_FRAME_PREFIX, 91, 34, 60, 27, 105, 126, 38, 35, 86, 69, 81, 40})) != null) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (!z) {
            String packageName = context.getPackageName();
            String str = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2309fd", new byte[]{34, Framer.STDERR_FRAME_PREFIX, 87, 68, 79, 122, 37, 11});
            try {
                bArr = new byte[25];
                bArr[0] = 118;
                bArr[1] = 53;
                bArr[2] = 18;
                bArr[3] = 5;
                bArr[4] = 86;
                bArr[5] = 39;
                bArr[6] = 97;
                bArr[7] = 86;
                bArr[8] = 59;
                bArr[9] = 32;
            } catch (Exception e) {
                e = e;
            }
            try {
                bArr[10] = 57;
                bArr[11] = 8;
                bArr[12] = 19;
                bArr[13] = 5;
                bArr[14] = 79;
                bArr[15] = 39;
                bArr[16] = 102;
                bArr[17] = 29;
                bArr[18] = 25;
                bArr[19] = Framer.STDERR_FRAME_PREFIX;
                bArr[20] = 121;
                bArr[21] = 58;
                bArr[22] = 17;
                bArr[23] = 18;
                bArr[24] = 75;
                Method declaredMethod = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f9ecf9", bArr)).getDeclaredMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "bca15f", new byte[]{116, 100, 6, 118, ei.m, 99, 119, 75, 51, 100}), String.class);
                declaredMethod.setAccessible(true);
                iBinder = null;
                iBinder = (IBinder) declaredMethod.invoke(null, str);
            } catch (Exception e2) {
                e = e2;
                iBinder = null;
                vl.j(e);
            }
            if (iBinder == null) {
                z2 = false;
                if (!z2) {
                    return false;
                }
            } else {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(f24368a);
                    parcelObtain.writeInt(2);
                    parcelObtain.writeString(packageName);
                    parcelObtain.writeStrongBinder(new Binder());
                } finally {
                    try {
                    } finally {
                    }
                }
                if (iBinder.transact(1598837584, parcelObtain, parcelObtain2, 0)) {
                    parcelObtain2.readException();
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    z2 = true;
                    if (!z2) {
                    }
                }
                z2 = false;
                if (!z2) {
                }
            }
        }
        return true;
    }
}
