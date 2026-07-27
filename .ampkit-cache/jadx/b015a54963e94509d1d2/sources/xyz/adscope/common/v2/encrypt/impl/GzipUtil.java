package xyz.adscope.common.v2.encrypt.impl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class GzipUtil implements IBaseEncrypt {

    private static class InstanceHolder {
        private static GzipUtil instance = new GzipUtil();

        private InstanceHolder() {
        }
    }

    private static void closeStream(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                SDKLog.stack(e);
            }
        }
    }

    public static byte[] compress(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (IOException e) {
                e = e;
                gZIPOutputStream = null;
            } catch (Throwable th) {
                th = th;
                closeStream(gZIPOutputStream2);
                closeStream(byteArrayOutputStream);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream = null;
            byteArrayOutputStream = byteArrayOutputStream2;
            gZIPOutputStream2 = gZIPOutputStream;
            closeStream(gZIPOutputStream2);
            closeStream(byteArrayOutputStream);
            throw th;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            closeStream(gZIPOutputStream);
            closeStream(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            try {
                SDKLog.stack(e);
                closeStream(gZIPOutputStream);
                closeStream(byteArrayOutputStream);
                return null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream2 = byteArrayOutputStream;
                byteArrayOutputStream = byteArrayOutputStream2;
                gZIPOutputStream2 = gZIPOutputStream;
                closeStream(gZIPOutputStream2);
                closeStream(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream2 = gZIPOutputStream;
            closeStream(gZIPOutputStream2);
            closeStream(byteArrayOutputStream);
            throw th;
        }
    }

    static GzipUtil getInstance() {
        return InstanceHolder.instance;
    }

    public static byte[] uncompress(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        Closeable closeable;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream2;
        Closeable closeable2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                } catch (IOException e) {
                    e = e;
                    gZIPInputStream2 = null;
                } catch (Throwable th2) {
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    th = th2;
                    gZIPInputStream2 = null;
                }
            } catch (IOException e2) {
                e = e2;
                gZIPInputStream2 = null;
                byteArrayInputStream = null;
            } catch (Throwable th3) {
                closeable = byteArrayOutputStream;
                th = th3;
                gZIPInputStream2 = null;
            }
            try {
                byte[] bArr2 = new byte[2048];
                while (true) {
                    int i = gZIPInputStream2.read(bArr2);
                    if (i < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        closeStream(gZIPInputStream2);
                        closeStream(byteArrayInputStream);
                        closeStream(byteArrayOutputStream);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                }
            } catch (IOException e3) {
                e = e3;
                try {
                    SDKLog.stack(e);
                    closeStream(gZIPInputStream2);
                    closeStream(byteArrayInputStream);
                    closeStream(byteArrayOutputStream);
                    return null;
                } catch (Throwable th4) {
                    ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream;
                    gZIPInputStream = gZIPInputStream2;
                    th = th4;
                    closeable2 = byteArrayOutputStream3;
                    GZIPInputStream gZIPInputStream3 = gZIPInputStream;
                    th = th;
                    gZIPInputStream2 = gZIPInputStream3;
                    ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                    closeable = closeable2;
                    closeable2 = byteArrayInputStream2;
                    closeStream(gZIPInputStream2);
                    closeStream(closeable2);
                    closeStream(closeable);
                    throw th;
                }
            } catch (Throwable th5) {
                byteArrayOutputStream2 = byteArrayOutputStream;
                th = th5;
                closeable2 = byteArrayInputStream;
                closeable = byteArrayOutputStream2;
                closeStream(gZIPInputStream2);
                closeStream(closeable2);
                closeStream(closeable);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            gZIPInputStream2 = null;
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            gZIPInputStream = null;
            byteArrayInputStream = null;
            GZIPInputStream gZIPInputStream32 = gZIPInputStream;
            th = th;
            gZIPInputStream2 = gZIPInputStream32;
            ByteArrayInputStream byteArrayInputStream22 = byteArrayInputStream;
            closeable = closeable2;
            closeable2 = byteArrayInputStream22;
            closeStream(gZIPInputStream2);
            closeStream(closeable2);
            closeStream(closeable);
            throw th;
        }
    }

    @Override // xyz.adscope.common.v2.encrypt.impl.IBaseEncrypt
    public byte[] decode(byte[] bArr) {
        try {
            return uncompress(bArr);
        } catch (IOException e) {
            SDKLog.stack(e);
            return null;
        }
    }

    @Override // xyz.adscope.common.v2.encrypt.impl.IBaseEncrypt
    public byte[] encode(byte[] bArr) {
        try {
            return compress(bArr);
        } catch (IOException e) {
            SDKLog.stack(e);
            return null;
        }
    }

    private GzipUtil() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }
}
