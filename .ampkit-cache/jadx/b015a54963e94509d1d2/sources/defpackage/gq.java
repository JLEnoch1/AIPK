package defpackage;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public interface gq extends im3, WritableByteChannel {
    gq N(long j) throws IOException;

    @Override // defpackage.im3, java.io.Flushable
    void flush() throws IOException;

    long h0(in3 in3Var) throws IOException;

    xp p();

    gq q0(long j) throws IOException;

    gq s() throws IOException;

    gq u() throws IOException;

    gq write(byte[] bArr) throws IOException;

    gq write(byte[] bArr, int i, int i2) throws IOException;

    gq writeByte(int i) throws IOException;

    gq writeInt(int i) throws IOException;

    gq writeShort(int i) throws IOException;

    gq x(String str) throws IOException;

    gq z0(ByteString byteString) throws IOException;
}
