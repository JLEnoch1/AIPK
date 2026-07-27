package com.baidu.platform.comapi.map.d0;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.d0.e.a;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MapController f5922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.baidu.platform.comapi.map.d0.e.b f5923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.baidu.platform.comapi.map.d0.e.a f5924c;
    a.InterfaceC0117a d = new a();

    class a implements a.InterfaceC0117a {
        a() {
        }

        @Override // com.baidu.platform.comapi.map.d0.e.a.InterfaceC0117a
        public boolean a(com.baidu.platform.comapi.map.d0.e.a aVar) {
            if (!b.this.f5922a.isTwoTouchClickZoomEnabled()) {
                return false;
            }
            b.this.f5922a.setActingTwoClickZoom(true);
            b.this.f5922a.getGestureMonitor().b(b.this.f5922a.getZoomLevel() - 1.0f);
            b.this.f5922a.mapStatusChangeStart();
            b.this.f5922a.MapMsgProc(8193, 4, 0);
            if (b.this.f5922a.isNaviMode() && b.this.f5922a.getNaviMapViewListener() != null) {
                b.this.f5922a.getNaviMapViewListener().onAction(521, null);
            }
            return true;
        }
    }

    public b(MapController mapController) {
        this.f5922a = mapController;
        this.f5923b = new com.baidu.platform.comapi.map.d0.e.b(new com.baidu.platform.comapi.map.d0.f.b(mapController));
        this.f5924c = new com.baidu.platform.comapi.map.d0.e.a(this.d, mapController);
    }

    public void a(MotionEvent motionEvent) {
        this.f5923b.b(motionEvent);
        this.f5924c.b(motionEvent);
    }
}
