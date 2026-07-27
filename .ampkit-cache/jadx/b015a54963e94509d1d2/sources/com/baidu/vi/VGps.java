package com.baidu.vi;

import android.annotation.SuppressLint;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.baidu.platform.comapi.map.MapController;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class VGps {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f6164a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    private static Handler f6165b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GpsStatus.Listener f6166c = new a();
    private LocationListener d = new b();
    private LocationManager e = null;
    private GpsStatus f = null;
    private int g = 0;
    private int h = 0;

    class a implements GpsStatus.Listener {
        a() {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) {
            if (i == 2) {
                VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
                return;
            }
            if (i != 4) {
                return;
            }
            if (VGps.this.e != null) {
                if (VGps.this.f == null) {
                    VGps vGps = VGps.this;
                    vGps.f = vGps.e.getGpsStatus(null);
                } else {
                    VGps.this.e.getGpsStatus(VGps.this.f);
                }
            }
            Iterator<GpsSatellite> it = VGps.this.f.getSatellites().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().usedInFix()) {
                    i2++;
                }
            }
            if (i2 < VGps.f6164a && VGps.this.g >= VGps.f6164a) {
                VGps.this.b();
            }
            VGps.this.g = i2;
        }
    }

    class b implements LocationListener {
        b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                float accuracy = location.hasAccuracy() ? location.getAccuracy() : 0.0f;
                if (VGps.this.g >= VGps.f6164a) {
                    VGps.this.updateGps(location.getLongitude(), location.getLatitude(), (float) (((double) location.getSpeed()) * 3.6d), location.getBearing(), accuracy, VGps.this.g);
                } else {
                    VGps.this.b();
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            if (i == 0 || i == 1) {
                VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
            }
        }
    }

    static class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            VGps vGps = (VGps) message.obj;
            if (vGps == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                if (vGps.g < VGps.f6164a) {
                    vGps.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
                }
            } else {
                if (i == 2) {
                    if (VIContext.getContext() != null) {
                        vGps.e = (LocationManager) VIContext.getContext().getSystemService(MapController.LOCATION_LAYER_TAG);
                        vGps.e.addGpsStatusListener(vGps.f6166c);
                        return;
                    }
                    return;
                }
                if (i == 3 && vGps.e != null) {
                    vGps.e.removeGpsStatusListener(vGps.f6166c);
                    vGps.e.removeUpdates(vGps.d);
                }
            }
        }
    }

    public int getGpsSatellitesNum() {
        return this.g;
    }

    public boolean init() {
        f6165b.removeMessages(2);
        Handler handler = f6165b;
        handler.sendMessage(handler.obtainMessage(2, this));
        return true;
    }

    public boolean unInit() {
        f6165b.removeMessages(1);
        f6165b.removeMessages(3);
        Handler handler = f6165b;
        handler.sendMessage(handler.obtainMessage(3, this));
        return true;
    }

    public native void updateGps(double d, double d2, float f, float f2, float f3, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (!f6165b.hasMessages(1)) {
            f6165b.sendMessageDelayed(f6165b.obtainMessage(1, this), SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        }
    }
}
