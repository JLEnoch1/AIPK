package com.bytedance.msdk.core.up.j;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.msdk.api.j.xt;
import com.bytedance.msdk.api.r.qv;
import com.bytedance.msdk.core.oq.g;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.up.xt.ae;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.la;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.core.up.j {
    private static volatile j tl;
    private final String[] j = {MediationConstant.ADN_UNITY, MediationConstant.ADN_KS};
    private final Map<String, Integer> xt = new HashMap();
    private final Map<String, Integer> cw = new HashMap();
    private final Map<String, CopyOnWriteArrayList<ae>> r = new ConcurrentHashMap();
    private final Map<String, oq> up = new HashMap();
    private final Map<String, String> m = new HashMap();
    private final Map<String, Integer> ae = new HashMap();
    private final Comparator<ae> g = new Comparator<ae>() { // from class: com.bytedance.msdk.core.up.j.j.4
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(ae aeVar, ae aeVar2) {
            cw cwVar;
            if (aeVar == null || aeVar2 == null || (cwVar = aeVar.j) == null || aeVar2.j == null) {
                return 0;
            }
            return ((int) cwVar.sm()) - ((int) aeVar2.j.sm());
        }
    };

    private j() {
    }

    public void cw(String str, String str2, int i) {
        this.xt.put(str + HXBridgeUtil.UNDERLINE_STR + str2, Integer.valueOf(i));
    }

    public void m(String str, String str2, int i) {
        this.cw.put(str + HXBridgeUtil.UNDERLINE_STR + str2, Integer.valueOf(i));
    }

    public boolean r(String str, String str2, int i) {
        if (i == 2) {
            return false;
        }
        Integer num = this.xt.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        return num != null && (num.intValue() == 1 || num.intValue() == 2);
    }

    public int up(String str, String str2, int i) {
        if (i == 2) {
            return 0;
        }
        Integer num = this.xt.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public void xt() {
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.j.j.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int iA;
                String strV;
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用lowMemory，start clean");
                int i2 = 0;
                int i3 = 0;
                for (Map.Entry entry : j.this.r.entrySet()) {
                    List<ae> list = (List) entry.getValue();
                    if (list != null && list.size() > 0) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理前, 缓存总数: " + list.size());
                        int i4 = 1;
                        int i5 = 0;
                        for (ae aeVar : list) {
                            if (aeVar != null && aeVar.j != null) {
                                if (aeVar.r() != null) {
                                    strV = aeVar.r().v();
                                    iA = aeVar.r().a();
                                } else {
                                    iA = i4;
                                    strV = "";
                                }
                                if (aeVar.j.qb() || !aeVar.j.wq(strV)) {
                                    list.remove(aeVar);
                                    i5++;
                                }
                                i4 = iA;
                            }
                        }
                        if (list.size() > i4) {
                            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理无效广告后仍需清理，缓存总数: " + list.size() + "，adCount: " + i4 + ", invalidCnt: " + i5);
                            i = 0;
                            for (ae aeVar2 : list) {
                                if (list.size() <= i4) {
                                    break;
                                }
                                list.remove(aeVar2);
                                i++;
                            }
                        } else {
                            i = 0;
                        }
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理后，缓存总数: " + list.size() + ", adCount: " + i4 + ", invalidCnt: " + i5 + ", foceCleanCnt：" + i);
                        i2 += i5;
                        i3 += i;
                    }
                    l.j(i2, i3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, List<ae>> xt(List<cw> list, String str, xt xtVar, int i, cw cwVar) {
        HashMap map = new HashMap();
        for (cw cwVar2 : list) {
            if (cwVar2 != null && cwVar2 != cwVar) {
                cwVar2.j(false);
            }
            if (cwVar2 != null && cwVar2 != cwVar && up(str, cwVar2.qa(), i) == 2 && cwVar2.wq(str) && !cwVar2.qb()) {
                List list2 = (List) map.get(cwVar2.qa());
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ae(cwVar2, 0L, xtVar));
                    map.put(cwVar2.qa(), arrayList);
                } else {
                    list2.add(new ae(cwVar2, 0L, xtVar));
                }
            }
        }
        return map;
    }

    public boolean cw(String str, String str2) {
        Integer num = this.cw.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        return num != null && num.intValue() == 1;
    }

    public void r(String str, String str2) {
        this.m.put(str, str2);
    }

    public oq up(String str, String str2) {
        return this.up.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
    }

    public static j j() {
        if (tl == null) {
            synchronized (j.class) {
                if (tl == null) {
                    tl = new j();
                }
            }
        }
        return tl;
    }

    public void j(String str, String str2, oq oqVar, int i) {
        if (oqVar != null) {
            this.up.put(str + HXBridgeUtil.UNDERLINE_STR + str2, oqVar);
        }
        this.ae.put(str2, Integer.valueOf(i));
    }

    private int xt(String str, xt xtVar, boolean z) {
        boolean zJ;
        int i;
        CopyOnWriteArrayList<ae> copyOnWriteArrayList = this.r.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            String strV = xtVar != null ? xtVar.v() : "";
            ArrayList arrayList = new ArrayList();
            ae aeVar = null;
            boolean z2 = false;
            for (ae aeVar2 : copyOnWriteArrayList) {
                Integer numM = aeVar2.j.m();
                int iIntValue = numM != null ? numM.intValue() : 0;
                if (iIntValue == 4) {
                    zJ = j(strV, aeVar2.j);
                } else {
                    zJ = iIntValue != 2;
                }
                if (!zJ) {
                    if (com.bytedance.msdk.core.up.j.j(aeVar2.r(), xtVar, aeVar2.j)) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:复用成功：--------" + aeVar2.j.ff() + ", adSlotId: " + str);
                        z2 = true;
                    } else {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:AdSlot不符合 -------: " + aeVar2.j.ff() + ", adSlotId: " + str);
                        i = 6;
                    }
                } else {
                    copyOnWriteArrayList.remove(aeVar2);
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:广告过期了 -------: " + aeVar2.j.ff() + ", adSlotId: " + str);
                    i = 5;
                }
                if (aeVar == null) {
                    aeVar = aeVar2;
                }
                com.bytedance.msdk.core.up.xt.j jVar = new com.bytedance.msdk.core.up.xt.j();
                jVar.r(aeVar2.j.wi());
                jVar.up(aeVar2.j.d());
                jVar.xt(aeVar2.j.qa());
                jVar.xt(i);
                jVar.j(aeVar2.j.qb() ? 1 : 0);
                arrayList.add(jVar);
            }
            if (z2) {
                return 3;
            }
            if (z && aeVar != null) {
                com.bytedance.msdk.up.m.j(xtVar, aeVar.j, j(arrayList));
            }
            return 2;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:当前没有广告缓存 -------adnSlotId: " + str);
        return 1;
    }

    public String j(String str) {
        return this.m.get(str);
    }

    public void j(final String str, final xt xtVar, final Map<String, Object> map, final boolean z, final qv qvVar, final g gVar, final Context context) {
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.j.j.2
            @Override // java.lang.Runnable
            public void run() {
                String strFf;
                String strJ;
                ae aeVar;
                List<ae> list = (List) j.this.r.get(str);
                ArrayList arrayList = new ArrayList();
                if (list != null && list.size() > 0) {
                    for (ae aeVar2 : list) {
                        if (aeVar2 != null && aeVar2.j.qb()) {
                            list.remove(aeVar2);
                            arrayList.add(aeVar2);
                        }
                    }
                }
                boolean z2 = false;
                if (com.bytedance.msdk.j.up.cw.xt()) {
                    if (arrayList.size() <= 0 || (aeVar = (ae) arrayList.get(0)) == null) {
                        strFf = "";
                        strJ = strFf;
                    } else {
                        strJ = com.bytedance.msdk.xt.j.j(aeVar.j.om(), aeVar.j.rh());
                        strFf = aeVar.j.ff();
                    }
                    StringBuilder sb = new StringBuilder("--==-- 广告复用:show时缓存移除 -----：");
                    sb.append(strFf);
                    sb.append(", ");
                    sb.append(strJ);
                    sb.append(", ");
                    sb.append(str);
                    sb.append(arrayList.size() > 0 ? ", size: " + arrayList.size() : "移除广告数为0");
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, sb.toString());
                }
                xt xtVar2 = xtVar;
                String strV = xtVar2 != null ? xtVar2.v() : "";
                xt xtVar3 = xtVar;
                int iF = xtVar3 != null ? xtVar3.f() : 0;
                xt xtVar4 = xtVar;
                boolean z3 = xtVar4 == null || xtVar4.f() == 1;
                if (!com.bytedance.msdk.core.xt.xt().j(strV, str, iF) && z) {
                    z2 = true;
                }
                if (!xtVar.sm() && z2 && !z3 && j.this.cw(strV, str)) {
                    j.this.j(str, xtVar, (Map<String, Object>) map, context, qvVar, gVar);
                    return;
                }
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，因为：已发起waterfall预加载，或feed多广告，或未开启adn预加载，或是banner轮播 --: " + str);
            }
        });
    }

    public void j(final List<cw> list, final String str, final xt xtVar, final int i, final cw cwVar) {
        if (list == null || list.isEmpty() || xtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.up.j.j.3
            @Override // java.lang.Runnable
            public void run() {
                for (Map.Entry entry : j.this.xt(list, str, xtVar, i, cwVar).entrySet()) {
                    String str2 = (String) entry.getKey();
                    List<ae> list2 = (List) entry.getValue();
                    if (!TextUtils.isEmpty(str2) && list2 != null && list2.size() > 0) {
                        j.this.j(str2, list2, true);
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用，show后放回复用池：adnSlotId:" + str2 + ", 个数：" + list2.size());
                    }
                }
            }
        });
    }

    public void j(String str, List<ae> list, boolean z) {
        if (list == null || list.size() <= 0) {
            return;
        }
        CopyOnWriteArrayList<ae> copyOnWriteArrayList = this.r.get(str);
        if (copyOnWriteArrayList != null) {
            for (ae aeVar : list) {
                if (!j(copyOnWriteArrayList, aeVar)) {
                    copyOnWriteArrayList.add(aeVar);
                }
            }
        } else {
            this.r.put(str, new CopyOnWriteArrayList<>(list));
        }
        if (z) {
            la.j(this.r.get(str), this.g);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.msdk.core.up.j.j$j, reason: collision with other inner class name */
    private class C0238j implements com.bytedance.msdk.cw.j.xt {
        private long ae = System.currentTimeMillis();
        private final xt cw;
        int j;
        private g m;
        private oq r;
        private com.bytedance.msdk.cw.m.xt.xt up;

        C0238j(xt xtVar, oq oqVar, com.bytedance.msdk.cw.m.xt.xt xtVar2, g gVar, int i) {
            this.cw = xtVar;
            this.r = oqVar;
            this.up = xtVar2;
            this.j = i;
            this.m = gVar;
        }

        @Override // com.bytedance.msdk.cw.j.xt
        public void j(cw cwVar, String str) {
        }

        @Override // com.bytedance.msdk.cw.j.xt
        public void j(List<cw> list) {
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (cw cwVar : list) {
                if (cwVar != null) {
                    oq oqVar = this.r;
                    com.bytedance.msdk.cw.tl.cw.j(cwVar, this.cw, this.up, this.m, oqVar != null ? j.this.j(oqVar.w()) : "");
                    cwVar.j(SystemClock.elapsedRealtime());
                    arrayList.add(new ae(cwVar, 0L, this.cw));
                }
            }
            if (arrayList.size() > 0) {
                cw cwVar2 = ((ae) arrayList.get(0)).j;
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求广告load成功 --- " + cwVar2.ff() + ", adType: " + com.bytedance.msdk.xt.j.j(cwVar2.om(), cwVar2.rh()) + ", adnSlotId: " + cwVar2.qa() + ", ad个数: " + arrayList.size());
                j.this.j(cwVar2.qa(), (List<ae>) arrayList, false);
            }
            com.bytedance.msdk.up.m.j(list.get(0), AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, "load success", System.currentTimeMillis() - this.ae, this.cw, this.j, list.size(), 0, (String) null, -1L, -1L);
        }

        @Override // com.bytedance.msdk.cw.j.xt
        public void j(com.bytedance.msdk.api.j jVar) {
            if (jVar != null && this.r != null) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求广告load失败 --- " + this.r.i() + ", " + this.r.w() + ", " + com.bytedance.msdk.xt.j.j(this.r.jy(), this.r.m()) + ", errCode: " + jVar.cw + ",msg=" + jVar.r);
            }
            com.bytedance.msdk.up.m.j(jVar, this.cw, this.r, this.j, 4, 1, j.j().j(this.r.w()), System.currentTimeMillis() - this.ae, (String) null, (String) null, (String) null, 0L);
        }

        @Override // com.bytedance.msdk.cw.j.xt
        public void j(List<cw> list, com.bytedance.msdk.api.j jVar) {
            if (list == null || list.size() <= 0) {
                return;
            }
            for (cw cwVar : list) {
                oq oqVar = this.r;
                com.bytedance.msdk.cw.tl.cw.j(cwVar, this.cw, this.up, this.m, oqVar != null ? j.this.j(oqVar.w()) : "");
                cwVar.g(true);
            }
            cw cwVar2 = list.get(0);
            if (cwVar2 != null) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求广告cache成功 --- " + cwVar2.ff() + ", adType: " + com.bytedance.msdk.xt.j.j(cwVar2.om(), cwVar2.rh()) + ", adnSlotId: " + cwVar2.qa() + ", ad个数: " + list.size());
            }
            com.bytedance.msdk.up.m.j(this.cw, cwVar2, this.r);
        }
    }

    private boolean j(List<ae> list, ae aeVar) {
        for (ae aeVar2 : list) {
            if (aeVar2 != null && aeVar != null && aeVar2.j == aeVar.j) {
                return true;
            }
        }
        return false;
    }

    public synchronized List<ae> j(String str, xt xtVar, int i) {
        CopyOnWriteArrayList<ae> copyOnWriteArrayList = this.r.get(str);
        if (copyOnWriteArrayList == null) {
            return null;
        }
        int iA = xtVar != null ? xtVar.a() : 1;
        ArrayList arrayList = new ArrayList();
        int iUp = up(xtVar != null ? xtVar.v() : "", str, i);
        if (iUp == 1) {
            for (int i2 = 0; arrayList.size() < iA && i2 < copyOnWriteArrayList.size(); i2++) {
                if (!copyOnWriteArrayList.get(i2).cw() && com.bytedance.msdk.core.up.j.j(copyOnWriteArrayList.get(i2).r(), xtVar, copyOnWriteArrayList.get(i2).j)) {
                    arrayList.add(copyOnWriteArrayList.get(i2));
                }
            }
            for (int i3 = 0; arrayList.size() < iA && i3 < copyOnWriteArrayList.size(); i3++) {
                if (copyOnWriteArrayList.get(i3).cw() && com.bytedance.msdk.core.up.j.j(copyOnWriteArrayList.get(i3).r(), xtVar, copyOnWriteArrayList.get(i3).j)) {
                    arrayList.add(copyOnWriteArrayList.get(i3));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ae) it.next()).j(true);
            }
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 复用模式1，不从复用池移除，获取缓存: " + str + ", " + arrayList.size());
        } else if (iUp == 2) {
            for (ae aeVar : copyOnWriteArrayList) {
                if (arrayList.size() >= iA) {
                    break;
                }
                if (aeVar.ae() && aeVar.j != null) {
                    com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 复用模式2，广告：" + aeVar.xt() + "  adnName:" + aeVar.j.zz() + " showSort:" + aeVar.j.d() + " 暂不可用， 已经被使用中...");
                }
                if (com.bytedance.msdk.core.up.j.j(aeVar.r(), xtVar, aeVar.j) && !aeVar.ae()) {
                    copyOnWriteArrayList.remove(aeVar);
                    arrayList.add(aeVar);
                }
            }
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 复用模式2，从复用池移除，获取缓存: " + str + ", " + arrayList.size());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((ae) it2.next()).xt(true);
        }
        return arrayList;
    }

    public synchronized int j(String str, xt xtVar, boolean z) {
        if (xt(xtVar != null ? xtVar.v() : "", str) == 0) {
            return xt(str, xtVar, z);
        }
        CopyOnWriteArrayList<ae> copyOnWriteArrayList = this.r.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            ae aeVar = null;
            ArrayList arrayList = z ? new ArrayList() : null;
            boolean z2 = false;
            for (ae aeVar2 : copyOnWriteArrayList) {
                int iJ = j(aeVar2, aeVar2.r(), xtVar, "广告复用");
                if (iJ == -1) {
                    z2 = true;
                } else {
                    if (iJ != 6) {
                        copyOnWriteArrayList.remove(aeVar2);
                    }
                    if (z) {
                        if (aeVar == null) {
                            aeVar = aeVar2;
                        }
                        com.bytedance.msdk.core.up.xt.j jVar = new com.bytedance.msdk.core.up.xt.j();
                        jVar.r(aeVar2.j.wi());
                        jVar.up(aeVar2.j.d());
                        jVar.xt(aeVar2.j.qa());
                        jVar.xt(iJ);
                        jVar.j(aeVar2.j.qb() ? 1 : 0);
                        arrayList.add(jVar);
                    }
                }
            }
            if (z2) {
                return 3;
            }
            if (z && aeVar != null) {
                com.bytedance.msdk.up.m.j(xtVar, aeVar.j, j(arrayList));
            }
            return 2;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:当前没有广告缓存 -------adnSlotId: " + str);
        return 1;
    }

    private String j(List<com.bytedance.msdk.core.up.xt.j> list) {
        if (list.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).j());
                if (i == list.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            try {
                return new JSONArray(sb.toString()).toString();
            } catch (JSONException e) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用：adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return list.size() > 0 ? "json error" : StringUtil.EMPTY_LIST_STRING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, xt xtVar, Map<String, Object> map, Context context, qv qvVar, g gVar) {
        String strJ;
        if (xtVar == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，adSlot为空 -------: " + str);
            return;
        }
        if (context == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，context为null -------: " + str);
            return;
        }
        oq oqVarUp = up(xtVar.v(), str);
        if (oqVarUp != null) {
            try {
                strJ = com.bytedance.msdk.core.ae.cw.j(oqVarUp.ae(), com.bytedance.msdk.core.ae.cw.j(oqVarUp.az()), com.bytedance.msdk.xt.j.j(oqVarUp.jy(), oqVarUp.m()));
            } catch (Throwable th) {
                vl.j(th);
                strJ = null;
            }
        } else {
            strJ = null;
        }
        if (!TextUtils.isEmpty(strJ) && com.bytedance.msdk.core.ae.cw.xt(strJ) && oqVarUp != null) {
            for (String str2 : this.j) {
                if (TextUtils.equals(str2, oqVarUp.az())) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，" + str2 + "为单例模式 -------: " + str);
                    return;
                }
            }
            int iIntValue = this.ae.get(str) != null ? this.ae.get(str).intValue() : -1;
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求开始 -------: " + str);
            com.bytedance.msdk.cw.m.xt.xt xtVarJ = com.bytedance.msdk.cw.m.xt.xt.j(oqVarUp, (com.bytedance.msdk.cw.xt.xt.j) null);
            xtVarJ.cw(4);
            xtVarJ.xt(1);
            com.bytedance.msdk.cw.j.j jVarJ = com.bytedance.msdk.cw.tl.cw.j(xtVarJ, xtVar, new C0238j(xtVar, oqVarUp, xtVarJ, gVar, iIntValue));
            if (jVarJ != null) {
                if (!com.bytedance.msdk.core.tl.qv.j().cw(xtVar.v(), oqVarUp.w())) {
                    com.bytedance.msdk.j.up.cw.j("TMe", "adn 代码位预请求触发次数拦截............");
                    Pair<String, String> pairJ = com.bytedance.msdk.core.tl.qv.j().j(xtVar.v(), oqVarUp.w());
                    if (pairJ != null) {
                        com.bytedance.msdk.api.xt.xt xtVar2 = new com.bytedance.msdk.api.xt.xt(41041, com.bytedance.msdk.api.j.j(41041), (String) pairJ.second, (String) pairJ.first);
                        com.bytedance.msdk.up.m.j(oqVarUp, xtVar, j().j(oqVarUp.w()), true, 2, iIntValue, 4, 1, (com.bytedance.msdk.api.j) xtVar2, -1L, false, false);
                        com.bytedance.msdk.up.m.j(xtVar2, xtVar, oqVarUp, iIntValue, 4, 1, j().j(oqVarUp.w()), 0L, (String) null, (String) null, (String) null, 0L);
                        return;
                    }
                    return;
                }
                com.bytedance.msdk.up.m.j(oqVarUp, xtVar, j().j(oqVarUp.w()), xtVarJ.up(), 3, xtVarJ.cw(), 4, 1, (com.bytedance.msdk.api.j) null, xtVarJ.r(), false, false);
                jVarJ.j(context, xtVarJ, xtVar, com.bytedance.msdk.cw.tl.cw.j(xtVarJ, xtVar, map));
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求已发完 -------: " + str);
                return;
            }
            com.bytedance.msdk.up.m.j(oqVarUp, xtVar, 4, 1);
            return;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，className或wfcBean为空, className: " + strJ + ", wfcBean: " + oqVarUp + ", adnSlotId: " + str);
    }
}
