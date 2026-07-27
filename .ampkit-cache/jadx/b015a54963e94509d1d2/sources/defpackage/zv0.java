package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class zv0 {
    public static boolean a(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zB = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                zB &= b(file2);
            }
        }
        return zB;
    }

    public static boolean b(File file) {
        if (file.isDirectory()) {
            a(file);
        }
        return file.delete();
    }

    public static void c(File file, aw0 aw0Var) {
        aw0Var.c(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    c(file2, aw0Var);
                } else {
                    aw0Var.b(file2);
                }
            }
        }
        aw0Var.a(file);
    }
}
