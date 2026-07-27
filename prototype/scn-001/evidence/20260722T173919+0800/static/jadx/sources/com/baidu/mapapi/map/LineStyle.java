package com.baidu.mapapi.map;

import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;

/* JADX INFO: loaded from: classes.dex */
public class LineStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    BmLineStyle f4729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4731c;
    TextureOption d;

    public LineStyle() {
        if (!OverlayUtil.isOverlayUpgrade()) {
            throw new NullPointerException("BDMapSDKException: LineStyle must be used in Overlay2.0");
        }
        this.f4729a = new BmLineStyle();
    }

    public void setBitmapResource(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null && OverlayUtil.isOverlayUpgrade()) {
            this.f4729a.a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        }
    }

    public void setColor(int i) {
        this.f4730b = i;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4729a.a(i);
        }
    }

    public void setTextureOption(TextureOption textureOption) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.d = textureOption;
            this.f4729a.c(textureOption.ordinal());
        }
    }

    public void setWidth(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f4731c = i / 2;
            this.f4729a.d(i);
        }
    }
}
