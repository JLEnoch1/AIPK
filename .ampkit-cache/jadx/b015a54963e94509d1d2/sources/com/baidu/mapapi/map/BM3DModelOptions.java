package com.baidu.mapapi.map;

import android.text.TextUtils;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class BM3DModelOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLng f4622c;
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int p;
    private float d = 1.0f;
    private boolean e = false;
    private boolean l = true;
    public ModelYawAxis yawAxis = ModelYawAxis.Z;
    private BM3DModelType m = BM3DModelType.BM3DModelTypeObj;
    private boolean n = false;
    private int o = 0;
    private float q = 1.0f;

    public enum BM3DModelType {
        BM3DModelTypeObj(0),
        BM3DModelTypeglTF(2);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4624b;

        BM3DModelType(int i) {
            this.f4624b = i;
        }

        public int getType() {
            return this.f4624b;
        }
    }

    public enum ModelYawAxis {
        Z,
        X,
        Y
    }

    public BM3DModelOptions animationIndex(int i) {
        this.p = i;
        return this;
    }

    public BM3DModelOptions animationRepeatCount(int i) {
        this.o = i;
        return this;
    }

    public BM3DModelOptions animationSpeed(float f) {
        this.q = f;
        return this;
    }

    public int getAnimationIndex() {
        return this.p;
    }

    public int getAnimationRepeatCount() {
        return this.o;
    }

    public float getAnimationSpeed() {
        return this.q;
    }

    public BM3DModelType getBM3DModelType() {
        return this.m;
    }

    public String getModelName() {
        return this.f4621b;
    }

    public String getModelPath() {
        return this.f4620a;
    }

    public float getOffsetX() {
        return this.i;
    }

    public float getOffsetY() {
        return this.j;
    }

    public float getOffsetZ() {
        return this.k;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    Overlay getOverlay() {
        BM3DModel bM3DModel = new BM3DModel();
        if (TextUtils.isEmpty(this.f4620a)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        bM3DModel.g = this.f4620a;
        if (TextUtils.isEmpty(this.f4621b)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mModelName can not be null");
        }
        bM3DModel.h = this.f4621b;
        LatLng latLng = this.f4622c;
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mPosition can not be null");
        }
        bM3DModel.i = latLng;
        bM3DModel.j = this.d;
        bM3DModel.k = this.e;
        bM3DModel.l = this.f;
        bM3DModel.m = this.g;
        bM3DModel.n = this.h;
        bM3DModel.o = this.i;
        bM3DModel.p = this.j;
        bM3DModel.q = this.k;
        bM3DModel.d = this.l;
        bM3DModel.r = this.m;
        bM3DModel.u = this.p;
        bM3DModel.s = this.n;
        bM3DModel.t = this.o;
        bM3DModel.v = this.q;
        return bM3DModel;
    }

    public LatLng getPosition() {
        return this.f4622c;
    }

    public float getRotateX() {
        return this.f;
    }

    public float getRotateY() {
        return this.g;
    }

    public float getRotateZ() {
        return this.h;
    }

    public float getScale() {
        return this.d;
    }

    public int getYawAxis() {
        return this.yawAxis.ordinal();
    }

    public boolean isSkeletonAnimationEnable() {
        return this.n;
    }

    public boolean isVisible() {
        return this.l;
    }

    public boolean isZoomFixed() {
        return this.e;
    }

    public BM3DModelOptions setBM3DModelType(BM3DModelType bM3DModelType) {
        this.m = bM3DModelType;
        return this;
    }

    public BM3DModelOptions setModelName(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelName can not be null");
        }
        this.f4621b = str;
        return this;
    }

    public BM3DModelOptions setModelPath(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        this.f4620a = str;
        return this;
    }

    public BM3DModelOptions setOffset(float f, float f2, float f3) {
        this.i = f;
        this.j = f2;
        this.k = f3;
        return this;
    }

    public BM3DModelOptions setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel position can not be null");
        }
        this.f4622c = latLng;
        return this;
    }

    public BM3DModelOptions setRotate(float f, float f2, float f3) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        return this;
    }

    public BM3DModelOptions setScale(float f) {
        this.d = f;
        return this;
    }

    public BM3DModelOptions setSkeletonAnimationEnable(boolean z) {
        this.n = z;
        return this;
    }

    public BM3DModelOptions setYawAxis(ModelYawAxis modelYawAxis) {
        this.yawAxis = modelYawAxis;
        return this;
    }

    public BM3DModelOptions setZoomFixed(boolean z) {
        this.e = z;
        return this;
    }

    public BM3DModelOptions visible(boolean z) {
        this.l = z;
        return this;
    }
}
