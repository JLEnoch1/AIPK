package com.baidu.mapapi.map;

import android.graphics.Typeface;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* JADX INFO: loaded from: classes.dex */
public class TextStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BmTextStyle f4842a;

    public TextStyle() {
        if (!OverlayUtil.isOverlayUpgrade()) {
            throw new NullPointerException("BDMapSDKException: TextStyle must be used in Overlay2.0");
        }
        this.f4842a = new BmTextStyle();
    }

    public BmTextStyle getBmTextStyle() {
        return this.f4842a;
    }

    public void setBorderColor(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4842a.a(i);
        }
    }

    public void setBorderWidth(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4842a.b(i);
        }
    }

    public void setFontOption(Typeface typeface) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4842a.c(typeface.getStyle());
        }
    }

    public void setTextColor(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4842a.d(i);
        }
    }

    public void setTextSize(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4842a.e(i);
        }
    }
}
