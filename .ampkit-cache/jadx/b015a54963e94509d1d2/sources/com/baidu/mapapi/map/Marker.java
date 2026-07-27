package com.baidu.mapapi.map;

import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.bmsdk.ui.RichView;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.animation.BDAnimation;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.animation.BmAccelerateDecelerateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmAccelerateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmAnticipateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmAnticipateOvershootInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmBounceInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmCycleInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmDecelerateInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmLinearInterpolator;
import com.baidu.platform.comapi.bmsdk.animation.BmOvershootInterpolator;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.BmFrameResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import com.baidu.platform.comapi.bmsdk.ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.ui.BmRichView;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.AnalyticsConfig;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Marker extends Overlay {
    int F;
    ArrayList<BitmapDescriptor> H;
    BmFrameResource I;
    int J;
    Animation L;
    Point P;
    InfoWindow Q;
    InfoWindow.a R;
    InfoWindowAdapter Y;
    LatLng g;
    BitmapDescriptor h;
    BmBitmapResource i;
    BmDrawableResource j;
    BmIconMarker k;
    int l;
    float m;
    float n;
    boolean o;
    boolean p;
    float q;
    String r;
    TitleOptions s;
    BmTextMarker t;
    int u;
    int v;
    float y;
    int z;
    boolean w = false;
    boolean x = false;
    boolean A = false;
    boolean B = true;
    boolean C = false;
    boolean D = false;
    boolean E = false;
    int G = 160;
    int K = 20;
    float M = 1.0f;
    float N = 1.0f;
    float O = 1.0f;
    boolean S = false;
    int T = Integer.MAX_VALUE;
    int U = 0;
    int V = 4;
    int W = 22;
    int X = 0;

    Marker() {
        this.type = com.baidu.mapsdkplatform.comapi.map.d.marker;
    }

    private void a(InfoWindow infoWindow, InfoWindow infoWindow2) {
        infoWindow.f4725b = infoWindow2.getBitmapDescriptor();
        infoWindow.d = infoWindow2.getPosition();
        infoWindow.f4724a = infoWindow2.getTag();
        infoWindow.f4726c = infoWindow2.getView();
        infoWindow.j = infoWindow2.getYOffset();
        infoWindow.n = infoWindow2.n;
        infoWindow.h = infoWindow2.h;
    }

    public void addRichView(RichView richView) {
        BmIconMarker bmIconMarker;
        if (richView == null || !OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.k) == null || this.f == null) {
            return;
        }
        bmIconMarker.a(richView.getBmRichView());
        this.f.b();
    }

    public void cancelAnimation() {
        if (this.L != null) {
            if (!OverlayUtil.isOverlayUpgrade()) {
                this.L.bdAnimation.cancelAnimation();
            } else {
                this.L.bmAnimation.cancel();
                this.f.b();
            }
        }
    }

    public void clearRichViews() {
        BmIconMarker bmIconMarker;
        if (!OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.k) == null || this.f == null) {
            return;
        }
        bmIconMarker.c();
        this.f.b();
    }

    public float getAlpha() {
        return this.y;
    }

    public float getAnchorX() {
        return this.m;
    }

    public float getAnchorY() {
        return this.n;
    }

    public int getEndLevel() {
        return this.W;
    }

    public Point getFixedPosition() {
        return this.P;
    }

    public Point getFixedScreenPosition() {
        return this.P;
    }

    public BitmapDescriptor getIcon() {
        return this.h;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.H;
    }

    public String getId() {
        return this.f4794a;
    }

    public InfoWindow getInfoWindow() {
        return this.Q;
    }

    @Deprecated
    public int getPeriod() {
        if (OverlayUtil.isOverlayUpgrade()) {
            return 0;
        }
        return this.K;
    }

    public LatLng getPosition() {
        return this.g;
    }

    public int getPriority() {
        return this.T;
    }

    public float getRotate() {
        return this.q;
    }

    public float getScale() {
        return this.O;
    }

    public float getScaleX() {
        return this.M;
    }

    public float getScaleY() {
        return this.N;
    }

    public int getStartLevel() {
        return this.V;
    }

    public String getTitle() {
        return this.r;
    }

    public TitleOptions getTitleOptions() {
        return this.s;
    }

    public int getXOffset() {
        return this.v;
    }

    public int getYOffset() {
        return this.u;
    }

    public void hideInfoWindow() {
        InfoWindow.a aVar = this.R;
        if (aVar != null) {
            aVar.a(this.Q);
            this.S = false;
        }
        this.Q = null;
    }

    public boolean isClickable() {
        return this.B;
    }

    public boolean isDraggable() {
        return this.p;
    }

    public boolean isFixed() {
        return this.A;
    }

    public boolean isFlat() {
        return this.w;
    }

    public boolean isForceDisplay() {
        return this.E;
    }

    public boolean isInfoWindowEnabled() {
        return this.S;
    }

    public boolean isJoinCollision() {
        return this.C;
    }

    public boolean isPerspective() {
        return this.o;
    }

    public boolean isPoiCollided() {
        return this.D;
    }

    public void pauseAnimation() {
        if (this.L == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.L.bmAnimation.pause();
        this.f.b();
    }

    public void poiCollided(boolean z) {
        this.D = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        if (z) {
            this.U |= CollisionBehavior.COLLIDE_WITH_BASEPOI.getNumber();
        } else {
            this.U = (~CollisionBehavior.COLLIDE_WITH_BASEPOI.getNumber()) & this.U;
        }
        this.k.d(this.U);
        this.f.b();
    }

    public void removeRichView(RichView richView) {
        BmIconMarker bmIconMarker;
        if (richView == null || !OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.k) == null || this.f == null) {
            return;
        }
        bmIconMarker.b(richView.getBmRichView());
        this.f.b();
    }

    public void resumeAnimation() {
        if (this.L == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.L.bmAnimation.resume();
        this.f.b();
    }

    public void setAlpha(float f) {
        if (f < 0.0f || f > 1.0d) {
            this.y = 1.0f;
            return;
        }
        this.y = f;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.a(this.y);
        this.f.b();
    }

    public void setAnchor(float f, float f2) {
        if (f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f) {
            return;
        }
        this.m = f;
        this.n = f2;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.b(f);
        this.k.c(f2);
        BmTextMarker bmTextMarker = this.t;
        if (bmTextMarker != null) {
            bmTextMarker.b(f);
            this.t.c(f2);
        }
        this.f.b();
    }

    public void setAnimateType(int i) {
        this.z = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.n(i);
        this.f.b();
    }

    public void setAnimation(Animation animation) {
        if (animation == null) {
            return;
        }
        this.L = animation;
        if (!OverlayUtil.isOverlayUpgrade()) {
            BDAnimation bDAnimation = this.L.bdAnimation;
            if (bDAnimation != null) {
                bDAnimation.setAnimation(this, animation);
                return;
            }
            return;
        }
        BmAnimation bmAnimation = this.L.bmAnimation;
        if (bmAnimation != null) {
            this.k.a(bmAnimation);
            this.f.b();
        }
    }

    public void setClickable(boolean z) {
        this.B = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.a(z);
        this.f.b();
    }

    public void setDraggable(boolean z) {
        this.p = z;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.c(this);
    }

    public void setEndLevel(int i) {
        this.W = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.a(i);
        this.f.b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setFixedScreenPosition(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("BDMapSDKException: the screenPosition can not be null");
        }
        this.P = point;
        this.A = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.i(this.A ? 1 : 0);
        this.k.f(this.P.x);
        this.k.g(this.P.y);
        this.f.b();
    }

    public void setFlat(boolean z) {
        this.w = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        if (z) {
            bmIconMarker.h(3);
        } else {
            bmIconMarker.h(0);
        }
        this.f.b();
    }

    public void setForceDisplay(boolean z) {
        this.E = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        if (z) {
            this.U |= CollisionBehavior.ALWAYS_SHOW.getNumber();
        } else {
            this.U = (~CollisionBehavior.ALWAYS_SHOW.getNumber()) & this.U;
        }
        this.k.d(this.U);
        this.f.b();
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.h = bitmapDescriptor;
        this.i = new BmBitmapResource(bitmapDescriptor.getBitmap());
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.a(new BmBitmapResource(this.h.getBitmap()));
        this.f.b();
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icons can not be null");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.h = arrayList.get(0);
        } else {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) == null || arrayList.get(i).f4672a == null) {
                    return;
                }
            }
            this.H = (ArrayList) arrayList.clone();
            this.h = null;
        }
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        if (this.H != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<BitmapDescriptor> it = this.H.iterator();
            while (it.hasNext()) {
                arrayList2.add(new BmBitmapResource(it.next().getBitmap()));
            }
            BmFrameResource bmFrameResource = new BmFrameResource(arrayList2, this.G, Integer.MAX_VALUE);
            this.I = bmFrameResource;
            this.k.a(bmFrameResource);
        } else if (this.h != null) {
            bmIconMarker.a(new BmBitmapResource(this.h.getBitmap()));
        }
        this.f.b();
    }

    public void setInterval(int i) {
        BmFrameResource bmFrameResource;
        int i2;
        if (i > 0 && OverlayUtil.isOverlayUpgrade() && (bmFrameResource = this.I) != null && (i2 = this.J) > 0) {
            bmFrameResource.a(i2, this.G);
            this.G = i;
            this.f.b();
        }
    }

    public void setJoinCollision(boolean z) {
        this.C = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        if (z) {
            this.U |= CollisionBehavior.COLLIDE_WITH_INNER.getNumber();
        } else {
            this.U = (~CollisionBehavior.COLLIDE_WITH_INNER.getNumber()) & this.U;
        }
        this.k.d(this.U);
        this.f.b();
    }

    @Deprecated
    public void setPeriod(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        if (i <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's period must be greater than zero ");
        }
        this.K = i;
        this.listener.c(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setPerspective(boolean z) {
        this.o = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.m(this.o ? 1 : 0);
        this.f.b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.g = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        if (this.k == null || this.f == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.g);
        this.k.a(new com.baidu.platform.comapi.bmsdk.b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        BmTextMarker bmTextMarker = this.t;
        if (bmTextMarker != null) {
            bmTextMarker.a(new com.baidu.platform.comapi.bmsdk.b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f.b();
    }

    public void setPositionWithInfoWindow(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.g = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
        } else if (this.k != null && this.f != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.g);
            this.k.a(new com.baidu.platform.comapi.bmsdk.b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f.b();
        }
        InfoWindow infoWindow = this.Q;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void setPriority(int i) {
        this.T = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.e(i);
        this.f.b();
    }

    public void setRotate(float f) {
        while (f < 0.0f) {
            f += 360.0f;
        }
        float f2 = f % 360.0f;
        this.q = f2;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.d(f2);
        this.f.b();
    }

    public void setScale(float f) {
        if (f < 0.0f) {
            f = 1.0f;
        }
        this.M = f;
        this.N = f;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.e(f);
        this.f.b();
    }

    public void setScaleX(float f) {
        if (f < 0.0f) {
            f = 1.0f;
        }
        this.M = f;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.f(f);
        this.f.b();
    }

    public void setScaleY(float f) {
        if (f < 0.0f) {
            f = 1.0f;
        }
        this.N = f;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.g(f);
        this.f.b();
    }

    public void setStartLevel(int i) {
        this.V = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.b(i);
        this.f.b();
    }

    public void setTitle(String str) {
        this.r = str;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.c(this);
    }

    public void setTitleOptions(TitleOptions titleOptions) {
        if (titleOptions == null) {
            return;
        }
        this.s = titleOptions;
        this.X = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        if (this.k == null || this.f == null) {
            return;
        }
        BmLabelUI bmLabelUI = new BmLabelUI();
        bmLabelUI.setName("titleOption");
        bmLabelUI.a(this.s.getText());
        bmLabelUI.a(this.s.getTitleXOffset(), this.s.getTitleYOffset(), 0, 0);
        bmLabelUI.a(this.s.getTitleBgColor());
        BmTextStyle bmTextStyle = new BmTextStyle();
        bmTextStyle.d(this.s.getTitleFontColor());
        bmTextStyle.e(this.s.getTitleFontSize());
        bmLabelUI.a(bmTextStyle);
        BmRichView bmRichView = new BmRichView();
        bmRichView.a(bmLabelUI);
        this.k.a(bmRichView);
        this.f.b();
    }

    public void setToTop() {
        BmLayer bmLayer;
        this.x = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || (bmLayer = this.f) == null) {
            return;
        }
        BmDrawItem bmDrawItemA = bmLayer.a(bmIconMarker.getName());
        if (bmDrawItemA != null) {
            this.f.a(bmDrawItemA);
        }
        this.f.a(this.k.getName(), this.k);
        this.f.b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public void setVisible(boolean z) {
        this.d = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.c(z ? 1 : 0);
        this.f.b();
    }

    public void setXOffset(int i) {
        this.v = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.k(i);
        this.f.b();
    }

    public void setYOffset(int i) {
        this.u = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        bmIconMarker.l(i);
        this.f.b();
    }

    public void setZIndex(short s) {
        BmLayer bmLayer;
        this.f4796c = s;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || (bmLayer = this.f) == null) {
            return;
        }
        if (bmLayer.a(bmIconMarker.getName()) != null) {
            this.f.a(this.k);
        }
        this.f.a(this.k, s);
        this.f.b();
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            throw new IllegalArgumentException("BDMapSDKException: the InfoWindow can not be null");
        }
        InfoWindow infoWindow2 = this.Q;
        if (infoWindow2 == null) {
            this.Q = infoWindow;
        } else {
            InfoWindow.a aVar = this.R;
            if (aVar != null) {
                aVar.a(infoWindow2);
            }
            a(this.Q, infoWindow);
        }
        InfoWindow.a aVar2 = this.R;
        if (aVar2 != null) {
            aVar2.b(this.Q);
            this.S = true;
        }
    }

    public void showSmoothMoveInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            return;
        }
        if (!infoWindow.n) {
            throw new IllegalArgumentException("BDMapSDKException: the SmoothMoveInfoWindow must build with View");
        }
        if (infoWindow.f4726c == null) {
            throw new IllegalArgumentException("BDMapSDKException: the SmoothMoveInfoWindow's View can not be null");
        }
        InfoWindow infoWindow2 = this.Q;
        if (infoWindow2 == null) {
            this.Q = infoWindow;
        } else {
            a(infoWindow2, infoWindow);
        }
        InfoWindow infoWindow3 = this.Q;
        infoWindow3.m = true;
        InfoWindow.a aVar = this.R;
        if (aVar != null) {
            aVar.b(infoWindow3);
            this.S = true;
        }
    }

    public void startAnimation() {
        if (this.L != null) {
            if (!OverlayUtil.isOverlayUpgrade()) {
                this.L.bdAnimation.startAnimation();
            } else {
                this.L.bmAnimation.start();
                this.f.b();
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.baidu.mapapi.map.Overlay
    BmDrawItem toDrawItem() {
        BmIconMarker bmIconMarker = new BmIconMarker();
        this.k = bmIconMarker;
        bmIconMarker.a(this);
        setDrawItem(this.k);
        super.toDrawItem();
        if (this.H != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<BitmapDescriptor> it = this.H.iterator();
            while (it.hasNext()) {
                arrayList.add(new BmBitmapResource(it.next().getBitmap()));
            }
            this.I = new BmFrameResource(arrayList, this.G, Integer.MAX_VALUE);
            this.J = arrayList.size();
            this.k.a(this.I);
        } else if (this.h != null) {
            this.k.a(new BmBitmapResource(this.h.getBitmap()));
        }
        LatLng latLng = this.g;
        if (latLng != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            this.k.a(new com.baidu.platform.comapi.bmsdk.b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.k.j(this.l);
        this.k.a(this.y);
        this.k.a(this.B);
        this.k.a(this.V, this.W);
        this.k.a((short) this.f4796c);
        this.k.e(this.O);
        this.k.f(this.M);
        this.k.g(this.N);
        this.k.k(this.v);
        this.k.l(this.u);
        this.k.d(this.q);
        this.k.n(this.z);
        Animation animation = this.L;
        if (animation != null) {
            this.k.a(animation.bmAnimation);
        }
        this.k.a(this.f4794a);
        this.k.a((short) this.f4796c);
        this.k.i(this.A ? 1 : 0);
        this.k.m(this.o ? 1 : 0);
        if (this.C) {
            this.U |= CollisionBehavior.COLLIDE_WITH_INNER.getNumber();
        }
        if (this.E) {
            this.U |= CollisionBehavior.ALWAYS_SHOW.getNumber();
        }
        if (this.D) {
            this.U |= CollisionBehavior.COLLIDE_WITH_BASEPOI.getNumber();
        }
        Point point = this.P;
        if (point != null) {
            this.k.f(point.x);
            this.k.g(this.P.y);
            this.U = CollisionBehavior.NOT_COLLIDE.getNumber();
        }
        this.k.d(this.U);
        this.k.e(this.T);
        if (this.w) {
            this.k.h(3);
        } else {
            this.k.h(0);
        }
        this.k.b(this.m);
        this.k.c(this.n);
        if (this.s != null) {
            BmTextMarker bmTextMarker = this.t;
            if (bmTextMarker != null) {
                this.f.a(bmTextMarker);
                this.t = null;
            }
            BmTextMarker bmTextMarker2 = new BmTextMarker();
            this.t = bmTextMarker2;
            bmTextMarker2.setName("titleOption");
            this.t.b(this.s.getText());
            if (this.C) {
                BmTextMarker bmTextMarker3 = this.t;
                CollisionBehavior collisionBehavior = CollisionBehavior.ALWAYS_SHOW;
                bmTextMarker3.d(collisionBehavior.getNumber());
                this.k.d(collisionBehavior.getNumber());
                if (this.D) {
                    BmTextMarker bmTextMarker4 = this.t;
                    int number = collisionBehavior.getNumber();
                    CollisionBehavior collisionBehavior2 = CollisionBehavior.COLLIDE_WITH_BASEPOI;
                    bmTextMarker4.d(number | collisionBehavior2.getNumber());
                    this.k.d(collisionBehavior.getNumber() | collisionBehavior2.getNumber());
                }
            } else {
                this.t.d(this.U);
                this.t.e(this.T);
            }
            BmTextStyle bmTextStyle = new BmTextStyle();
            bmTextStyle.e((this.s.getTitleFontSize() * 5) / 8);
            bmTextStyle.d(this.s.getTitleFontColor());
            bmTextStyle.c(0);
            this.t.d(this.s.getTitleRotate());
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.g);
            this.t.a(new com.baidu.platform.comapi.bmsdk.b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            this.t.b(this.s.getTitleAnchorX());
            this.t.c(this.s.getTitleAnchorY());
            this.t.k((this.s.getTitleXOffset() * 310) / SysOSUtil.getDensityDpi());
            this.t.l((this.s.getTitleYOffset() * 310) / SysOSUtil.getDensityDpi());
            this.t.a(bmTextStyle);
            this.f.a(this.t, (short) (this.k.b() + 1));
            this.f.b();
        }
        return this.k;
    }

    public void updateInfoWindowBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        InfoWindow infoWindow = this.Q;
        if (infoWindow == null || infoWindow.o) {
            return;
        }
        infoWindow.setBitmapDescriptor(bitmapDescriptor);
    }

    public void updateInfoWindowPosition(LatLng latLng) {
        InfoWindow infoWindow = this.Q;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void updateInfoWindowView(View view) {
        InfoWindow infoWindow = this.Q;
        if (infoWindow == null || !infoWindow.n) {
            return;
        }
        infoWindow.setView(view);
    }

    public void updateInfoWindowYOffset(int i) {
        InfoWindow infoWindow = this.Q;
        if (infoWindow != null) {
            infoWindow.setYOffset(i);
        }
    }

    public void updateRichView() {
        BmLayer bmLayer;
        if (!OverlayUtil.isOverlayUpgrade() || (bmLayer = this.f) == null) {
            return;
        }
        bmLayer.b();
    }

    public void setAnimation(Animation animation, TypeEvaluator typeEvaluator) {
        if (animation != null) {
            this.L = animation;
            if (OverlayUtil.isOverlayUpgrade()) {
                if (this.L.bmAnimation != null) {
                    if (typeEvaluator instanceof LinearInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmLinearInterpolator());
                    } else if (typeEvaluator instanceof CycleInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmCycleInterpolator());
                    } else if (typeEvaluator instanceof BounceInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmBounceInterpolator());
                    } else if (typeEvaluator instanceof DecelerateInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmDecelerateInterpolator());
                    } else if (typeEvaluator instanceof OvershootInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmOvershootInterpolator());
                    } else if (typeEvaluator instanceof AccelerateInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmAccelerateInterpolator());
                    } else if (typeEvaluator instanceof AccelerateDecelerateInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmAccelerateDecelerateInterpolator());
                    } else if (typeEvaluator instanceof AnticipateInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmAnticipateInterpolator());
                    } else if (typeEvaluator instanceof AnticipateOvershootInterpolator) {
                        this.L.bmAnimation.setInterpolator(new BmAnticipateOvershootInterpolator());
                    }
                    this.k.a(this.L.bmAnimation);
                    this.f.b();
                    return;
                }
                return;
            }
            BDAnimation bDAnimation = this.L.bdAnimation;
            if (bDAnimation != null) {
                bDAnimation.setTypeEvaluator(typeEvaluator);
                this.L.bdAnimation.setAnimation(this, animation);
            }
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    Bundle a(Bundle bundle) {
        super.a(bundle);
        Bundle bundle2 = new Bundle();
        BitmapDescriptor bitmapDescriptor = this.h;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.a());
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.g);
        bundle.putInt("animatetype", this.z);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("perspective", this.o ? 1 : 0);
        bundle.putFloat("anchor_x", this.m);
        bundle.putFloat("anchor_y", this.n);
        bundle.putFloat("rotate", this.q);
        bundle.putInt("y_offset", this.u);
        bundle.putInt("x_offset", this.v);
        bundle.putInt("isflat", this.w ? 1 : 0);
        bundle.putInt("istop", this.x ? 1 : 0);
        bundle.putInt(AnalyticsConfig.RTD_PERIOD, this.K);
        bundle.putFloat("alpha", this.y);
        bundle.putInt("m_height", this.F);
        bundle.putFloat("scaleX", this.M);
        bundle.putFloat("scaleY", this.N);
        bundle.putInt("isClickable", this.B ? 1 : 0);
        bundle.putInt(RemoteMessageConst.Notification.PRIORITY, this.T);
        bundle.putInt("isJoinCollision", this.C ? 1 : 0);
        bundle.putInt("isForceDisplay", this.E ? 1 : 0);
        bundle.putInt("startLevel", this.V);
        bundle.putInt("endLevel", this.W);
        Point point = this.P;
        if (point != null) {
            bundle.putInt("fix_x", point.x);
            bundle.putInt("fix_y", this.P.y);
        }
        bundle.putInt("isfixed", this.A ? 1 : 0);
        ArrayList<BitmapDescriptor> arrayList = this.H;
        if (arrayList != null && arrayList.size() > 0) {
            a(this.H, bundle);
        }
        bundle2.putBundle(RemoteMessageConst.MessageBody.PARAM, bundle);
        TitleOptions titleOptions = this.s;
        if (titleOptions != null) {
            bundle.putBundle("m_title", titleOptions.a());
        }
        bundle.putInt("update", this.X);
        bundle.putInt("poi_collied", this.D ? 1 : 0);
        return bundle;
    }

    public void showInfoWindow() {
        LatLng latLng;
        InfoWindowAdapter infoWindowAdapter = this.Y;
        if (infoWindowAdapter == null) {
            Log.e("BDMapSDKException", "Marker showInfoWindow InfoWindowAdapter listener can not be null");
            return;
        }
        InfoWindow infoWindow = infoWindowAdapter.getInfoWindow(this);
        if (infoWindow == null) {
            View infoWindowView = this.Y.getInfoWindowView(this);
            int infoWindowViewYOffset = this.Y.getInfoWindowViewYOffset();
            if (infoWindowView != null && (latLng = this.g) != null) {
                infoWindow = new InfoWindow(infoWindowView, latLng, infoWindowViewYOffset);
            }
        }
        if (infoWindow != null) {
            InfoWindow infoWindow2 = this.Q;
            if (infoWindow2 == null) {
                this.Q = infoWindow;
            } else {
                InfoWindow.a aVar = this.R;
                if (aVar != null) {
                    aVar.a(infoWindow2);
                }
                a(this.Q, infoWindow);
            }
            InfoWindow.a aVar2 = this.R;
            if (aVar2 != null) {
                aVar2.b(this.Q);
                this.S = true;
            }
        }
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList, int[] iArr, int i) {
        if (!OverlayUtil.isOverlayUpgrade() || arrayList == null || arrayList.isEmpty() || arrayList.size() > iArr.length || i < 0) {
            return;
        }
        if (arrayList.size() == 1) {
            this.h = arrayList.get(0);
        } else {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2) == null || arrayList.get(i2).f4672a == null) {
                    return;
                }
            }
            this.H = (ArrayList) arrayList.clone();
            this.h = null;
        }
        BmIconMarker bmIconMarker = this.k;
        if (bmIconMarker == null || this.f == null) {
            return;
        }
        if (this.H != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<BitmapDescriptor> it = this.H.iterator();
            while (it.hasNext()) {
                arrayList2.add(new BmBitmapResource(it.next().getBitmap()));
            }
            BmFrameResource bmFrameResource = new BmFrameResource(arrayList2, iArr, i);
            this.I = bmFrameResource;
            this.k.a(bmFrameResource);
        } else if (this.h != null) {
            bmIconMarker.a(new BmBitmapResource(this.h.getBitmap()));
        }
        this.f.b();
    }

    private void a(ArrayList<BitmapDescriptor> arrayList, Bundle bundle) {
        int i;
        MessageDigest messageDigest;
        ArrayList arrayList2 = new ArrayList();
        Iterator<BitmapDescriptor> it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            BitmapDescriptor next = it.next();
            ParcelItem parcelItem = new ParcelItem();
            Bundle bundle2 = new Bundle();
            Bitmap bitmap = next.f4672a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            bundle2.putByteArray("image_data", bArrArray);
            bundle2.putInt("image_width", bitmap.getWidth());
            bundle2.putInt("image_height", bitmap.getHeight());
            try {
                messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                messageDigest = null;
            }
            if (messageDigest != null) {
                messageDigest.update(bArrArray, 0, bArrArray.length);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder("");
                while (i < bArrDigest.length) {
                    sb.append(Integer.toString((bArrDigest[i] & 255) + 256, 16).substring(1));
                    i++;
                }
                bundle2.putString("image_hashcode", sb.toString());
            }
            parcelItem.setBundle(bundle2);
            arrayList2.add(parcelItem);
        }
        if (arrayList2.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList2.size()];
            while (i < arrayList2.size()) {
                parcelItemArr[i] = (ParcelItem) arrayList2.get(i);
                i++;
            }
            bundle.putParcelableArray("icons", parcelItemArr);
        }
    }
}
