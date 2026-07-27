package io.jsonwebtoken.impl.compression;

import io.jsonwebtoken.CompressionCodec;
import io.jsonwebtoken.CompressionException;
import io.jsonwebtoken.lang.Assert;
import io.jsonwebtoken.lang.Objects;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractCompressionCodec implements CompressionCodec {

    interface StreamWrapper {
        OutputStream wrap(OutputStream outputStream);
    }

    @Override // io.jsonwebtoken.CompressionCodec
    public final byte[] compress(byte[] bArr) {
        Assert.notNull(bArr, "payload cannot be null.");
        try {
            return doCompress(bArr);
        } catch (IOException e6) {
            throw new CompressionException("Unable to compress payload.", e6);
        }
    }

    @Override // io.jsonwebtoken.CompressionCodec
    public final byte[] decompress(byte[] bArr) {
        Assert.notNull(bArr, "compressed bytes cannot be null.");
        try {
            return doDecompress(bArr);
        } catch (IOException e6) {
            throw new CompressionException("Unable to decompress bytes.", e6);
        }
    }

    protected abstract byte[] doCompress(byte[] bArr);

    protected abstract byte[] doDecompress(byte[] bArr);

    byte[] readAndClose(InputStream inputStream) {
        byte[] bArr = new byte[512];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        try {
            int i6 = inputStream.read(bArr);
            while (i6 != -1) {
                byteArrayOutputStream.write(bArr, 0, i6);
                i6 = inputStream.read(bArr);
            }
            Objects.nullSafeClose(inputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            Objects.nullSafeClose(inputStream);
            throw th;
        }
    }

    byte[] writeAndClose(byte[] bArr, StreamWrapper streamWrapper) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        OutputStream outputStreamWrap = streamWrapper.wrap(byteArrayOutputStream);
        try {
            outputStreamWrap.write(bArr);
            outputStreamWrap.flush();
            Objects.nullSafeClose(outputStreamWrap);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            Objects.nullSafeClose(outputStreamWrap);
            throw th;
        }
    }
}
