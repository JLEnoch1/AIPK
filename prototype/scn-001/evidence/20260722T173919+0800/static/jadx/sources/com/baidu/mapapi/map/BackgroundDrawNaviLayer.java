package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer;
import com.baidu.mapapi.map.BackgroundDrawMapView;
import com.baidu.mapapi.map.entity.BackgroundNaviEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviLocEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BackgroundDrawNaviLayer extends AbsBackgroundDrawNaviLayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f4638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f4639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Point f4640c;
    private Path d;
    private Bitmap e;
    private final Object f;
    private Bitmap g;
    private final Object h;
    private Bitmap i;
    private final Object j;
    private volatile a k;
    private volatile a l;
    private volatile a m;
    private volatile double n;
    private volatile boolean o;
    private volatile int p;
    private volatile int q;
    private volatile boolean r;
    private volatile int s;
    private AbsBackgroundDrawNaviLayer.EraseEffect t;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BackgroundNaviRealTimeInfoEntity f4641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BackgroundNaviLocEntity f4642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final double f4643c;
        private final double d;
        private int e = -1;
        private int f = -1;
        private final long g;

        public a(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity, BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            this.f4641a = backgroundNaviRealTimeInfoEntity;
            this.f4642b = backgroundNaviLocEntity;
            LatLng latLng = (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty()) ? null : routeShapePoints.get(0);
            if (latLng != null) {
                this.f4643c = latLng.longitude;
                this.d = latLng.latitude;
            } else {
                this.f4643c = 0.0d;
                this.d = 0.0d;
            }
            this.g = System.currentTimeMillis();
        }

        public void a() {
            if (this.f4641a.isbIsNearOrFarawayStatus()) {
                BackgroundDrawNaviLayer.this.toScreenLocation((int) this.f4641a.getStPosX(), (int) this.f4641a.getStPosY(), BackgroundDrawNaviLayer.this.f4640c);
            } else {
                BackgroundDrawNaviLayer.this.toScreenLocation((int) this.f4641a.getStCurStartPosX(), (int) this.f4641a.getStCurStartPosY(), BackgroundDrawNaviLayer.this.f4640c);
            }
            this.e = BackgroundDrawNaviLayer.this.f4640c.x;
            this.f = BackgroundDrawNaviLayer.this.f4640c.y;
        }

        public boolean a(BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            if (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty()) {
                return false;
            }
            LatLng latLng = routeShapePoints.get(0);
            return latLng.latitude == this.d && latLng.longitude == this.f4643c;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f4645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f4646c;

        public b(int i, float f, float f2) {
            this.f4644a = i;
            this.f4645b = f;
            this.f4646c = f2;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Float> f4647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f4648b;

        public c(List<Float> list, a aVar) {
            this.f4647a = list;
            this.f4648b = aVar;
        }
    }

    public BackgroundDrawNaviLayer(Context context) {
        super(context, 1);
        this.f = new Object();
        this.h = new Object();
        this.j = new Object();
        this.o = true;
        this.r = false;
        this.p = Color.parseColor("#50D27D");
        this.s = Color.parseColor("#E7F1F6");
        this.q = 10;
        this.t = AbsBackgroundDrawNaviLayer.EraseEffect.NONE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(BackgroundDrawMapView.CanvasProxy canvasProxy, c cVar) {
        ArrayList<LatLng> routeShapePoints;
        int size;
        int i;
        BackgroundNaviEntity backgroundNaviEntity = (BackgroundNaviEntity) this.mEntity;
        if (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty() || (size = routeShapePoints.size()) < 2) {
            return;
        }
        this.f4638a.setStrokeWidth(this.q);
        b bVarA = a(cVar);
        Point point = null;
        if (this.t == AbsBackgroundDrawNaviLayer.EraseEffect.NONE) {
            bVarA = null;
        }
        if (bVarA != null) {
            i = bVarA.f4644a;
            point = new Point(bVarA.f4645b, bVarA.f4646c);
        } else {
            i = 0;
        }
        int iMin = Math.min(i, size);
        if (iMin > 0 && this.t == AbsBackgroundDrawNaviLayer.EraseEffect.ALREADY_PASSED_CHANGE_COLOR) {
            this.d.reset();
            toScreenLocation(routeShapePoints.get(0), this.f4640c);
            Path path = this.d;
            Point point2 = this.f4640c;
            path.moveTo(point2.x, point2.y);
            for (int i2 = 1; i2 < iMin; i2++) {
                toScreenLocation(routeShapePoints.get(i2), this.f4640c);
                Path path2 = this.d;
                Point point3 = this.f4640c;
                path2.lineTo(point3.x, point3.y);
            }
            if (point != null) {
                this.d.lineTo(point.x, point.y);
            }
            this.f4638a.setColor(this.s);
            canvasProxy.drawPath(this.d, this.f4638a);
        }
        int iMax = Math.max(0, iMin - 1);
        this.d.reset();
        if (point != null) {
            this.d.moveTo(point.x, point.y);
            iMax = Math.max(0, this.l.f4641a.getnCurRouteShapeIdx() - 1);
        } else {
            toScreenLocation(routeShapePoints.get(iMax), this.f4640c);
            Path path3 = this.d;
            Point point4 = this.f4640c;
            path3.moveTo(point4.x, point4.y);
        }
        for (int i3 = iMax + 1; i3 < size; i3++) {
            toScreenLocation(routeShapePoints.get(i3), this.f4640c);
            Path path4 = this.d;
            Point point5 = this.f4640c;
            path4.lineTo(point5.x, point5.y);
        }
        this.f4638a.setColor(this.p);
        canvasProxy.drawPath(this.d, this.f4638a);
        if (this.o) {
            synchronized (this.f) {
                Bitmap bitmap = this.e;
                if (bitmap != null && !bitmap.isRecycled()) {
                    toScreenLocation(routeShapePoints.get(0), this.f4640c);
                    canvasProxy.drawBitmap(bitmap, this.f4640c.x - (bitmap.getWidth() / 2.0f), this.f4640c.y - bitmap.getHeight(), this.f4639b);
                }
            }
            synchronized (this.h) {
                Bitmap bitmap2 = this.g;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    toScreenLocation(routeShapePoints.get(size - 1), this.f4640c);
                    canvasProxy.drawBitmap(bitmap2, this.f4640c.x - (bitmap2.getWidth() / 2.0f), this.f4640c.y - bitmap2.getHeight(), this.f4639b);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0085 A[EXC_TOP_SPLITTER, PHI: r1
      0x0085: PHI (r1v10 java.io.InputStream) = (r1v9 java.io.InputStream), (r1v21 java.io.InputStream) binds: [B:19:0x0083, B:11:0x0074] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.graphics.CornerPathEffect, android.graphics.PathEffect] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.InputStream] */
    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate() throws java.lang.Throwable {
        /*
            r5 = this;
            super.onCreate()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r5.f4638a = r0
            int r1 = r5.p
            r0.setColor(r1)
            android.graphics.Paint r0 = r5.f4638a
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r1)
            android.graphics.Paint r0 = r5.f4638a
            int r1 = r5.q
            float r1 = (float) r1
            r0.setStrokeWidth(r1)
            android.graphics.Paint r0 = r5.f4638a
            android.graphics.CornerPathEffect r1 = new android.graphics.CornerPathEffect
            r2 = 1075838976(0x40200000, float:2.5)
            r1.<init>(r2)
            r0.setPathEffect(r1)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r5.f4639b = r0
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r5.d = r0
            com.baidu.platform.comapi.basestruct.Point r0 = new com.baidu.platform.comapi.basestruct.Point
            r0.<init>()
            r5.f4640c = r0
            r0 = 0
            android.graphics.Bitmap r1 = r5.e     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7e
            if (r1 != 0) goto L5a
            android.content.Context r1 = r5.mContext     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7e
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7e
            java.lang.String r2 = "SDK_Default_Icon_Start.png"
            java.io.InputStream r1 = r1.open(r2)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7e
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            r5.e = r2     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            r1.close()     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            goto L5b
        L5a:
            r1 = r0
        L5b:
            android.graphics.Bitmap r2 = r5.g     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            if (r2 != 0) goto L74
            android.content.Context r2 = r5.mContext     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            android.content.res.AssetManager r2 = r2.getAssets()     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            java.lang.String r3 = "SDK_Default_Icon_End.png"
            java.io.InputStream r1 = r2.open(r3)     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            r5.g = r2     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
            r1.close()     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7f
        L74:
            if (r1 == 0) goto L88
            goto L85
        L77:
            r0 = move-exception
            goto Lba
        L79:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto Lba
        L7e:
            r1 = r0
        L7f:
            r5.e = r0     // Catch: java.lang.Throwable -> L77
            r5.g = r0     // Catch: java.lang.Throwable -> L77
            if (r1 == 0) goto L88
        L85:
            r1.close()     // Catch: java.io.IOException -> L88
        L88:
            java.lang.Object r0 = r5.j
            monitor-enter(r0)
            android.graphics.Bitmap r1 = r5.i     // Catch: java.lang.Throwable -> Lb7
            if (r1 != 0) goto Lb5
            android.content.Context r1 = r5.mContext     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lb7
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lb7
            java.lang.String r2 = "SDK_Default_Icon_Passenger.png"
            java.io.InputStream r1 = r1.open(r2)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lb7
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: java.lang.Throwable -> La7
            r5.i = r2     // Catch: java.lang.Throwable -> La7
            if (r1 == 0) goto Lb5
            r1.close()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lb7
            goto Lb5
        La7:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> La9
        La9:
            r3 = move-exception
            if (r1 == 0) goto Lb4
            r1.close()     // Catch: java.lang.Throwable -> Lb0
            goto Lb4
        Lb0:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lb7
        Lb4:
            throw r3     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lb7
        Lb5:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb7
            return
        Lb7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb7
            throw r1
        Lba:
            if (r1 == 0) goto Lbf
            r1.close()     // Catch: java.io.IOException -> Lbf
        Lbf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.map.BackgroundDrawNaviLayer.onCreate():void");
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.e;
        Bitmap bitmap2 = this.g;
        Bitmap bitmap3 = this.i;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            bitmap3.recycle();
        }
        this.e = null;
        this.g = null;
        this.i = null;
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        MapStatus.WinRound winRound;
        int i;
        float f;
        int iMin;
        MapController mapController = this.mController;
        if (mapController == null || (mapStatus = mapController.getMapStatus()) == null || (winRound = mapStatus.winRound) == null) {
            return;
        }
        int iAbs = Math.abs(winRound.right - winRound.left);
        int iAbs2 = Math.abs(winRound.bottom - winRound.top);
        if (iAbs2 <= 0 || iAbs <= 0 || this.mWidth <= 0 || this.mHeight <= 0) {
            return;
        }
        canvasProxy.save();
        canvasProxy.translate((this.mWidth - iAbs) / 2.0f, (this.mHeight - iAbs2) / 2.0f);
        int i2 = this.mWidth;
        if (i2 != iAbs && (i = this.mHeight) != iAbs2) {
            if (i2 >= iAbs && i >= iAbs2) {
                iMin = Math.min(i2 / iAbs, i / iAbs2);
            } else if (i2 > iAbs || i > iAbs2) {
                f = i2 <= iAbs ? i / iAbs2 : i2 / iAbs;
                canvasProxy.scale(f, f, this.mWidth / 2.0f, this.mHeight / 2.0f);
            } else {
                iMin = Math.min(iAbs / i2, iAbs2 / i);
            }
            f = iMin;
            canvasProxy.scale(f, f, this.mWidth / 2.0f, this.mHeight / 2.0f);
        }
        c cVarA = a();
        b(canvasProxy, cVarA);
        a(canvasProxy, cVarA);
        canvasProxy.restore();
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseColor(int i) {
        this.s = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseEffect(AbsBackgroundDrawNaviLayer.EraseEffect eraseEffect) {
        this.t = eraseEffect;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsLocationDirectionFollowPhone(boolean z) {
        this.r = z;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsNeedShowStartAndEndMark(boolean z) {
        this.o = z;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviEndMark(Bitmap bitmap) {
        synchronized (this.h) {
            Bitmap bitmap2 = this.g;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.g = bitmap;
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviLocationMark(Bitmap bitmap) {
        synchronized (this.j) {
            Bitmap bitmap2 = this.i;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.i = bitmap;
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteColor(int i) {
        this.p = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteWidth(int i) {
        this.q = Math.min(30, Math.max(1, i));
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviStartMark(Bitmap bitmap) {
        synchronized (this.f) {
            Bitmap bitmap2 = this.e;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.e = bitmap;
        }
    }

    public void updateHeading(double d) {
        this.n = d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateNaviRealTimeInfo(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity) {
        if (backgroundNaviRealTimeInfoEntity == null || backgroundNaviLocEntity == null) {
            return;
        }
        a aVar = this.l;
        if (aVar != null) {
            BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity2 = aVar.f4641a;
            BackgroundNaviLocEntity backgroundNaviLocEntity2 = aVar.f4642b;
            if (backgroundNaviLocEntity2.getGpsLatitude() == backgroundNaviLocEntity.getGpsLatitude() && backgroundNaviLocEntity2.getGpsLongitude() == backgroundNaviLocEntity.getPostLongitude()) {
                return;
            }
            if (backgroundNaviRealTimeInfoEntity2.getStPosY() == backgroundNaviRealTimeInfoEntity.getStPosY() && backgroundNaviRealTimeInfoEntity2.getStPosX() == backgroundNaviRealTimeInfoEntity.getStPosX()) {
                return;
            }
        }
        this.k = aVar;
        this.l = new a(backgroundNaviRealTimeInfoEntity, backgroundNaviLocEntity, (BackgroundNaviEntity) this.mEntity);
    }

    private void a(BackgroundDrawMapView.CanvasProxy canvasProxy, c cVar) {
        Bitmap bitmap;
        MapController mapController;
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        List list;
        a aVar = this.l;
        if (aVar == null || (bitmap = this.i) == null || bitmap.isRecycled() || (mapController = this.mController) == null || (mapStatus = mapController.getMapStatus()) == null || cVar == null || (list = cVar.f4647a) == null || list.size() != 2) {
            return;
        }
        float fFloatValue = ((Float) list.get(0)).floatValue();
        float fFloatValue2 = ((Float) list.get(1)).floatValue();
        float gpsDirection = !this.r ? aVar.f4642b.getGpsDirection() - mapStatus.rotation : (float) (this.n - ((double) mapStatus.rotation));
        canvasProxy.save();
        canvasProxy.rotate(gpsDirection, fFloatValue, fFloatValue2);
        canvasProxy.drawBitmap(bitmap, fFloatValue - (bitmap.getWidth() / 2.0f), fFloatValue2 - (bitmap.getHeight() / 2.0f), this.f4639b);
        canvasProxy.restore();
    }

    private c a() {
        a aVar = this.l;
        if (aVar == null) {
            return null;
        }
        aVar.a();
        ArrayList arrayList = new ArrayList(2);
        a aVar2 = this.k;
        if (aVar2 == null) {
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
            return new c(arrayList, aVar);
        }
        long j = aVar.g - aVar2.g;
        if (j <= 0) {
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
            return new c(arrayList, aVar);
        }
        if (System.currentTimeMillis() - aVar.g >= j) {
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
            return new c(arrayList, aVar);
        }
        aVar2.a();
        float f = j;
        arrayList.add(Float.valueOf(aVar2.e + ((((long) (aVar.e - aVar2.e)) * r5) / f)));
        arrayList.add(Float.valueOf(aVar2.f + ((((long) (aVar.f - aVar2.f)) * r5) / f)));
        return new c(arrayList, aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b a(c cVar) {
        if (cVar == null) {
            return null;
        }
        List arrayList = cVar.f4647a;
        a aVar = cVar.f4648b;
        if (arrayList == null || aVar == null) {
            return null;
        }
        if ((aVar.f4641a.isbIsNearOrFarawayStatus() || (this.l != null && this.l.f4641a.isbIsNearOrFarawayStatus())) && (aVar = this.m) != null) {
            aVar.a();
            arrayList = new ArrayList(2);
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
        }
        if (aVar == null || !aVar.a((BackgroundNaviEntity) this.mEntity)) {
            return null;
        }
        this.m = aVar;
        return new b(aVar.f4641a.getnCurRouteShapeIdx(), ((Float) arrayList.get(0)).floatValue(), ((Float) arrayList.get(1)).floatValue());
    }
}
