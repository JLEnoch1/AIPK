package com.bytedance.sdk.component.adexpress.j.xt;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.j.cw.j;
import com.bytedance.sdk.component.adexpress.r.oq;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    static Object j = new Object();

    public static String cw() {
        return m.cw();
    }

    @Deprecated
    private static String m() {
        com.bytedance.sdk.component.adexpress.j.cw.j jVarR = r();
        if (jVarR == null) {
            return null;
        }
        return jVarR.r();
    }

    public static com.bytedance.sdk.component.adexpress.j.cw.j r() {
        return up.xt().up();
    }

    public static boolean up() {
        return up.xt().r();
    }

    public static void xt() {
        try {
            tl.r();
            File fileAe = up.ae();
            if (fileAe == null || !fileAe.exists()) {
                return;
            }
            if (fileAe.getParentFile() != null) {
                com.bytedance.sdk.component.utils.m.cw(fileAe.getParentFile());
            } else {
                com.bytedance.sdk.component.utils.m.cw(fileAe);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean cw(String str) {
        com.bytedance.sdk.component.adexpress.j.cw.j jVarR;
        List<j.C0274j> resources;
        if (!up() || (jVarR = r()) == null || (resources = jVarR.getResources()) == null) {
            return false;
        }
        for (j.C0274j c0274j : resources) {
            if (c0274j != null && TextUtils.equals(str, c0274j.j())) {
                return true;
            }
        }
        return false;
    }

    public static void j() {
        up.xt();
    }

    private static File r(String str) {
        if (!up()) {
            return null;
        }
        for (j.C0274j c0274j : r().getResources()) {
            if (c0274j.j() != null && c0274j.j().equals(str)) {
                File file = new File(up.ae(), com.bytedance.sdk.component.utils.up.xt(c0274j.j()));
                String strJ = com.bytedance.sdk.component.utils.up.j(file);
                if (c0274j.xt() == null || !c0274j.xt().equals(strJ)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    private static File up(String str) {
        List<Pair<String, String>> listXt;
        j.xt xtVarUp = r().up();
        if (xtVarUp == null || (listXt = xtVarUp.xt()) == null || listXt.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : listXt) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(up.ae(), (String) pair.first);
            }
        }
        return null;
    }

    public static void j(com.bytedance.sdk.component.adexpress.j.cw.r rVar) {
        ae.j().j(rVar, rVar.m);
    }

    public static Set<com.bytedance.sdk.component.adexpress.j.cw.xt> j(String str, boolean z) {
        final Set<com.bytedance.sdk.component.adexpress.j.cw.xt> setXt = ae.j().xt(str);
        if (setXt != null && setXt.size() > 0) {
            if (z) {
                com.bytedance.sdk.component.adexpress.r.up.j(new g("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.j.xt.xt.1
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.xt((Set<com.bytedance.sdk.component.adexpress.j.cw.xt>) setXt);
                    }
                }, 5);
            } else {
                xt(setXt);
            }
        }
        return setXt;
    }

    public static boolean cw(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject == null || (objOpt = jSONObjectOptJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(Set<com.bytedance.sdk.component.adexpress.j.cw.xt> set) {
        try {
            for (com.bytedance.sdk.component.adexpress.j.cw.xt xtVar : set) {
                xtVar.j(Long.valueOf(System.currentTimeMillis()));
                m.j().j(xtVar, true);
            }
        } catch (Throwable unused) {
        }
    }

    public static com.bytedance.sdk.component.adexpress.j.cw.xt j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.j.cw.xt xtVarJ = ae.j().j(str);
        if (xtVarJ != null) {
            xtVarJ.j(Long.valueOf(System.currentTimeMillis()));
            j(xtVarJ);
        }
        return xtVarJ;
    }

    public static String xt(String str) {
        com.bytedance.sdk.component.adexpress.j.cw.j jVar;
        com.bytedance.sdk.component.adexpress.j.cw.j jVarR = r();
        if (jVarR == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Map<String, com.bytedance.sdk.component.adexpress.j.cw.j> mapJ = jVarR.j();
            if (mapJ == null || mapJ.size() <= 0 || (jVar = mapJ.get(str)) == null) {
                return null;
            }
            return jVar.r();
        }
        return m();
    }

    private static void j(final com.bytedance.sdk.component.adexpress.j.cw.xt xtVar) {
        com.bytedance.sdk.component.adexpress.r.up.j(new g("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.j.xt.xt.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (xt.j) {
                    m.j().j(xtVar, true);
                }
            }
        }, 10);
    }

    public static j j(String str, oq.j jVar, String str2, String str3) {
        File fileR;
        j jVar2 = new j();
        if (TextUtils.isEmpty(str3)) {
            fileR = null;
        } else {
            fileR = xt(str3, str);
            if (fileR != null) {
                jVar2.j(1);
            }
        }
        if (fileR == null && (fileR = up(str)) != null) {
            jVar2.j(3);
        }
        if (fileR == null && (fileR = r(str)) != null) {
            jVar2.j(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!j(str, str3)) {
                jVar2.j(4);
            }
        } else if (!cw(str)) {
            jVar2.j(6);
        }
        jVar2.getType();
        if (fileR != null) {
            try {
                jVar2.j(new WebResourceResponse(jVar.getType(), "utf-8", new FileInputStream(fileR)));
            } catch (Throwable th) {
                vl.cw("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return jVar2;
    }

    private static File xt(String str, String str2) {
        com.bytedance.sdk.component.adexpress.j.cw.j jVar;
        com.bytedance.sdk.component.adexpress.j.cw.j jVarR = r();
        if (jVarR == null || !up()) {
            return null;
        }
        Map<String, com.bytedance.sdk.component.adexpress.j.cw.j> mapJ = jVarR.j();
        if (mapJ.size() == 0 || (jVar = mapJ.get(str)) == null) {
            return null;
        }
        for (j.C0274j c0274j : jVar.getResources()) {
            if (c0274j.j() != null && c0274j.j().equals(str2)) {
                File file = new File(up.ae(), com.bytedance.sdk.component.utils.up.xt(c0274j.j()));
                String strJ = com.bytedance.sdk.component.utils.up.j(file);
                if (c0274j.xt() == null || !c0274j.xt().equals(strJ)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static boolean xt(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    private static boolean j(String str, String str2) {
        com.bytedance.sdk.component.adexpress.j.cw.j jVarR;
        com.bytedance.sdk.component.adexpress.j.cw.j jVar;
        if (!up() || (jVarR = r()) == null) {
            return false;
        }
        Map<String, com.bytedance.sdk.component.adexpress.j.cw.j> mapJ = jVarR.j();
        if (mapJ.size() == 0 || (jVar = mapJ.get(str2)) == null) {
            return false;
        }
        for (j.C0274j c0274j : jVar.getResources()) {
            if (c0274j != null && TextUtils.equals(str, c0274j.j())) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }
}
