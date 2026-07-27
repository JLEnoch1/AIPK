package com.journeyapps.barcodescanner.camera;

/* JADX INFO: loaded from: classes4.dex */
public class CameraSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13023a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13024b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13025c = false;
    private boolean d = false;
    private boolean e = true;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private FocusMode i = FocusMode.AUTO;

    public enum FocusMode {
        AUTO,
        CONTINUOUS,
        INFINITY,
        MACRO
    }

    public FocusMode a() {
        return this.i;
    }

    public int b() {
        return this.f13023a;
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.h;
    }

    public boolean e() {
        return this.f13025c;
    }

    public boolean f() {
        return this.g;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.f13024b;
    }

    public void i(int i) {
        this.f13023a = i;
    }
}
