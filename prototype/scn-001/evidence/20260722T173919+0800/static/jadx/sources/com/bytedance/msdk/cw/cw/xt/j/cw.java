package com.bytedance.msdk.cw.cw.xt.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import anetwork.channel.util.RequestConstant;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.msdk.api.r.g;
import com.bytedance.msdk.m.xt.up;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends xt {
    private com.bytedance.msdk.cw.m.xt.xt cw;
    private com.bytedance.msdk.api.j.xt r;
    private j xt;

    public cw(com.bytedance.msdk.cw.j.xt xtVar) {
        super(xtVar);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt, com.bytedance.msdk.cw.j.j
    public String j(Context context, com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2) {
        if (xtVar != null && xtVar2 != null) {
            HashMap map = new HashMap();
            map.put("bidding_token", RequestConstant.TRUE);
            if (this.xt == null) {
                this.xt = new j(xtVar2, xtVar, this);
                com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
                rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this.xt);
                rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, xtVar.w());
                com.bytedance.sdk.openadsdk.i.r rVarJ2 = com.bytedance.sdk.openadsdk.i.r.j();
                rVarJ2.j(8449, map);
                com.bytedance.sdk.openadsdk.i.r rVarJ3 = com.bytedance.sdk.openadsdk.i.r.j();
                rVarJ3.j(8443, rVarJ2.xt());
                rVarJ.j(8090, com.bytedance.sdk.openadsdk.i.r.j(xtVar2.gx()).j(8089, rVarJ3.xt()).xt());
                Function<SparseArray<Object>, Object> functionAe = com.bytedance.msdk.core.qv.j.j().ae();
                if (functionAe != null) {
                    com.bytedance.sdk.openadsdk.i.r rVarJ4 = com.bytedance.sdk.openadsdk.i.r.j();
                    rVarJ4.j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.bytedance.msdk.j.up.j.j(context)).j(8106).j(Void.class);
                    up.j(rVarJ4, rVarJ);
                    functionAe.apply(rVarJ4.xt());
                } else {
                    com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "load ad class loader is null ");
                }
            }
            if (this.xt != null && xtVar2.tj() != null) {
                com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVarL = xtVar2.tj().l();
                return this.xt.j(context, xtVar.vl(), com.bytedance.msdk.core.av.j.j(xtVarL != null ? xtVarL.m() : null));
            }
        }
        return null;
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt
    public void xt(Context context, com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, Map<String, Object> map) {
        this.cw = xtVar;
        this.r = xtVar2;
        com.bytedance.sdk.openadsdk.i.r rVarJ = j(xtVar, xtVar2, map);
        if (rVarJ != null) {
            this.xt = new j(xtVar2, xtVar, this);
            rVarJ.j(8429, xtVar.av());
            rVarJ.j(8430, xtVar.i());
            rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this.xt);
            rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, xtVar.w());
            rVarJ.j(8561, Integer.valueOf(xtVar.ed()));
            com.bytedance.msdk.m.xt.j.xt(xtVar.jy());
            j(context, rVarJ);
        }
    }

    private void xt(Context context, com.bytedance.sdk.openadsdk.i.r rVar) {
        Function<SparseArray<Object>, Object> functionAe = com.bytedance.msdk.core.qv.j.j().ae();
        if (functionAe != null) {
            if (com.bytedance.sdk.gromore.init.j.j() >= 5900) {
                com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j().j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.bytedance.msdk.j.up.j.j(context)).j(8106).j(Void.class);
                up.j(rVarJ, rVar);
                functionAe.apply(rVarJ.xt());
                return;
            } else {
                rVar.j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.bytedance.msdk.j.up.j.j(context)).j(8106).j(Void.class);
                functionAe.apply(rVar.xt());
                return;
            }
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "load ad class loader is null ");
    }

    private void j(Context context, com.bytedance.sdk.openadsdk.i.r rVar) {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.cw;
        Function<SparseArray<Object>, Object> functionJ = (xtVar == null || this.r == null) ? null : com.bytedance.msdk.core.j.j.up.j(xtVar.jy(), this.r.f(), this.cw.az());
        if (functionJ != null) {
            functionJ.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8241).j(Void.class).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.bytedance.msdk.j.up.j.j(context)).j(8424, rVar.xt()).xt());
        } else {
            xt(context, rVar);
        }
    }

    private com.bytedance.sdk.openadsdk.i.r j(com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, Map<String, Object> map) {
        HashMap map2 = null;
        if (xtVar == null || xtVar2 == null || xtVar2.tj() == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVarTj = xtVar2.tj();
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVarL = jVarTj.l();
        com.bytedance.sdk.openadsdk.i.r rVarJ2 = com.bytedance.sdk.openadsdk.i.r.j(xtVar2.gx()).j(15, jVarTj.ws()).j(13, Integer.valueOf(xtVar2.a())).j(7, Integer.valueOf(jVarTj.m())).j(8, Integer.valueOf(jVarTj.ae())).j(16, Integer.valueOf(jVarTj.az())).j(20, Integer.valueOf(jVarTj.w())).j(11, Boolean.valueOf(jVarTj.oq())).j(17, Integer.valueOf(xtVar2.i()));
        com.bytedance.sdk.openadsdk.i.r rVarJ3 = com.bytedance.sdk.openadsdk.i.r.j();
        HashMap map3 = new HashMap();
        if (xtVarL != null) {
            if (xtVarL.m() != null) {
                map3.putAll(xtVarL.m());
            }
            if (xtVar.tl() != null) {
                map3.put("waterfall_config", xtVar.tl());
            }
            map3.put("dynamic_adapter_type", Integer.valueOf(com.bytedance.msdk.ae.j.j.j().r()));
            map3.put("wf_dynamic_adapter_type", Integer.valueOf(com.bytedance.msdk.ae.j.j.j().up()));
            com.bytedance.msdk.core.r.j.j(xtVar2, xtVar.tl(), map3);
            rVarJ3.j(8444, Boolean.valueOf(xtVarL.cw())).j(8445, Boolean.valueOf(xtVarL.j())).j(8446, Boolean.valueOf(xtVarL.xt())).j(8447, Float.valueOf(xtVarL.r())).j(LogType.UNEXP_EXIT, Boolean.valueOf(xtVarL.up())).j(8450, Boolean.valueOf(xtVarL.ae())).j(8451, xtVarL.tl()).j(8454, Boolean.valueOf(xtVarL.g())).j(8455, Float.valueOf(xtVarL.qv())).j(8456, Float.valueOf(xtVarL.vl()));
        } else {
            map3.put("dynamic_adapter_type", Integer.valueOf(com.bytedance.msdk.ae.j.j.j().r()));
            map3.put("wf_dynamic_adapter_type", Integer.valueOf(com.bytedance.msdk.ae.j.j.j().up()));
        }
        g gVarXt = com.bytedance.msdk.core.j.qv().p().xt();
        if (gVarXt != null) {
            map3.put("lng", Double.valueOf(gVarXt.xt()));
            map3.put("lat", Double.valueOf(gVarXt.j()));
            map3.put("loc_time", Long.valueOf(System.currentTimeMillis() / 1000));
        } else {
            map3.put("lng", -1);
            map3.put("lat", -1);
            map3.put("loc_time", -1);
        }
        map3.put("load_type", com.bytedance.msdk.core.j.j.up.j());
        map3.put("load_can_log", Boolean.valueOf(com.bytedance.msdk.ae.j.j.j().g()));
        rVarJ3.j(8449, map3);
        rVarJ3.j(8044, map3);
        j(rVarJ3, jVarTj, xtVarL);
        rVarJ2.j(8443, rVarJ3.xt());
        rVarJ.j(8090, com.bytedance.sdk.openadsdk.i.cw.r.j(com.bytedance.sdk.openadsdk.i.r.j(xtVar2.gx()).j(8089, rVarJ2.xt()).xt()));
        rVarJ.j(AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp, xtVar.vl());
        rVarJ.j(4, xtVar2.v());
        rVarJ.j(AVMDLDataLoader.KeyIsLiveGetPlayCacheSec, xtVar.jy());
        rVarJ.j(17, Integer.valueOf(xtVar2.i()));
        if (xtVar2.c() != null) {
            HashMap map4 = new HashMap();
            for (Map.Entry<String, Object> entry : xtVar2.c().entrySet()) {
                Object value = entry.getValue();
                map4.put(entry.getKey(), value == null ? null : value.toString());
            }
            map2 = map4;
        }
        if (map2 != null) {
            rVarJ.j(8013, map2);
        }
        if (map != null) {
            rVarJ.j(8096, Integer.valueOf(map.get("ad_load_timeout") != null ? ((Integer) map.get("ad_load_timeout")).intValue() : 3000));
        }
        Object obj = map.get("contentUrl");
        if (obj instanceof String) {
            rVarJ.j(8083, (String) obj);
        }
        Object obj2 = map.get("testDevices");
        if (obj2 instanceof String) {
            rVarJ.j(8084, (String) obj2);
        }
        Object obj3 = map.get("tt_ad_origin_type");
        if (obj3 != null) {
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == 1 || iIntValue == 3) {
                rVarJ.j(8033, Boolean.TRUE);
            }
            rVarJ.j(8085, Integer.valueOf(iIntValue));
        }
        Object obj4 = map.get("tt_ad_sub_type");
        if (obj4 != null) {
            rVarJ.j(8094, Integer.valueOf(((Integer) obj4).intValue()));
        }
        Object obj5 = map.get("render_control");
        if (obj5 instanceof Integer) {
            rVarJ.j(8553, Integer.valueOf(((Integer) obj5).intValue()));
        }
        return rVarJ;
    }

    private void j(com.bytedance.sdk.openadsdk.i.r rVar, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar) {
        if (rVar == null || jVar == null) {
            return;
        }
        if (xtVar != null && !TextUtils.isEmpty(xtVar.ws()) && xtVar.az() != 0) {
            rVar.j(8452, xtVar.ws());
            rVar.j(8453, Integer.valueOf(xtVar.az()));
        } else {
            if (TextUtils.isEmpty(jVar.x()) || jVar.ch() == 0) {
                return;
            }
            rVar.j(8452, jVar.x());
            rVar.j(8453, Integer.valueOf(jVar.ch()));
        }
    }

    @Override // com.bytedance.msdk.cw.j.j
    public String j(String str) {
        com.bytedance.msdk.j.j.r rVarJ = com.bytedance.msdk.m.xt.xt.j().j(str);
        if (rVarJ != null) {
            return rVarJ.xt();
        }
        return null;
    }
}
