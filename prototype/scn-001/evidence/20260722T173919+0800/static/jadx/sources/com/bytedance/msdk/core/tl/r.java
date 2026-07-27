package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    protected String cw;
    protected String j;
    private boolean m;
    protected String r;
    protected int up;
    protected String xt;

    public r(String str, String str2, String str3, String str4, int i) {
        this.j = str;
        this.cw = str3;
        this.up = i;
        this.xt = str2;
        this.m = !TextUtils.isEmpty(str2);
        this.r = str4;
    }

    public int ae() {
        return this.up;
    }

    public String cw() {
        return this.xt;
    }

    public boolean j() {
        return this.m;
    }

    public String m() {
        return this.r;
    }

    public String r() {
        if (TextUtils.isEmpty(this.xt)) {
            return this.j;
        }
        return this.j + HXBridgeUtil.UNDERLINE_STR + this.xt;
    }

    public boolean tl() {
        return this.up == 1;
    }

    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.j + "', showRulesVersion='" + this.cw + "', timingMode=" + this.up + '}';
    }

    public String up() {
        return this.cw;
    }

    public String xt() {
        return this.j;
    }
}
