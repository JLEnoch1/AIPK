package com.bytedance.adsdk.ugeno.up;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.up.cw.xt;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.adsdk.ugeno.up.xt.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g implements qv {
    private com.bytedance.adsdk.ugeno.xt.cw cw;
    private j j;
    private boolean m;
    private com.bytedance.adsdk.ugeno.cw.m r;
    private boolean up;
    private Map<String, List<com.bytedance.adsdk.ugeno.up.cw.xt>> xt;

    public static class j {
        public Map<String, List<com.bytedance.adsdk.ugeno.up.cw.xt>> j;
        public Map<String, com.bytedance.adsdk.ugeno.up.cw.xt> xt;

        public j(Map<String, List<com.bytedance.adsdk.ugeno.up.cw.xt>> map, Map<String, com.bytedance.adsdk.ugeno.up.cw.xt> map2) {
            this.j = map;
            this.xt = map2;
        }
    }

    public g(com.bytedance.adsdk.ugeno.xt.cw cwVar, j jVar) {
        this.cw = cwVar;
        this.j = jVar;
        if (jVar != null) {
            this.xt = jVar.j;
        }
    }

    public void cw() {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> value;
        j jVar = this.j;
        if (jVar == null) {
            return;
        }
        for (Map.Entry<String, List<com.bytedance.adsdk.ugeno.up.cw.xt>> entry : jVar.j.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : value) {
                    if (xtVar instanceof com.bytedance.adsdk.ugeno.up.cw.cw) {
                        xtVar.j(this);
                        xtVar.j(new Object[0]);
                    }
                }
            }
        }
    }

    public void j(com.bytedance.adsdk.ugeno.cw.m mVar) {
        this.r = mVar;
    }

    public void r() {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ = j("animateState");
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : listJ) {
            if (xtVar != null) {
                xtVar.j(this);
                xtVar.j(new Object[0]);
            }
        }
    }

    public void up() {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ = j("timer");
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : listJ) {
            if (xtVar != null) {
                xtVar.j(this);
                xtVar.j(new Object[0]);
            }
        }
    }

    public void xt() {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ = j("twist");
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : listJ) {
            if (xtVar != null) {
                xtVar.j(this);
                xtVar.j(new Object[0]);
            }
        }
    }

    public void j() {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ = j("shake");
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : listJ) {
            if (xtVar != null) {
                xtVar.j(this);
                xtVar.j(new Object[0]);
            }
        }
    }

    public boolean j(MotionEvent motionEvent) {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ = j("touchStart");
        if (listJ != null && !listJ.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : listJ) {
                if (xtVar instanceof com.bytedance.adsdk.ugeno.up.cw.tl) {
                    xtVar.j(this);
                    xtVar.j(motionEvent);
                }
            }
        }
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ2 = j("touchEnd");
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ3 = j("tap");
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listJ4 = j("slide");
        if (listJ != null && !listJ.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar2 : listJ2) {
                if (xtVar2 instanceof com.bytedance.adsdk.ugeno.up.cw.ae) {
                    xtVar2.j(this);
                    this.m = xtVar2.j(motionEvent);
                }
            }
        }
        if ((listJ3 != null && !listJ3.isEmpty()) || (listJ4 != null && !listJ4.isEmpty())) {
            if (this.m && motionEvent.getAction() == 1) {
                return true;
            }
            if (listJ3 != null && !listJ3.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar3 : listJ3) {
                    if (xtVar3 instanceof com.bytedance.adsdk.ugeno.up.cw.up) {
                        xtVar3.j(this);
                        this.up = xtVar3.j(motionEvent);
                    }
                }
            }
            if (this.up) {
                return true;
            }
            if (listJ4 != null && !listJ4.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar4 : listJ4) {
                    if (xtVar4 instanceof com.bytedance.adsdk.ugeno.up.cw.r) {
                        xtVar4.j(this);
                        return xtVar4.j(motionEvent);
                    }
                }
            }
            return this.up;
        }
        return this.m;
    }

    private void j(String str, List<m.j> list) {
        com.bytedance.adsdk.ugeno.up.xt.j jVarJ;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (m.j jVar : list) {
            if (jVar != null && (jVarJ = j.C0202j.j(this.cw, str, jVar)) != null) {
                jVarJ.j();
                jVarJ.xt();
            }
        }
    }

    public List<com.bytedance.adsdk.ugeno.up.cw.xt> j(String str) {
        Map<String, List<com.bytedance.adsdk.ugeno.up.cw.xt>> map = this.xt;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.xt.get(str);
    }

    @Override // com.bytedance.adsdk.ugeno.up.qv
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, List<m.j> list) {
        j(str, list);
    }

    public static g j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str) {
        com.bytedance.adsdk.ugeno.up.cw.xt xtVarJ;
        if (cwVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                j jVar = new j(new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (xtVarJ = xt.j.j(cwVar.g().getContext(), cwVar, jSONObjectOptJSONObject, cwVar.oq())) != null) {
                        if (jVar.j.containsKey(xtVarJ.ae())) {
                            List<com.bytedance.adsdk.ugeno.up.cw.xt> list = jVar.j.get(xtVarJ.ae());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(xtVarJ);
                                jVar.j.put(xtVarJ.ae(), arrayList);
                            } else {
                                list.add(xtVarJ);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(xtVarJ);
                            jVar.j.put(xtVarJ.ae(), arrayList2);
                        }
                        jVar.xt.put(xtVarJ.tl(), xtVarJ);
                    }
                }
                return new g(cwVar, jVar);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
        return null;
    }
}
