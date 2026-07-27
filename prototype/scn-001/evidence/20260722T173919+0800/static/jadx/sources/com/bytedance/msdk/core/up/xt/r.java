package com.bytedance.msdk.core.up.xt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.msdk.api.r.jy;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r extends com.bytedance.msdk.core.up.j {
    private static volatile r j;
    private int jy;
    private List<String> qv;
    private int vl;
    private final Map<String, Integer> xt = new HashMap();
    private final Map<String, Long> cw = new HashMap();
    private final Map<String, com.bytedance.msdk.api.j.xt> r = new HashMap();
    private final Map<String, ConcurrentHashMap<String, List<ae>>> up = new HashMap();
    private final Map<String, Map<String, com.bytedance.msdk.api.j>> m = new HashMap();
    private final Map<String, Boolean> ae = new HashMap();
    private final Map<String, com.bytedance.msdk.core.up.xt.xt> tl = new HashMap();
    private boolean g = false;
    private int oq = 20;

    public interface cw {
        void j(String str, boolean z, int i, List<com.bytedance.msdk.xt.cw> list);
    }

    private class j {
        private int ae;
        private final int cw;
        private final xt m;
        private final int r;
        private int tl;
        private final List<jy> up;
        private final Activity xt;

        j(Activity activity, List<jy> list, int i, int i2, xt xtVar) {
            this.xt = activity;
            this.up = list;
            this.cw = i;
            this.r = i2;
            this.m = xtVar;
            this.ae = list.size();
            this.tl = list.size();
        }

        static /* synthetic */ int cw(j jVar) {
            int i = jVar.tl;
            jVar.tl = i - 1;
            return i;
        }

        static /* synthetic */ int xt(j jVar) {
            int i = jVar.ae;
            jVar.ae = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            jy jyVarRemove;
            for (int i = 0; i < this.cw; i++) {
                if (this.up.size() > 0 && (jyVarRemove = this.up.remove(0)) != null) {
                    com.bytedance.msdk.api.j.xt xtVarJ = jyVarRemove.j();
                    String str = jyVarRemove.xt().get(0);
                    if (xtVarJ == null) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为空，广告位：".concat(String.valueOf(str)));
                    } else if (xtVarJ.f() == 1) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为banner类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else if (xtVarJ.f() == 2) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为插屏类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else if (xtVarJ.f() == 9) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为Draw类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else {
                        r.this.j(str, xtVarJ);
                        xtVarJ.r(str);
                        com.bytedance.msdk.core.oq.xt xtVarJ2 = com.bytedance.msdk.ae.j.cw.j().j(str, 0, 101);
                        if (xtVarJ2 != null) {
                            xtVarJ.g(xtVarJ2.wq());
                        } else if (xtVarJ.f() == 8) {
                            xtVarJ.g(10);
                        }
                        r.this.j(this.xt, str, 5, 0, new cw() { // from class: com.bytedance.msdk.core.up.xt.r.j.1
                            @Override // com.bytedance.msdk.core.up.xt.r.cw
                            public void j(String str2, boolean z, int i2, List<com.bytedance.msdk.xt.cw> list) {
                                j.xt(j.this);
                                if (!z) {
                                    j.cw(j.this);
                                }
                                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- pendingLoadNum: " + j.this.ae);
                                if (j.this.ae > 0 || j.this.m == null) {
                                    return;
                                }
                                j.this.m.j(j.this.tl <= 0);
                            }
                        });
                    }
                }
            }
            if (this.up.size() > 0) {
                com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.xt.r.j.2
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.j();
                    }
                }, ((long) this.r) * 1000);
            }
        }
    }

    public interface xt {
        void j(boolean z);
    }

    private r() {
    }

    private static void m(String str) {
        l lVarJ = l.j((String) null, com.bytedance.msdk.core.xt.getContext());
        String strXt = lVarJ.xt("preload_rit_ts");
        try {
            JSONObject jSONObject = TextUtils.isEmpty(strXt) ? new JSONObject() : new JSONObject(strXt);
            jSONObject.put(str, System.currentTimeMillis());
            lVarJ.j("preload_rit_ts", jSONObject.toString());
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static long up(String str) {
        String strXt = l.j((String) null, com.bytedance.msdk.core.xt.getContext()).xt("preload_rit_ts");
        try {
            if (!TextUtils.isEmpty(strXt)) {
                return new JSONObject(strXt).optLong(str, -1L);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return -1L;
    }

    public List<ae> r(String str) {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, List<ae>> concurrentHashMap = this.up.get(str);
        if (concurrentHashMap != null) {
            Iterator<String> it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                List<ae> list = concurrentHashMap.get(it.next());
                if (list != null && list.size() > 0) {
                    arrayList.addAll(list);
                }
            }
        }
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        Map<String, com.bytedance.msdk.api.j> map = this.m.get(str);
        if (map != null) {
            map.clear();
        }
        return arrayList;
    }

    public boolean cw(String str, int i) {
        int iXt = xt(str, i);
        return iXt == 2 || iXt == 3 || iXt == 4;
    }

    public com.bytedance.msdk.core.up.xt.xt cw(String str) {
        return this.tl.get(str);
    }

    private void cw(String str, com.bytedance.msdk.api.j.xt xtVar) {
        ConcurrentHashMap<String, List<ae>> concurrentHashMap = this.up.get(str);
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                List<ae> list = concurrentHashMap.get(str2);
                if (list != null && list.size() > 0 && list.get(0) != null) {
                    ae aeVar = list.get(0);
                    if (j(aeVar, aeVar.r(), xtVar, "聚合预缓存") != -1) {
                        concurrentHashMap.remove(str2);
                    }
                }
            }
        }
    }

    public int xt(String str, int i) {
        Integer num;
        if (i == 2 || (num = this.xt.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static r j() {
        if (j == null) {
            synchronized (r.class) {
                if (j == null) {
                    j = new r();
                }
            }
        }
        return j;
    }

    public com.bytedance.msdk.api.j.xt xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.r.get(str);
    }

    public double xt(String str, com.bytedance.msdk.api.j.xt xtVar) {
        String key;
        List<ae> list;
        ConcurrentHashMap<String, List<ae>> concurrentHashMap = this.up.get(str);
        double dT = -1.0d;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            for (Map.Entry<String, List<ae>> entry : concurrentHashMap.entrySet()) {
                if (entry != null && (key = entry.getKey()) != null && (list = concurrentHashMap.get(key)) != null && list.size() > 0) {
                    for (ae aeVar : list) {
                        if (aeVar != null && j(aeVar, aeVar.r(), xtVar, "聚合预缓存-ra") == -1 && aeVar.j.t() > dT) {
                            dT = aeVar.j.t();
                        }
                    }
                }
            }
        }
        return dT;
    }

    public int r() {
        return this.jy;
    }

    public int cw() {
        return this.vl;
    }

    public void j(String str, int i) {
        this.xt.put(str, Integer.valueOf(i));
    }

    public void j(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.cw.put(str, Long.valueOf(j2));
    }

    public Long j(String str) {
        return this.cw.get(str);
    }

    public void j(String str, com.bytedance.msdk.api.j.xt xtVar) {
        if (xtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.r.put(str, xtVar);
    }

    public void j(String str, ae aeVar) {
        if (j(str) == null || j(str).longValue() == aeVar.j()) {
            ConcurrentHashMap<String, List<ae>> concurrentHashMap = this.up.get(str);
            String strQa = aeVar.j.qa();
            if (TextUtils.isEmpty(strQa)) {
                return;
            }
            if (concurrentHashMap == null) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.add(aeVar);
                ConcurrentHashMap<String, List<ae>> concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap2.put(strQa, copyOnWriteArrayList);
                this.up.put(str, concurrentHashMap2);
                return;
            }
            List<ae> list = concurrentHashMap.get(strQa);
            if (list == null) {
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                copyOnWriteArrayList2.add(aeVar);
                concurrentHashMap.put(strQa, copyOnWriteArrayList2);
                return;
            }
            list.add(aeVar);
        }
    }

    public void xt(final Context context, final String str, final int i) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.xt.r.2
            @Override // java.lang.Runnable
            public void run() {
                r.this.j(context, str, 4, i, (cw) null);
            }
        });
    }

    public List<String> xt() {
        return this.qv;
    }

    public boolean j(String str, com.bytedance.msdk.api.j.xt xtVar, String str2) {
        boolean z;
        this.ae.put(str, Boolean.FALSE);
        com.bytedance.msdk.core.up.xt.xt xtVar2 = this.tl.get(str);
        if (xtVar2 == null) {
            return false;
        }
        List<oq> listXt = xtVar2.xt();
        if (com.bytedance.msdk.j.up.cw.xt()) {
            for (oq oqVar : listXt) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "waterfall: " + oqVar.az() + ", loadSort: " + oqVar.x() + ", showSort: " + oqVar.ch() + ", eCpm: " + oqVar.v());
            }
        }
        boolean[] zArr = {true};
        String strJ = j(listXt, str, xtVar, xtVar2, zArr);
        cw(str, xtVar);
        ConcurrentHashMap<String, List<ae>> concurrentHashMap = this.up.get(str);
        if (concurrentHashMap != null) {
            for (int i = 0; i < listXt.size(); i++) {
                List<ae> list = concurrentHashMap.get(listXt.get(i).w());
                if (list != null && list.size() > 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (strJ != null) {
            if (z) {
                com.bytedance.msdk.up.m.j(this.r.get(str), strJ);
            } else {
                xtVar.xt(3);
                if (zArr[0]) {
                    xtVar.xt(1);
                }
                com.bytedance.msdk.up.m.j(xtVar, strJ);
            }
        }
        return z;
    }

    private String j(List<oq> list, String str, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.up.xt.xt xtVar2, boolean[] zArr) {
        List<ae> list2;
        if (list.size() <= 0) {
            return null;
        }
        ConcurrentHashMap<String, List<ae>> concurrentHashMap = this.up.get(str);
        if (concurrentHashMap != null && (list2 = concurrentHashMap.get(list.get(0).w())) != null && list2.size() > 0 && list2.get(0) != null) {
            ae aeVar = list2.get(0);
            if (j(aeVar, aeVar.r(), xtVar, "聚合预请求") == -1) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- 命中最优广告： " + aeVar.j.ff() + ", loadSort: " + aeVar.j.wi() + ", showSort: " + aeVar.j.d());
                return null;
            }
        }
        List<com.bytedance.msdk.core.up.xt.j> listJ = j(list, str, concurrentHashMap, xtVar, xtVar2, zArr);
        if (listJ.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < listJ.size(); i++) {
                sb.append(listJ.get(i).j());
                if (i == listJ.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            try {
                String string = new JSONArray(sb.toString()).toString();
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "adCannotUseInfo: " + string);
                return string;
            } catch (JSONException e) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return null;
    }

    private List<com.bytedance.msdk.core.up.xt.j> j(List<oq> list, String str, Map<String, List<ae>> map, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.up.xt.xt xtVar2, boolean[] zArr) {
        com.bytedance.msdk.xt.cw cwVar;
        List<ae> list2;
        ArrayList arrayList = new ArrayList();
        int iE_ = xtVar2.e_();
        for (int i = 0; i < list.size() && i < iE_; i++) {
            String strW = list.get(i).w();
            com.bytedance.msdk.core.up.xt.j jVar = new com.bytedance.msdk.core.up.xt.j();
            jVar.xt(strW);
            jVar.up(list.get(i).ch());
            jVar.r(list.get(i).x());
            ae aeVar = (map == null || (list2 = map.get(strW)) == null || list2.size() <= 0) ? null : list2.get(0);
            if (aeVar != null && (cwVar = aeVar.j) != null) {
                jVar.j(cwVar.qb() ? 1 : 0);
                zArr[0] = false;
                int iJ = j(aeVar, this.r.get(str), xtVar, "预缓存");
                if (iJ != -1) {
                    jVar.xt(iJ);
                    arrayList.add(jVar);
                }
            } else {
                Map<String, com.bytedance.msdk.api.j> map2 = this.m.get(str);
                com.bytedance.msdk.api.j jVar2 = map2 != null ? map2.get(strW) : null;
                if (jVar2 != null) {
                    jVar.xt(3);
                    jVar.cw(jVar2.cw);
                    jVar.j(jVar2.r);
                } else {
                    jVar.xt(4);
                }
                arrayList.add(jVar);
            }
        }
        return arrayList;
    }

    public void j(final Context context, final String str, final int i) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.xt.r.1
            @Override // java.lang.Runnable
            public void run() {
                r.this.j(context, str, 2, i, (cw) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context, String str, int i, int i2, cw cwVar) {
        int iXt = xt(str, i2);
        if (!cw(str, i2)) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- 配置未开启预加载缓存，req_type: " + iXt);
            if (cwVar != null) {
                cwVar.j(str, false, 0, null);
                return;
            }
            return;
        }
        Boolean bool = this.ae.get(str);
        if (bool != null && bool.booleanValue()) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- 已发起过预缓存，还未使用掉，此次不发起");
            if (cwVar != null) {
                cwVar.j(str, true, 0, null);
                return;
            }
            return;
        }
        com.bytedance.msdk.api.j.xt xtVar = this.r.get(str);
        if (xtVar == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- 预缓存取消，adslot为null，rit：" + str);
            return;
        }
        com.bytedance.msdk.api.j.xt xtVar2 = new com.bytedance.msdk.api.j.xt(xtVar);
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- 预缓存开始请求, req_type: " + iXt);
        com.bytedance.msdk.core.up.xt.xt xtVarJ = up.j(context, str, xtVar2.f());
        this.tl.put(str, xtVarJ);
        this.ae.put(str, Boolean.TRUE);
        xtVar2.r(str);
        xtVar2.xt(i);
        xtVar2.m(3);
        xtVarJ.j(context, xtVar2, cwVar);
        m(str);
    }

    public void j(int i) {
        this.oq = i;
    }

    public void j(final Activity activity, final List<jy> list, final int i, final int i2) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.xt.r.3
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.g) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "注意：预加载preload只能调用一次");
                    return;
                }
                if (activity == null) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "预加载preload传入的activity不能是null");
                    return;
                }
                List list2 = list;
                if (list2 == null || list2.size() <= 0) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "预加载preload传入的requestInfos不能是null或者size为0");
                    return;
                }
                r.this.g = true;
                r.this.vl = i;
                r.this.jy = i2;
                r.this.qv = new ArrayList();
                for (jy jyVar : list) {
                    if (jyVar != null && jyVar.xt() != null) {
                        r.this.qv.addAll(jyVar.xt());
                    }
                }
                int i3 = i;
                int i4 = (i3 <= 0 || i3 > 20) ? 2 : i3;
                int i5 = i2;
                int i6 = (i5 <= 0 || i5 > 10) ? 2 : i5;
                List listJ = r.this.j((List<jy>) list);
                if (listJ.isEmpty()) {
                    return;
                }
                r.this.new j(activity, listJ, i4, i6, new xt() { // from class: com.bytedance.msdk.core.up.xt.r.3.1
                    @Override // com.bytedance.msdk.core.up.xt.r.xt
                    public void j(boolean z) {
                        if (z) {
                            return;
                        }
                        com.bytedance.msdk.core.g.up.r().j(r.this.up);
                    }
                }).j();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<jy> j(List<jy> list) {
        ArrayList arrayList = new ArrayList();
        int i = this.oq;
        HashSet hashSet = new HashSet();
        for (jy jyVar : list) {
            if (arrayList.size() >= i) {
                break;
            }
            if (jyVar != null && jyVar.xt() != null) {
                for (String str : jyVar.xt()) {
                    if (arrayList.size() < i) {
                        if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                            hashSet.add(str);
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(str);
                            arrayList.add(new jy(jyVar.j(), arrayList2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public void j(Context context, String str, int i, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.xt.cw cwVar, cw cwVar2) {
        com.bytedance.msdk.core.up.xt.cw cwVarJ = m.j(i, context, str, xtVar == null ? 0 : xtVar.f());
        if (cwVarJ != null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 预缓存补充请求发起 reqType: " + i);
            cwVarJ.j(xtVar, cwVar, cwVar2);
        }
    }
}
