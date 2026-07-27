package com.baidu.liantian.g;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(android.content.Context r11) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.g.v.a(android.content.Context):byte[]");
    }
}
