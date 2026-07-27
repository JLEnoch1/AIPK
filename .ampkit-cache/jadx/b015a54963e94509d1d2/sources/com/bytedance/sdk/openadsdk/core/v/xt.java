package com.bytedance.sdk.openadsdk.core.v;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.ugeno.ae;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {

    public interface j {
        void j(int i, String str);

        void j(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.v.xt$xt, reason: collision with other inner class name */
    public interface InterfaceC0367xt {
        void j();

        void j(JSONObject jSONObject);
    }

    public static void j(com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar, InterfaceC0367xt interfaceC0367xt) {
        if (jVar != null) {
            j(jVar.cw(), jVar.j(), jVar.xt(), interfaceC0367xt);
        } else if (interfaceC0367xt != null) {
            interfaceC0367xt.j();
        }
    }

    public static void j(String str, final String str2, final String str3, final InterfaceC0367xt interfaceC0367xt) {
        if (TextUtils.isEmpty(str)) {
            if (interfaceC0367xt != null) {
                interfaceC0367xt.j();
            }
        } else {
            com.bytedance.sdk.component.g.xt.cw cwVarCw = up.j().xt().cw();
            cwVarCw.j(str);
            cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.v.xt.1
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                    if (xtVar == null) {
                        return;
                    }
                    if (!xtVar.tl()) {
                        InterfaceC0367xt interfaceC0367xt2 = interfaceC0367xt;
                        if (interfaceC0367xt2 != null) {
                            interfaceC0367xt2.j();
                            return;
                        }
                        return;
                    }
                    String strR = xtVar.r();
                    ae.j().j(str2, str3, strR);
                    if (interfaceC0367xt != null) {
                        try {
                            interfaceC0367xt.j(new JSONObject(strR));
                        } catch (JSONException e) {
                            vl.j(e);
                            interfaceC0367xt.j();
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                    InterfaceC0367xt interfaceC0367xt2 = interfaceC0367xt;
                    if (interfaceC0367xt2 != null) {
                        interfaceC0367xt2.j();
                    }
                }
            });
        }
    }

    public static void j(n nVar, JSONObject jSONObject, final com.bytedance.sdk.openadsdk.core.w.cw cwVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (cwVar == null) {
            return;
        }
        if (nVar != null) {
            try {
                if (!TextUtils.isEmpty(nVar.os())) {
                    int iTl = uf.tl(nVar);
                    com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = nVar.rr();
                    if (xtVarRr != null) {
                        xtVar = xtVarRr;
                    }
                    nd ndVar = new nd();
                    ndVar.r = 2;
                    if (hh.m(nVar) != null) {
                        ndVar.m = 2;
                    }
                    JSONObject jSONObjectAg = nVar.ag();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        Iterator<String> itKeys = jSONObjectAg.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObjectAg.opt(next));
                        }
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                    if (jSONObject != null) {
                        Iterator<String> itKeys2 = jSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            jSONObject2.put(next2, jSONObject.opt(next2));
                        }
                    }
                    ndVar.vl = jSONObject2;
                    v.j().j(xtVar, ndVar, iTl, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.v.xt.2
                        @Override // com.bytedance.sdk.openadsdk.core.s.xt
                        public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                            cwVar.j(false, null, false);
                            xtVar2.j(i);
                            com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar2);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.s.xt
                        public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                            if (jVar.xt() != null && !jVar.xt().isEmpty()) {
                                cwVar.j(true, jVar.xt(), false);
                                return;
                            }
                            cwVar.j(false, null, false);
                            xtVar2.j(-3);
                            com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar2);
                        }
                    });
                    return;
                }
            } catch (Exception e2) {
                vl.cw("PageNetUtils", "get ads error", e2);
                return;
            }
        }
        cwVar.j(false, null, false);
    }

    public static void j(String str, final j jVar) {
        com.bytedance.sdk.component.g.xt.cw cwVarCw = up.j().xt().cw();
        cwVarCw.j(str);
        cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.v.xt.3
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                if (xtVar == null || !xtVar.tl()) {
                    j jVar2 = jVar;
                    if (jVar2 == null || xtVar == null) {
                        return;
                    }
                    jVar2.j(xtVar.j(), xtVar.xt());
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(xtVar.r());
                    j jVar3 = jVar;
                    if (jVar3 != null) {
                        jVar3.j(jSONObject);
                    }
                } catch (JSONException e) {
                    vl.j(e);
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j(601, iOException.getMessage());
                }
            }
        });
    }
}
