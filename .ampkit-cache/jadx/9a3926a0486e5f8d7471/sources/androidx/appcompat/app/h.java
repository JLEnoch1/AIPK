package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static h f415d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f418c = new a();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f424f;

        a() {
        }
    }

    h(Context context, LocationManager locationManager) {
        this.f416a = context;
        this.f417b = locationManager;
    }

    static h a(Context context) {
        if (f415d == null) {
            Context applicationContext = context.getApplicationContext();
            f415d = new h(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f415d;
    }

    private Location b() {
        Location locationC = u.d.b(this.f416a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = u.d.b(this.f416a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f417b.isProviderEnabled(str)) {
                return this.f417b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e6) {
            Log.d("TwilightManager", "Failed to get last known location", e6);
            return null;
        }
    }

    private boolean e() {
        return this.f418c.f424f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j6;
        a aVar = this.f418c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        g gVarB = g.b();
        gVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j7 = gVarB.f412a;
        gVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z5 = gVarB.f414c == 1;
        long j8 = gVarB.f413b;
        long j9 = gVarB.f412a;
        boolean z6 = z5;
        gVarB.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j10 = gVarB.f413b;
        if (j8 == -1 || j9 == -1) {
            j6 = 43200000 + jCurrentTimeMillis;
        } else {
            j6 = (jCurrentTimeMillis > j9 ? 0 + j10 : jCurrentTimeMillis > j8 ? 0 + j9 : 0 + j8) + 60000;
        }
        aVar.f419a = z6;
        aVar.f420b = j7;
        aVar.f421c = j8;
        aVar.f422d = j9;
        aVar.f423e = j10;
        aVar.f424f = j6;
    }

    boolean d() {
        a aVar = this.f418c;
        if (e()) {
            return aVar.f419a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f419a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i6 = Calendar.getInstance().get(11);
        return i6 < 6 || i6 >= 22;
    }
}
