package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.g.e;
import com.huawei.hms.framework.network.grs.g.i;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GrsBaseInfo f12224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f12225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f12226c;
    private com.huawei.hms.framework.network.grs.e.c d;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a$a, reason: collision with other inner class name */
    private static class C0481a implements com.huawei.hms.framework.network.grs.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f12227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<String, String> f12228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        IQueryUrlsCallBack f12229c;
        Context d;
        GrsBaseInfo e;
        com.huawei.hms.framework.network.grs.e.a f;

        C0481a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
            this.f12227a = str;
            this.f12228b = map;
            this.f12229c = iQueryUrlsCallBack;
            this.d = context;
            this.e = grsBaseInfo;
            this.f = aVar;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            Map<String, String> map = this.f12228b;
            if (map != null && !map.isEmpty()) {
                this.f12229c.onCallBackSuccess(this.f12228b);
            } else {
                if (this.f12228b != null) {
                    this.f12229c.onCallBackFail(-3);
                    return;
                }
                Logger.i(a.e, "access local config for return a domain.");
                this.f12229c.onCallBackSuccess(com.huawei.hms.framework.network.grs.f.b.a(this.d.getPackageName(), this.e).a(this.d, this.f, this.e, this.f12227a, true));
            }
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(e eVar) {
            Map<String, String> mapA = a.a(eVar.i(), this.f12227a);
            if (mapA.isEmpty()) {
                Map<String, String> map = this.f12228b;
                if (map != null && !map.isEmpty()) {
                    this.f12229c.onCallBackSuccess(this.f12228b);
                    return;
                } else if (this.f12228b != null) {
                    this.f12229c.onCallBackFail(-5);
                    return;
                } else {
                    Logger.i(a.e, "access local config for return a domain.");
                    mapA = com.huawei.hms.framework.network.grs.f.b.a(this.d.getPackageName(), this.e).a(this.d, this.f, this.e, this.f12227a, true);
                }
            }
            this.f12229c.onCallBackSuccess(mapA);
        }
    }

    private static class b implements com.huawei.hms.framework.network.grs.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f12230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f12231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        IQueryUrlCallBack f12232c;
        String d;
        Context e;
        GrsBaseInfo f;
        com.huawei.hms.framework.network.grs.e.a g;

        b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
            this.f12230a = str;
            this.f12231b = str2;
            this.f12232c = iQueryUrlCallBack;
            this.d = str3;
            this.e = context;
            this.f = grsBaseInfo;
            this.g = aVar;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            if (!TextUtils.isEmpty(this.d)) {
                this.f12232c.onCallBackSuccess(this.d);
            } else {
                if (!TextUtils.isEmpty(this.d)) {
                    this.f12232c.onCallBackFail(-3);
                    return;
                }
                Logger.i(a.e, "access local config for return a domain.");
                this.f12232c.onCallBackSuccess(com.huawei.hms.framework.network.grs.f.b.a(this.e.getPackageName(), this.f).a(this.e, this.g, this.f, this.f12230a, this.f12231b, true));
            }
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(e eVar) {
            String strA = a.a(eVar.i(), this.f12230a, this.f12231b);
            if (TextUtils.isEmpty(strA)) {
                if (!TextUtils.isEmpty(this.d)) {
                    this.f12232c.onCallBackSuccess(this.d);
                    return;
                } else if (!TextUtils.isEmpty(this.d)) {
                    this.f12232c.onCallBackFail(-5);
                    return;
                } else {
                    Logger.i(a.e, "access local config for return a domain.");
                    strA = com.huawei.hms.framework.network.grs.f.b.a(this.e.getPackageName(), this.f).a(this.e, this.g, this.f, this.f12230a, this.f12231b, true);
                }
            }
            this.f12232c.onCallBackSuccess(strA);
        }
    }

    public a(GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar, i iVar, com.huawei.hms.framework.network.grs.e.c cVar) {
        this.f12224a = grsBaseInfo;
        this.f12225b = aVar;
        this.f12226c = iVar;
        this.d = cVar;
    }

    public static CountryCodeBean a(Context context, boolean z) {
        return new CountryCodeBean(context, z);
    }

    private String a(String str, String str2, com.huawei.hms.framework.network.grs.e.b bVar, Context context) {
        String strA = this.f12225b.a(this.f12224a, str, str2, bVar, context);
        if (TextUtils.isEmpty(strA)) {
            return com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f12224a).a(context, this.f12225b, this.f12224a, str, str2, false);
        }
        Logger.i(e, "get url from sp is not empty.");
        com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
        return strA;
    }

    public static String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new JSONObject(str).getJSONObject(str2).getString(str3);
        } catch (JSONException e2) {
            Logger.w(e, "Method{getServiceNameUrl} query url from SP occur an JSONException", e2);
            return "";
        }
    }

    public static Map<String, Map<String, String>> a(String str) {
        HashMap map = new HashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.v(e, "isSpExpire jsonValue is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, a(jSONObject.getJSONObject(string)));
            }
            return map;
        } catch (JSONException e2) {
            Logger.w(e, "getServicesUrlsMap occur a JSONException", e2);
            return map;
        }
    }

    private Map<String, String> a(String str, com.huawei.hms.framework.network.grs.e.b bVar, Context context) {
        Map<String, String> mapA = this.f12225b.a(this.f12224a, str, bVar, context);
        if (mapA == null || mapA.isEmpty()) {
            return com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f12224a).a(context, this.f12225b, this.f12224a, str, false);
        }
        Logger.i(e, "get url from sp is not empty.");
        com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
        return mapA;
    }

    public static Map<String, String> a(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.v(e, "isSpExpire jsonValue is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject(str2);
            if (jSONObject == null) {
                Logger.v(e, "getServiceNameUrls jsObject null.");
                return map;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, jSONObject.get(string).toString());
            }
            return map;
        } catch (JSONException e2) {
            Logger.w(e, "Method{getServiceNameUrls} query url from SP occur an JSONException", e2);
            return map;
        }
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        HashMap map = new HashMap(16);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, jSONObject.get(string).toString());
            }
            return map;
        } catch (JSONException e2) {
            Logger.w(e, "getServiceUrls occur a JSONException", e2);
            return map;
        }
    }

    private void a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        this.f12226c.a(new com.huawei.hms.framework.network.grs.g.l.c(this.f12224a, context), new C0481a(str, map, iQueryUrlsCallBack, context, this.f12224a, this.f12225b), str, this.d);
    }

    public String a(Context context, String str) {
        e eVarA = this.f12226c.a(new com.huawei.hms.framework.network.grs.g.l.c(this.f12224a, context), str, this.d);
        return eVarA == null ? "" : eVarA.i();
    }

    public String a(String str, String str2, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        String strA = a(str, str2, bVar, context);
        if (bVar.a() && !TextUtils.isEmpty(strA)) {
            Logger.v(e, "get unexpired cache localUrl{%s}", strA);
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
            return strA;
        }
        String strA2 = a(a(context, str), str, str2);
        if (!TextUtils.isEmpty(strA2)) {
            Logger.i(e, "get url is from remote server");
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
            return strA2;
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        Logger.i(e, "access local config for return a domain.");
        return com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f12224a).a(context, this.f12225b, this.f12224a, str, str2, true);
    }

    public Map<String, String> a(String str, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> mapA = a(str, bVar, context);
        if (bVar.a() && mapA != null && !mapA.isEmpty()) {
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
            return mapA;
        }
        Map<String, String> mapA2 = a(a(context, str), str);
        if (!mapA2.isEmpty()) {
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
            return mapA2;
        }
        if (mapA == null || !mapA.isEmpty()) {
            return mapA;
        }
        Logger.i(e, "access local config for return a domain.");
        return com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f12224a).a(context, this.f12225b, this.f12224a, str, true);
    }

    public void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> mapA = a(str, bVar, context);
        if (!bVar.a()) {
            a(str, mapA, iQueryUrlsCallBack, context);
        } else if (mapA == null || mapA.isEmpty()) {
            iQueryUrlsCallBack.onCallBackFail(-5);
        } else {
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
            iQueryUrlsCallBack.onCallBackSuccess(mapA);
        }
    }

    public void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        String strA = a(str, str2, bVar, context);
        if (!bVar.a()) {
            this.f12226c.a(new com.huawei.hms.framework.network.grs.g.l.c(this.f12224a, context), new b(str, str2, iQueryUrlCallBack, strA, context, this.f12224a, this.f12225b), str, this.d);
        } else if (TextUtils.isEmpty(strA)) {
            iQueryUrlCallBack.onCallBackFail(-5);
        } else {
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f12224a);
            iQueryUrlCallBack.onCallBackSuccess(strA);
        }
    }
}
