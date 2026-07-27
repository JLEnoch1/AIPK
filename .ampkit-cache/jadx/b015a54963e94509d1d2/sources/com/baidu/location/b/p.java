package com.baidu.location.b;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.baidu.platform.comapi.map.MapController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<c> f4126a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationManager f4127b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f4128c = null;
    private boolean d = false;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p f4129a = new p();
    }

    private class b implements LocationListener {
        private b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            Iterator<c> it = p.this.f4126a.iterator();
            while (it.hasNext()) {
                it.next().a(location);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    public interface c {
        void a(Location location);
    }

    public static p a() {
        return a.f4129a;
    }

    public void a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (!this.f4126a.contains(cVar)) {
            this.f4126a.add(cVar);
        }
        if (this.f4126a.size() != 1 || this.d) {
            return;
        }
        b();
        this.d = true;
    }

    public void b() {
        try {
            if (this.f4127b == null) {
                this.f4127b = (LocationManager) com.baidu.location.f.getServiceContext().getSystemService(MapController.LOCATION_LAYER_TAG);
            }
            if (this.f4128c == null) {
                this.f4128c = new b();
            }
            LocationManager locationManager = this.f4127b;
            if (locationManager == null || !locationManager.isProviderEnabled("network")) {
                return;
            }
            this.f4127b.requestLocationUpdates("network", 1000L, 0.0f, this.f4128c);
        } catch (Exception unused) {
        }
    }

    public void b(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f4126a.remove(cVar);
        if (this.f4126a.size() == 0 && this.d) {
            c();
            this.d = false;
        }
    }

    public void c() {
        LocationManager locationManager;
        b bVar = this.f4128c;
        if (bVar == null || (locationManager = this.f4127b) == null) {
            return;
        }
        locationManager.removeUpdates(bVar);
        this.f4128c = null;
    }
}
