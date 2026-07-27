package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class wv0 {
    wv0() {
    }

    public boolean a(File file) {
        return file.exists();
    }

    public File b(String str) {
        return new File(str);
    }

    public long c(File file) {
        return file.length();
    }
}
