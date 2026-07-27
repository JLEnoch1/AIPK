package com.bytedance.msdk.ae.j;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.msdk.j.j.r;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static volatile xt j;
    private Map<String, com.bytedance.msdk.core.oq.j> cw = new ConcurrentHashMap();
    private l xt = com.bytedance.msdk.ae.j.r();

    private xt() {
    }

    private void cw(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m.r(new Runnable() { // from class: com.bytedance.msdk.ae.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.ae.xt.xt.j().j(jSONObject);
            }
        });
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    private Set<String> m() {
        HashSet hashSet = new HashSet();
        if (this.cw.size() != 0) {
            for (Map.Entry<String, com.bytedance.msdk.core.oq.j> entry : this.cw.entrySet()) {
                com.bytedance.msdk.core.oq.j value = entry.getValue();
                if (value != null && !value.r()) {
                    hashSet.add(entry.getKey());
                }
            }
        }
        return hashSet;
    }

    private void up() {
        String strXt = this.xt.xt("adn_init_config");
        if (TextUtils.isEmpty(strXt)) {
            return;
        }
        if (!strXt.startsWith("[") && !strXt.startsWith("{")) {
            strXt = com.bytedance.msdk.tl.j.xt(strXt, com.bytedance.msdk.tl.xt.j());
        }
        if (TextUtils.isEmpty(strXt)) {
            return;
        }
        try {
            xt(new JSONObject(strXt));
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    private void xt(JSONObject jSONObject) {
        this.cw.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            com.bytedance.msdk.core.oq.j jVarJ = com.bytedance.msdk.core.oq.j.j(next, jSONObjectOptJSONObject);
            if (jSONObjectOptJSONObject != null && jVarJ != null) {
                if (TextUtils.equals(next, MediationConstant.ADN_PANGLE) && com.bytedance.msdk.core.j.qv().uf()) {
                    this.cw.put("pangle_custom", jVarJ);
                } else {
                    this.cw.put(next, jVarJ);
                }
            }
        }
    }

    public synchronized void r() {
        List<String> listJ;
        Context context = com.bytedance.msdk.core.xt.getContext();
        if (context == null) {
            return;
        }
        Set<String> setM = m();
        if (setM.size() == 0) {
            return;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "------------------ 聚合 接入信息 start ---------------------");
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_SDK_Init", "当前接入的聚合 SDK版本是：" + com.bytedance.msdk.xt.xt.xt());
        if ((Build.VERSION.SDK_INT >= 24 || i >= 24) && (listJ = j(context)) != null) {
            Iterator<String> it = setM.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!MediationConstant.ADN_UNITY.equals(next) && !"pangle_custom".equals(next) && !"xiaomi".equals(next)) {
                    if (MediationConstant.ADN_PANGLE.equals(next) && com.bytedance.msdk.core.j.qv().uf()) {
                        next = "pangle_custom";
                    }
                    if (listJ.contains(next)) {
                        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "已按要求接入三方广告sdk【" + next + "】");
                    } else {
                        com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", "未按要求接入三方广告sdk【" + next + "】，请检查接入配置");
                    }
                }
            }
        }
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "------------------ GroMore 接入信息 end ---------------------");
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "------------------ GroMore 版本信息 start ---------------------");
        for (String str : setM) {
            if (!TextUtils.equals(str, MediationConstant.ADN_PANGLE)) {
                r rVarJ = com.bytedance.msdk.m.xt.xt.j().j(str);
                if (rVarJ != null) {
                    rVarJ.r();
                } else {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "没有引入" + str + "Adapter,请检查相关引入情况");
                }
            }
        }
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "------------------ GroMore 版本信息 end ---------------------");
    }

    public boolean cw() {
        if (this.cw.size() == 0) {
            up();
        }
        return this.cw.isEmpty();
    }

    public void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            xt(jSONObject);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                this.xt.j("adn_init_config", string);
            }
        }
        cw(jSONObject);
    }

    public List<com.bytedance.msdk.core.oq.j> xt() {
        if (this.cw.size() == 0) {
            up();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.bytedance.msdk.core.oq.j>> it = this.cw.entrySet().iterator();
        while (it.hasNext()) {
            com.bytedance.msdk.core.oq.j value = it.next().getValue();
            if (value != null && value.r()) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    public com.bytedance.msdk.core.oq.j j(String str) {
        if (this.cw.size() == 0) {
            up();
        }
        return this.cw.get(str);
    }

    private List<String> j(Context context) {
        List<ProviderInfo> listQueryContentProviders = context.getPackageManager().queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072);
        if (listQueryContentProviders == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        context.getPackageName();
        Iterator<ProviderInfo> it = listQueryContentProviders.iterator();
        while (it.hasNext()) {
            String str = it.next().name;
            str.hashCode();
            switch (str) {
                case "com.baidu.mobads.sdk.api.BdFileProvider":
                    arrayList.add(MediationConstant.ADN_BAIDU);
                    break;
                case "com.mbridge.msdk.foundation.tools.MBFileProvider":
                    arrayList.add(MediationConstant.ADN_MINTEGRAL);
                    break;
                case "com.sigmob.sdk.SigmobFileProvider":
                case "com.sigmob.sdk.SigmobFileV4Provider":
                    arrayList.add(MediationConstant.ADN_SIGMOB);
                    break;
                case "com.tencent.klevin.utils.FileProvider":
                    arrayList.add(MediationConstant.ADN_KLEVIN);
                    break;
                case "com.google.android.gms.ads.MobileAdsInitProvider":
                    arrayList.add(MediationConstant.ADN_ADMOB);
                    break;
                case "com.bykv.vk.openvk.TTFileProvider":
                    arrayList.add("pangle_custom");
                    break;
                case "com.kwad.sdk.api.proxy.app.AdSdkFileProvider":
                    arrayList.add(MediationConstant.ADN_KS);
                    break;
                case "com.bytedance.sdk.openadsdk.TTFileProvider":
                    arrayList.add(MediationConstant.ADN_PANGLE);
                    break;
                case "com.unity":
                    arrayList.add(MediationConstant.ADN_UNITY);
                    break;
                case "com.qq.e.comm.GDTFileProvider":
                    arrayList.add(MediationConstant.ADN_GDT);
                    break;
            }
        }
        return arrayList;
    }

    public boolean xt(String str) {
        com.bytedance.msdk.core.oq.j jVar;
        if (this.cw.size() == 0) {
            up();
        }
        Map<String, com.bytedance.msdk.core.oq.j> map = this.cw;
        return (map == null || (jVar = map.get(str)) == null || !jVar.r()) ? false : true;
    }
}
