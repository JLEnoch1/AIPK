package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import com.xiaomi.push.fm;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f19830a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f1106a;

    public interface a {
        void a();
    }

    public static synchronized l a(Context context) {
        l lVar = f19830a;
        if (lVar != null) {
            return lVar;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
        String string = sharedPreferences.getString("uuid", null);
        String string2 = sharedPreferences.getString("token", null);
        String string3 = sharedPreferences.getString("security", null);
        String string4 = sharedPreferences.getString("app_id", null);
        String string5 = sharedPreferences.getString("app_token", null);
        String string6 = sharedPreferences.getString("package_name", null);
        String string7 = sharedPreferences.getString("device_id", null);
        int i = sharedPreferences.getInt("env_type", 1);
        if (!TextUtils.isEmpty(string7) && com.xiaomi.push.i.m576a(string7)) {
            string7 = com.xiaomi.push.i.k(context);
            sharedPreferences.edit().putString("device_id", string7).commit();
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return null;
        }
        String strK = com.xiaomi.push.i.k(context);
        if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strK) && !TextUtils.isEmpty(string7) && !string7.equals(strK)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("read_phone_state permission changes.");
        }
        l lVar2 = new l(string, string2, string3, string4, string5, string6, i);
        f19830a = lVar2;
        return lVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0076 A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085 A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3 A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f3 A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0164 A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a3 A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ad A[Catch: all -> 0x0230, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0043, B:10:0x0059, B:12:0x0065, B:14:0x0076, B:15:0x007b, B:17:0x0085, B:18:0x008a, B:21:0x0092, B:24:0x009b, B:27:0x00a4, B:28:0x00af, B:34:0x00c3, B:36:0x00cc, B:38:0x00f3, B:40:0x00ff, B:41:0x0112, B:43:0x011c, B:45:0x0122, B:46:0x0136, B:48:0x013c, B:49:0x0141, B:51:0x0164, B:52:0x016d, B:54:0x01a3, B:55:0x01a7, B:57:0x01ad, B:59:0x01ba, B:61:0x01d8, B:62:0x01ee, B:65:0x021c, B:31:0x00bb), top: B:71:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized l a(Context context, String str, String str2, String str3) {
        String strSubstring;
        String strB;
        String strA;
        String str4;
        PackageInfo packageInfo;
        int iA;
        String strA2;
        TreeMap treeMap = new TreeMap();
        String strA3 = com.xiaomi.push.i.a(context, false);
        com.xiaomi.channel.commonutils.logger.b.m148a("account register:" + strA3 + " mim:" + com.xiaomi.push.ax.a(context).e());
        treeMap.put("devid", strA3);
        l lVar = f19830a;
        if (lVar != null && !TextUtils.isEmpty(lVar.f1105a)) {
            treeMap.put("uuid", f19830a.f1105a);
            int iLastIndexOf = f19830a.f1105a.lastIndexOf(HXBridgeUtil.SPLIT_MARK);
            if (iLastIndexOf != -1) {
                strSubstring = f19830a.f1105a.substring(iLastIndexOf + 1);
            }
            com.xiaomi.push.ax.a(context).a(treeMap);
            strB = com.xiaomi.push.i.b(context);
            if (!TextUtils.isEmpty(strB)) {
            }
            strA = com.xiaomi.push.i.a(context);
            if (!TextUtils.isEmpty(strA)) {
            }
            if (m770a(context)) {
            }
            String str5 = str2;
            if (m770a(context)) {
            }
            String str6 = str3;
            if (m770a(context)) {
            }
            str4 = str;
            treeMap.put("appid", str5);
            treeMap.put("apptoken", str6);
            packageInfo = context.getPackageManager().getPackageInfo(str4, 16384);
            treeMap.put("appversion", packageInfo == null ? String.valueOf(packageInfo.versionCode) : "0");
            treeMap.put("sdkversion", Integer.toString(30805));
            treeMap.put("packagename", str4);
            treeMap.put(Constants.KEY_MODEL, Build.MODEL);
            treeMap.put("board", Build.BOARD);
            if (!com.xiaomi.push.l.d()) {
            }
            treeMap.put("os", Build.VERSION.RELEASE + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
            iA = com.xiaomi.push.i.a();
            if (iA >= 0) {
            }
            treeMap.put("brand", Build.BRAND + "");
            treeMap.put("ram", com.xiaomi.push.i.m573a());
            treeMap.put("rom", com.xiaomi.push.i.m577b());
            com.xiaomi.push.be beVarA = com.xiaomi.push.bg.a(context, m768a(context), treeMap);
            if (beVarA != null) {
            }
            if (!TextUtils.isEmpty(strA2)) {
            }
            return null;
        }
        strSubstring = null;
        com.xiaomi.push.ax.a(context).a(treeMap);
        strB = com.xiaomi.push.i.b(context);
        if (!TextUtils.isEmpty(strB)) {
            treeMap.put("vdevid", strB);
        }
        strA = com.xiaomi.push.i.a(context);
        if (!TextUtils.isEmpty(strA)) {
            treeMap.put("gaid", strA);
        }
        if (m770a(context)) {
            str2 = "1000271";
        }
        String str52 = str2;
        if (m770a(context)) {
            str3 = "420100086271";
        }
        String str62 = str3;
        if (m770a(context)) {
            str = "com.xiaomi.xmsf";
        }
        str4 = str;
        treeMap.put("appid", str52);
        treeMap.put("apptoken", str62);
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str4, 16384);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            packageInfo = null;
        }
        treeMap.put("appversion", packageInfo == null ? String.valueOf(packageInfo.versionCode) : "0");
        treeMap.put("sdkversion", Integer.toString(30805));
        treeMap.put("packagename", str4);
        treeMap.put(Constants.KEY_MODEL, Build.MODEL);
        treeMap.put("board", Build.BOARD);
        if (!com.xiaomi.push.l.d()) {
            String str7 = "";
            String strF = com.xiaomi.push.i.f(context);
            if (!TextUtils.isEmpty(strF)) {
                str7 = "" + com.xiaomi.push.bm.a(strF);
            }
            String strH = com.xiaomi.push.i.h(context);
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(strH)) {
                str7 = str7 + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
            }
            if (!TextUtils.isEmpty(str7)) {
                treeMap.put(com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_IMEI_MD5, str7);
            }
        }
        treeMap.put("os", Build.VERSION.RELEASE + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
        iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            treeMap.put("space_id", Integer.toString(iA));
        }
        treeMap.put("brand", Build.BRAND + "");
        treeMap.put("ram", com.xiaomi.push.i.m573a());
        treeMap.put("rom", com.xiaomi.push.i.m577b());
        com.xiaomi.push.be beVarA2 = com.xiaomi.push.bg.a(context, m768a(context), treeMap);
        strA2 = beVarA2 != null ? beVarA2.a() : "";
        if (!TextUtils.isEmpty(strA2)) {
            JSONObject jSONObject = new JSONObject(strA2);
            if (jSONObject.getInt("code") == 0) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                String string = jSONObject2.getString("ssecurity");
                String string2 = jSONObject2.getString("token");
                String string3 = jSONObject2.getString("userId");
                if (TextUtils.isEmpty(strSubstring)) {
                    strSubstring = "an" + com.xiaomi.push.bm.a(6);
                }
                l lVar2 = new l(string3 + "@xiaomi.com/" + strSubstring, string2, string, str52, str62, str4, com.xiaomi.push.ab.a());
                a(context, lVar2);
                com.xiaomi.push.i.a(context, jSONObject2.optString("vdevid"));
                f19830a = lVar2;
                return lVar2;
            }
            p.a(context, jSONObject.getInt("code"), jSONObject.optString("description"));
            com.xiaomi.channel.commonutils.logger.b.m148a(strA2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m768a(Context context) {
        StringBuilder sb;
        String str;
        String strA = com.xiaomi.push.service.a.a(context).a();
        if (com.xiaomi.push.ab.b()) {
            sb = new StringBuilder();
            sb.append("http://");
            sb.append(fm.f19488b);
            str = ":9085";
        } else if (com.xiaomi.push.o.China.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://cn.register.xmpush.xiaomi.com";
        } else if (com.xiaomi.push.o.Global.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.Europe.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://fr.register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.Russia.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://ru.register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.India.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://idmb.register.xmpush.global.xiaomi.com";
        } else {
            sb = new StringBuilder();
            sb.append("https://");
            str = com.xiaomi.push.ab.m217a() ? "sandbox.xmpush.xiaomi.com" : "register.xmpush.xiaomi.com";
        }
        sb.append(str);
        sb.append("/pass/v2/register");
        return sb.toString();
    }

    public static void a() {
        a aVar = f1106a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m769a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        f19830a = null;
        a();
    }

    public static void a(Context context, l lVar) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putString("uuid", lVar.f1105a);
        editorEdit.putString("security", lVar.f19829c);
        editorEdit.putString("token", lVar.f19828b);
        editorEdit.putString("app_id", lVar.d);
        editorEdit.putString("package_name", lVar.f);
        editorEdit.putString("app_token", lVar.e);
        editorEdit.putString("device_id", com.xiaomi.push.i.k(context));
        editorEdit.putInt("env_type", lVar.f19827a);
        editorEdit.commit();
        a();
    }

    public static void a(a aVar) {
        f1106a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m770a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
