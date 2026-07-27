package com.bytedance.sdk.openadsdk.core.ugeno;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import anet.channel.strategy.dispatch.DispatchConstants;
import anetwork.channel.util.RequestConstant;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.nativeexpress.av;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.aq;
import com.bytedance.sdk.openadsdk.core.tj.ch;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    private static AtomicInteger j = new AtomicInteger();
    private static final HashSet<String> xt;

    static {
        HashSet<String> hashSet = new HashSet<>();
        xt = hashSet;
        hashSet.add("1473");
        hashSet.add("3682");
        hashSet.add("4760");
    }

    public static boolean ae(n nVar) {
        return (nVar == null || nVar.l() != 1 || kt.j(nVar)) ? false : true;
    }

    public static boolean g(n nVar) {
        return nVar != null && hh.xt(nVar) == 7;
    }

    public static int j(n nVar) {
        com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH;
        JSONObject jSONObjectCw;
        int iOptInt;
        if (nVar == null || (jVarH = nVar.h()) == null || (jSONObjectCw = jVarH.cw()) == null || (iOptInt = jSONObjectCw.optInt("pre_request_ad_num", 4)) <= 0) {
            return 4;
        }
        return iOptInt;
    }

    public static boolean m(n nVar) {
        if (nVar == null) {
            return false;
        }
        return ae(nVar) || tl(nVar);
    }

    public static boolean oq(n nVar) {
        return nVar != null && hh.xt(nVar) == 10;
    }

    public static boolean qv(n nVar) {
        return (hh.m(nVar) == null || xt(hh.m(nVar).oq(), hh.m(nVar).g()) == null) ? false : true;
    }

    public static boolean r(n nVar) {
        if (nVar == null) {
            return false;
        }
        int iL = nVar.l();
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVarP = nVar.p();
        return jVarP != null && iL == 1 && jVarP.r() == 3;
    }

    public static boolean tl(n nVar) {
        return nVar != null && nVar.kt() > 0;
    }

    public static boolean up(n nVar) {
        if (nVar == null) {
            return false;
        }
        int iL = nVar.l();
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVarP = nVar.p();
        return jVarP != null && iL == 1 && jVarP.r() == 2;
    }

    public static boolean vl(n nVar) {
        return (nVar == null || nVar.qn() == null) ? false : true;
    }

    public static boolean cw(n nVar) {
        if (nVar == null) {
            return false;
        }
        int iL = nVar.l();
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVarP = nVar.p();
        return jVarP != null && iL == 1 && jVarP.r() == 4;
    }

    public static boolean xt(n nVar) {
        com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH;
        JSONObject jSONObjectCw;
        return (nVar == null || (jVarH = nVar.h()) == null || (jSONObjectCw = jVarH.cw()) == null || jSONObjectCw.optInt("reward_slide_type", 0) != 1) ? false : true;
    }

    public static JSONObject j(n nVar, View view, boolean z) {
        int i;
        JSONObject jSONObjectTv = nVar.tv();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            com.bytedance.sdk.openadsdk.core.p.j jVarW = v.xt().w(String.valueOf(uf.g(nVar)));
            if (com.bytedance.sdk.openadsdk.core.component.reward.r.r.j(nVar) == 4) {
                i = jVarW.cw;
            } else {
                i = jVarW.qv;
            }
            if (uf.up(nVar)) {
                i = jVarW.cw;
            }
            boolean z2 = false;
            jSONObject.put("voice_control", i == 1);
            Context context = v.getContext();
            jSONObject3.put(MediaFormat.KEY_WIDTH, ed.r(context, ed.r(context)));
            jSONObject3.put(MediaFormat.KEY_HEIGHT, ed.r(context, ed.up(context)));
            if (view != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(MediaFormat.KEY_WIDTH, ed.r(context, width) * 1.0f);
                jSONObject4.put(MediaFormat.KEY_HEIGHT, ed.r(context, height) * 1.0f);
                jSONObject2.put("content_size", jSONObject4);
            }
            jSONObject2.put("screen_size", jSONObject3);
            jSONObjectTv.put("env_info", jSONObject2);
            jSONObjectTv.put("setting", jSONObject);
            jSONObjectTv.put("meta_hashcode", nVar.ae());
            if (z && v.xt().xw()) {
                z2 = true;
            }
            jSONObjectTv.put("gesture_through_enable", z2);
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObjectTv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(final String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
        if (cwVarCw == null) {
            return;
        }
        cwVarCw.j(str2);
        cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.2
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                if (xtVar != null) {
                    try {
                        if (!xtVar.tl() || xtVar.r() == null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.xt.j().j(str, xtVar.r());
                    } catch (Exception unused) {
                    }
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(String str, String str2, av avVar) {
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
        if (cwVarCw == null) {
            if (avVar != null) {
                avVar.xt();
                return;
            }
            return;
        }
        cwVarCw.j(str2);
        com.bytedance.sdk.component.g.xt xtVarJ = cwVarCw.j();
        if (xtVarJ != null) {
            try {
                if (xtVarJ.tl() && xtVarJ.r() != null) {
                    com.bytedance.sdk.openadsdk.core.xt.j().j(str, xtVarJ.r());
                    if (avVar != null) {
                        avVar.j();
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                vl.j(e);
                if (avVar != null) {
                    avVar.xt();
                    return;
                }
                return;
            }
        }
        if (avVar != null) {
            avVar.xt();
        }
    }

    public static JSONObject xt(String str, String str2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        if (xtVarJ == null) {
            return null;
        }
        try {
            return new JSONObject(xtVarJ.xt(str, ""));
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static int xt(Context context, n nVar, String str) {
        if (nVar == null) {
            return -1;
        }
        ch chVarQn = nVar.qn();
        if (chVarQn == null) {
            return -2;
        }
        if (TextUtils.isEmpty(str)) {
            return -3;
        }
        if (str.length() > 15) {
            return 4;
        }
        if (context != null && context.getResources().getConfiguration().orientation != 1) {
            return 9;
        }
        String strXt = chVarQn.xt();
        if (xt(chVarQn.cw(), strXt) == null) {
            return TextUtils.isEmpty(strXt) ? 2 : 3;
        }
        return 1;
    }

    public static void j(List<n> list, av avVar) {
        if (list == null || list.size() <= 0) {
            if (avVar != null) {
                avVar.xt();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (n nVar : list) {
            if (hh.m(nVar) != null && g(nVar) && (!TextUtils.isEmpty(hh.m(nVar).g()) || !TextUtils.isEmpty(hh.m(nVar).oq()))) {
                arrayList.add(hh.m(nVar));
            }
        }
        if (arrayList.size() <= 0) {
            avVar.xt();
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j((aq) it.next(), avVar);
        }
    }

    public static void j(aq aqVar) {
        com.bytedance.sdk.component.r.j.xt xtVarJ;
        if (aqVar == null) {
            return;
        }
        final String strG = aqVar.g();
        final String strOq = aqVar.oq();
        if ((TextUtils.isEmpty(strG) && TextUtils.isEmpty(strOq)) || (xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j()) == null) {
            return;
        }
        if (TextUtils.isEmpty(strOq) || TextUtils.isEmpty(xtVarJ.xt(strOq, ""))) {
            com.bytedance.sdk.component.oq.ae.j(new com.bytedance.sdk.component.oq.g("saveUGenoTemplate") { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.1
                @Override // java.lang.Runnable
                public void run() {
                    oq.r(strOq, strG);
                }
            }, 10);
        }
    }

    public static void j(String str, String str2) {
        com.bytedance.sdk.component.r.j.xt xtVarJ;
        if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || (xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j()) == null) {
            return;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(xtVarJ.xt(str2, ""))) {
            r(str2, str);
        }
    }

    public static void j(final String str, String str2, final cw cwVar) {
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
        if (cwVarCw == null) {
            return;
        }
        cwVarCw.j(str2);
        cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.3
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                String str3 = "tt_ugen_tpl";
                if (xtVar != null) {
                    try {
                        if (xtVar.tl() && xtVar.r() != null) {
                            com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
                            final String strR = xtVar.r();
                            xtVarJ.j(str, strR);
                            com.bytedance.sdk.component.utils.tl.xt().post(new com.bytedance.sdk.component.oq.g(str3) { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    cwVar.j(strR);
                                }
                            });
                            return;
                        }
                    } catch (Exception unused) {
                        com.bytedance.sdk.component.utils.tl.xt().post(new com.bytedance.sdk.component.oq.g(str3) { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.3.3
                            @Override // java.lang.Runnable
                            public void run() {
                            }
                        });
                        return;
                    }
                }
                com.bytedance.sdk.component.utils.tl.xt().post(new com.bytedance.sdk.component.oq.g(str3) { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                com.bytedance.sdk.component.utils.tl.xt().post(new com.bytedance.sdk.component.oq.g("tt_ugen_tpl") { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.3.4
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
            }
        });
    }

    private static void j(aq aqVar, av avVar) {
        String strG = aqVar.g();
        String strOq = aqVar.oq();
        if (TextUtils.isEmpty(strG) && TextUtils.isEmpty(strOq)) {
            if (avVar != null) {
                avVar.xt();
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(strOq)) {
            strOq = strG;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        if (xtVarJ == null) {
            if (avVar != null) {
                avVar.xt();
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(xtVarJ.xt(strOq, ""))) {
                if (TextUtils.isEmpty(strG)) {
                    avVar.xt();
                }
                j(strOq, strG, avVar);
            } else if (avVar != null) {
                avVar.j();
            }
        } catch (Exception e) {
            vl.j(e);
            if (avVar != null) {
                avVar.xt();
            }
        }
    }

    public static void j(final String str, final String str2, final av avVar) {
        if (com.bytedance.sdk.openadsdk.core.xt.j() == null) {
            avVar.xt();
        } else {
            com.bytedance.sdk.component.oq.ae.j(new com.bytedance.sdk.component.oq.g("saveUGenoTemplate") { // from class: com.bytedance.sdk.openadsdk.core.ugeno.oq.4
                @Override // java.lang.Runnable
                public void run() {
                    oq.cw(str, str2, avVar);
                }
            }, 10);
        }
    }

    public static JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DispatchConstants.PLATFORM, "android");
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObject;
    }

    public static boolean j(Context context, n nVar, String str) {
        return xt(context, nVar, str) == 1;
    }

    public static String j(Context context, String str, n nVar, String str2) {
        ch chVarQn = nVar.qn();
        JSONObject jSONObjectAr = nVar.ar();
        if (str == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("icon_url", str2);
            }
            String strZk = nVar.zk();
            if (!TextUtils.isEmpty(strZk)) {
                jSONObject.put("description", strZk);
            }
            if (jSONObjectAr != null) {
                jSONObject.put("easy_pl_material", jSONObjectAr.toString());
            }
            if (chVarQn != null) {
                jSONObject.put("ugen_dialog_url", chVarQn.xt());
                jSONObject.put("ugen_dialog_md5", chVarQn.cw());
            }
            if (context != null) {
                if (context.getResources().getConfiguration().orientation == 1) {
                    jSONObject.put("vertical", RequestConstant.TRUE);
                } else {
                    jSONObject.put("vertical", RequestConstant.FALSE);
                }
            }
            return jSONObject.toString();
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }
}
