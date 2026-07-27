package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class OverlayLocationData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f5901c;
    private int d;
    private int e;
    private String f;
    private float g;
    private float h;
    private int i;
    private int j;

    public float getArrowSize() {
        return this.h;
    }

    public String getGIFImgPath() {
        return this.f;
    }

    public Bitmap getImage() {
        return this.f5901c;
    }

    public int getImgHeight() {
        return this.e;
    }

    public String getImgName() {
        return this.f5899a;
    }

    public String getImgType() {
        return this.f5900b;
    }

    public int getImgWidth() {
        return this.d;
    }

    public float getMarkerSize() {
        return this.g;
    }

    public int isAnimation() {
        return this.j;
    }

    public int isRotation() {
        return this.i;
    }

    public void setAnimation(int i) {
        this.j = i;
    }

    public void setArrowSize(float f) {
        this.h = f;
    }

    public void setGIFImgPath(String str) {
        this.f = str;
    }

    public void setImage(Bitmap bitmap) {
        this.f5901c = bitmap;
    }

    public void setImgHeight(int i) {
        this.e = i;
    }

    public void setImgName(String str) {
        this.f5899a = str;
    }

    public void setImgType(String str) {
        this.f5900b = str;
    }

    public void setImgWidth(int i) {
        this.d = i;
    }

    public void setMarkerSize(float f) {
        this.g = f;
    }

    public void setRotation(int i) {
        this.i = i;
    }
}
