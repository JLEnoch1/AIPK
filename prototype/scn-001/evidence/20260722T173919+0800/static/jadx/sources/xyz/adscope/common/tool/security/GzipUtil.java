package xyz.adscope.common.tool.security;

import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class GzipUtil {
    public static byte[] compress(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    public static String compressByteToString(String str) throws Throwable {
        ?? gZIPOutputStream;
        byte[] byteArray = null;
        ?? r0 = 0;
        if (str == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = byteArray;
                }
            } catch (IOException e) {
                e = e;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            gZIPOutputStream.write(str.getBytes("ISO-8859-1"));
            gZIPOutputStream.close();
        } catch (IOException e3) {
            e = e3;
            r0 = gZIPOutputStream;
            e.printStackTrace();
            if (r0 != 0) {
                r0.close();
            }
            byteArray = byteArrayOutputStream.toByteArray();
            return new String(byteArray, StandardCharsets.ISO_8859_1);
        } catch (Throwable th2) {
            th = th2;
            if (gZIPOutputStream != 0) {
                try {
                    gZIPOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        return new String(byteArray, StandardCharsets.ISO_8859_1);
    }

    public static String compressForGzip(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return Base64.encodeToString(byteArray, 2);
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return "";
        }
    }

    public static String decompressForGzip(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr, 0, 1024);
                if (i <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toString();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public static byte[] uncompress(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            byte[] bArr2 = new byte[2048];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:47:0x005b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String uncompressByteToString(java.lang.String r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            byte[] r7 = r7.getBytes(r2)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            java.util.zip.GZIPInputStream r7 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L5f
        L1d:
            int r4 = r7.read(r3)     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L5f
            r5 = -1
            if (r4 == r5) goto L29
            r5 = 0
            r1.write(r3, r5, r4)     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L5f
            goto L1d
        L29:
            java.lang.String r3 = "ISO-8859-1"
            java.lang.String r0 = r1.toString(r3)     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L5f
            r7.close()     // Catch: java.io.IOException -> L32
        L32:
            r2.close()     // Catch: java.io.IOException -> L5b
            goto L5b
        L36:
            r3 = move-exception
            goto L45
        L38:
            r7 = move-exception
            goto L63
        L3a:
            r7 = move-exception
            r3 = r7
            r7 = r0
            goto L45
        L3e:
            r7 = move-exception
            r2 = r0
            goto L63
        L41:
            r7 = move-exception
            r3 = r7
            r7 = r0
            r2 = r7
        L45:
            java.lang.String r4 = "common_log"
            java.lang.String r5 = "解压失败,eventCode:{},errorCode:{} : 2200 : 22001"
            xyz.adscope.common.tool.LogUtil.e(r4, r5)     // Catch: java.lang.Throwable -> L5f
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L56
            r7.close()     // Catch: java.io.IOException -> L55
            goto L56
        L55:
        L56:
            if (r2 == 0) goto L5b
            r2.close()     // Catch: java.io.IOException -> L5b
        L5b:
            r1.close()     // Catch: java.io.IOException -> L5e
        L5e:
            return r0
        L5f:
            r0 = move-exception
            r6 = r0
            r0 = r7
            r7 = r6
        L63:
            if (r0 == 0) goto L6a
            r0.close()     // Catch: java.io.IOException -> L69
            goto L6a
        L69:
        L6a:
            if (r2 == 0) goto L6f
            r2.close()     // Catch: java.io.IOException -> L6f
        L6f:
            r1.close()     // Catch: java.io.IOException -> L72
        L72:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.common.tool.security.GzipUtil.uncompressByteToString(java.lang.String):java.lang.String");
    }
}
