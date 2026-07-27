package com.bytedance.j.xt.ae;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.embedapplog.util.TTEncryptUtils;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.oq;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static boolean j = false;
    private static cw xt;

    public enum j {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        final int r;

        j(int i) {
            this.r = i;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.j.xt.ae.xt$xt, reason: collision with other inner class name */
    public enum EnumC0221xt {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        final int ae;

        EnumC0221xt(int i) {
            this.ae = i;
        }
    }

    private static m cw(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new m(203);
        }
        String str = new String(bArr, Charset.forName("utf-8"));
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.length() > 0 ? new m(0, jSONObject) : new m(204, str);
        } catch (JSONException unused) {
            return new m(204, str);
        }
    }

    public static m j(long j2, String str, byte[] bArr, j jVar, String str2, boolean z) throws IOException {
        String str3;
        if (str == null) {
            return new m(201);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (j.GZIP == jVar && length > 128) {
            bArr = xt(bArr);
            str3 = "gzip";
        } else if (j.DEFLATER != jVar || length <= 128) {
            str3 = null;
        } else {
            bArr = j(bArr);
            str3 = "deflate";
        }
        String str4 = str3;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            return new m(202);
        }
        if (!z) {
            return j(str, bArr2, str2, str4, "POST", true, false);
        }
        byte[] bArrA = TTEncryptUtils.a(bArr2, bArr2.length);
        if (bArrA != null) {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str + "?";
                }
            } else if (!str.endsWith("&")) {
                str = str + "&";
            }
            str = str + "encrypt=true";
            str2 = "application/octet-stream;tt-data=a";
            bArr2 = bArrA;
        }
        return j(str, bArr2, str2, str4, "POST", true, true);
    }

    public static boolean j() {
        return true;
    }

    public static boolean xt() {
        return true;
    }

    private static byte[] xt(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                oq.xt(th);
                gZIPOutputStream.close();
                return null;
            } catch (Throwable th2) {
                gZIPOutputStream.close();
                throw th2;
            }
        }
    }

    public static String xt(Map map) {
        return tl.up().cw();
    }

    private static byte[] j(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[Catch: all -> 0x004d, TryCatch #9 {all -> 0x004d, blocks: (B:12:0x0029, B:14:0x002f, B:15:0x0033, B:17:0x0039, B:19:0x0041, B:23:0x0056, B:26:0x0061, B:28:0x0068, B:29:0x006d, B:31:0x0074, B:33:0x0079, B:37:0x008b, B:42:0x0093, B:43:0x0096, B:44:0x0097, B:46:0x009f, B:64:0x00d5, B:68:0x00f1, B:69:0x00f8, B:24:0x005b), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[Catch: all -> 0x004d, TryCatch #9 {all -> 0x004d, blocks: (B:12:0x0029, B:14:0x002f, B:15:0x0033, B:17:0x0039, B:19:0x0041, B:23:0x0056, B:26:0x0061, B:28:0x0068, B:29:0x006d, B:31:0x0074, B:33:0x0079, B:37:0x008b, B:42:0x0093, B:43:0x0096, B:44:0x0097, B:46:0x009f, B:64:0x00d5, B:68:0x00f1, B:69:0x00f8, B:24:0x005b), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[Catch: all -> 0x004d, TryCatch #9 {all -> 0x004d, blocks: (B:12:0x0029, B:14:0x002f, B:15:0x0033, B:17:0x0039, B:19:0x0041, B:23:0x0056, B:26:0x0061, B:28:0x0068, B:29:0x006d, B:31:0x0074, B:33:0x0079, B:37:0x008b, B:42:0x0093, B:43:0x0096, B:44:0x0097, B:46:0x009f, B:64:0x00d5, B:68:0x00f1, B:69:0x00f8, B:24:0x005b), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[Catch: all -> 0x004d, TryCatch #9 {all -> 0x004d, blocks: (B:12:0x0029, B:14:0x002f, B:15:0x0033, B:17:0x0039, B:19:0x0041, B:23:0x0056, B:26:0x0061, B:28:0x0068, B:29:0x006d, B:31:0x0074, B:33:0x0079, B:37:0x008b, B:42:0x0093, B:43:0x0096, B:44:0x0097, B:46:0x009f, B:64:0x00d5, B:68:0x00f1, B:69:0x00f8, B:24:0x005b), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074 A[Catch: all -> 0x004d, TryCatch #9 {all -> 0x004d, blocks: (B:12:0x0029, B:14:0x002f, B:15:0x0033, B:17:0x0039, B:19:0x0041, B:23:0x0056, B:26:0x0061, B:28:0x0068, B:29:0x006d, B:31:0x0074, B:33:0x0079, B:37:0x008b, B:42:0x0093, B:43:0x0096, B:44:0x0097, B:46:0x009f, B:64:0x00d5, B:68:0x00f1, B:69:0x00f8, B:24:0x005b), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f1 A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #9 {all -> 0x004d, blocks: (B:12:0x0029, B:14:0x002f, B:15:0x0033, B:17:0x0039, B:19:0x0041, B:23:0x0056, B:26:0x0061, B:28:0x0068, B:29:0x006d, B:31:0x0074, B:33:0x0079, B:37:0x008b, B:42:0x0093, B:43:0x0096, B:44:0x0097, B:46:0x009f, B:64:0x00d5, B:68:0x00f1, B:69:0x00f8, B:24:0x005b), top: B:103:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.bytedance.j.xt.ae.m j(java.lang.String r5, byte[] r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.j.xt.ae.xt.j(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, boolean, boolean):com.bytedance.j.xt.ae.m");
    }

    public static m j(String str, String str2) {
        return j(str, str2, j());
    }

    public static String j(Map map) {
        return tl.up().xt();
    }

    public static m j(up upVar) {
        if (upVar == null) {
            return new m(201);
        }
        try {
            return j(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE, upVar.j(), upVar.cw(), j.GZIP, "application/json; charset=utf-8", upVar.xt());
        } catch (Throwable th) {
            oq.xt(th);
            return new m(207, th);
        }
    }

    public static m j(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return j(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE, str, str2.getBytes(), j.GZIP, "application/json; charset=utf-8", z);
            }
            return new m(201);
        } catch (Throwable th) {
            oq.xt(th);
            return new m(207, th);
        }
    }

    private static byte[] j(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    com.bytedance.j.xt.tl.m.j(byteArrayOutputStream);
                }
            }
        }
    }
}
