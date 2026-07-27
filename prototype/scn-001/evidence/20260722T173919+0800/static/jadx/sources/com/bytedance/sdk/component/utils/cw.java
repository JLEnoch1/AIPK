package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static HashMap<String, ArrayList<String>> j = new HashMap<>();

    public static ArrayList<String> j(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (j.get(str) != null) {
                return j.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : xt(context, packageName)) {
                    String strJ = "error!";
                    if (LitePalSupport.MD5.equals(str)) {
                        strJ = j(signature, LitePalSupport.MD5);
                    } else if ("SHA1".equals(str)) {
                        strJ = j(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strJ = j(signature, "SHA256");
                    }
                    arrayList.add(strJ);
                }
            } catch (Exception e) {
                vl.cw(e.toString());
            }
            j.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] xt(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e) {
            vl.cw(e.toString());
            return null;
        }
    }

    public static String j(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayListJ = j(context, "SHA1");
        if (arrayListJ != null && arrayListJ.size() != 0) {
            for (int i = 0; i < arrayListJ.size(); i++) {
                sb.append(arrayListJ.get(i));
                if (i < arrayListJ.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        return sb.toString();
    }

    private static String j(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(Constants.COLON_SEPARATOR);
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            vl.cw(e.toString());
            return "error!";
        }
    }
}
