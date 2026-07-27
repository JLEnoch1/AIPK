package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class tz {
    public static final void a(String str) {
        pn1.f(str, "<this>");
        File file = new File(str);
        File parentFile = file.getParentFile();
        pn1.c(parentFile);
        if (parentFile.exists()) {
            return;
        }
        File parentFile2 = file.getParentFile();
        pn1.c(parentFile2);
        parentFile2.mkdirs();
    }
}
