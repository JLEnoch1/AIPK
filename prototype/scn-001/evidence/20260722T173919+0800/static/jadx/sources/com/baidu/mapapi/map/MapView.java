package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media2.session.SessionCommand;
import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.MapViewLayoutParams;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.BMapManagerInternal;
import com.baidu.mapsdkplatform.comapi.MapAuthListener;
import com.baidu.mapsdkplatform.comapi.map.c;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.mapsdkplatform.comapi.map.y;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.w;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.h;
import java.io.File;
import java.util.HashMap;
import javax.microedition.khronos.opengles.GL10;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public final class MapView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4757a = "MapView";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f4759c;
    private static int d;
    private static final SparseIntArray e;
    private int A;
    private int B;
    private boolean C;
    private MapSurfaceView f;
    private BaiduMap g;
    private ImageView h;
    private Bitmap i;
    private y j;
    private Point k;
    private Point l;
    private RelativeLayout m;
    private TextView n;
    private TextView o;
    private ImageView p;
    private Context q;
    private MapAuthListener r;
    private int s;
    private boolean t;
    private boolean u;
    private float v;
    private int w;
    private int x;
    private int y;
    private int z;

    class a implements MapAuthListener {
        a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.MapAuthListener
        public void setAuthParam(String str) {
            if (str != null) {
                h.b().a(str, com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace.a());
            }
        }
    }

    class b implements c.InterfaceC0099c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomMapStyleCallBack f4761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MapCustomStyleOptions f4762b;

        b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f4761a = customMapStyleCallBack;
            this.f4762b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0099c
        public void onCustomMapStyleLoadFailed(int i, String str, String str2) {
            HashMap map = new HashMap();
            map.put("O", AgooConstants.MESSAGE_LOCAL);
            map.put(ExifInterface.LONGITUDE_EAST, "0");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", map);
            CustomMapStyleCallBack customMapStyleCallBack = this.f4761a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i, str, str2)) && !MapView.this.C) {
                MapView.this.a(str2, this.f4762b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0099c
        public void onCustomMapStyleLoadSuccess(boolean z, String str) {
            HashMap map = new HashMap();
            map.put("O", RequestConstant.ENV_ONLINE);
            map.put(ExifInterface.LONGITUDE_EAST, "1");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", map);
            CustomMapStyleCallBack customMapStyleCallBack = this.f4761a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z, str)) && z && !TextUtils.isEmpty(str)) {
                MapView.this.a(str, "");
                MapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0099c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f4761a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                MapView.this.a(str, this.f4762b);
                MapView.this.C = true;
            }
        }
    }

    class c implements w {
        c() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(MotionEvent motionEvent) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(s sVar) {
            if (MapView.this.f == null || MapView.this.f.getController() == null) {
                return;
            }
            float zoomLevel = MapView.this.f.getZoomLevel();
            if (zoomLevel < MapView.this.f.getController().mMinZoomLevel) {
                zoomLevel = MapView.this.f.getController().mMinZoomLevel;
            } else if (zoomLevel > MapView.this.f.getController().mMaxZoomLevel) {
                zoomLevel = MapView.this.f.getController().mMaxZoomLevel;
            }
            if (Math.abs(MapView.this.v - zoomLevel) > 0.0f) {
                MapView.this.updateScaleUI(zoomLevel);
            }
            MapView.this.a();
            MapView.this.requestLayout();
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(GL10 gl10, s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(boolean z) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(boolean z, int i) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean a(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean a(Point point, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean a(MotionEvent motionEvent, float f, float f2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean a(BmDrawItem bmDrawItem) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean a(String str) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public void b() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void b(s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void b(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void b(String str) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean b(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public void c() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void c(s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void c(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean c(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public void d() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void d(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public boolean d(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.w
        public void e(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void f(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void g(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void onFirstMapTileLoaded() {
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = MapView.this.f.getZoomLevel();
            float fFloor = zoomLevel - 1.0f;
            double d = zoomLevel;
            if (Math.floor(d) != d) {
                fFloor = (float) Math.floor(d);
            }
            if (MapView.this.f.getController() == null) {
                return;
            }
            float fMax = Math.max(fFloor, MapView.this.f.getController().mMinZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            MapView.this.f.setZoomLevel(fMax);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = MapView.this.f.getZoomLevel();
            float fCeil = 1.0f + zoomLevel;
            double d = zoomLevel;
            if (((int) Math.ceil(d)) != ((int) zoomLevel)) {
                fCeil = (float) Math.ceil(d);
            }
            if (MapView.this.f.getController() == null) {
                return;
            }
            float fMin = Math.min(fCeil, MapView.this.f.getController().mMaxZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            MapView.this.f.setZoomLevel(fMin);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4767a;

        f(View view) {
            this.f4767a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapView.this.removeView(this.f4767a);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        sparseIntArray.append(3, 2000000);
        sparseIntArray.append(4, 1000000);
        sparseIntArray.append(5, 500000);
        sparseIntArray.append(6, 200000);
        sparseIntArray.append(7, ComplexPt.TEN_THOUSAND);
        sparseIntArray.append(8, SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT);
        sparseIntArray.append(9, 25000);
        sparseIntArray.append(10, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
        sparseIntArray.append(11, 10000);
        sparseIntArray.append(12, 5000);
        sparseIntArray.append(13, 2000);
        sparseIntArray.append(14, 1000);
        sparseIntArray.append(15, 500);
        sparseIntArray.append(16, 200);
        sparseIntArray.append(17, 100);
        sparseIntArray.append(18, 50);
        sparseIntArray.append(19, 20);
        sparseIntArray.append(20, 10);
        sparseIntArray.append(21, 5);
        sparseIntArray.append(22, 2);
        sparseIntArray.append(23, 2);
        sparseIntArray.append(24, 2);
        sparseIntArray.append(25, 2);
        sparseIntArray.append(26, 2);
    }

    public MapView(Context context) {
        super(context);
        this.r = new a();
        this.s = LogoPosition.logoPostionleftBottom.ordinal();
        this.t = true;
        this.u = true;
        this.C = false;
        a(context, (BaiduMapOptions) null);
    }

    private boolean c() {
        return true;
    }

    private void e() {
        HashMap map = new HashMap();
        if (c()) {
            map.put(ExifInterface.GPS_DIRECTION_TRUE, "1");
        } else {
            map.put(ExifInterface.GPS_DIRECTION_TRUE, "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0", map);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        }
        if (!new File(str).exists()) {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
        f4758b = str;
    }

    @Deprecated
    public static void setIconCustom(int i) {
        d = i;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i) {
        f4759c = i;
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            super.addView(view, layoutParams);
        }
    }

    public void cancelRenderMap() {
    }

    public final LogoPosition getLogoPosition() {
        int i = this.s;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? LogoPosition.logoPostionleftBottom : LogoPosition.logoPostionRightTop : LogoPosition.logoPostionRightBottom : LogoPosition.logoPostionCenterTop : LogoPosition.logoPostionCenterBottom : LogoPosition.logoPostionleftTop;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.g;
        baiduMap.g0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return e.get(Math.round(this.f.getZoomLevel()));
    }

    public Point getScaleControlPosition() {
        return this.k;
    }

    public int getScaleControlViewHeight() {
        return this.A;
    }

    public int getScaleControlViewWidth() {
        return this.B;
    }

    public Point getZoomControlsPosition() {
        return this.l;
    }

    public boolean handleMultiTouch(float f2, float f3, float f4, float f5) {
        return false;
    }

    public void handleTouchDown(float f2, float f3) {
    }

    public boolean handleTouchMove(float f2, float f3) {
        return false;
    }

    public boolean handleTouchUp(float f2, float f3) {
        return false;
    }

    public boolean inRangeOfView(float f2, float f3) {
        MapSurfaceView mapSurfaceView = this.f;
        return mapSurfaceView != null && mapSurfaceView.inRangeOfView(f2, f3);
    }

    public boolean isSetBackgroundDraw() {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null) {
            return false;
        }
        return mapSurfaceView.isSetBackgroundDraw();
    }

    public boolean isShowScaleControl() {
        return this.u;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.k != null) {
            this.k = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.l != null) {
            this.l = (Point) bundle.getParcelable("zoomPosition");
        }
        this.t = bundle.getBoolean("mZoomControlEnabled");
        this.u = bundle.getBoolean("mScaleControlEnabled");
        this.s = bundle.getInt("logoPosition");
        setPadding(bundle.getInt("paddingLeft"), bundle.getInt("paddingTop"), bundle.getInt("paddingRight"), bundle.getInt("paddingBottom"));
    }

    public final void onDestroy() {
        BaiduMap baiduMap = this.g;
        if (baiduMap != null) {
            baiduMap.d();
        }
        h.a();
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null) {
            mapSurfaceView.unInit();
        }
        Bitmap bitmap = this.i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.i.recycle();
            this.i = null;
        }
        if (f4758b != null) {
            f4758b = null;
        }
        BMapManagerInternal.getInstance().removeMapAuthListener(this.r);
        this.j.d();
        BMapManager.destroy();
        com.baidu.mapsdkplatform.comapi.map.e.a();
        this.q = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float width;
        float height;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        a(this.h);
        if (((getWidth() - this.w) - this.x) - this.h.getMeasuredWidth() <= 0 || ((getHeight() - this.y) - this.z) - this.h.getMeasuredHeight() <= 0) {
            this.w = 0;
            this.x = 0;
            this.z = 0;
            this.y = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.w) - this.x) / getWidth();
            height = ((getHeight() - this.y) - this.z) / getHeight();
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null) {
                MapSurfaceView mapSurfaceView = this.f;
                if (childAt == mapSurfaceView) {
                    mapSurfaceView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.h;
                    if (childAt == imageView) {
                        float f2 = width * 5.0f;
                        int width2 = (int) (this.w + f2);
                        int i6 = (int) (this.x + f2);
                        float f3 = 5.0f * height;
                        int measuredHeight2 = (int) (this.y + f3);
                        int i7 = (int) (this.z + f3);
                        int i8 = this.s;
                        if (i8 == 1) {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.h.getMeasuredWidth() + width2;
                        } else if (i8 == 2) {
                            measuredHeight = getHeight() - i7;
                            measuredHeight2 = measuredHeight - this.h.getMeasuredHeight();
                            width2 = (((getWidth() - this.h.getMeasuredWidth()) + this.w) - this.x) / 2;
                            measuredWidth = (((getWidth() + this.h.getMeasuredWidth()) + this.w) - this.x) / 2;
                        } else if (i8 != 3) {
                            if (i8 == 4) {
                                measuredHeight = getHeight() - i7;
                                measuredHeight2 = measuredHeight - this.h.getMeasuredHeight();
                                measuredWidth = getWidth() - i6;
                                measuredWidth2 = this.h.getMeasuredWidth();
                            } else if (i8 != 5) {
                                measuredHeight = getHeight() - i7;
                                measuredWidth = this.h.getMeasuredWidth() + width2;
                                measuredHeight2 = measuredHeight - this.h.getMeasuredHeight();
                            } else {
                                measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                measuredWidth = getWidth() - i6;
                                measuredWidth2 = this.h.getMeasuredWidth();
                            }
                            width2 = measuredWidth - measuredWidth2;
                        } else {
                            measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                            width2 = (((getWidth() - this.h.getMeasuredWidth()) + this.w) - this.x) / 2;
                            measuredWidth = (((getWidth() + this.h.getMeasuredWidth()) + this.w) - this.x) / 2;
                        }
                        this.h.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        y yVar = this.j;
                        if (childAt != yVar) {
                            RelativeLayout relativeLayout = this.m;
                            if (childAt == relativeLayout) {
                                a(relativeLayout);
                                Point point = this.k;
                                if (point == null) {
                                    this.B = this.m.getMeasuredWidth();
                                    this.A = this.m.getMeasuredHeight();
                                    int i9 = (int) (this.w + (5.0f * width));
                                    int height2 = (getHeight() - ((int) ((this.z + (height * 5.0f)) + 56.0f))) - this.h.getMeasuredHeight();
                                    this.m.layout(i9, height2, this.B + i9, this.A + height2);
                                } else {
                                    RelativeLayout relativeLayout2 = this.m;
                                    int i10 = point.x;
                                    relativeLayout2.layout(i10, point.y, relativeLayout2.getMeasuredWidth() + i10, this.k.y + this.m.getMeasuredHeight());
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    Point pointA = mapViewLayoutParams.f4771c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f4770b : this.f.getBaseMap() != null ? this.f.getBaseMap().a(CoordUtil.ll2mc(mapViewLayoutParams.f4769a)) : new Point();
                                    a(childAt);
                                    int measuredWidth3 = childAt.getMeasuredWidth();
                                    int measuredHeight3 = childAt.getMeasuredHeight();
                                    float f4 = mapViewLayoutParams.d;
                                    float f5 = mapViewLayoutParams.e;
                                    int i11 = ((int) (pointA.x - (f4 * measuredWidth3))) + mapViewLayoutParams.g;
                                    int i12 = ((int) (pointA.y - (f5 * measuredHeight3))) + mapViewLayoutParams.f;
                                    childAt.layout(i11, i12, measuredWidth3 + i11, measuredHeight3 + i12);
                                }
                            }
                        } else if (yVar.c()) {
                            a(this.j);
                            Point point2 = this.l;
                            if (point2 == null) {
                                int height3 = (int) (((getHeight() - 15) * height) + this.y);
                                int width3 = (int) (((getWidth() - 15) * width) + this.w);
                                int measuredWidth4 = width3 - this.j.getMeasuredWidth();
                                int measuredHeight4 = height3 - this.j.getMeasuredHeight();
                                if (this.s == 4) {
                                    height3 -= this.h.getMeasuredHeight();
                                    measuredHeight4 -= this.h.getMeasuredHeight();
                                }
                                this.j.layout(measuredWidth4, measuredHeight4, width3, height3);
                            } else {
                                y yVar2 = this.j;
                                int i13 = point2.x;
                                yVar2.layout(i13, point2.y, yVar2.getMeasuredWidth() + i13, this.l.y + this.j.getMeasuredHeight());
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f.onPause();
    }

    public final void onResume() {
        this.f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        bundle.putBoolean("mZoomControlEnabled", this.t);
        bundle.putBoolean("mScaleControlEnabled", this.u);
        bundle.putInt("logoPosition", this.s);
        bundle.putInt("paddingLeft", this.w);
        bundle.putInt("paddingTop", this.y);
        bundle.putInt("paddingRight", this.x);
        bundle.putInt("paddingBottom", this.z);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.h) {
            return;
        }
        if (d()) {
            super.removeView(view);
        } else {
            MapTaskManager.postToMainThread(new f(view), 0L);
        }
    }

    public void renderMap() {
    }

    public void setCustomStyleFilePathAndMode(String str, int i) {
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.s = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.s = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            com.baidu.mapsdkplatform.comapi.map.c.a().a(this.q, customMapStyleId, new b(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    public void setMapCustomStyleEnable(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        this.f.getBaseMap().r(z);
    }

    public void setMapCustomStylePath(String str) {
        HashMap map = new HashMap();
        map.put("O", AgooConstants.MESSAGE_LOCAL);
        map.put(ExifInterface.LONGITUDE_EAST, "1");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", map);
        a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.w = i;
        this.y = i2;
        this.x = i3;
        this.z = i4;
    }

    public void setScaleControlPosition(Point point) {
        int i;
        if (point != null && (i = point.x) >= 0 && point.y >= 0 && i <= getWidth() && point.y <= getHeight()) {
            this.k = point;
            requestLayout();
        }
    }

    public void setSupBackgroundDraw(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.setSupBackgroundDraw(z);
    }

    public void setUpViewEventToMapView(MotionEvent motionEvent) {
        this.f.onTouchEvent(motionEvent);
    }

    public final void setZOrderMediaOverlay(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.setZOrderMediaOverlay(z);
    }

    public void setZoomControlsPosition(Point point) {
        int i;
        if (point != null && (i = point.x) >= 0 && point.y >= 0 && i <= getWidth() && point.y <= getHeight()) {
            this.l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z) {
        this.m.setVisibility(z ? 0 : 8);
        this.u = z;
    }

    public void showZoomControls(boolean z) {
        if (this.j.c()) {
            this.j.setVisibility(z ? 0 : 8);
            this.t = z;
        }
    }

    public void updateScaleUI(float f2) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null || mapSurfaceView.getController() == null) {
            return;
        }
        int i = e.get(Math.round(f2));
        int zoomUnitsInMeter = (int) (((double) i) / this.f.getController().getZoomUnitsInMeter());
        ImageView imageView = this.p;
        if (imageView != null) {
            int i2 = zoomUnitsInMeter / 2;
            imageView.setPadding(i2, 0, i2, 0);
        }
        String str = i >= 1000 ? this.g.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dkm ", Integer.valueOf(i / 1000)) : String.format(" %d公里 ", Integer.valueOf(i / 1000)) : this.g.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dm ", Integer.valueOf(i)) : String.format(" %d米 ", Integer.valueOf(i));
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            textView2.setText(str);
        }
        this.v = f2;
    }

    private void b() {
        this.g.setMapLanguage(com.baidu.platform.comapi.b.b.c().b(), false);
    }

    private void c(Context context) {
        y yVar = new y(context, false);
        this.j = yVar;
        if (yVar.c()) {
            this.j.setOnZoomOutClickListener(new d());
            this.j.setOnZoomInClickListener(new e());
            addView(this.j);
        }
    }

    private boolean d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private void b(Context context) {
        this.m = new RelativeLayout(context);
        this.m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.n.setTextColor(Color.parseColor("#FFFFFF"));
        this.n.setTextSize(2, 11.0f);
        TextView textView = this.n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.n.setLayoutParams(layoutParams);
        this.n.setId(Integer.MAX_VALUE);
        this.m.addView(this.n);
        this.o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.o.setTextColor(Color.parseColor("#000000"));
        this.o.setTextSize(2, 11.0f);
        this.o.setLayoutParams(layoutParams2);
        this.m.addView(this.o);
        this.p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.n.getId());
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams3);
            Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a("icon_scale.9.png", context);
            if (bitmapA != null) {
                byte[] ninePatchChunk = bitmapA.getNinePatchChunk();
                if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    this.p.setBackgroundDrawable(new NinePatchDrawable(bitmapA, ninePatchChunk, new Rect(), null));
                }
            }
            this.m.addView(this.p);
        }
        addView(this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new a();
        this.s = LogoPosition.logoPostionleftBottom.ordinal();
        this.t = true;
        this.u = true;
        this.C = false;
        a(context, (BaiduMapOptions) null);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        this.q = context;
        com.baidu.mapsdkplatform.comapi.map.e.b();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            h.b().a(SysOSUtil.getAuthToken(), com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace.a() | com.baidu.platform.comjni.base.sdkauth.a.WaterMark.a());
        } else {
            BMapManagerInternal.getInstance().setMapAuthListener(this.r);
            PermissionCheck.permissionCheck();
        }
        a(context, baiduMapOptions, f4758b, f4759c);
        a(context);
        c(context);
        if (baiduMapOptions != null && !baiduMapOptions.h) {
            this.j.setVisibility(4);
        }
        b(context);
        if (baiduMapOptions != null && !baiduMapOptions.i) {
            this.m.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.j) != null) {
            this.s = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.l) != null) {
            this.l = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.k) != null) {
            this.k = point;
        }
        e();
        b();
    }

    public MapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = new a();
        this.s = LogoPosition.logoPostionleftBottom.ordinal();
        this.t = true;
        this.u = true;
        this.C = false;
        a(context, (BaiduMapOptions) null);
    }

    public MapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.r = new a();
        this.s = LogoPosition.logoPostionleftBottom.ordinal();
        this.t = true;
        this.u = true;
        this.C = false;
        a(context, baiduMapOptions);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions, String str, int i) {
        this.f = new MapSurfaceView(context);
        if (baiduMapOptions != null) {
            this.g = new BaiduMap(context, this.f, baiduMapOptions.a());
        } else {
            this.g = new BaiduMap(context, this.f, (q) null);
        }
        addView(this.f);
        c cVar = new c();
        if (this.f.getBaseMap() != null) {
            this.f.getBaseMap().a(cVar);
        }
    }

    private void a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (bitmapA == null) {
            return;
        }
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.i = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
        } else if (densityDpi > 320) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.i = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix2, true);
        } else {
            this.i = bitmapA;
        }
        if (this.i != null) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setImageBitmap(this.i);
            addView(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        y yVar = this.j;
        if (yVar == null || !yVar.c() || this.f.getBaseMap() == null) {
            return;
        }
        float f2 = this.f.getBaseMap().y().f5466a;
        this.j.setIsZoomOutEnabled(f2 > this.f.getBaseMap().e);
        this.j.setIsZoomInEnabled(f2 < this.f.getBaseMap().d);
    }

    private void a(View view) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i = layoutParams.width;
        if (i > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i2 = layoutParams.height;
        if (i2 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f4757a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f4757a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f4757a, "customStyleFile does not exist , please check!");
        } else {
            this.f.getBaseMap().a(str, str2);
        }
    }
}
