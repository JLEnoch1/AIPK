package com.bytedance.msdk.m.xt;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.ws;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import defpackage.o95;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class r extends com.bytedance.sdk.openadsdk.core.wq.r implements com.bytedance.msdk.j.j.r {
    private String cw;
    private cw j;
    private com.bytedance.msdk.api.r.cw m;
    private Function<SparseArray<Object>, Object> up;
    private Function<SparseArray<Object>, Object> xt;
    private List<com.bytedance.msdk.j.j.cw> r = new CopyOnWriteArrayList();
    private long ae = 0;
    private int tl = 0;

    public r() {
        cw cwVarJ = cw.j(com.bytedance.msdk.core.j.qv().ol());
        this.j = cwVarJ;
        this.xt = cwVarJ.j();
    }

    private int g() {
        com.bytedance.msdk.j.cw.cw cwVarXt = com.bytedance.msdk.core.j.qv().xt();
        if (cwVarXt != null) {
            return cwVarXt.ch();
        }
        return 0;
    }

    private void oq() {
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", tl() + "版本号：" + xt() + " , 聚合版本号：" + com.bytedance.sdk.gromore.init.j.cw());
    }

    private void qv() {
        String strCw = com.bytedance.sdk.gromore.init.j.cw();
        if (TextUtils.isEmpty(j())) {
            com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", tl() + "版本号：" + xt() + " , ***" + tl() + "Adapter未接入，请检查***, 聚合版本号：" + strCw);
            return;
        }
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", tl() + "版本号：" + xt() + " , " + tl() + "Adapter版本号：" + j() + " , 聚合版本号：" + strCw);
    }

    private void vl() {
        Iterator<com.bytedance.msdk.j.j.cw> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
        this.r.clear();
    }

    public static String xt(String str) {
        str.hashCode();
        switch (str) {
            case "sigmob":
                return "a.b.c.d.e.f.sob.SobFunction";
            case "xiaomi":
                return "a.b.c.d.e.f.xmi.XmiFunction";
            case "ks":
                return "a.b.c.d.e.f.kou.KouFunction";
            case "gdt":
                return "a.b.c.d.e.f.gng.GngFunction";
            case "admob":
                return "a.b.c.d.e.f.aob.AobFunction";
            case "baidu":
                return "a.b.c.d.e.f.bdu.BduFunction";
            case "unity":
                return "a.b.c.d.e.f.uty.UtyFunction";
            case "mintegral":
                return "a.b.c.d.e.f.mal.MalFunction";
            default:
                return null;
        }
    }

    @Override // com.bytedance.msdk.j.j.r
    public void ae() {
        this.tl = 0;
        this.ae = 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8122) {
            this.up = (Function) pluginValueSet.objectValue(8021, Function.class);
            vl();
        } else if (i == 8123) {
            SparseArray sparseArray = (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class);
            if (sparseArray == null) {
                sparseArray = (SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class);
            }
            if (sparseArray == null) {
                sparseArray = (SparseArray) pluginValueSet.objectValue(8022, SparseArray.class);
            }
            if (sparseArray != null) {
                PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
                j(new com.bytedance.msdk.api.j(pluginValueSetK.intValue(-999900), pluginValueSetK.stringValue(-999901)));
                return null;
            }
        } else if (i == 8212) {
            if (this.m != null) {
                this.m.j(pluginValueSet.intValue(8095));
            }
        } else if (i == 8266) {
            this.up = (Function) pluginValueSet.objectValue(8021, Function.class);
        } else if (i == 8270) {
            this.tl = pluginValueSet.intValue(8557);
            this.ae = pluginValueSet.longValue(8556) - pluginValueSet.longValue(8555);
        }
        return null;
    }

    @Override // com.bytedance.msdk.j.j.r
    public String cw() {
        return null;
    }

    @Override // com.bytedance.msdk.j.j.xt
    public void j(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull com.bytedance.msdk.j.j.cw cwVar) {
        if (!this.r.contains(cwVar)) {
            this.r.add(cwVar);
        }
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        up.j(rVarJ);
        rVarJ.j(3, map.get("app_id"));
        rVarJ.j(8550, Boolean.valueOf(com.bytedance.msdk.core.j.qv().ch()));
        rVarJ.j(8, com.bytedance.msdk.core.j.qv().tj());
        rVarJ.j(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold, map.get("app_key"));
        String str = (String) map.get(MediationConstant.EXTRA_ADN_NAME);
        this.cw = str;
        rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, j(str));
        rVarJ.j(8560, xt(this.cw));
        rVarJ.j(AVMDLDataLoader.KeyIsLiveGetPlayCacheSec, map.get(MediationConstant.EXTRA_ADN_NAME));
        rVarJ.j(8410, "3.3.76.5.4");
        rVarJ.j(8411, com.bytedance.msdk.xt.xt.cw());
        rVarJ.j(8412, "17.2.0.70");
        rVarJ.j(8413, "9.3905.5");
        rVarJ.j(8414, "4.640.1510.4");
        rVarJ.j(8415, "2.11.0.3.31");
        rVarJ.j(8417, "4.22.2.4");
        rVarJ.j(8418, "4.3.0.37");
        rVarJ.j(8416, "16.6.57.13");
        rVarJ.j(8558, "2.11.0.3.31");
        rVarJ.j(7, Integer.valueOf(g()));
        rVarJ.j(8425, map);
        rVarJ.j(JosStatusCodes.RNT_CODE_NETWORK_ERROR, this);
        try {
            Function<SparseArray<Object>, Object> functionCw = com.bytedance.msdk.core.j.j.up.cw(this.cw);
            if (functionCw != null) {
                this.up = functionCw;
                functionCw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8240).j(Void.class).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).j(8424, rVarJ.xt()).xt());
            } else {
                rVarJ.j(8100).j(Void.class);
                this.xt.apply(rVarJ.xt());
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.bytedance.msdk.j.j.r
    public int m() {
        return this.tl;
    }

    @Override // com.bytedance.msdk.j.j.r
    public void r() {
        try {
            if (com.bytedance.msdk.core.j.j.up.cw(tl()) != null) {
                oq();
            } else {
                qv();
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public String tl() {
        return this.cw;
    }

    @Override // com.bytedance.msdk.j.j.r
    public long up() {
        return this.ae;
    }

    @Override // com.bytedance.msdk.j.j.r
    public Map<String, Object> xt(Context context, Map<String, Object> map) {
        if (this.up != null) {
            Object objApply = this.up.apply(com.bytedance.sdk.openadsdk.i.r.j().j(AVMDLDataLoader.KeyIsLiveGetLoaderType).j(String.class).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).j(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).xt());
            if (objApply instanceof Map) {
                return (Map) objApply;
            }
        }
        return null;
    }

    @Override // com.bytedance.msdk.j.j.r
    public String xt() {
        try {
            Function<SparseArray<Object>, Object> function = this.up;
            if (function != null) {
                Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8104).j(String.class).xt());
                return objApply instanceof String ? (String) objApply : "";
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return "";
    }

    public static String j(String str) {
        str.hashCode();
        switch (str) {
            case "klevin":
                return MediationConstant.KLEVIN_ADN_CLASS_NAME;
            case "sigmob":
                return MediationConstant.SIGMOB_ADN_CLASS_NAME;
            case "xiaomi":
                return MediationConstant.XIAOMI_ADN_CLASS_NAME;
            case "ks":
                return MediationConstant.KS_ADN_CLASS_NAME;
            case "gdt":
                return MediationConstant.GDT_ADN_CLASS_NAME;
            case "admob":
                return MediationConstant.ADMOB_ADN_CLASS_NAME;
            case "baidu":
                return MediationConstant.BAIDU_ADN_CLASS_NAME;
            case "unity":
                return MediationConstant.UNITY_ADN_CLASS_NAME;
            case "mintegral":
                return MediationConstant.MINTEGRAL_ADN_CLASS_NAME;
            default:
                return null;
        }
    }

    @Override // com.bytedance.msdk.j.j.r
    public String j() {
        Function<SparseArray<Object>, Object> function = this.up;
        if (function != null) {
            Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(AVMDLDataLoader.KeyIsLiveLoaderP2pEnable).j(String.class).xt());
            if (objApply instanceof String) {
                return (String) objApply;
            }
        }
        return "";
    }

    @Override // com.bytedance.msdk.j.j.r
    public String j(Context context, Map<String, Object> map) {
        if (this.up != null) {
            Object objApply = this.up.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8102).j(String.class).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).j(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).xt());
            if (objApply instanceof String) {
                return (String) objApply;
            }
        }
        return null;
    }

    @Override // com.bytedance.msdk.j.j.r
    public void j(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> function = this.up;
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8242).j(Void.class).j(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).xt());
        }
    }

    @Override // com.bytedance.msdk.j.j.r
    public int j(com.bytedance.msdk.api.r.cw cwVar) {
        Function<SparseArray<Object>, Object> function = this.up;
        if (function != null) {
            this.m = cwVar;
            Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8126).j(Integer.class).xt());
            if (objApply != null) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    @Override // com.bytedance.msdk.j.j.r
    public void j(ws wsVar, SparseArray<Object> sparseArray) {
        Function<SparseArray<Object>, Object> function = this.up;
        if (function == null || wsVar == null) {
            return;
        }
        function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8124).j(Void.class).j(8517, sparseArray).xt());
    }

    private void j(com.bytedance.msdk.api.j jVar) {
        Iterator<com.bytedance.msdk.j.j.cw> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().j(jVar);
        }
        this.r.clear();
    }
}
