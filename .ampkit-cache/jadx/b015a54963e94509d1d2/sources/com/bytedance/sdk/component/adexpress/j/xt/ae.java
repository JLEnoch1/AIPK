package com.bytedance.sdk.component.adexpress.j.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static volatile ae j;
    private AtomicBoolean xt = new AtomicBoolean(false);

    public interface j {
        void j();

        void xt();
    }

    private ae() {
    }

    private JSONObject cw(String str) {
        com.bytedance.sdk.component.adexpress.j.j.cw cwVarCw = com.bytedance.sdk.component.adexpress.j.j.j.j().cw();
        if (cwVarCw == null) {
            return null;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarUp = cwVarCw.up();
        cwVarUp.j(str);
        com.bytedance.sdk.component.g.xt xtVarJ = cwVarUp.j();
        if (xtVarJ != null) {
            try {
                if (xtVarJ.tl() && xtVarJ.r() != null) {
                    return new JSONObject(xtVarJ.r());
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return null;
    }

    public Set<com.bytedance.sdk.component.adexpress.j.cw.xt> xt(String str) {
        return m.j().xt(str);
    }

    public static ae j() {
        if (j == null) {
            synchronized (ae.class) {
                if (j == null) {
                    j = new ae();
                }
            }
        }
        return j;
    }

    private void xt() {
        if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() == null) {
            return;
        }
        int iJ = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().j();
        if (iJ <= 0) {
            iJ = 100;
        }
        List<com.bytedance.sdk.component.adexpress.j.cw.xt> listXt = m.j().xt();
        if (listXt == null || listXt.isEmpty() || iJ >= listXt.size()) {
            if (listXt != null) {
                listXt.size();
                return;
            }
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.component.adexpress.j.cw.xt xtVar : listXt) {
            treeMap.put(xtVar.ae(), xtVar);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listXt.size() - (iJ * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).longValue();
                com.bytedance.sdk.component.adexpress.j.cw.xt xtVar2 = (com.bytedance.sdk.component.adexpress.j.cw.xt) entry.getValue();
                if (xtVar2 != null) {
                    hashSet.add(xtVar2.xt());
                }
            }
        }
        j(hashSet);
        this.xt.set(false);
    }

    public com.bytedance.sdk.component.adexpress.j.cw.xt j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m.j().j(str);
    }

    private JSONObject j(String str, j jVar) {
        if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() == null) {
            jVar.xt();
            return null;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarUp = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().up();
        cwVarUp.j(str);
        com.bytedance.sdk.component.g.xt xtVarJ = cwVarUp.j();
        if (xtVarJ != null) {
            try {
                if (xtVarJ.tl() && xtVarJ.r() != null) {
                    return new JSONObject(xtVarJ.r());
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        jVar.xt();
        return null;
    }

    private void xt(String str, String str2, String str3, String str4, String str5, String str6) {
        m.j().j(new com.bytedance.sdk.component.adexpress.j.cw.xt().j(str).xt(str2).cw(str3).r(str4).up(str5).m(str6).j(Long.valueOf(System.currentTimeMillis())), false);
        xt();
    }

    public void j(com.bytedance.sdk.component.adexpress.j.cw.r rVar, String str) {
        if (rVar == null) {
            vl.r("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str2 = rVar.j;
        final String str3 = rVar.cw;
        final String str4 = rVar.xt;
        final String str5 = rVar.r;
        final String str6 = rVar.up;
        final String strM = TextUtils.isEmpty(str) ? com.bytedance.sdk.component.adexpress.j.j.j.j().cw() != null ? com.bytedance.sdk.component.adexpress.j.j.j.j().cw().m() : "" : str;
        if (TextUtils.isEmpty(str2)) {
            vl.r("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            com.bytedance.sdk.component.adexpress.r.up.j(new g("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.j.xt.ae.1
                @Override // java.lang.Runnable
                public void run() {
                    ae.this.j(str2, str3, str4, str5, str6, strM);
                }
            }, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(String str, String str2, String str3, String str4, String str5, String str6) {
        if (j(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                xt(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            j(str2, str6, str);
        } else {
            xt(str6, str, str3, str2, str4, str5);
        }
        boolean zJ = tl.j(str5);
        if (!xt.up() || zJ) {
            up.xt().j(true);
        }
    }

    private void j(String str, String str2, String str3) {
        JSONObject jSONObjectCw;
        if (TextUtils.isEmpty(str) || (jSONObjectCw = cw(str)) == null) {
            return;
        }
        String strOptString = jSONObjectCw.optString(FileAttachment.KEY_MD5);
        String strOptString2 = jSONObjectCw.optString("version");
        String strOptString3 = jSONObjectCw.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.j.cw.xt xtVarJ = new com.bytedance.sdk.component.adexpress.j.cw.xt().j(str2).xt(str3).cw(strOptString).r(str).up(strOptString3).m(strOptString2).j(Long.valueOf(System.currentTimeMillis()));
        m.j().j(xtVarJ, false);
        xt();
        if (tl.j(strOptString2)) {
            xtVarJ.m(strOptString2);
            up.xt().j(true);
        }
    }

    public synchronized void j(String str, String str2, String str3, String str4, String str5, String str6, j jVar) {
        if (j(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                xt(str6, str, str3, str2, str4, str5);
                jVar.j();
            }
            jVar.j();
            return;
        }
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            j(str2, str6, str, jVar);
        } else {
            xt(str6, str, str3, str2, str4, str5);
            jVar.j();
        }
        boolean zJ = tl.j(str5);
        if (!xt.up() || zJ) {
            up.xt().j(true);
        }
    }

    private void j(String str, String str2, String str3, j jVar) {
        if (TextUtils.isEmpty(str)) {
            jVar.xt();
            return;
        }
        JSONObject jSONObjectJ = j(str, jVar);
        if (jSONObjectJ != null) {
            String strOptString = jSONObjectJ.optString(FileAttachment.KEY_MD5);
            String strOptString2 = jSONObjectJ.optString("version");
            String strOptString3 = jSONObjectJ.optString("data");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                com.bytedance.sdk.component.adexpress.j.cw.xt xtVarJ = new com.bytedance.sdk.component.adexpress.j.cw.xt().j(str2).xt(str3).cw(strOptString).r(str).up(strOptString3).m(strOptString2).j(Long.valueOf(System.currentTimeMillis()));
                if (xtVarJ != null && com.bytedance.sdk.component.adexpress.j.j.j.j().xt() != null) {
                    if (TextUtils.isEmpty(xtVarJ.xt())) {
                        jVar.xt();
                        return;
                    }
                    m.j().j(xtVarJ, false);
                    xt();
                    if (tl.j(strOptString2)) {
                        xtVarJ.m(strOptString2);
                        up.xt().j(true);
                    }
                    jVar.j();
                    return;
                }
                jVar.xt();
                return;
            }
            jVar.xt();
        }
    }

    public void j(Set<String> set) {
        try {
            m.j().j(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
