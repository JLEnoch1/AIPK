package com.bytedance.sdk.openadsdk.av;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.oq;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public String cw;
    public String j;
    private String r;
    public String xt;

    private static class j {
        private static cw j = new cw();
    }

    public static cw j() {
        return j.j;
    }

    private String oq() {
        Map<String, Object> mapQv = qv();
        if (mapQv == null) {
            return null;
        }
        Object obj = mapQv.get("od");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private Map<String, Object> qv() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW;
        if (h.xt >= 6408 && (rVarW = oq.i().w()) != null) {
            return rVarW.az();
        }
        return null;
    }

    private boolean vl() {
        String strF = oq.i().f();
        if (TextUtils.isEmpty(strF)) {
            return false;
        }
        strF.hashCode();
        switch (strF) {
        }
        return false;
    }

    public boolean ae() {
        Map<String, Object> mapQv = qv();
        if (mapQv != null) {
            Object obj = mapQv.get("mcod");
            if (obj instanceof String) {
                String str = (String) obj;
                this.xt = str;
                return !TextUtils.equals(str, "0");
            }
        }
        return true;
    }

    public String cw() {
        Map<String, Object> mapQv = qv();
        if (mapQv == null) {
            return null;
        }
        Object obj = mapQv.get("blt");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public boolean g() {
        return xt(cw());
    }

    public boolean m() {
        if (vl()) {
            return j(oq());
        }
        return true;
    }

    public void r() {
        if (vl()) {
            String strOq = oq();
            if (TextUtils.equals(strOq, this.j)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.live.xt.j().j("setOaidEnabled", j(strOq));
            this.j = strOq;
        }
    }

    public boolean tl() {
        Map<String, Object> mapQv = qv();
        if (mapQv != null) {
            Object obj = mapQv.get("mcbcid");
            if (obj instanceof String) {
                String str = (String) obj;
                this.cw = str;
                return !TextUtils.equals(str, "0");
            }
        }
        return true;
    }

    public boolean up() {
        return !TextUtils.equals(xt(), "0");
    }

    public String xt() {
        Map<String, Object> mapQv;
        try {
            mapQv = qv();
        } catch (Exception e) {
            vl.j(e);
        }
        if (mapQv == null) {
            cw(null);
            return null;
        }
        Object obj = mapQv.get("motion_info");
        if (obj instanceof String) {
            if (TextUtils.equals("0", (String) obj)) {
                cw("0");
                return "0";
            }
            cw("1");
            return "1";
        }
        cw(null);
        return null;
    }

    private cw() {
    }

    private boolean j(String str) {
        return !TextUtils.equals(str, "0");
    }

    private void cw(String str) {
        if (!TextUtils.equals(this.r, str)) {
            com.bytedance.sdk.openadsdk.core.live.xt.j().j("setSensorEnable", !TextUtils.equals(str, "0"));
        }
        this.r = str;
    }

    private boolean xt(String str) {
        return !TextUtils.equals(str, "0");
    }
}
