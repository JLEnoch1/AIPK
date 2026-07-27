package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class UiSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.b f4876a;

    UiSettings(com.baidu.mapsdkplatform.comapi.map.b bVar) {
        this.f4876a = bVar;
    }

    public boolean isCompassEnabled() {
        return this.f4876a.k();
    }

    public boolean isOverlookingGesturesEnabled() {
        return this.f4876a.N();
    }

    public boolean isRotateGesturesEnabled() {
        return this.f4876a.O();
    }

    public boolean isScrollGesturesEnabled() {
        return this.f4876a.Q();
    }

    public boolean isZoomGesturesEnabled() {
        return this.f4876a.S();
    }

    public void setAllGesturesEnabled(boolean z) {
        setRotateGesturesEnabled(z);
        setScrollGesturesEnabled(z);
        setOverlookingGesturesEnabled(z);
        setZoomGesturesEnabled(z);
        setDoubleClickZoomEnabled(z);
        setTwoTouchClickZoomEnabled(z);
        setDoubleClickMoveZoomEnable(z);
    }

    public void setCompassEnabled(boolean z) {
        this.f4876a.f(z);
    }

    public void setDoubleClickGesturesCenter(boolean z) {
        this.f4876a.i(z);
    }

    public void setDoubleClickMoveZoomEnable(boolean z) {
        this.f4876a.j(z);
    }

    public void setDoubleClickZoomEnabled(boolean z) {
        this.f4876a.k(z);
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z) {
        this.f4876a.l(z);
    }

    public void setFlingEnable(boolean z) {
        this.f4876a.m(z);
    }

    public void setInertialAnimation(boolean z) {
        this.f4876a.p(z);
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f4876a.a(latLng);
    }

    public void setOverlookingGesturesEnabled(boolean z) {
        this.f4876a.u(z);
    }

    public void setPointGesturesCenter(Point point) {
        this.f4876a.b(point);
    }

    public void setRotateGesturesEnabled(boolean z) {
        this.f4876a.v(z);
    }

    public void setScrollGesturesEnabled(boolean z) {
        this.f4876a.y(z);
    }

    public void setTwoTouchClickZoomEnabled(boolean z) {
        this.f4876a.A(z);
    }

    public void setZoomGesturesEnabled(boolean z) {
        this.f4876a.B(z);
    }
}
