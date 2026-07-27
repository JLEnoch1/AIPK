package com.netease.nimlib.push.packet.c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static ByteBuffer a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4 + (i2 / 1000) + 12];
        Deflater deflater = new Deflater();
        deflater.setInput(bArr, i, i2);
        deflater.finish();
        int iDeflate = deflater.deflate(bArr2);
        deflater.end();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iDeflate + 4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i2);
        byteBufferAllocate.put(bArr2, 0, iDeflate);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static ByteBuffer a(ByteBuffer byteBuffer) {
        return a(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
    }

    public static ByteBuffer a(f fVar) throws g {
        int iF = fVar.f();
        if (iF >= 0 && iF < 10485760) {
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iF);
                Inflater inflater = new Inflater();
                ByteBuffer byteBufferB = fVar.b();
                inflater.setInput(byteBufferB.array(), byteBufferB.position(), byteBufferB.limit() - byteBufferB.position());
                byteBufferAllocate.position(inflater.inflate(byteBufferAllocate.array()));
                inflater.end();
                byteBufferAllocate.flip();
                return byteBufferAllocate;
            } catch (Exception unused) {
                throw new g("uncompress error");
            }
        }
        throw new g("invalid uncompress len:" + iF);
    }
}
