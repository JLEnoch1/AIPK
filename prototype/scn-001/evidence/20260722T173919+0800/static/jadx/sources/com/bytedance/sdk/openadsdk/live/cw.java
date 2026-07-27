package com.bytedance.sdk.openadsdk.live;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.android.live.base.api.ILiveHostContextParam;
import com.bytedance.android.live.base.api.ILiveInitCallback;
import com.bytedance.android.live.base.api.IOuterLiveService;
import com.bytedance.android.live.base.api.MethodChannelService;
import com.bytedance.android.openliveplugin.LivePluginHelper;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.bytedance.sdk.openadsdk.api.m;
import com.bytedance.sdk.openadsdk.cw.r;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import defpackage.xy4;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class cw implements Function<SparseArray<Object>, Object> {
    private static final cw j = new cw();
    private Map<String, String> cw;
    private volatile xt r;
    private volatile Function<SparseArray<Object>, Object> xt;

    private static final class j implements Function<SparseArray<Object>, Object> {
        private ILiveAdCustomConfig j;

        j(ILiveAdCustomConfig iLiveAdCustomConfig) {
            this.j = iLiveAdCustomConfig;
        }

        @Override // java.util.function.Function
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object apply(SparseArray<Object> sparseArray) {
            int iIntValue = ((Integer) sparseArray.get(-99999987)).intValue();
            if (iIntValue == -99999986) {
                return xy4.a().e(10000, 1).k().sparseArray();
            }
            if (iIntValue == 0) {
                return Integer.valueOf(this.j.openLR((String) sparseArray.get(0)));
            }
            if (iIntValue == 1) {
                return this.j.convertToEnterFromMerge(((Integer) sparseArray.get(0)).intValue());
            }
            if (iIntValue == 2) {
                return this.j.convertToEnterMethod(((Integer) sparseArray.get(0)).intValue(), ((Boolean) sparseArray.get(1)).booleanValue());
            }
            if (iIntValue == 3) {
                return this.j.invoke(((Integer) sparseArray.get(0)).intValue(), (Bundle) sparseArray.get(1));
            }
            if (iIntValue == 4) {
                this.j.onEventV3((String) sparseArray.get(0), (JSONObject) sparseArray.get(1));
                return null;
            }
            if (iIntValue != 5) {
                return null;
            }
            return this.j;
        }
    }

    private final class xt implements TTPluginListener {
        int j;
        String xt;

        private xt() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public Bundle config() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public void onPluginListener(int i, ClassLoader classLoader, Resources resources, Bundle bundle) {
            j(i, classLoader, resources, bundle, false);
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public String packageName() {
            return "com.byted.live.lite";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(int i, ClassLoader classLoader, Resources resources, Bundle bundle, boolean z) {
            this.j = i;
            if (cw.this.xt != null) {
                cw.this.xt.apply(xy4.a().e(0, i).g(1, classLoader).g(2, resources).g(3, bundle).g(4, cw.this.j(z)).e(-99999987, 3).k().sparseArray());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(int i, String str, boolean z) {
            this.j = i;
            this.xt = str;
            if (cw.this.xt != null) {
                xy4 xy4VarE = xy4.a().e(0, i);
                if (str != null) {
                    xy4VarE.h(1, str);
                }
                xy4VarE.g(2, cw.this.j(z)).e(-99999987, 2);
                cw.this.xt.apply(xy4VarE.k().sparseArray());
            }
        }
    }

    private cw() {
    }

    private void cw(Map map) {
        ILiveHostContextParam.Builder builderAddHostInitExtra = new ILiveHostContextParam.Builder().setAppName(String.valueOf(map.get(NativeUnifiedADAppInfoImpl.Keys.APP_NAME))).setChannel(String.valueOf(map.get("channel"))).setECHostAppId(String.valueOf(map.get("ec_host_appid"))).setPartner(String.valueOf(map.get("partner"))).provideMethodChannel(new MethodChannelService() { // from class: com.bytedance.sdk.openadsdk.live.cw.1
            @Override // com.bytedance.android.live.base.api.MethodChannelService
            public String identity() {
                return MediationConstant.ADN_PANGLE;
            }

            @Override // com.bytedance.android.live.base.api.MethodChannelService
            public Object invokeMethod(String str, Map<String, String> map2) {
                if (cw.this.xt == null) {
                    return null;
                }
                return cw.this.xt.apply(xy4.a().h(0, str).g(1, map2).e(-99999987, 0).k().sparseArray());
            }
        }).setPartnerSecret("p_secret").setHostPermission(new com.bytedance.sdk.openadsdk.live.j.j(r(map))).setHostActionParam(new com.bytedance.sdk.openadsdk.live.j.xt(this.xt)).addHostInitExtra(xt(map));
        Map<String, String> map2 = this.cw;
        if (map2 != null) {
            builderAddHostInitExtra.addHostInitExtra(map2);
        }
        ILiveInitCallback iLiveInitCallback = new ILiveInitCallback() { // from class: com.bytedance.sdk.openadsdk.live.cw.2
            @Override // com.bytedance.android.live.base.api.ILiveInitCallback
            public void onLiveInitFailed(String str) {
                m.j("TTLiveSDkBridge", "onLiveInitFailed! ", str);
                if (cw.this.r != null) {
                    cw.this.r.j(-3, str, false);
                }
            }

            @Override // com.bytedance.android.live.base.api.ILiveInitCallback
            public void onLiveInitFinish() {
                m.xt("TTLiveSDkBridge", "onLiveInitFinish!");
                com.bytedance.sdk.openadsdk.live.xt.j();
                if (cw.this.r != null) {
                    cw.this.r.j(2, null, false);
                }
                cw.this.cw = null;
            }
        };
        if (TTAppContextHolder.getContext() instanceof Application) {
            builderAddHostInitExtra.setContext((Application) TTAppContextHolder.getContext());
        }
        boolean zBooleanValue = Boolean.valueOf(String.valueOf(map.get("sub_process"))).booleanValue();
        m.j("TTLiveSDkBridge", "execute live sdk initLive method end, (方法顺利执行结果)result: ", Boolean.valueOf(com.bytedance.sdk.openadsdk.live.xt.j(TTAppContextHolder.getContext(), String.valueOf(map.get("g_appid")), builderAddHostInitExtra, iLiveInitCallback, zBooleanValue)), " subProcess=", Boolean.valueOf(zBooleanValue));
    }

    private Context getContext(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return null;
    }

    private Boolean m(Map<String, Object> map) {
        try {
            String str = (String) map.get("scheme_uri");
            if (TextUtils.isEmpty(str)) {
                return Boolean.FALSE;
            }
            Context context = getContext(map.get(f.X));
            Uri uri = Uri.parse(str);
            if (uri != null && context != null) {
                return Boolean.valueOf(com.bytedance.sdk.openadsdk.live.xt.j(context, uri));
            }
            return Boolean.FALSE;
        } catch (Throwable th) {
            j("handleLiveScheme", th);
            m.xt("TTLiveSDkBridge", th);
            return Boolean.FALSE;
        }
    }

    private Function<SparseArray<Object>, Object> r(Map map) {
        return az.j(map.get("c_control"));
    }

    private Object up(Map<String, Object> map) {
        String str;
        try {
            str = (String) map.get("expand_method_name");
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                IOuterLiveService liveRoomService = LivePluginHelper.getLiveRoomService();
                Object[] objArr = (Object[]) map.get("expand_method_param");
                if (objArr == null) {
                    return liveRoomService.callExpandMethod(str, new Object[0]);
                }
                for (int i = 0; i < objArr.length; i++) {
                    Object obj = objArr[i];
                    if (obj instanceof Function) {
                        objArr[i] = new com.bytedance.sdk.openadsdk.live.j((Function) obj);
                    }
                }
                return liveRoomService.callExpandMethod(str, objArr);
            } catch (Throwable th) {
                th = th;
                j("invokeLiveExpandMethod-".concat(String.valueOf(str)), th);
                m.xt("TTLiveSDkBridge", th);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    private Map<String, String> xt(Map map) {
        Object obj = map.get("live_tob_init_extra");
        return obj instanceof Map ? (Map) obj : new HashMap();
    }

    public static cw j() {
        return j;
    }

    public static Function<SparseArray<Object>, Object> j(ILiveAdCustomConfig iLiveAdCustomConfig) {
        return new j(iLiveAdCustomConfig);
    }

    public void j(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        this.cw = map;
    }

    public <T> T j(int i, Map<String, Object> map) {
        if (i == 0) {
            if (!com.bytedance.sdk.openadsdk.live.xt.j(getContext(map.get(f.X)), j(map.get("bundle")))) {
                return (T) 2;
            }
            return (T) 0;
        }
        if (i == 7) {
            return (T) up(map);
        }
        if (i != 8) {
            return null;
        }
        return (T) m(map);
    }

    private Bundle j(Object obj) {
        if (obj instanceof Bundle) {
            return (Bundle) obj;
        }
        return null;
    }

    public static void j(String str, Throwable th) {
        try {
            TTAdManager adManager = TTAdSdk.getAdManager();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.j, str);
            if (th != null) {
                jSONObject.put("msg", Log.getStackTraceString(th));
            }
            Bundle bundle = new Bundle();
            bundle.putInt(a.z, 1);
            bundle.putString("event_name", "exception");
            bundle.putString("event_extra", jSONObject.toString());
            adManager.getExtra(Bundle.class, bundle);
        } catch (Exception e) {
            m.xt("TTLiveSDkBridge", e);
        }
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet valueSetK = xy4.j(sparseArray).k();
        int iIntValue = valueSetK.intValue(-99999987);
        if (iIntValue == -99999986) {
            SparseArray sparseArray2 = new SparseArray();
            sparseArray2.put(10000, 2);
            return sparseArray2;
        }
        if (iIntValue == 5) {
            cw((Map) valueSetK.objectValue(0, Map.class));
            return null;
        }
        if (iIntValue != 9) {
            return j(iIntValue, (Map<String, Object>) valueSetK.objectValue(0, Map.class));
        }
        this.xt = az.j(valueSetK.objectValue(0, Object.class));
        if (this.r != null) {
            if (this.r.j == 2 || this.r.j == -3) {
                this.r.j(this.r.j, this.r.xt, true);
            } else if (this.r.j != 0) {
                this.r.j(this.r.j, null, null, null, true);
            }
        } else {
            this.r = new xt();
            Function<SparseArray<Object>, Object> functionJ = az.j(r.j().apply(xy4.b(2).e(0, 4).e(-99999987, 10).k().sparseArray()));
            ValueSet valueSetK2 = xy4.b(2).e(-99999987, 106).g(0, this.r).k();
            if (functionJ != null) {
                functionJ.apply(valueSetK2.sparseArray());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map j(boolean z) {
        HashMap map = new HashMap();
        map.put("onlyUpdateState", Boolean.valueOf(z));
        return map;
    }
}
