package defpackage;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
final class is0 extends ByteArrayOutputStream {
    public is0(int i) {
        super(i);
    }

    public final byte[] h() {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        pn1.e(bArr, "buf");
        return bArr;
    }
}
