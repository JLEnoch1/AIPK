package xyz.adscope.common.tool.security;

import com.litepal_n.crud.LitePalSupport;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MD5Util {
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
        } catch (UnsupportedEncodingException e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return "";
        } catch (NoSuchAlgorithmException e2) {
            LogUtil.e(CommonConstants.TAG, "e : " + e2);
            return "";
        } catch (Exception e3) {
            LogUtil.e(CommonConstants.TAG, "e : " + e3);
            return "";
        }
    }
}
