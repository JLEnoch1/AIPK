package com.baidu.mapapi.map.bmsdk.ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.TextStyle;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.ui.BmLabelUI;

/* JADX INFO: loaded from: classes.dex */
public class LabelUI extends BaseUI {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BmLabelUI f4904c;
    private TextStyle d;

    public LabelUI() {
        BmLabelUI bmLabelUI = new BmLabelUI();
        this.f4904c = bmLabelUI;
        bmLabelUI.a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f4904c;
    }

    public TextStyle getStyle() {
        return this.d;
    }

    public String getText() {
        return this.f4904c.b();
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f4904c.a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i) {
        this.f4904c.a(i);
    }

    public void setClickable(boolean z) {
        this.f4904c.a(z);
    }

    public void setGravity(UIGravity uIGravity) {
        this.f4904c.b(uIGravity.getNumber());
    }

    public void setHeight(int i) {
        this.f4904c.c(i);
    }

    public void setMaxLines(int i) {
        this.f4904c.e(i);
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        this.f4904c.a(i, i2, i3, i4);
    }

    public void setText(String str) {
        this.f4904c.a(str);
    }

    public void setTextStyle(TextStyle textStyle) {
        if (textStyle != null) {
            this.d = textStyle;
            this.f4904c.a(textStyle.getBmTextStyle());
        }
    }

    public void setWidth(int i) {
        this.f4904c.d(i);
    }
}
