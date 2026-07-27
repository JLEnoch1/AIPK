package ms.bz.bd.c.Pgl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.util.ArrayMap;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes5.dex */
public final class pble {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f24352a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f24353b = "";

    public static int a(Context context) {
        if (f24352a <= 0) {
            try {
                f24352a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (Throwable unused) {
            }
        }
        return f24352a;
    }

    @SuppressLint({"PrivateApi"})
    public static Activity b() {
        try {
            Class<?> cls = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "41fbe3", new byte[]{36, 61, 17, 4, 85, Framer.STDIN_FRAME_PREFIX, 51, 94, 54, 34, 53, 125, 52, 21, 78, Framer.STDIN_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, 25, 35, 43, 17, 59, 7, 19, 91, 32}));
            Object objInvoke = cls.getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "16e3d0", new byte[]{35, Framer.ENTER_FRAME_PREFIX, 4, 85, 94, 41, 38, 54, 55, 119, 41, 34, 31, 83, 66, 19, 58, 5, Framer.STDOUT_FRAME_PREFIX, 98, 36}), new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b1b05a", new byte[]{126, 18, 18, 80, 3, 96, 104, 4, 58, 101, 96}));
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap.size() <= 0) {
                return null;
            }
            for (Object obj : arrayMap.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "604944", new byte[]{55, 51, 82, 94, ei.l, 39}));
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e96982", new byte[]{117, 56, 81, 68, 17, 44, 114, 1}));
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
            return null;
        } catch (Exception unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "422625", new byte[]{36, 57, 126, 69});
            return null;
        }
    }

    public static String c(Context context) {
        try {
            if (f24353b == "") {
                f24353b = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            }
        } catch (Throwable unused) {
        }
        return f24353b;
    }
}
