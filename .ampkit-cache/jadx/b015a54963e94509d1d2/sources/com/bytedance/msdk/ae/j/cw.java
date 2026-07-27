package com.bytedance.msdk.ae.j;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.tl.jy;
import com.bytedance.msdk.core.tl.qv;
import com.bytedance.msdk.cw.tl.r;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static volatile cw j;
    private volatile Map<Integer, l> xt = new ConcurrentHashMap();
    private Map<String, com.bytedance.msdk.core.oq.xt> cw = new ConcurrentHashMap();

    private cw() {
    }

    private void cw(final JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        m.r(new Runnable() { // from class: com.bytedance.msdk.ae.j.cw.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.ae.xt.xt.j().j(jSONArray);
            }
        });
    }

    private synchronized void xt(JSONArray jSONArray) {
        if (jSONArray != null) {
            if (jSONArray.length() > 0) {
                try {
                    this.cw.clear();
                    r.xt.clear();
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.core.oq.xt.j(jSONObject, false);
                        if (xtVarJ != null && !TextUtils.isEmpty(xtVarJ.rn())) {
                            this.cw.put(xtVarJ.rn(), xtVarJ);
                            concurrentHashMap.put(xtVarJ.rn(), jSONObject.toString());
                        }
                    }
                    j(concurrentHashMap);
                    r.j();
                    com.bytedance.msdk.ae.j.j().j("prime_rit_count", jSONArray.length());
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
    }

    public synchronized boolean cw() {
        return com.bytedance.msdk.ae.j.j().xt("prime_rit_count", -1) <= 0;
    }

    public static cw j() {
        if (j == null) {
            synchronized (cw.class) {
                if (j == null) {
                    j = new cw();
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized l j(int i) {
        l lVarJ;
        lVarJ = this.xt.get(Integer.valueOf(i));
        if (lVarJ == null) {
            lVarJ = com.bytedance.msdk.ae.j.j(i);
            this.xt.put(Integer.valueOf(i), lVarJ);
        }
        return lVarJ;
    }

    public synchronized void j(JSONArray jSONArray) {
        xt(jSONArray);
        cw(jSONArray);
    }

    public synchronized com.bytedance.msdk.core.oq.xt j(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.msdk.core.oq.xt xtVarAe = this.cw.get(str);
        if (xtVarAe == null && (xtVarAe = com.bytedance.msdk.core.oq.xt.ae(j(i, str))) != null) {
            this.cw.put(str, xtVarAe);
        }
        if (i2 == 102) {
            return xtVarAe;
        }
        com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.core.g.r.j(xtVarAe, i2);
        return xtVarJ != null ? xtVarJ : xtVarAe;
    }

    public synchronized void xt() {
        Map<String, com.bytedance.msdk.core.oq.xt> map = this.cw;
        if (map != null) {
            map.clear();
        }
    }

    private String j(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            arrayList.add(1);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(5);
            arrayList.add(7);
            arrayList.add(8);
            arrayList.add(9);
            arrayList.add(10);
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strXt = j(((Integer) it.next()).intValue()).xt(str);
            if (!TextUtils.isEmpty(strXt)) {
                return strXt;
            }
        }
        return null;
    }

    private synchronized void j(final Map<String, String> map) {
        if (map != null) {
            if (map.size() != 0) {
                m.r(new Runnable() { // from class: com.bytedance.msdk.ae.j.cw.2
                    @Override // java.lang.Runnable
                    public void run() {
                        for (Map.Entry entry : map.entrySet()) {
                            try {
                                String str = (String) entry.getKey();
                                String str2 = (String) entry.getValue();
                                com.bytedance.msdk.core.oq.xt xtVar = (com.bytedance.msdk.core.oq.xt) cw.this.cw.get(str);
                                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && xtVar != null) {
                                    cw.this.j(xtVar.wq()).j(str, str2);
                                    cw.this.j(xtVar);
                                }
                            } catch (Throwable th) {
                                vl.j(th);
                            }
                        }
                        map.clear();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(com.bytedance.msdk.core.oq.xt xtVar) {
        if (xtVar != null) {
            if (xtVar.rn() != null) {
                if (xtVar.oq()) {
                    if (jy.j().j(xtVar.g())) {
                        jy.j().xt(xtVar.g());
                    }
                    if (jy.j().j(xtVar.tl())) {
                        jy.j().xt(xtVar.tl());
                    }
                } else {
                    jy.j().r(xtVar.rn());
                    jy.j().g(xtVar.rn());
                }
                for (oq oqVar : xtVar.ol()) {
                    if (oqVar.r()) {
                        if (com.bytedance.msdk.core.tl.vl.j().j(oqVar.cw())) {
                            com.bytedance.msdk.core.tl.vl.j().xt(oqVar.cw());
                        }
                        if (qv.j().j(oqVar.xt())) {
                            qv.j().xt(oqVar.xt());
                        }
                    } else {
                        com.bytedance.msdk.core.tl.vl.j().delete(xtVar.rn(), oqVar.w());
                        qv.j().delete(xtVar.rn(), oqVar.w());
                    }
                }
            }
        }
    }
}
