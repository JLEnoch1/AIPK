package com.bytedance.sdk.openadsdk.core.p.j;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static String j(byte[] bArr, int i) {
        StringBuilder sb = new StringBuilder(".");
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            if (i2 > 0 && i2 % i == 0 && i2 != bArr.length - 1) {
                sb.append("/.");
            }
        }
        return sb.toString();
    }

    public static byte[] j(String str) {
        String strReplaceAll = str.replaceAll(HXBridgeUtil.SPLIT_MARK, "").replaceAll("\\.", "");
        int length = strReplaceAll.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(strReplaceAll.charAt(i), 16) << 4) + Character.digit(strReplaceAll.charAt(i + 1), 16));
        }
        return bArr;
    }
}
