package com.baidu.liantian.g;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.liantian.ac.F;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static String a(Context context, String str, String str2, boolean z, boolean z2) throws Throwable {
        return b(context, str, str2, z, z2);
    }

    private static String b(Context context, String str, String str2, boolean z, boolean z2) throws Throwable {
        byte[] bytes;
        String[] strArrG = e.g(context);
        String str3 = strArrG[0];
        String str4 = strArrG[1];
        if ("com.baidu.input_huawei".equals(context.getPackageName()) && !new com.baidu.liantian.e(context).A()) {
            throw new NetworkErrorException("conn is blocked");
        }
        String strValueOf = String.valueOf(new Date().getTime() / 1000);
        String strA = q.a(str3 + strValueOf + str4);
        byte[] bArrA = com.baidu.liantian.core.h.a();
        new String(bArrA);
        com.baidu.liantian.b.a();
        String strA2 = "";
        if (TextUtils.isEmpty(str2)) {
            bytes = "".getBytes();
        } else {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str2.getBytes());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            l.a(byteArrayInputStream, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byteArrayInputStream.close();
            int length = byteArray.length;
            com.baidu.liantian.b.a();
            bytes = F.getInstance().ae(byteArray, bArrA);
        }
        int length2 = bytes.length;
        new String(bytes);
        com.baidu.liantian.b.a();
        byte[] bytes2 = q.a(h.b(context)).getBytes();
        com.baidu.liantian.b.a();
        byte[] bArrRe = F.getInstance().re(bArrA, bytes2);
        int length3 = bArrRe.length;
        com.baidu.liantian.b.a();
        String strEncodeToString = Base64.encodeToString(bArrRe, 0);
        com.baidu.liantian.b.a();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/150/");
        sb.append(str3);
        sb.append(HXBridgeUtil.SPLIT_MARK);
        sb.append(strValueOf);
        sb.append(HXBridgeUtil.SPLIT_MARK);
        sb.append(strA);
        if (!TextUtils.isEmpty(strEncodeToString)) {
            sb.append("?skey=");
            sb.append(URLEncoder.encode(strEncodeToString, "utf-8"));
        }
        com.baidu.liantian.b.a();
        try {
            strA2 = new o(context).a(sb.toString(), bytes);
        } catch (Throwable unused) {
            e.a();
        }
        com.baidu.liantian.b.a();
        if (z && TextUtils.isEmpty(strA2)) {
            try {
                com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = eVar.f3934a.getLong("pu_cl_fd", 0L);
                if (jCurrentTimeMillis2 == 0) {
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    eVar.g();
                }
                if (jCurrentTimeMillis - jCurrentTimeMillis2 > 86400000) {
                    HashMap map = new HashMap();
                    if (e.e(context)) {
                        map.put("0", Integer.valueOf(eVar.i() + 1));
                        map.put("1", Integer.valueOf(eVar.j()));
                    } else {
                        map.put("0", Integer.valueOf(eVar.i()));
                        map.put("1", Integer.valueOf(eVar.j() + 1));
                    }
                    eVar.f3936c.putInt("mo_fa_pu_cl", 0);
                    eVar.f3936c.commit();
                    eVar.f3936c.putInt("wi_fa_pu_cl", 0);
                    eVar.f3936c.commit();
                    eVar.g();
                    e.a(context, "1003112", map);
                } else if (e.e(context)) {
                    eVar.a(eVar.i() + 1);
                } else {
                    eVar.b(eVar.j() + 1);
                }
            } catch (Throwable unused2) {
                e.a();
            }
            throw new NetworkErrorException("response is empty");
        }
        if (!z2) {
            return strA2;
        }
        JSONObject jSONObject = new JSONObject(strA2);
        String strOptString = jSONObject.optString("skey");
        com.baidu.liantian.b.a();
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        int length4 = bArrDecode.length;
        com.baidu.liantian.b.a();
        byte[] bArrRd = F.getInstance().rd(bArrDecode, bytes2);
        if (bArrRd != null) {
            new StringBuilder().append(bArrRd.length);
        }
        com.baidu.liantian.b.a();
        String strOptString2 = jSONObject.optString("response");
        jSONObject.optString("request_id");
        com.baidu.liantian.b.a();
        com.baidu.liantian.b.a();
        byte[] bArrDecode2 = Base64.decode(strOptString2, 0);
        if (bArrDecode2 != null) {
            new StringBuilder().append(bArrDecode2.length);
        }
        com.baidu.liantian.b.a();
        byte[] bArrAd = F.getInstance().ad(bArrDecode2, bArrRd);
        if (bArrDecode2 == null || bArrDecode2.length <= 0 || !(bArrAd == null || bArrAd.length == 0)) {
            return new String(bArrAd);
        }
        e.h(context);
        throw new NetworkErrorException("aes is fail");
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr3[i] = (byte) i;
        }
        if (bArr2 == null || bArr2.length == 0) {
            bArr3 = null;
        } else {
            int length = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < 256; i3++) {
                int i4 = bArr2[length] & 255;
                byte b2 = bArr3[i3];
                i2 = (i4 + (b2 & 255) + i2) & 255;
                bArr3[i3] = bArr3[i2];
                bArr3[i2] = b2;
                length = (length + 1) % bArr2.length;
            }
        }
        byte[] bArr4 = new byte[bArr.length];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < bArr.length; i7++) {
            i5 = (i5 + 1) & 255;
            byte b3 = bArr3[i5];
            i6 = ((b3 & 255) + i6) & 255;
            bArr3[i5] = bArr3[i6];
            bArr3[i6] = b3;
            int i8 = ((bArr3[i5] & 255) + (b3 & 255)) & 255;
            byte b4 = (byte) (bArr3[i8] ^ bArr[i7]);
            bArr4[i7] = b4;
            bArr4[i7] = (byte) (b4 ^ 42);
        }
        return bArr4;
    }
}
