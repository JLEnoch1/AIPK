package xyz.adscope.amps.tool;

import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.common.tool.LogUtil;
import xyz.adscope.common.tool.security.AesUtil;
import xyz.adscope.common.tool.security.GzipUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSSecurityUtil {
    public static String compressEncrypt(String str) {
        try {
            return Base64.encodeToString(AesUtil.encryptByte(GzipUtil.compress(str.getBytes())), 2);
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + e);
            return "";
        }
    }

    public static String decryptUncompress(String str) {
        try {
            return new String(GzipUtil.uncompress(AesUtil.decryptByte(Base64.decode(str, 2))));
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + e);
            return "";
        }
    }

    public static String processCompressEncrypt(String str, String str2) {
        byte[] bytes;
        try {
            bytes = str.getBytes();
            String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length != 2) {
                return str;
            }
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i != -1 && i == 101) {
                bytes = GzipUtil.compress(bytes);
            }
            if (i2 != -1 && i2 == 1001) {
                bytes = AesUtil.encryptByte(bytes);
            }
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + e);
            bytes = null;
        }
        return Base64.encodeToString(bytes, 2);
    }

    public static String processUnCompressAndDecrypt(String str, String str2) {
        byte[] bArrDecode;
        try {
            bArrDecode = Base64.decode(str, 2);
            String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length != 2) {
                return str;
            }
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i2 != -1 && i2 == 1001) {
                bArrDecode = AesUtil.decryptByte(bArrDecode);
            }
            if (i != -1 && i == 101) {
                bArrDecode = GzipUtil.uncompress(bArrDecode);
            }
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + e);
            bArrDecode = null;
        }
        return new String(bArrDecode);
    }
}
