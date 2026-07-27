package com.bytedance.sdk.openadsdk.core.nativeexpress.j;

import android.text.TextUtils;
import com.bytedance.sdk.component.g.xt.r;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.tj.rr;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.v.up;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static volatile xt j;

    public interface j {
    }

    private void xt(String str, String str2, String str3, String str4, String str5) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.j.j();
        jVar.cw(str).up(str3).r(str4).xt(str2).j(str5).j(Long.valueOf(System.currentTimeMillis()));
        cw.j().j(jVar, false);
        xt();
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public void j(rr rrVar, String str, String str2) {
        if (rrVar == null) {
            return;
        }
        if (TextUtils.isEmpty(rrVar.j())) {
            vl.r("UGTemplateManager", "save ugen template error : tmpId is empty");
            return;
        }
        final String str3 = str2 + HXBridgeUtil.UNDERLINE_STR + rrVar.j();
        final String strCw = rrVar.cw();
        final String strXt = rrVar.xt();
        final String strR = rrVar.r();
        if (TextUtils.isEmpty(str) && str2.equals("ad")) {
            str = oq.i().f();
        }
        final String str4 = str;
        ae.j(new g("saveUGenTemplate") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                xt.this.j(str3, strCw, strXt, strR, str4);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt() {
        int iZs = v.xt().zs();
        if (iZs <= 0) {
            iZs = 100;
        }
        List<com.bytedance.sdk.openadsdk.core.nativeexpress.j.j> listXt = cw.j().xt();
        if (listXt == null || listXt.isEmpty() || iZs >= listXt.size()) {
            if (listXt != null) {
                listXt.size();
                return;
            }
            return;
        }
        int size = (int) (listXt.size() - (iZs * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVar : listXt) {
            treeMap.put(jVar.r(), jVar);
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVar2 = (com.bytedance.sdk.openadsdk.core.nativeexpress.j.j) entry.getValue();
                if (jVar2 != null) {
                    hashSet.add(jVar2.j());
                }
            }
        }
        j(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, String str2, String str3, String str4, String str5) {
        if (j(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            xt(str2, str3, str5, str4, str);
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            j(str2, str, str3, str5, (j) null);
        } else {
            xt(str2, str3, str5, str4, str);
        }
    }

    private void j(final String str, final String str2, final String str3, final String str4, final j jVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarCw = up.j().xt().cw();
        cwVarCw.j(str);
        cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.2
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                if (xtVar != null && xtVar.tl()) {
                    String strR = xtVar.r();
                    if (TextUtils.isEmpty(strR)) {
                        return;
                    }
                    cw.j().j(new com.bytedance.sdk.openadsdk.core.nativeexpress.j.j().j(str2).xt(str3).cw(str).up(str4).r(strR).j(Long.valueOf(System.currentTimeMillis())), false);
                    xt.this.xt();
                    if (jVar != null) {
                        try {
                            new JSONObject(strR);
                        } catch (JSONException unused) {
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(r rVar, IOException iOException) {
                if (jVar != null) {
                    iOException.getMessage();
                }
            }
        });
    }

    public Set<com.bytedance.sdk.openadsdk.core.nativeexpress.j.j> j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return cw.j().j(str);
    }

    public String j(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVarJ = j(str + HXBridgeUtil.UNDERLINE_STR + str2, str3);
        if (jVarJ == null) {
            return null;
        }
        j(jVarJ);
        return jVarJ.up();
    }

    private com.bytedance.sdk.openadsdk.core.nativeexpress.j.j j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return cw.j().j(str, str2);
    }

    private void j(final com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVar) {
        jVar.j(Long.valueOf(System.currentTimeMillis()));
        ae.j(new g("updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.3
            @Override // java.lang.Runnable
            public void run() {
                cw.j().j(jVar, true);
            }
        }, 10);
    }

    public void j(Set<String> set) {
        try {
            cw.j().j(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
