package com.efs.sdk.base.core.config;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.core.a.a;
import com.efs.sdk.base.core.util.c;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f8241a = new ConcurrentHashMap();

    final void a(String str, Object obj) {
        if (obj != null) {
            this.f8241a.put(str, obj);
        }
    }

    final Object b(String str, Object obj) {
        Object obj2 = this.f8241a.get(str);
        return (obj2 != null || this.f8241a.containsKey(str)) ? obj2 : obj;
    }

    public Map<String, Object> getGlobalInfoMap() {
        HashMap map = new HashMap(this.f8241a);
        a.a();
        map.put("ctime", Long.valueOf(a.b() / 1000));
        a.a();
        map.put("w_tm", Long.valueOf(a.b() / 1000));
        return map;
    }

    public List<AbsSection> getGlobalSectionList(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection kVSectionPut = kVSection.put("type", str).put("appid", this.f8241a.get("appid")).put("wid", this.f8241a.get("wid")).put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, this.f8241a.get(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)).put("pkg", this.f8241a.get("pkg")).put("ver", this.f8241a.get("ver")).put("vcode", this.f8241a.get("vcode")).put("ps", this.f8241a.get("ps")).put("stime", this.f8241a.get("stime"));
        a.a();
        KVSection kVSectionPut2 = kVSectionPut.put("ctime", Long.valueOf(a.b() / 1000));
        a.a();
        kVSectionPut2.put("w_tm", Long.valueOf(a.b() / 1000)).put(HiAnalyticsConstant.BI_KEY_SDK_VER, this.f8241a.get(HiAnalyticsConstant.BI_KEY_SDK_VER));
        String strValueOf = String.valueOf(b("uid", ""));
        if (!TextUtils.isEmpty(strValueOf)) {
            kVSection.put("uid", strValueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put("lang", this.f8241a.get("lang")).put("brand", this.f8241a.get("brand")).put(Constants.KEY_MODEL, this.f8241a.get(Constants.KEY_MODEL)).put("build_model", this.f8241a.get("build_model")).put("rom", this.f8241a.get("rom")).put("sdk", this.f8241a.get("sdk")).put("dsp_h", this.f8241a.get("dsp_h")).put("dsp_w", this.f8241a.get("dsp_w")).put("tzone", this.f8241a.get("tzone")).put("net", this.f8241a.get("net")).put("fr", this.f8241a.get("fr"));
        try {
            if (this.f8241a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f8241a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f8241a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f8241a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f8241a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f8241a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }

    public String getUUID(Context context) {
        String strValueOf = String.valueOf(b("wid", ""));
        if (!TextUtils.isEmpty(strValueOf)) {
            return strValueOf;
        }
        String strA = c.a(context);
        a("wid", strA);
        return strA;
    }
}
