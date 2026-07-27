package defpackage;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.map.MapController;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationAccuracy;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class qx1 implements ex1, LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f25739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final hy1 f25740c;
    private boolean d = false;

    @Nullable
    private Location e;

    @Nullable
    private String f;

    @Nullable
    private ly2 g;

    @Nullable
    private gp0 h;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25741a;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            f25741a = iArr;
            try {
                iArr[LocationAccuracy.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25741a[LocationAccuracy.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25741a[LocationAccuracy.medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25741a[LocationAccuracy.best.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25741a[LocationAccuracy.bestForNavigation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public qx1(@NonNull Context context, @Nullable hy1 hy1Var) {
        this.f25739b = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
        this.f25740c = hy1Var;
        this.f25738a = context;
    }

    private static float f(LocationAccuracy locationAccuracy) {
        int i = a.f25741a[locationAccuracy.ordinal()];
        if (i == 1 || i == 2) {
            return 500.0f;
        }
        if (i != 3) {
            return (i == 4 || i == 5) ? 50.0f : 100.0f;
        }
        return 250.0f;
    }

    private static String h(LocationManager locationManager, LocationAccuracy locationAccuracy) {
        Criteria criteria = new Criteria();
        criteria.setBearingRequired(false);
        criteria.setAltitudeRequired(false);
        criteria.setSpeedRequired(false);
        int i = a.f25741a[locationAccuracy.ordinal()];
        if (i == 1) {
            criteria.setAccuracy(0);
            criteria.setHorizontalAccuracy(0);
            criteria.setPowerRequirement(0);
        } else if (i == 2) {
            criteria.setAccuracy(2);
            criteria.setHorizontalAccuracy(1);
            criteria.setPowerRequirement(0);
        } else if (i != 3) {
            criteria.setAccuracy(1);
            criteria.setHorizontalAccuracy(3);
            criteria.setPowerRequirement(3);
        } else {
            criteria.setAccuracy(2);
            criteria.setHorizontalAccuracy(2);
            criteria.setPowerRequirement(2);
        }
        String bestProvider = locationManager.getBestProvider(criteria, true);
        if (!bestProvider.trim().isEmpty()) {
            return bestProvider;
        }
        List<String> providers = locationManager.getProviders(true);
        return providers.size() > 0 ? providers.get(0) : bestProvider;
    }

    static boolean i(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0.0f;
        boolean z5 = accuracy < 0.0f;
        boolean z6 = accuracy > 200.0f;
        boolean zEquals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zEquals;
        }
        return true;
    }

    @Override // defpackage.ex1
    @SuppressLint({"MissingPermission"})
    public void a(Activity activity, ly2 ly2Var, gp0 gp0Var) {
        long jC;
        float fB;
        if (!g(this.f25738a)) {
            gp0Var.a(ErrorCodes.locationServicesDisabled);
            return;
        }
        this.g = ly2Var;
        this.h = gp0Var;
        hy1 hy1Var = this.f25740c;
        String strH = h(this.f25739b, hy1Var != null ? hy1Var.a() : LocationAccuracy.best);
        this.f = strH;
        if (strH.trim().isEmpty()) {
            gp0Var.a(ErrorCodes.locationServicesDisabled);
            return;
        }
        hy1 hy1Var2 = this.f25740c;
        if (hy1Var2 != null) {
            jC = hy1Var2.c();
            fB = this.f25740c.b();
        } else {
            jC = 0;
            fB = 0.0f;
        }
        this.d = true;
        this.f25739b.requestLocationUpdates(this.f, jC, fB, this, Looper.getMainLooper());
    }

    @Override // defpackage.ex1
    public void b(ly2 ly2Var, gp0 gp0Var) {
        Iterator<String> it = this.f25739b.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = this.f25739b.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && i(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        ly2Var.a(location);
    }

    @Override // defpackage.ex1
    public boolean c(int i, int i2) {
        return false;
    }

    @Override // defpackage.ex1
    public void d(qy1 qy1Var) {
        if (this.f25739b == null) {
            qy1Var.a(false);
        } else {
            qy1Var.a(g(this.f25738a));
        }
    }

    @Override // defpackage.ex1
    @SuppressLint({"MissingPermission"})
    public void e() {
        this.d = false;
        this.f25739b.removeUpdates(this);
    }

    public /* synthetic */ boolean g(Context context) {
        return dx1.a(this, context);
    }

    @Override // android.location.LocationListener
    public synchronized void onLocationChanged(Location location) {
        hy1 hy1Var = this.f25740c;
        float f = hy1Var != null ? f(hy1Var.a()) : 50.0f;
        if (i(location, this.e) && location.getAccuracy() <= f) {
            this.e = location;
            ly2 ly2Var = this.g;
            if (ly2Var != null) {
                ly2Var.a(location);
            }
        }
    }

    @Override // android.location.LocationListener
    @SuppressLint({"MissingPermission"})
    public void onProviderDisabled(String str) {
        if (str.equals(this.f)) {
            if (this.d) {
                this.f25739b.removeUpdates(this);
            }
            gp0 gp0Var = this.h;
            if (gp0Var != null) {
                gp0Var.a(ErrorCodes.locationServicesDisabled);
            }
            this.f = null;
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    @TargetApi(28)
    public void onStatusChanged(String str, int i, Bundle bundle) {
        if (i == 2) {
            onProviderEnabled(str);
        } else if (i == 0) {
            onProviderDisabled(str);
        }
    }
}
