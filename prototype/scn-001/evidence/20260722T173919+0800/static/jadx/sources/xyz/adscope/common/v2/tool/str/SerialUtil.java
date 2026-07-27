package xyz.adscope.common.v2.tool.str;

import android.text.TextUtils;
import java.util.UUID;
import java.util.zip.CRC32;
import xyz.adscope.common.v2.encrypt.impl.MD5Util;

/* JADX INFO: loaded from: classes6.dex */
public final class SerialUtil {
    public static String generateAdRequestSessionID() {
        return generateUUIDMd5();
    }

    public static int generateCRCHex(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        byte[] bytes = str.getBytes();
        CRC32 crc32 = new CRC32();
        crc32.update(bytes);
        return ((int) (crc32.getValue() % 100)) + 1;
    }

    public static String generateReportEventID() {
        return generateUUIDMd5();
    }

    public static String generateStartSerialID() {
        return generateUUIDMd5();
    }

    private static String generateUUIDMd5() {
        String string = UUID.randomUUID().toString();
        String strMd5 = MD5Util.md5(string);
        return TextUtils.isEmpty(strMd5) ? string : strMd5;
    }
}
