package com.baidu.platform.comapi.map.d0.f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.d0.a;
import com.baidu.platform.comapi.map.w;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f5947c;
    private MapController d;

    public c(MapController mapController) {
        super(mapController);
        this.f5946b = true;
        this.d = mapController;
    }

    @Override // com.baidu.platform.comapi.map.d0.f.a
    public void a(com.baidu.platform.comapi.map.d0.e.b bVar, MotionEvent motionEvent) {
        a.C0116a c0116a = bVar.f5940b;
        a.C0116a c0116a2 = bVar.f5941c;
        MapStatus mapStatus = this.d.getMapStatus();
        double d = c0116a2.f5913a.f5916b - c0116a.f5913a.f5916b;
        double d2 = c0116a2.f5914b.f5916b - c0116a.f5914b.f5916b;
        double d3 = d * d2;
        if (d3 > 0.0d) {
            a(d, mapStatus);
        } else if (d3 == 0.0d) {
            if (d != 0.0d) {
                a(d, mapStatus);
            } else if (d2 != 0.0d) {
                a(d2, mapStatus);
            }
        } else if (Math.abs(d) > Math.abs(d2)) {
            a(d, mapStatus);
        } else {
            a(d2, mapStatus);
        }
        float x = motionEvent.getX(1) - motionEvent.getX(0);
        float y = motionEvent.getY(1) - motionEvent.getY(0);
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y));
        List<w> listeners = this.d.getListeners();
        if (listeners != null) {
            s mapStatusInner = this.d.getMapStatusInner();
            for (int i = 0; i < listeners.size(); i++) {
                w wVar = listeners.get(i);
                if (wVar != null && wVar.b(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        this.d.setMapStatus(mapStatus);
        if (this.f5946b) {
            this.f5946b = false;
            this.d.getGestureMonitor().b();
        }
    }

    @Override // com.baidu.platform.comapi.map.d0.f.a
    public void a(com.baidu.platform.comapi.map.d0.e.b bVar, Pair<a.d, a.d> pair) {
        MapStatus mapStatus = this.d.getMapStatus();
        if (mapStatus.bOverlookSpringback) {
            if (mapStatus.overlooking > 0.0d) {
                mapStatus.overlooking = 0.0d;
            } else {
                mapStatus.overlooking = mapStatus.minOverlooking;
            }
            this.d.setMapStatusWithAnimation(mapStatus, 200);
        }
    }

    private void a(double d, MapStatus mapStatus) {
        if (this.f5947c == 0) {
            this.f5947c = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f5947c = jCurrentTimeMillis;
        if (jCurrentTimeMillis - jCurrentTimeMillis > 50 || Math.abs(d) < 4.0d) {
            return;
        }
        if (d > 0.0d) {
            mapStatus.overlooking -= 4.0d;
        } else {
            mapStatus.overlooking += 2.0d;
        }
    }
}
