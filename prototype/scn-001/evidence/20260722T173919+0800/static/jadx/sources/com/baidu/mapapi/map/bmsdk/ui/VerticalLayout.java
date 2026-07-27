package com.baidu.mapapi.map.bmsdk.ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.ui.BmVerticalLayout;

/* JADX INFO: loaded from: classes.dex */
public class VerticalLayout extends GroupUI {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BmVerticalLayout f4911c;

    public VerticalLayout() {
        BmVerticalLayout bmVerticalLayout = new BmVerticalLayout();
        this.f4911c = bmVerticalLayout;
        bmVerticalLayout.a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.ui.GroupUI
    public void addView(BaseUI baseUI) {
        if (baseUI == null) {
            return;
        }
        this.f4911c.a(baseUI.getBmBaseUI());
    }

    @Override // com.baidu.mapapi.map.bmsdk.ui.GroupUI, com.baidu.mapapi.map.bmsdk.ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f4911c;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f4911c.a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i) {
        this.f4911c.a(i);
    }

    public void setClickable(boolean z) {
        this.f4911c.a(z);
    }

    public void setGravity(UIGravity uIGravity) {
        this.f4911c.b(uIGravity.getNumber());
    }

    public void addView(BaseUI baseUI, int i) {
        if (baseUI == null) {
            return;
        }
        this.f4911c.a(baseUI.getBmBaseUI(), i);
    }
}
