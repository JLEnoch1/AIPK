package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.cw.m;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.adexpress.xt.qv;
import com.bytedance.sdk.component.adexpress.xt.ws;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.r, com.bytedance.sdk.component.adexpress.theme.j {
    private ThemeStatusBroadcastReceiver ae;
    private Context av;
    private jy az;
    public View cw;
    private ViewGroup g;
    private String i;
    protected final ws j;
    private int jy;
    private com.bytedance.sdk.component.adexpress.dynamic.up.j m;
    private int oq;
    private List<com.bytedance.sdk.component.adexpress.dynamic.cw> qv;
    private qv r;
    private com.bytedance.sdk.component.adexpress.dynamic.xt tl;
    private DynamicBaseWidget up;
    private com.bytedance.sdk.component.adexpress.dynamic.up vl;
    private Map<Integer, String> w;
    private int ws;
    boolean xt;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, jy jyVar, com.bytedance.sdk.component.adexpress.dynamic.up.j jVar) {
        super(context);
        this.g = null;
        this.oq = 0;
        this.qv = new ArrayList();
        this.jy = 0;
        this.ws = 0;
        this.av = context;
        ws wsVar = new ws();
        this.j = wsVar;
        wsVar.j(2);
        this.m = jVar;
        jVar.j(this);
        this.ae = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.j(this);
        this.xt = z;
        this.az = jyVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.j
    public void b_(int i) {
        DynamicBaseWidget dynamicBaseWidget = this.up;
        if (dynamicBaseWidget == null) {
            return;
        }
        dynamicBaseWidget.j(i);
    }

    public String getBgColor() {
        return this.i;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.w;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.up.j getDynamicClickListener() {
        return this.m;
    }

    public int getLogoUnionHeight() {
        return this.jy;
    }

    public qv getRenderListener() {
        return this.r;
    }

    public jy getRenderRequest() {
        return this.az;
    }

    public int getScoreCountWithIcon() {
        return this.ws;
    }

    public ViewGroup getTimeOut() {
        return this.g;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.cw> getTimeOutListener() {
        return this.qv;
    }

    public int getTimedown() {
        return this.oq;
    }

    public void j(tl tlVar, int i) {
        this.up = j(tlVar, this, i);
        this.j.j(true);
        this.j.j(this.up.up);
        this.j.xt(this.up.m);
        this.j.j(this.cw);
        this.r.j(this.j);
    }

    public void setBgColor(String str) {
        this.i = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.w = map;
    }

    public void setDislikeView(View view) {
        this.m.xt(view);
    }

    public void setLogoUnionHeight(int i) {
        this.jy = i;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.xt xtVar) {
        this.tl = xtVar;
    }

    public void setRenderListener(qv qvVar) {
        this.r = qvVar;
        this.m.j(qvVar);
    }

    public void setScoreCountWithIcon(int i) {
        this.ws = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r
    public void setSoundMute(boolean z) {
        com.bytedance.sdk.component.adexpress.dynamic.xt xtVar = this.tl;
        if (xtVar != null) {
            xtVar.setSoundMute(z);
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.g = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.cw cwVar) {
        this.qv.add(cwVar);
    }

    public void setTimeUpdate(int i) {
        this.vl.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.oq = i;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.up upVar) {
        this.vl = upVar;
    }

    public void xt() {
        j(this.up, 4);
    }

    public DynamicBaseWidget j(tl tlVar, ViewGroup viewGroup, int i) {
        if (tlVar == null) {
            return null;
        }
        List<tl> listQv = tlVar.qv();
        DynamicBaseWidget dynamicBaseWidgetJ = com.bytedance.sdk.component.adexpress.dynamic.j.xt.j(this.av, this, tlVar);
        if (dynamicBaseWidgetJ instanceof DynamicUnKnowView) {
            j(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        j(tlVar);
        dynamicBaseWidgetJ.j();
        if (viewGroup != null) {
            viewGroup.addView(dynamicBaseWidgetJ);
            j(viewGroup, tlVar);
        }
        if (listQv == null || listQv.size() <= 0) {
            return null;
        }
        Iterator<tl> it = listQv.iterator();
        while (it.hasNext()) {
            j(it.next(), dynamicBaseWidgetJ, i);
        }
        return dynamicBaseWidgetJ;
    }

    private void j(tl tlVar) {
        m mVarUp;
        com.bytedance.sdk.component.adexpress.dynamic.cw.up upVarOq = tlVar.oq();
        if (upVarOq == null || (mVarUp = upVarOq.up()) == null) {
            return;
        }
        this.j.xt(mVarUp.nu());
    }

    private void j(ViewGroup viewGroup, tl tlVar) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !tlVar.x()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void j(double d, double d2, double d3, double d4, float f) {
        this.j.cw(d);
        this.j.r(d2);
        this.j.up(d3);
        this.j.m(d4);
        this.j.j(f);
        this.j.xt(f);
        this.j.cw(f);
        this.j.r(f);
    }

    public void j(int i, String str) {
        this.j.j(false);
        this.j.xt(i);
        this.j.j(str);
        this.r.j(this.j);
    }

    public void j() {
        j(this.up, 0);
    }

    public void j(DynamicBaseWidget dynamicBaseWidget, int i) {
        if (dynamicBaseWidget == null) {
            return;
        }
        if (dynamicBaseWidget.getBeginInvisibleAndShow()) {
            dynamicBaseWidget.setVisibility(i);
            View view = dynamicBaseWidget.az;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = dynamicBaseWidget.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (dynamicBaseWidget.getChildAt(i2) instanceof DynamicBaseWidget) {
                j((DynamicBaseWidget) dynamicBaseWidget.getChildAt(i2), i);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r
    public void j(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.qv.size(); i3++) {
            if (this.qv.get(i3) != null) {
                this.qv.get(i3).j(charSequence, i == 1, i2, z);
            }
        }
    }
}
