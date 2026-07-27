package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class il5 {
    public static final void a(tf5 tf5Var, int i) throws IOException {
        int iG = tf5Var.g();
        if (iG == i) {
            return;
        }
        throw new IOException("Expected chunk of type 0x" + Integer.toHexString(i) + ", read 0x" + Integer.toHexString(iG) + ".");
    }
}
