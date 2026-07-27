package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class qs0 {
    @Pure
    public static void a(boolean z, @Nullable String str) throws ParserException {
        if (!z) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static boolean b(os0 os0Var, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return os0Var.c(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    public static int c(os0 os0Var, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iL = os0Var.l(bArr, i + i3, i2 - i3);
            if (iL == -1) {
                break;
            }
            i3 += iL;
        }
        return i3;
    }

    public static boolean d(os0 os0Var, byte[] bArr, int i, int i2) throws IOException {
        try {
            os0Var.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(os0 os0Var, int i) throws IOException {
        try {
            os0Var.m(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
