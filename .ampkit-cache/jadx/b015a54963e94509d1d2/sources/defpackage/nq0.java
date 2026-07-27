package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class nq0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String string = sb.toString();
        pn1.e(string, "sb.toString()");
        return string;
    }
}
