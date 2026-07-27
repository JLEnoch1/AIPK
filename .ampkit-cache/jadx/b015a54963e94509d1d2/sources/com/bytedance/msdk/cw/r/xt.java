package com.bytedance.msdk.cw.r;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.msdk.tl.i;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.p;
import com.bytedance.msdk.tl.tj;
import com.bytedance.msdk.tl.ws;
import com.bytedance.msdk.tl.x;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt implements com.bytedance.msdk.cw.xt.j.j {
    protected com.bytedance.msdk.core.oq.xt ae;
    protected com.bytedance.msdk.cw.m.j.xt cw;
    protected com.bytedance.msdk.j.xt.m g;
    protected com.bytedance.msdk.api.r.j.xt jy;
    protected com.bytedance.msdk.api.j.xt m;
    protected com.bytedance.msdk.xt.cw r;
    protected SoftReference<Context> tl;
    protected String up;
    protected com.bytedance.sdk.openadsdk.i.cw.j.xt ws;
    protected boolean oq = false;
    protected int qv = 0;
    protected volatile boolean vl = false;
    private final Comparator<com.bytedance.msdk.core.oq.oq> j = new Comparator<com.bytedance.msdk.core.oq.oq>() { // from class: com.bytedance.msdk.cw.r.xt.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(com.bytedance.msdk.core.oq.oq oqVar, com.bytedance.msdk.core.oq.oq oqVar2) {
            int iX;
            int iX2;
            if (oqVar.x() == oqVar2.x()) {
                iX = oqVar.ch();
                iX2 = oqVar2.ch();
            } else {
                iX = oqVar.x();
                iX2 = oqVar2.x();
            }
            return iX - iX2;
        }
    };
    protected final Comparator<com.bytedance.msdk.core.oq.oq> az = new Comparator<com.bytedance.msdk.core.oq.oq>() { // from class: com.bytedance.msdk.cw.r.xt.2
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(com.bytedance.msdk.core.oq.oq oqVar, com.bytedance.msdk.core.oq.oq oqVar2) {
            if (oqVar.v() > oqVar2.v()) {
                return -1;
            }
            return oqVar.v() < oqVar2.v() ? 1 : 0;
        }
    };

    public xt(Context context) {
        this.tl = new SoftReference<>(context);
    }

    private com.bytedance.msdk.xt.cw cw(com.bytedance.msdk.xt.cw cwVar) {
        LinkedList<com.bytedance.msdk.xt.cw> linkedList = new LinkedList();
        com.bytedance.msdk.cw.m.j.xt xtVar = this.cw;
        if (xtVar != null) {
            if (xtVar.oq() != null && this.cw.oq().size() != 0) {
                linkedList.addAll(this.cw.oq());
            }
            if (this.cw.tl() != null && this.cw.tl().size() != 0) {
                linkedList.addAll(this.cw.tl());
            }
            if (this.cw.ae() != null && this.cw.ae().size() != 0) {
                linkedList.addAll(this.cw.ae());
            }
        }
        com.bytedance.msdk.xt.cw cwVar2 = null;
        if (linkedList.size() != 0 && cwVar != null) {
            double dT = Double.MIN_NORMAL;
            for (com.bytedance.msdk.xt.cw cwVar3 : linkedList) {
                if (cwVar3.t() < cwVar.t() && cwVar3.t() > dT) {
                    dT = cwVar3.t();
                    cwVar2 = cwVar3;
                }
            }
        }
        return cwVar2;
    }

    @DungeonFlag
    private void r(com.bytedance.msdk.xt.cw cwVar) {
        HashMap map;
        if (cwVar == null || this.m == null) {
            return;
        }
        if (TextUtils.equals(cwVar.zz(), "xiaomi")) {
            HashMap map2 = new HashMap();
            map2.put(MediationConstant.KEY_ECPM, Long.valueOf((long) cwVar.t()));
            cwVar.xt(map2);
            return;
        }
        if (this.m.ed()) {
            if (cwVar.yl() || cwVar.oy() || cwVar.qo()) {
                if (TextUtils.equals(cwVar.zz(), MediationConstant.ADN_BAIDU)) {
                    map = new HashMap();
                    if (com.bytedance.msdk.core.xt.xt().k()) {
                        com.bytedance.msdk.xt.cw cwVarCw = cw(cwVar);
                        map.put(MediationConstant.KEY_ECPM, Integer.valueOf(cwVarCw != null ? (int) cwVarCw.t() : 0));
                        map.put("adn", 10);
                        map.put("ad_t", 7);
                        map.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        map.put("bid_t", 3);
                    } else if (com.bytedance.msdk.core.xt.xt().ff()) {
                        com.bytedance.msdk.xt.cw cwVarCw2 = cw(cwVar);
                        int iT = cwVarCw2 != null ? (int) cwVarCw2.t() : 0;
                        int iT2 = (int) cwVar.t();
                        int iNextInt = new SecureRandom().nextInt(21) + 10;
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "-------baidu_bid_win firstAdEcpm = " + iT2 + " secondAdEcpm =" + iT + " randomNumber = " + iNextInt);
                        map.put(MediationConstant.KEY_ECPM, Integer.valueOf(Math.max(iT2 - iNextInt, iT)));
                        map.put("adn", 10);
                        map.put("ad_t", 7);
                        map.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        map.put("bid_t", 4);
                    } else {
                        map.put(MediationConstant.KEY_ECPM, 0);
                        map.put("adn", 10);
                        map.put("ad_t", 7);
                        map.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        map.put("bid_t", 4);
                    }
                } else if (TextUtils.equals(cwVar.zz(), MediationConstant.ADN_KS)) {
                    map = new HashMap();
                    if (com.bytedance.msdk.core.xt.xt().ry()) {
                        com.bytedance.msdk.xt.cw cwVarCw3 = cw(cwVar);
                        map.put("bidEcpm", Double.valueOf(cwVar.t()));
                        map.put("lossBidEcpm", Double.valueOf(cwVarCw3 != null ? cwVarCw3.t() : 0.0d));
                    } else {
                        map.put("bidEcpm", 0);
                        map.put("lossBidEcpm", 0);
                    }
                } else {
                    map = null;
                }
                cwVar.xt(map);
            }
        }
    }

    public static int xt(String str) {
        if (!com.bytedance.msdk.core.tl.jy.j().tl(str)) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--: 命中展示频次");
            return 840041;
        }
        if (com.bytedance.msdk.core.tl.jy.j().cw(str)) {
            return 0;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--: 命中展示间隔");
        return 840042;
    }

    @Override // com.bytedance.msdk.cw.xt.j.j
    public void ae() {
    }

    public com.bytedance.msdk.api.cw av() {
        List<com.bytedance.msdk.xt.cw> listKt;
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        if ((xtVar != null && !xtVar.sm() && !com.bytedance.msdk.core.xt.xt().x()) || (listKt = this.cw.kt()) == null || listKt.size() == 0) {
            return null;
        }
        return ws.j(this.m, listKt.get(0), false);
    }

    public com.bytedance.msdk.api.cw az() {
        if (this.r == null || i.j()) {
            return null;
        }
        return ws.j(this.m, this.r, true);
    }

    protected com.bytedance.msdk.cw.cw.j.ae g() {
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "ad load start.....");
        if (com.bytedance.msdk.core.xt.xt().la()) {
            com.bytedance.msdk.up.m.j((com.bytedance.msdk.xt.cw) null, this.cw.mi(), mi.j(), 3);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bytedance.msdk.cw.cw.j.qv());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.vl());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.up());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.cw());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.jy());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.m());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.tl());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.xt());
        arrayList.add(new com.bytedance.msdk.cw.cw.j.r());
        com.bytedance.msdk.cw.cw.j.ae aeVar = new com.bytedance.msdk.cw.cw.j.ae(arrayList);
        aeVar.j(this.cw);
        return aeVar;
    }

    public int i() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.rr();
        }
        return -1;
    }

    protected void j(com.bytedance.msdk.api.j.xt xtVar) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = com.bytedance.msdk.cw.m.j.xt.j(this.tl, xtVar, this);
        this.cw = xtVarJ;
        com.bytedance.msdk.api.j.xt xtVarMi = xtVarJ.mi();
        this.m = xtVarMi;
        this.up = xtVarMi.v();
        this.cw.p().put("allow_show_close_btn", Boolean.valueOf(xtVar.w()));
        this.ae = this.cw.vl();
    }

    @Override // com.bytedance.msdk.cw.xt.j.j
    public void j(@Nullable String str) {
    }

    @Override // com.bytedance.msdk.cw.xt.j.j
    public void j(@Nullable List<com.bytedance.msdk.xt.cw> list, @Nullable com.bytedance.msdk.api.j jVar) {
    }

    protected boolean jy() {
        boolean zCw = x.cw(com.bytedance.msdk.core.xt.getContext());
        boolean zXt = x.xt(com.bytedance.msdk.core.xt.getContext());
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up) + "setting 下发是否为弱网执行：" + com.bytedance.msdk.core.xt.xt().vl() + "，当前网络环境：2G-type=" + zCw + ",3G-type=" + zXt);
        if (com.bytedance.msdk.core.xt.xt().vl()) {
            return zCw || zXt;
        }
        return false;
    }

    public com.bytedance.msdk.api.j.xt kt() {
        return this.m;
    }

    public int mi() {
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        if (xtVar != null) {
            return xtVar.up();
        }
        return 0;
    }

    public List<com.bytedance.msdk.api.xt> oq() {
        return this.cw.ch();
    }

    public List<com.bytedance.msdk.api.cw> qv() {
        if (!com.bytedance.msdk.core.xt.xt().x()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.msdk.xt.cw cwVar : this.cw.oq()) {
            if (cwVar != null) {
                arrayList.add(ws.j(this.m, cwVar, false));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.msdk.cw.xt.j.j
    public void tl() {
    }

    public List<com.bytedance.msdk.api.cw> vl() {
        if (!com.bytedance.msdk.core.xt.xt().x()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.msdk.xt.cw cwVar : this.cw.kt()) {
            if (cwVar != null) {
                arrayList.add(ws.j(this.m, cwVar, false));
            }
        }
        return arrayList;
    }

    public Map<String, Object> w() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        Map<String, Object> mapP = cwVar != null ? cwVar.p() : null;
        if (mapP == null) {
            mapP = cw(this.up);
        }
        com.bytedance.msdk.xt.cw cwVar2 = this.r;
        if (cwVar2 != null && cwVar2.b() != null) {
            mapP.putAll(this.r.b());
        }
        if (i.j()) {
            String strJ = i.j(ws.j(this.m, this.r, true));
            if (!TextUtils.isEmpty(strJ)) {
                mapP.put("get_show_ecpm_info", strJ);
            }
        }
        return mapP;
    }

    protected List<com.bytedance.msdk.core.oq.oq> ws() {
        com.bytedance.msdk.core.oq.xt xtVar = this.ae;
        if (xtVar == null || xtVar.ol() == null || this.ae.ol().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.msdk.core.oq.oq oqVar : this.ae.ol()) {
            if (oqVar != null && oqVar.mi() == 100) {
                arrayList.add(oqVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.msdk.cw.xt.j.j
    public void xt(@NonNull com.bytedance.msdk.api.j jVar) {
    }

    public HashMap<String, com.bytedance.msdk.xt.cw> xt(List<com.bytedance.msdk.xt.cw> list) {
        HashMap<String, com.bytedance.msdk.xt.cw> map = new HashMap<>();
        if (list != null && list.size() > 0) {
            for (com.bytedance.msdk.xt.cw cwVar : list) {
                if (cwVar != null) {
                    map.put(cwVar.qa(), cwVar);
                }
            }
        }
        return map;
    }

    public void j() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.w();
        }
        this.cw.ed();
        this.g = null;
    }

    public void xt(com.bytedance.msdk.xt.cw cwVar) {
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        int iTl = cwVar.tl(xtVar != null ? xtVar.j() : null);
        cwVar.g(3);
        cwVar.oq(iTl);
    }

    public void j(com.bytedance.msdk.xt.cw cwVar) {
        if (com.bytedance.msdk.core.xt.xt().la()) {
            com.bytedance.msdk.up.m.j(cwVar, this.m, mi.j(), 2);
        }
    }

    @DungeonFlag
    public void j(List<com.bytedance.msdk.xt.cw> list) {
        boolean z;
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.msdk.core.r.j.j(this.m, this.ae, list, this.cw.oq());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            r((com.bytedance.msdk.xt.cw) it.next());
        }
        if (this.cw.oq().size() == 0) {
            return;
        }
        ArrayList<com.bytedance.msdk.xt.cw> arrayList2 = new ArrayList();
        arrayList2.addAll(this.cw.oq());
        com.bytedance.msdk.xt.cw cwVarCw = cw(list);
        for (com.bytedance.msdk.xt.cw cwVar : arrayList2) {
            Iterator<com.bytedance.msdk.xt.cw> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                com.bytedance.msdk.xt.cw next = it2.next();
                if (next != null && cwVar != null && next == cwVar) {
                    z = false;
                    break;
                }
            }
            if (z) {
                j(cwVarCw, cwVar, 1);
            }
        }
    }

    public List<com.bytedance.msdk.core.oq.oq> xt() {
        boolean z;
        List<com.bytedance.msdk.core.oq.oq> arrayList = new ArrayList<>();
        com.bytedance.msdk.cw.m.j.xt xtVar = this.cw;
        if (xtVar == null || this.ae == null || xtVar.m()) {
            return arrayList;
        }
        Map<Integer, List<com.bytedance.msdk.core.oq.oq>> mapCh = this.ae.ch();
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : mapCh.keySet()) {
            if (num != null) {
                arrayList2.add(num);
            }
        }
        com.bytedance.msdk.core.ae.xt.j(arrayList2);
        int i = 0;
        if (arrayList2.size() > 0) {
            int i2 = 0;
            z = false;
            while (i < arrayList2.size()) {
                Integer num2 = (Integer) arrayList2.get(i);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (iIntValue == -100) {
                        i2 = 1;
                    }
                    if (iIntValue < -100) {
                        z = true;
                    }
                    if (mapCh.get(Integer.valueOf(iIntValue)) != null) {
                        arrayList.addAll(mapCh.get(Integer.valueOf(iIntValue)));
                    }
                }
                i++;
            }
            i = i2;
        } else {
            z = false;
        }
        if (i == 0 && this.ae.h() && !p.xt(this.cw.oq())) {
            for (com.bytedance.msdk.xt.cw cwVar : this.cw.oq()) {
                if (this.ae != null && (cwVar.yl() || cwVar.oy())) {
                    com.bytedance.msdk.core.oq.oq oqVarM = this.ae.m(cwVar.qa());
                    if (oqVarM != null) {
                        arrayList.add(oqVarM);
                    }
                }
            }
        }
        if (!z) {
            List<com.bytedance.msdk.core.oq.oq> listWs = ws();
            if (!p.j(listWs)) {
                arrayList.addAll(listWs);
            }
        }
        Iterator<com.bytedance.msdk.core.oq.oq> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                it.remove();
            }
        }
        if (!this.ae.p() && !this.ae.h()) {
            Collections.sort(arrayList, this.j);
            return arrayList;
        }
        return r(arrayList);
    }

    private com.bytedance.msdk.xt.cw cw(List<com.bytedance.msdk.xt.cw> list) {
        com.bytedance.msdk.xt.cw cwVar = null;
        if (list != null && list.size() != 0) {
            if (list.size() == 1) {
                return list.get(0);
            }
            double dT = Double.MIN_NORMAL;
            for (com.bytedance.msdk.xt.cw cwVar2 : list) {
                if (cwVar2.t() > dT) {
                    dT = cwVar2.t();
                    cwVar = cwVar2;
                }
            }
        }
        return cwVar;
    }

    public static Map<String, Object> cw(String str) {
        tj tjVar = new tj();
        tjVar.put(MediationConstant.KEY_GM_PRIME_RIT, str);
        return tjVar;
    }

    @DungeonFlag
    protected void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.xt.cw cwVar2, int i) {
        if (cwVar2 == null || this.m == null || i <= 0) {
            return;
        }
        if (TextUtils.equals(cwVar2.zz(), "xiaomi")) {
            HashMap map = new HashMap();
            map.put(MediationConstant.KEY_ECPM, Long.valueOf(cwVar != null ? (long) cwVar.t() : 0L));
            map.put(MediationConstant.KEY_REASON, "其他");
            map.put("adn_id", 1);
            cwVar2.j((Map<String, Object>) map);
            return;
        }
        if (this.m.ed()) {
            HashMap map2 = new HashMap();
            map2.put(MediationConstant.BIDDING_LOSE_REASON, com.bytedance.sdk.openadsdk.core.wq.j.xt.j(i));
            map2.put("bidding_lose_reason_NUM", Integer.valueOf(i));
            if (TextUtils.equals(cwVar2.zz(), MediationConstant.ADN_BAIDU)) {
                if (com.bytedance.msdk.core.xt.xt().k()) {
                    map2.put(MediationConstant.KEY_ECPM, Integer.valueOf(cwVar != null ? (int) cwVar.t() : 0));
                    map2.put("adn", 10);
                    map2.put("ad_t", 7);
                    map2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    map2.put("bid_t", 3);
                    map2.put(MediationConstant.KEY_REASON, 203);
                    map2.put("is_s", 1);
                    map2.put("is_c", 2);
                } else if (com.bytedance.msdk.core.xt.xt().ff()) {
                    map2.put(MediationConstant.KEY_ECPM, Integer.valueOf(cwVar != null ? (int) cwVar.t() : 0));
                    map2.put("adn", 10);
                    map2.put("ad_t", 7);
                    map2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    map2.put("bid_t", 4);
                    map2.put(MediationConstant.KEY_REASON, 203);
                    map2.put("is_s", 1);
                    map2.put("is_c", 2);
                } else {
                    map2.put(MediationConstant.KEY_ECPM, 0);
                    map2.put("adn", 10);
                    map2.put("ad_t", 7);
                    map2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    map2.put("bid_t", 4);
                    map2.put(MediationConstant.KEY_REASON, 203);
                    map2.put("is_s", 1);
                    map2.put("is_c", 2);
                }
            } else if (TextUtils.equals(cwVar2.zz(), MediationConstant.ADN_KS)) {
                if (com.bytedance.msdk.core.xt.xt().ry()) {
                    map2.put("failureCode", 2);
                    map2.put("bidEcpm", Double.valueOf(cwVar != null ? cwVar.t() : 0.0d));
                    map2.put("adType", 2);
                    map2.put(MediationConstant.KEY_ADN_NAME, "other");
                } else {
                    map2.put("failureCode", 0);
                    map2.put("bidEcpm", 0);
                    map2.put("adType", 2);
                    map2.put(MediationConstant.KEY_ADN_NAME, "other");
                }
            }
            cwVar2.j((Map<String, Object>) map2);
        }
    }

    private List<com.bytedance.msdk.core.oq.oq> r(List<com.bytedance.msdk.core.oq.oq> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.bytedance.msdk.core.oq.oq> it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.msdk.core.oq.oq next = it.next();
            if (next.gq()) {
                it.remove();
                arrayList2.add(next);
            } else if (next.h() || next.rn() || next.la()) {
                it.remove();
                com.bytedance.msdk.core.oq.oq oqVar = new com.bytedance.msdk.core.oq.oq();
                oqVar.up(next.w());
                oqVar.oq(next.mi());
                oqVar.cw(next.az());
                oqVar.r(next.tl());
                oqVar.j(next.ae());
                oqVar.qv(next.x());
                oqVar.vl(next.ch());
                oqVar.g(next.jy());
                StringBuilder sb = new StringBuilder();
                sb.append(next.v());
                oqVar.m(sb.toString());
                oqVar.xt(next.ws());
                oqVar.ae(next.s());
                oqVar.tl(next.a());
                oqVar.j(next.l());
                com.bytedance.msdk.xt.cw cwVarJ = j(oqVar);
                if (cwVarJ != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cwVarJ.uq());
                    oqVar.m(sb2.toString());
                }
                arrayList.add(oqVar);
            }
        }
        list.addAll(arrayList);
        Collections.sort(list, this.az);
        Collections.sort(arrayList2, this.j);
        list.addAll(0, arrayList2);
        return list;
    }

    private com.bytedance.msdk.xt.cw j(com.bytedance.msdk.core.oq.oq oqVar) {
        if (oqVar == null) {
            return null;
        }
        String strW = oqVar.w();
        String strCw = oqVar.l() != null ? oqVar.l().cw() : null;
        if (TextUtils.isEmpty(strW)) {
            return null;
        }
        for (com.bytedance.msdk.xt.cw cwVar : this.cw.ae()) {
            if (cwVar != null && strW.equals(cwVar.qa())) {
                return cwVar;
            }
        }
        for (com.bytedance.msdk.xt.cw cwVar2 : this.cw.tl()) {
            if (cwVar2 != null && strW.equals(cwVar2.qa())) {
                return cwVar2;
            }
        }
        for (com.bytedance.msdk.xt.cw cwVar3 : this.cw.oq()) {
            if (cwVar3 != null) {
                if (cwVar3.qo() && !TextUtils.isEmpty(strCw) && !TextUtils.isEmpty(cwVar3.gx())) {
                    if (strW.equals(cwVar3.qa()) && strCw.equals(cwVar3.gx())) {
                        return cwVar3;
                    }
                } else if (strW.equals(cwVar3.qa())) {
                    return cwVar3;
                }
            }
        }
        return null;
    }

    public void j(com.bytedance.msdk.api.r.j.xt xtVar) {
        this.jy = xtVar;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        this.ws = xtVar;
    }
}
