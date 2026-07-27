package com.netease.nimlib.n;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.d> f15643a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final r f15644a = new r();
    }

    public static r a() {
        return a.f15644a;
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, String str, com.netease.nimlib.n.b.g gVar) {
        a(fVar, str, gVar, (com.netease.nimlib.n.c.d) null);
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, String str, com.netease.nimlib.n.b.g gVar, com.netease.nimlib.n.c.d dVar) {
        if (fVar != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.netease.nimlib.n.e.d dVar2 = new com.netease.nimlib.n.e.d();
                boolean zA = com.netease.nimlib.n.f.a.a();
                dVar2.b(zA);
                dVar2.a(com.netease.nimlib.n.f.a.a(zA));
                dVar2.a(com.netease.nimlib.e.b());
                dVar2.a(fVar);
                dVar2.b(com.netease.nimlib.biz.i.a().d());
                dVar2.a(gVar);
                if (dVar != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dVar);
                    dVar2.a(arrayList);
                }
                com.netease.nimlib.log.b.G("UIExceptionEventManager startTrackEvent model = " + dVar2.n());
                this.f15643a.put(fVar.a() + HXBridgeUtil.UNDERLINE_STR + str, dVar2);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("UIExceptionEventManager", " startTrackEvent Exception", th);
            }
        }
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, String str, com.netease.nimlib.n.c.d dVar, com.netease.nimlib.n.b.h hVar) {
        if (fVar != null) {
            try {
                if (!TextUtils.isEmpty(str) && hVar != null) {
                    com.netease.nimlib.log.b.G("UIExceptionEventManager stopTrackEvent state = " + hVar);
                    if (hVar == com.netease.nimlib.n.b.h.kSucceed) {
                        this.f15643a.remove(fVar.a() + HXBridgeUtil.UNDERLINE_STR + str);
                        return;
                    }
                    com.netease.nimlib.n.e.d dVarRemove = this.f15643a.remove(fVar.a() + HXBridgeUtil.UNDERLINE_STR + str);
                    if (dVarRemove == null) {
                        return;
                    }
                    if (dVarRemove.g() == null) {
                        dVarRemove.a(fVar);
                    }
                    dVarRemove.a(hVar.a());
                    dVarRemove.b(com.netease.nimlib.n.f.a.a(dVarRemove.b()));
                    if (dVar != null) {
                        List<com.netease.nimlib.n.c.d> listM = dVarRemove.m();
                        if (listM == null) {
                            listM = new ArrayList<>();
                            dVarRemove.a(listM);
                        }
                        listM.add(dVar);
                    }
                    com.netease.nimlib.apm.a.a(dVarRemove.p(), (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) dVarRemove);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("UIExceptionEventManager", " stopTrackEvent Exception", th);
            }
        }
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, com.netease.nimlib.n.c.d dVar, com.netease.nimlib.n.b.h hVar) {
        if (fVar == null || hVar == null) {
            return;
        }
        try {
            com.netease.nimlib.log.b.G("UIExceptionEventManager recordTrackEvent state = " + hVar);
            if (hVar == com.netease.nimlib.n.b.h.kSucceed) {
                return;
            }
            com.netease.nimlib.n.e.d dVar2 = new com.netease.nimlib.n.e.d();
            boolean zA = com.netease.nimlib.n.f.a.a();
            dVar2.b(zA);
            long jA = com.netease.nimlib.n.f.a.a(zA);
            dVar2.a(jA);
            dVar2.a(com.netease.nimlib.e.b());
            dVar2.a(fVar);
            dVar2.b(com.netease.nimlib.biz.i.a().d());
            dVar2.a(hVar.a());
            dVar2.b(jA);
            if (dVar != null) {
                List<com.netease.nimlib.n.c.d> listM = dVar2.m();
                if (listM == null) {
                    listM = new ArrayList<>();
                    dVar2.a(listM);
                }
                listM.add(dVar);
            }
            com.netease.nimlib.apm.a.a(dVar2.p(), (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) dVar2);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UIExceptionEventManager", " recordTrackEvent Exception", th);
        }
    }

    public void a(com.netease.nimlib.n.e.d dVar) {
        try {
            com.netease.nimlib.apm.a.a(dVar.p(), (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) dVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UIExceptionEventManager", "receivePushEvent Exception", th);
        }
    }

    public void a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            return;
        }
        try {
            String strB = com.netease.nimlib.e.b();
            String strD = com.netease.nimlib.biz.i.a().d();
            HashMap map = new HashMap();
            if (strB != null) {
                map.put("user_id", strB);
            }
            if (strD != null) {
                map.put("trace_id", strD);
            }
            String strOptString = jSONObject.optString(com.umeng.ccg.a.z);
            map.put(com.umeng.ccg.a.z, strOptString);
            map.put(com.umeng.analytics.pro.f.p, Long.valueOf(jSONObject.optLong(com.umeng.analytics.pro.f.p)));
            map.put("duration", Long.valueOf(jSONObject.optLong("duration")));
            map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, Integer.valueOf(jSONObject.optInt(LocationConst.HDYawConst.KEY_HD_YAW_STATE)));
            if (jSONObject.has(CrashHianalyticsData.PROCESS_ID)) {
                map.put(CrashHianalyticsData.PROCESS_ID, jSONObject.optString(CrashHianalyticsData.PROCESS_ID));
            }
            int iOptInt = jSONObject.optInt("exception_service", -1);
            if (iOptInt >= 0) {
                map.put("exception_service", Integer.valueOf(iOptInt));
            }
            long j = (Objects.equals(strOptString, String.valueOf(com.netease.nimlib.n.b.f.kTCP.a())) || Objects.equals(strOptString, String.valueOf(com.netease.nimlib.n.b.f.kBusiness.a())) || (Objects.equals(strOptString, String.valueOf(com.netease.nimlib.n.b.f.kHTTP.a())) && iOptInt > com.netease.nimlib.n.b.g.UNKNOWN.a())) ? ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT : 0L;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("extension");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                jSONArray = null;
            } else {
                Context contextB = com.netease.nimlib.c.b();
                com.netease.nimlib.apm.b.d dVarB = com.netease.nimlib.apm.b.d.b(com.netease.nimlib.o.p.j(contextB));
                Boolean boolValueOf = Boolean.valueOf(com.netease.nimlib.network.f.a(contextB));
                jSONArray = new JSONArray();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        if (dVarB != null) {
                            jSONObjectOptJSONObject.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, dVarB.a());
                        }
                        jSONObjectOptJSONObject.put("net_connect", boolValueOf);
                        jSONArray.put(jSONObjectOptJSONObject);
                    }
                }
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                map.put("extension", jSONArray);
            }
            if (com.netease.nimlib.n.d.a.a().a("exceptions", map)) {
                com.netease.nimlib.log.b.G("filter recordEvent eventKey = exceptions, map = " + map);
                return;
            }
            com.netease.nimlib.log.b.G("receiveEventString map = " + map);
            com.netease.nimlib.apm.event.a.b().a("exceptions", map, j);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UIExceptionEventManager", "receivePushEvent Exception", th);
        }
    }
}
