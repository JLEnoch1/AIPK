package xyz.adscope.amps.tool.util;

import com.litepal_n.crud.LitePalSupport;
import java.security.MessageDigest;
import java.util.UUID;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSStringUtil {
    public static String createRequestId() {
        String string = UUID.randomUUID().toString();
        try {
            return md5(string);
        } catch (Exception e) {
            e.printStackTrace();
            return string;
        }
    }

    public static String md5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + e);
            return "";
        }
    }
}
