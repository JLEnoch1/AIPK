package defpackage;

import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface w62 {
    int a(int i, byte[] bArr, int i2, int i3);

    byte c(int i);

    void close();

    int d(int i, byte[] bArr, int i2, int i3);

    void g(int i, w62 w62Var, int i2, int i3);

    int getSize();

    long getUniqueId();

    @Nullable
    ByteBuffer h();

    boolean isClosed();

    long q() throws UnsupportedOperationException;
}
