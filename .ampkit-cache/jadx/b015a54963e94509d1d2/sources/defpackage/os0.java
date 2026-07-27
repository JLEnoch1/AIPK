package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface os0 extends t70 {
    boolean c(byte[] bArr, int i, int i2, boolean z) throws IOException;

    void e();

    boolean f(byte[] bArr, int i, int i2, boolean z) throws IOException;

    long getLength();

    long getPosition();

    long i();

    void k(int i) throws IOException;

    int l(byte[] bArr, int i, int i2) throws IOException;

    void m(int i) throws IOException;

    boolean n(int i, boolean z) throws IOException;

    void o(byte[] bArr, int i, int i2) throws IOException;

    @Override // defpackage.t70
    int read(byte[] bArr, int i, int i2) throws IOException;

    void readFully(byte[] bArr, int i, int i2) throws IOException;

    int skip(int i) throws IOException;
}
