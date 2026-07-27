package p0;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class d {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f12819a = new d();
    }

    private d() {
    }

    private String a(String str) {
        String strB = p0.b.c().b(str);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB;
    }

    public static final d b() {
        return b.f12819a;
    }

    private int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return str.split("package:").length;
    }

    public boolean d(Context context, c cVar) throws Throwable {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        String strA = a("gsm.version.baseband");
        int i6 = (strA == null || strA.contains("1.0.0.0")) ? 1 : 0;
        String strA2 = a("ro.build.flavor");
        if (strA2 != null && (strA2.contains("vbox") || strA2.contains("sdk_gphone"))) {
            i6++;
        }
        String strA3 = a("ro.product.board");
        if (strA3 != null && (strA3.contains("android") | strA3.contains("goldfish"))) {
            i6++;
        }
        String strA4 = a("ro.board.platform");
        if (strA4 == null || strA4.contains("android")) {
            i6++;
        }
        String strA5 = a("ro.hardware");
        if (strA5 == null) {
            i6++;
        } else if (strA5.toLowerCase().contains("ttvm") || strA5.toLowerCase().contains("nox")) {
            i6 += 10;
        }
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        if (!zHasSystemFeature) {
            i6++;
        }
        String str = zHasSystemFeature ? "support CameraFlash" : "unsupport CameraFlash";
        int size = ((SensorManager) context.getSystemService("sensor")).getSensorList(-1).size();
        if (size < 7) {
            i6++;
        }
        String str2 = "sensorNum" + size;
        int iC = c(p0.b.c().a("pm list package -3"));
        if (iC < 5) {
            i6++;
        }
        String str3 = "userAppNum" + iC;
        String strA6 = p0.b.c().a("cat /proc/self/cgroup");
        if (strA6 == null) {
            i6++;
        }
        if (cVar != null) {
            StringBuffer stringBuffer = new StringBuffer("ceshi start|");
            stringBuffer.append(strA);
            stringBuffer.append("|");
            stringBuffer.append(strA2);
            stringBuffer.append("|");
            stringBuffer.append(strA3);
            stringBuffer.append("|");
            stringBuffer.append(strA4);
            stringBuffer.append("|");
            stringBuffer.append(strA5);
            stringBuffer.append("|");
            stringBuffer.append(str);
            stringBuffer.append("|");
            stringBuffer.append(str2);
            stringBuffer.append("|");
            stringBuffer.append(str3);
            stringBuffer.append("|");
            stringBuffer.append(strA6);
            stringBuffer.append("|end");
            cVar.a(stringBuffer.toString());
        }
        return i6 > 3;
    }
}
