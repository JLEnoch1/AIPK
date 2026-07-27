package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class l8 {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[PHI: r2
      0x0058: PHI (r2v5 hq) = (r2v4 hq), (r2v9 hq) binds: [B:27:0x0056, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, String str, int i, int i2, String str2, String str3) throws Throwable {
        hq hqVarD;
        Uri uri;
        String strG;
        File file;
        hq hqVar = null;
        try {
            uri = Uri.parse(str);
            strG = cv2.g(context, jq3.a(str, i, i2), str2, str3);
            file = new File(strG);
        } catch (Exception e) {
            e = e;
            hqVarD = null;
        } catch (Throwable th) {
            th = th;
            if (hqVar != null) {
                cv2.d(hqVar);
            }
            throw th;
        }
        if (file.exists()) {
            return strG;
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        Objects.requireNonNull(inputStreamOpenInputStream);
        hqVarD = am2.d(am2.l(inputStreamOpenInputStream));
        try {
            try {
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                if (hqVarD != null) {
                }
                return null;
            }
            if (cv2.a(hqVarD, file)) {
                if (hqVarD != null && hqVarD.isOpen()) {
                    cv2.d(hqVarD);
                }
                return strG;
            }
            if (hqVarD != null && hqVarD.isOpen()) {
                cv2.d(hqVarD);
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            hqVar = hqVarD;
            if (hqVar != null && hqVar.isOpen()) {
                cv2.d(hqVar);
            }
            throw th;
        }
        e.printStackTrace();
        if (hqVarD != null && hqVarD.isOpen()) {
        }
        return null;
    }

    public static boolean b(Context context, File file, Uri uri) {
        try {
            return cv2.c(file, context.getContentResolver().openOutputStream(uri));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
