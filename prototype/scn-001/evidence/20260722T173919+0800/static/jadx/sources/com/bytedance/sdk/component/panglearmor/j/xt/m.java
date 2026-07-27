package com.bytedance.sdk.component.panglearmor.j.xt;

import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    @DungeonFlag
    private static String j(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(Constants.COLON_SEPARATOR);
            }
            return sb.substring(0, sb.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private static JSONObject xt(List<j> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        for (j jVar : list) {
            if (jVar != null) {
                arrayList.add(j(jVar.xt()));
                arrayList2.add(String.valueOf(jVar.j()));
            }
        }
        j(jSONObject, "sign", arrayList, false);
        j(jSONObject, "subject", arrayList2, false);
        return jSONObject;
    }

    public static void j(JSONObject jSONObject, String str, List<String> list, boolean z) {
        if (jSONObject == null || list == null || list.isEmpty()) {
            return;
        }
        if (z) {
            try {
                jSONObject.put(str + "Size", list.size());
            } catch (JSONException unused) {
                return;
            }
        }
        jSONObject.put(str, up.j(list));
    }

    private static JSONObject j(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : list) {
            if (str.endsWith(".png")) {
                arrayList2.add(str.substring(0, str.lastIndexOf(".png")));
            } else if (str.endsWith(".xml")) {
                arrayList.add(str.substring(0, str.lastIndexOf(".xml")));
            } else {
                arrayList3.add(str);
            }
        }
        j(jSONObject, "xml", arrayList, true);
        j(jSONObject, "png", arrayList2, true);
        j(jSONObject, "other", arrayList3, true);
        return jSONObject;
    }

    public static long j(long j, InputStream inputStream) throws IOException {
        if (j != -1) {
            return j;
        }
        byte[] bArr = new byte[8192];
        long j2 = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j2;
            }
            j2 += (long) i;
        }
    }

    private static void j(File file, List<j> list) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                xt xtVarJ = cw.j(randomAccessFile, 0L, randomAccessFile.length());
                list.addAll(com.bytedance.sdk.component.panglearmor.j.j.xt.j.j.j.j(xtVarJ, com.bytedance.sdk.component.panglearmor.j.j.j.j.j(xtVarJ)));
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|130|3|(8:146|4|(8:140|7|(11:9|(3:142|11|(1:153))|15|16|(7:144|18|(2:154|20)|21|91|159|158)(1:22)|23|(2:28|(3:157|33|(2:51|(6:56|(2:62|(3:67|(0)(3:138|77|(3:79|(4:82|(5:84|85|134|86|163)(2:88|162)|89|80)|161))|158)(1:66))(1:60)|61|91|159|158)(1:55))(2:37|(2:43|(2:48|(1:50))(1:47))))(4:151|32|160|158))(2:155|27)|21|91|159|158)(1:152)|90|91|159|158|5)|150|94|136|95|96)|(11:148|97|(1:99)|100|(1:102)|103|(1:107)|108|(1:112)|113|(1:115))|132|116|124|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0277 A[EXC_TOP_SPLITTER, PHI: r8 r10
      0x0277: PHI (r8v2 org.json.JSONObject) = (r8v4 org.json.JSONObject), (r8v9 org.json.JSONObject), (r8v9 org.json.JSONObject) binds: [B:122:0x0283, B:114:0x0270, B:115:0x0272] A[DONT_GENERATE, DONT_INLINE]
      0x0277: PHI (r10v1 java.util.zip.ZipFile) = (r10v2 java.util.zip.ZipFile), (r10v3 java.util.zip.ZipFile), (r10v3 java.util.zip.ZipFile) binds: [B:122:0x0283, B:114:0x0270, B:115:0x0272] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @com.bytedance.component.sdk.annotation.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject j(java.io.File r23) {
        /*
            Method dump skipped, instruction units count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.panglearmor.j.xt.m.j(java.io.File):org.json.JSONObject");
    }
}
