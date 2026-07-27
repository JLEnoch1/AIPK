package com.baidu.mapapi.map.bmsdk.ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.ui.BmImageUI;

/* JADX INFO: loaded from: classes.dex */
public class ImageUI extends BaseUI {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BmImageUI f4903c;

    public ImageUI() {
        BmImageUI bmImageUI = new BmImageUI();
        this.f4903c = bmImageUI;
        bmImageUI.a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f4903c;
    }

    public void setClickable(boolean z) {
        this.f4903c.a(z);
    }

    public void setColor(int i) {
        this.f4903c.e(i);
    }

    public void setDrawableResource(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f4903c.b(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }
}
