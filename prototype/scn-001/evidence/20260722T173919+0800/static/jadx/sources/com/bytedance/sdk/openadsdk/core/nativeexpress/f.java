package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.ya;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    private boolean ae = true;
    private List<com.bytedance.sdk.openadsdk.core.tj.av> cw;
    private NativeExpressView g;
    private double j;
    private List<com.bytedance.adsdk.ugeno.xt.cw<View>> m;
    private int r;
    private int tl;
    private String up;
    private int xt;

    public f(n nVar, JSONObject jSONObject, NativeExpressView nativeExpressView) {
        com.bytedance.sdk.openadsdk.core.tj.av avVarJ;
        this.r = -1;
        this.tl = -1;
        this.g = nativeExpressView;
        this.tl = uf.j(nVar);
        if (jSONObject != null) {
            this.j = jSONObject.optDouble("slide_threshold", 0.0d);
            this.xt = jSONObject.optInt(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, 30);
            this.r = jSONObject.optInt("type", -1);
            this.up = jSONObject.optString("rgb_color");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rects");
            if (jSONArrayOptJSONArray != null) {
                this.cw = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (avVarJ = com.bytedance.sdk.openadsdk.core.tj.av.j(jSONObjectOptJSONObject)) != null) {
                        this.cw.add(avVarJ);
                    }
                }
            }
        }
        List<com.bytedance.sdk.openadsdk.core.tj.av> list = this.cw;
        com.bytedance.sdk.component.utils.vl.j("xdy", "priority:" + this.tl + " dirction:" + this.xt + " type:" + this.r + " hold:" + this.j + " size:" + (list != null ? list.size() : 0));
    }

    public boolean cw() {
        return this.ae;
    }

    public void j(NativeExpressView nativeExpressView) {
        if (this.cw != null) {
            Context context = nativeExpressView.getContext();
            for (com.bytedance.sdk.openadsdk.core.tj.av avVar : this.cw) {
                View siteGestureView = new SiteGestureView(context, new ya(this.r, this.j, this.xt, this.tl), this);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ed.cw(context, (float) avVar.cw), ed.cw(context, (float) avVar.r));
                layoutParams.leftMargin = ed.cw(context, (float) avVar.j);
                layoutParams.topMargin = ed.cw(context, (float) avVar.xt);
                try {
                    if (!TextUtils.isEmpty(this.up) && com.bytedance.sdk.component.utils.vl.cw()) {
                        siteGestureView.setBackgroundColor(Color.parseColor(this.up));
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
                nativeExpressView.addView(siteGestureView, layoutParams);
                com.bytedance.sdk.component.utils.vl.j("xdy", "(" + avVar.j + Constants.ACCEPT_TIME_SEPARATOR_SP + avVar.xt + Constants.ACCEPT_TIME_SEPARATOR_SP + avVar.cw + Constants.ACCEPT_TIME_SEPARATOR_SP + avVar.r + ")");
            }
        }
    }

    public void r() {
        this.ae = false;
    }

    public void xt() {
        this.g.kt();
    }

    public boolean j() {
        View viewG;
        List<com.bytedance.adsdk.ugeno.xt.cw<View>> list = this.m;
        if (list == null || list.size() == 0) {
            return false;
        }
        for (com.bytedance.adsdk.ugeno.xt.cw<View> cwVar : this.m) {
            if (cwVar != null && (viewG = cwVar.g()) != null && viewG.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public void j(List<com.bytedance.adsdk.ugeno.xt.cw<View>> list) {
        this.m = list;
    }

    public void j(MotionEvent motionEvent) {
        this.g.j(motionEvent);
    }

    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, ya yaVar) {
        NativeExpressView nativeExpressView = this.g;
        if (nativeExpressView != null) {
            nativeExpressView.j(view, i, cwVar, yaVar);
        }
    }
}
