package com.baidu.liantian.g;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.android.common.util.DeviceId;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] a(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        int length = lowerCase.length() / 2;
        char[] charArray = lowerCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (((byte) "0123456789abcdef".indexOf(charArray[i2 + 1])) | (((byte) "0123456789abcdef".indexOf(charArray[i2])) << 4));
        }
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0108 A[Catch: all -> 0x0157, TRY_ENTER, TryCatch #2 {all -> 0x0157, blocks: (B:12:0x0029, B:14:0x0030, B:16:0x0036, B:18:0x003c, B:43:0x008b, B:45:0x0091, B:47:0x00ba, B:49:0x00cd, B:51:0x00d3, B:55:0x00ea, B:60:0x00f8, B:63:0x0108, B:65:0x013b, B:64:0x011c, B:52:0x00e0, B:54:0x00e6, B:56:0x00ec, B:58:0x00f2, B:46:0x00ac, B:21:0x0045, B:25:0x004f, B:27:0x0055, B:28:0x0060, B:30:0x0066, B:31:0x0069, B:33:0x006f, B:34:0x0072, B:36:0x0078, B:38:0x007e, B:40:0x0084, B:11:0x0025), top: B:75:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c A[Catch: all -> 0x0157, TryCatch #2 {all -> 0x0157, blocks: (B:12:0x0029, B:14:0x0030, B:16:0x0036, B:18:0x003c, B:43:0x008b, B:45:0x0091, B:47:0x00ba, B:49:0x00cd, B:51:0x00d3, B:55:0x00ea, B:60:0x00f8, B:63:0x0108, B:65:0x013b, B:64:0x011c, B:52:0x00e0, B:54:0x00e6, B:56:0x00ec, B:58:0x00f2, B:46:0x00ac, B:21:0x0045, B:25:0x004f, B:27:0x0055, B:28:0x0060, B:30:0x0066, B:31:0x0069, B:33:0x006f, B:34:0x0072, B:36:0x0078, B:38:0x007e, B:40:0x0084, B:11:0x0025), top: B:75:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(Context context) {
        String cuid;
        String string;
        String strE;
        String strB;
        byte b2;
        String str;
        int i;
        long jA;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(32);
        try {
            string = h.f(context);
            try {
                strE = h.e(context);
                try {
                    cuid = DeviceId.getCUID(context);
                    try {
                        strB = com.baidu.liantian.j.a.a().b();
                    } catch (Throwable unused) {
                        try {
                            e.a();
                            strB = "";
                        } catch (Throwable unused2) {
                            e.a();
                        }
                    }
                } catch (Throwable unused3) {
                    cuid = "";
                }
            } catch (Throwable unused4) {
                cuid = "";
                strE = cuid;
            }
        } catch (Throwable unused5) {
            cuid = "";
            string = cuid;
            strE = string;
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(strE) || TextUtils.isEmpty(cuid) || TextUtils.isEmpty(strB)) {
            b2 = TextUtils.isEmpty(strE) ? (byte) 17 : (byte) 1;
            if (TextUtils.isEmpty(string)) {
                string = UUID.randomUUID().toString();
                b2 = (byte) (b2 + 32);
            }
            if (TextUtils.isEmpty(cuid)) {
                b2 = (byte) (b2 + 4);
            }
            if (TextUtils.isEmpty(strB)) {
                b2 = (byte) (b2 + 8);
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(strE) && TextUtils.isEmpty(cuid) && TextUtils.isEmpty(strB)) {
                b2 = 1;
            }
        } else {
            b2 = 61;
        }
        if (Build.VERSION.SDK_INT < 23) {
            str = string + strE + UUID.randomUUID().toString();
        } else {
            str = "baidu.liantian" + string;
        }
        byte[] bArrA = a(h.a(str.getBytes(), false));
        if (TextUtils.isEmpty(strE) && TextUtils.isEmpty(cuid)) {
            jA = f.a(UUID.randomUUID().toString());
        } else if (!TextUtils.isEmpty(strE)) {
            jA = f.a(strE);
        } else if (!TextUtils.isEmpty(cuid)) {
            jA = f.a(cuid);
        } else {
            i = 0;
            byte[] bArrA2 = a(i);
            byte[] bArr = new byte[9];
            if (!TextUtils.isEmpty(strB)) {
                System.arraycopy(a(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "")), 0, bArr, 0, 9);
            } else {
                System.arraycopy(a(c.a(strB.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""))), 0, bArr, 0, 8);
                bArr[8] = (byte) new Random().nextInt(127);
            }
            byteBufferAllocate.put(bArrA);
            byteBufferAllocate.put(bArrA2);
            byteBufferAllocate.put(bArr);
            byteBufferAllocate.put(new byte[]{0, 3});
            byteBufferAllocate.put(new byte[]{b2});
            return byteBufferAllocate.array();
        }
        i = (int) jA;
        byte[] bArrA22 = a(i);
        byte[] bArr2 = new byte[9];
        if (!TextUtils.isEmpty(strB)) {
        }
        byteBufferAllocate.put(bArrA);
        byteBufferAllocate.put(bArrA22);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put(new byte[]{0, 3});
        byteBufferAllocate.put(new byte[]{b2});
        return byteBufferAllocate.array();
    }
}
