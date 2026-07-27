package xyz.adscope.amps.tool.util;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSFileUtils {
    public static boolean deleteDirectory(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!deleteDirectory(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(3:56|9|(5:60|10|11|58|12))|(3:(4:13|(1:15)(1:62)|50|18)|50|18)|16|48|17) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] fileToByteArray(java.io.File r6) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r6 == 0) goto L5f
            boolean r1 = r6.exists()
            if (r1 == 0) goto L5f
            boolean r1 = r6.isFile()
            if (r1 != 0) goto L10
            goto L5f
        L10:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L52
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L52
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3e
            r6.<init>()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3e
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
        L1e:
            int r3 = r1.read(r2)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            r4 = -1
            if (r3 == r4) goto L2a
            r4 = 0
            r6.write(r2, r4, r3)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            goto L1e
        L2a:
            byte[] r0 = r6.toByteArray()     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            r1.close()     // Catch: java.io.IOException -> L31
        L31:
            r6.close()     // Catch: java.io.IOException -> L5f
            goto L5f
        L35:
            r0 = move-exception
            goto L45
        L37:
            goto L55
        L39:
            r6 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
            goto L45
        L3e:
            r6 = r0
            goto L55
        L41:
            r6 = move-exception
            r1 = r0
            r0 = r6
            r6 = r1
        L45:
            if (r1 == 0) goto L4c
            r1.close()     // Catch: java.io.IOException -> L4b
            goto L4c
        L4b:
        L4c:
            if (r6 == 0) goto L51
            r6.close()     // Catch: java.io.IOException -> L51
        L51:
            throw r0
        L52:
            r6 = r0
            r1 = r6
        L55:
            if (r1 == 0) goto L5c
            r1.close()     // Catch: java.io.IOException -> L5b
            goto L5c
        L5b:
        L5c:
            if (r6 == 0) goto L5f
            goto L31
        L5f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.amps.tool.util.AMPSFileUtils.fileToByteArray(java.io.File):byte[]");
    }

    public static File renameFile(File file, String str) {
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        File file2 = new File(file.getParent(), str);
        file.renameTo(file2);
        return file2;
    }
}
