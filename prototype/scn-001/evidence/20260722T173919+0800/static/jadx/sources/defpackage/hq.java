package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public interface hq extends in3, ReadableByteChannel {
    String B() throws IOException;

    byte[] G(long j) throws IOException;

    long G0() throws IOException;

    InputStream H0();

    void L(long j) throws IOException;

    void O(xp xpVar, long j) throws IOException;

    ByteString R(long j) throws IOException;

    byte[] Z() throws IOException;

    boolean c0() throws IOException;

    int d0(oo2 oo2Var) throws IOException;

    xp getBuffer();

    String i(long j) throws IOException;

    long i0() throws IOException;

    long m0(im3 im3Var) throws IOException;

    String n0(Charset charset) throws IOException;

    xp p();

    hq peek();

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long j) throws IOException;

    void skip(long j) throws IOException;
}
