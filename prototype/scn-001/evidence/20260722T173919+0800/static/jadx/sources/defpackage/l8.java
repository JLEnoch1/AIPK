package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class l8 {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[PHI: r2
      0x0058: PHI (r2v5 hq) = (r2v4 hq), (r2v9 hq) binds: [B:27:0x0056, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r2, java.lang.String r3, int r4, int r5, java.lang.String r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            r0 = 0
            android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r3 = defpackage.jq3.a(r3, r4, r5)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r3 = defpackage.cv2.g(r2, r3, r6, r7)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            boolean r5 = r4.exists()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            if (r5 == 0) goto L19
            return r3
        L19:
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.io.InputStream r2 = r2.openInputStream(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.util.Objects.requireNonNull(r2)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            in3 r2 = defpackage.am2.l(r2)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            hq r2 = defpackage.am2.d(r2)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            boolean r4 = defpackage.cv2.a(r2, r4)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5c
            if (r4 == 0) goto L3e
            if (r2 == 0) goto L3d
            boolean r4 = r2.isOpen()
            if (r4 == 0) goto L3d
            defpackage.cv2.d(r2)
        L3d:
            return r3
        L3e:
            if (r2 == 0) goto L5b
            boolean r3 = r2.isOpen()
            if (r3 == 0) goto L5b
            goto L58
        L47:
            r3 = move-exception
            goto L4d
        L49:
            r3 = move-exception
            goto L5e
        L4b:
            r3 = move-exception
            r2 = r0
        L4d:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L5b
            boolean r3 = r2.isOpen()
            if (r3 == 0) goto L5b
        L58:
            defpackage.cv2.d(r2)
        L5b:
            return r0
        L5c:
            r3 = move-exception
            r0 = r2
        L5e:
            if (r0 == 0) goto L69
            boolean r2 = r0.isOpen()
            if (r2 == 0) goto L69
            defpackage.cv2.d(r0)
        L69:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8.a(android.content.Context, java.lang.String, int, int, java.lang.String, java.lang.String):java.lang.String");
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
