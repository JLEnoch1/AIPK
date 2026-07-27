package com.bytedance.sdk.openadsdk.core.up.r;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.up.r.up;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private final up up;
    private static final r j = new r(7);
    private static final r xt = new r(8);
    private static final r cw = new r(3);
    private static final r r = new r(0);

    private r(int i) {
        this.up = new up(i);
    }

    public static r j(int i) {
        return i != 3 ? i != 7 ? i != 8 ? r : xt : j : cw;
    }

    public void cw(String str) {
        this.up.cw(str);
    }

    public void xt(String str) {
        this.up.xt(str);
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar, boolean z) {
        if (xtVar == null || nVar == null) {
            return;
        }
        if ((nVar.qf() != null ? nVar.qf().optInt("save_type") : 0) == 1) {
            return;
        }
        String strR = xtVar.r();
        String strXt = com.bytedance.sdk.component.utils.j.xt(nVar.tv().toString());
        this.up.j(strR, new up.xt(strXt, nVar.id(), nVar.xj() * 1000, nVar.kj()), z, ((((System.currentTimeMillis() / 1000) / 60) / 60) / 3) + ((long) uf.az(nVar)));
    }

    public n j(String str, boolean z, long j2) {
        System.currentTimeMillis();
        up.xt xtVarJ = this.up.j(str, z, j2);
        if (xtVarJ == null) {
            System.currentTimeMillis();
            return null;
        }
        System.currentTimeMillis();
        try {
            n nVarJ = com.bytedance.sdk.openadsdk.core.j.j(new JSONObject(com.bytedance.sdk.component.utils.j.cw(xtVarJ.cw)));
            nVarJ.tl(true);
            nVarJ.c(101);
            nVarJ.m(xtVarJ.j);
            nVarJ.x(xtVarJ.up);
            return nVarJ;
        } catch (Exception unused) {
            return null;
        }
    }

    public void j(String str) {
        this.up.j(str);
    }

    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.up.j(str, str2);
    }

    public void j(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.up.j(str, str2, z);
    }

    public void j() {
        this.up.j();
    }

    public static boolean j(n nVar) {
        if (nVar == null) {
            return false;
        }
        return (nVar.qf() != null ? nVar.qf().optInt("save_type") : 0) != 1;
    }
}
