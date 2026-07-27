package com.bytedance.sdk.openadsdk.core.up;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.cw.m;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b3, code lost:
    
        if (r3 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
    
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bc, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        if ((r10.c() + r4) >= java.lang.System.currentTimeMillis()) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
    
        if (r11 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cc, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ce, code lost:
    
        r10 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d0, code lost:
    
        com.bytedance.sdk.openadsdk.core.up.r.r.j(r10).j(r9.r());
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e4, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar, boolean z) {
        boolean z2;
        if (!v.xt().xt(xtVar.r())) {
            return true;
        }
        if (nVar == null) {
            ws.j().xt(3);
            return false;
        }
        String strTj = xtVar.tj();
        long jCh = nVar.ch();
        String strWq = nVar.wq();
        try {
            if (!TextUtils.isEmpty(strTj)) {
                JSONObject jSONObjectJ = m.j(new JSONObject(strTj), false, true);
                if (jSONObjectJ != null) {
                    a.j jVarJ = a.j.j(jSONObjectJ, xtVar, null);
                    com.bytedance.sdk.openadsdk.core.tj.j jVar = jVarJ.tl;
                    if (jVar != null) {
                        jVar.j(jSONObjectJ);
                        List<n> listXt = jVarJ.tl.xt();
                        if (listXt != null) {
                            Iterator<n> it = listXt.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                n next = it.next();
                                if (TextUtils.isEmpty(next.wq())) {
                                    ws.j().xt(2);
                                    return false;
                                }
                                if (!next.gq()) {
                                    ws.j().xt(5);
                                    return false;
                                }
                                if (TextUtils.equals(next.wq(), strWq)) {
                                    nVar.l(next.ua());
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            ws.j().xt(1);
                            return false;
                        }
                    } else {
                        ws.j().xt(1);
                        return false;
                    }
                } else {
                    ws.j().xt(1);
                    return false;
                }
            } else {
                ws.j().xt(1);
                return false;
            }
        } catch (Exception e) {
            ws.j().xt(1000);
            vl.j(e);
            return false;
        }
    }
}
