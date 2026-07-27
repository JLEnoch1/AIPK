package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class zq4 {
    public static long a(File file) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        return b(file, file.lastModified(), 0);
    }

    private static long b(File file, long j, int i) {
        File[] fileArrListFiles;
        if (file != null && file.exists()) {
            j = Math.max(j, file.lastModified());
            int i2 = i + 1;
            if (i2 >= 50) {
                return j;
            }
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    j = Math.max(j, b(file2, j, i2));
                }
            }
        }
        return j;
    }
}
