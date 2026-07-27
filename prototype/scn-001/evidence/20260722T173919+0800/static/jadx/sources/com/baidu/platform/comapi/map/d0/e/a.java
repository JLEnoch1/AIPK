package com.baidu.platform.comapi.map.d0.e;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.d0.a;
import com.baidu.platform.comapi.map.w;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f5936a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5937b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.C0116a f5938c;
    private MapController d;
    private InterfaceC0117a e;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.d0.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0117a {
        boolean a(a aVar);
    }

    public a(InterfaceC0117a interfaceC0117a, MapController mapController) {
        this.e = interfaceC0117a;
        this.d = mapController;
    }

    private void a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.f5938c == null) {
            return;
        }
        a.C0116a c0116aA = a.C0116a.a(motionEvent);
        boolean z = Math.abs(new a.C0116a(this.f5938c.f5913a, c0116aA.f5913a).b()) < 20.0d && Math.abs(new a.C0116a(this.f5938c.f5914b, c0116aA.f5914b).b()) < 20.0d;
        boolean z2 = System.currentTimeMillis() - this.f5936a < 200;
        if (this.d != null) {
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y));
            this.d.getMapView();
            if (z && z2 && this.f5937b) {
                List<w> listeners = this.d.getListeners();
                s mapStatusInner = this.d.getMapStatusInner();
                if (listeners != null) {
                    for (int i = 0; i < listeners.size(); i++) {
                        w wVar = listeners.get(i);
                        if (wVar != null && wVar.a(point, point2, mapStatusInner)) {
                            return;
                        }
                    }
                }
                this.e.a(this);
            }
        }
    }

    private void c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.f5938c = a.C0116a.a(motionEvent);
        this.f5937b = true;
    }

    public void b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f5936a = System.currentTimeMillis();
            return;
        }
        if (action != 5) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                }
            }
            a(motionEvent);
            a();
            return;
        }
        c(motionEvent);
    }

    private void a() {
        this.f5937b = false;
        this.f5938c = null;
        this.f5936a = 0L;
    }
}
