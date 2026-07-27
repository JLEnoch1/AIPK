package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.swiper.Swiper;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.ei;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class xt extends com.bytedance.adsdk.ugeno.xt.j<Swiper> {
    private boolean d;
    private float et;
    private float fx;
    private com.bytedance.adsdk.ugeno.xt.cw gr;
    private String ll;
    private JSONArray na;
    private float nu;
    private float ov;
    private boolean oy;
    private float px;
    private float qe;
    private int tk;
    private int wi;
    private String xw;
    private boolean yl;

    public xt(Context context) {
        super(context);
        this.oy = true;
        this.yl = true;
        this.qe = 0.0f;
        this.px = 2000.0f;
        this.xw = "normal";
        this.d = true;
        this.wi = Color.parseColor("#666666");
        this.tk = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public View j() {
        Swiper swiper = new Swiper(this.xt);
        this.up = swiper;
        swiper.j((cw) this);
        return this.up;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        JSONArray jSONArray = this.na;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((Swiper) this.up).r((int) this.et).up((int) this.ov).m((int) this.nu).cw(this.d).xt(this.tk).cw(this.wi).xt(this.xw).r(this.oy).j(this.fx).j(this.yl).j((int) this.px).cw(this.d);
        for (int i = 0; i < this.na.length(); i++) {
            az azVar = new az(this.xt);
            azVar.j(this.t);
            com.bytedance.adsdk.ugeno.xt.cw<View> cwVarXt = azVar.xt(this.gr.l(), null);
            azVar.xt(this.na.optJSONObject(i));
            ((Swiper) this.up).j(cwVarXt);
        }
        if (this.yl) {
            ((Swiper) this.up).xt();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.gr = cwVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1657957217:
                if (str.equals("delayStart")) {
                    b2 = 0;
                }
                break;
            case -1575751020:
                if (str.equals("indicatorColor")) {
                    b2 = 1;
                }
                break;
            case -1453344127:
                if (str.equals("nextMargin")) {
                    b2 = 2;
                }
                break;
            case -1306084975:
                if (str.equals("effect")) {
                    b2 = 3;
                }
                break;
            case -962590849:
                if (str.equals(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)) {
                    b2 = 4;
                }
                break;
            case -711999985:
                if (str.equals("indicator")) {
                    b2 = 5;
                }
                break;
            case -202057851:
                if (str.equals("previousMargin")) {
                    b2 = 6;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    b2 = 7;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    b2 = 8;
                }
                break;
            case 857882560:
                if (str.equals("pageCount")) {
                    b2 = 9;
                }
                break;
            case 1097821469:
                if (str.equals("pageMargin")) {
                    b2 = 10;
                }
                break;
            case 1196931001:
                if (str.equals("indicatorSelectedColor")) {
                    b2 = 11;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    b2 = 12;
                }
                break;
            case 1788817256:
                if (str.equals("dataList")) {
                    b2 = ei.k;
                }
                break;
        }
        switch (b2) {
            case 0:
                this.qe = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 1:
                this.wi = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case 2:
                this.nu = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 3:
                this.xw = str2;
                break;
            case 4:
                this.ll = str2;
                break;
            case 5:
                this.d = com.bytedance.adsdk.ugeno.m.cw.j(str2, true);
                break;
            case 6:
                this.ov = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 7:
                this.oy = com.bytedance.adsdk.ugeno.m.cw.j(str2, true);
                break;
            case 8:
                this.px = com.bytedance.adsdk.ugeno.m.cw.j(str2, 500.0f);
                break;
            case 9:
                this.fx = com.bytedance.adsdk.ugeno.m.cw.j(str2, 1.0f);
                break;
            case 10:
                this.et = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 11:
                this.tk = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case 12:
                this.yl = com.bytedance.adsdk.ugeno.m.cw.j(str2, true);
                break;
            case 13:
                this.na = com.bytedance.adsdk.ugeno.m.xt.j(str2, (JSONArray) null);
                break;
        }
    }
}
