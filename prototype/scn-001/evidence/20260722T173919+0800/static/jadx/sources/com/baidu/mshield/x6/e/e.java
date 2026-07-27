package com.baidu.mshield.x6.e;

import android.content.Context;
import com.baidu.mshield.x6.f.j;
import com.baidu.platform.comapi.map.MapController;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f5673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.mshield.x6.b.c f5674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5675c;
    public int d;

    public e(Context context, int i) {
        this(context, i, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025e A[Catch: all -> 0x0266, TryCatch #3 {, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:10:0x0013, B:12:0x0074, B:14:0x007a, B:28:0x00a5, B:30:0x00ab, B:34:0x00b3, B:36:0x00c5, B:38:0x00d5, B:40:0x00f7, B:42:0x0107, B:46:0x011e, B:48:0x0125, B:50:0x013f, B:52:0x0148, B:54:0x0156, B:56:0x0164, B:58:0x0174, B:60:0x0181, B:62:0x018e, B:64:0x019f, B:66:0x01a9, B:67:0x01b0, B:69:0x01bb, B:73:0x01c6, B:75:0x01d5, B:81:0x01f4, B:88:0x0209, B:91:0x0211, B:96:0x0230, B:98:0x0246, B:100:0x0251, B:102:0x0264, B:101:0x025e, B:86:0x0204, B:80:0x01f1, B:17:0x0081, B:19:0x0087, B:27:0x00a2, B:77:0x01dd, B:21:0x008d, B:23:0x0099, B:83:0x01fc), top: B:117:0x0004, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019f A[Catch: all -> 0x0266, TRY_LEAVE, TryCatch #3 {, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:10:0x0013, B:12:0x0074, B:14:0x007a, B:28:0x00a5, B:30:0x00ab, B:34:0x00b3, B:36:0x00c5, B:38:0x00d5, B:40:0x00f7, B:42:0x0107, B:46:0x011e, B:48:0x0125, B:50:0x013f, B:52:0x0148, B:54:0x0156, B:56:0x0164, B:58:0x0174, B:60:0x0181, B:62:0x018e, B:64:0x019f, B:66:0x01a9, B:67:0x01b0, B:69:0x01bb, B:73:0x01c6, B:75:0x01d5, B:81:0x01f4, B:88:0x0209, B:91:0x0211, B:96:0x0230, B:98:0x0246, B:100:0x0251, B:102:0x0264, B:101:0x025e, B:86:0x0204, B:80:0x01f1, B:17:0x0081, B:19:0x0087, B:27:0x00a2, B:77:0x01dd, B:21:0x008d, B:23:0x0099, B:83:0x01fc), top: B:117:0x0004, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d5 A[Catch: all -> 0x0266, TRY_LEAVE, TryCatch #3 {, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:10:0x0013, B:12:0x0074, B:14:0x007a, B:28:0x00a5, B:30:0x00ab, B:34:0x00b3, B:36:0x00c5, B:38:0x00d5, B:40:0x00f7, B:42:0x0107, B:46:0x011e, B:48:0x0125, B:50:0x013f, B:52:0x0148, B:54:0x0156, B:56:0x0164, B:58:0x0174, B:60:0x0181, B:62:0x018e, B:64:0x019f, B:66:0x01a9, B:67:0x01b0, B:69:0x01bb, B:73:0x01c6, B:75:0x01d5, B:81:0x01f4, B:88:0x0209, B:91:0x0211, B:96:0x0230, B:98:0x0246, B:100:0x0251, B:102:0x0264, B:101:0x025e, B:86:0x0204, B:80:0x01f1, B:17:0x0081, B:19:0x0087, B:27:0x00a2, B:77:0x01dd, B:21:0x008d, B:23:0x0099, B:83:0x01fc), top: B:117:0x0004, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0246 A[Catch: all -> 0x0266, TryCatch #3 {, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:10:0x0013, B:12:0x0074, B:14:0x007a, B:28:0x00a5, B:30:0x00ab, B:34:0x00b3, B:36:0x00c5, B:38:0x00d5, B:40:0x00f7, B:42:0x0107, B:46:0x011e, B:48:0x0125, B:50:0x013f, B:52:0x0148, B:54:0x0156, B:56:0x0164, B:58:0x0174, B:60:0x0181, B:62:0x018e, B:64:0x019f, B:66:0x01a9, B:67:0x01b0, B:69:0x01bb, B:73:0x01c6, B:75:0x01d5, B:81:0x01f4, B:88:0x0209, B:91:0x0211, B:96:0x0230, B:98:0x0246, B:100:0x0251, B:102:0x0264, B:101:0x025e, B:86:0x0204, B:80:0x01f1, B:17:0x0081, B:19:0x0087, B:27:0x00a2, B:77:0x01dd, B:21:0x008d, B:23:0x0099, B:83:0x01fc), top: B:117:0x0004, outer: #4, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.e.e.a():void");
    }

    public e(Context context, int i, int i2) {
        this.f5673a = context;
        this.f5675c = i;
        this.d = i2;
        this.f5674b = new com.baidu.mshield.x6.b.c(context);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:0|2|64|3|(21:5|(1:7)(1:9)|62|10|60|11|26|27|28|29|(1:31)(1:32)|33|34|(1:36)|37|(1:39)|40|41|(1:43)(1:44)|45|(2:47|48)(3:49|50|(3:52|53|68)(2:54|69)))(15:17|27|28|29|(0)(0)|33|34|(0)|37|(0)|40|41|(0)(0)|45|(0)(0))|59|20|21|66|22|26|27|28|29|(0)(0)|33|34|(0)|37|(0)|40|41|(0)(0)|45|(0)(0)|(2:(0)|(1:67))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        com.baidu.mshield.x6.f.f.b(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:28:0x0078, B:33:0x0083, B:37:0x009a, B:40:0x00cd, B:45:0x00f7, B:47:0x0100, B:49:0x0106, B:53:0x0115, B:54:0x0157, B:20:0x0062, B:25:0x0070, B:22:0x0067), top: B:59:0x0062, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106 A[Catch: all -> 0x0185, TRY_LEAVE, TryCatch #0 {all -> 0x0185, blocks: (B:28:0x0078, B:33:0x0083, B:37:0x009a, B:40:0x00cd, B:45:0x00f7, B:47:0x0100, B:49:0x0106, B:53:0x0115, B:54:0x0157, B:20:0x0062, B:25:0x0070, B:22:0x0067), top: B:59:0x0062, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(org.json.JSONObject r14) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.e.e.a(org.json.JSONObject):void");
    }

    public final String a(String str, boolean z) {
        int iOptInt;
        int iOptInt2;
        String strOptString;
        String strOptString2;
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    iOptInt = jSONObjectOptJSONObject.optInt("eid");
                    iOptInt2 = jSONObjectOptJSONObject.optInt("pattern");
                    strOptString = jSONObjectOptJSONObject.optString(MapController.ITEM_LAYER_TAG);
                    strOptString2 = jSONObjectOptJSONObject.optString("value");
                } catch (Throwable th) {
                    com.baidu.mshield.x6.f.f.b(th);
                }
                if (iOptInt2 != 0) {
                    str2 = "";
                    if (iOptInt2 == 2 || iOptInt2 == 3) {
                        String[] strArrSplit = strOptString.split("\\|");
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        str2 = strArrSplit.length == 3 ? strArrSplit[2] : "";
                        if (iOptInt2 == 2) {
                            if (z) {
                                strValueOf = (String) com.baidu.xclient.gdid.a.a(25, strOptString, strOptString2, (Object) null);
                            } else {
                                strValueOf = j.b(str3, str4, str2, strOptString2);
                            }
                        } else if (z) {
                            strValueOf = (String) com.baidu.xclient.gdid.a.a(26, strOptString, strOptString2, (Object) null);
                        } else {
                            strValueOf = j.a(str3, str4, str2, strOptString2);
                        }
                    }
                    jSONObject.put(String.valueOf(iOptInt), str2);
                } else if (z) {
                    strValueOf = (String) com.baidu.xclient.gdid.a.a(24, strOptString, strOptString2, (Object) null);
                } else {
                    strValueOf = String.valueOf(com.baidu.mshield.x6.f.f.c(strOptString));
                }
                str2 = strValueOf;
                jSONObject.put(String.valueOf(iOptInt), str2);
            }
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
        }
        return jSONObject.toString();
    }
}
