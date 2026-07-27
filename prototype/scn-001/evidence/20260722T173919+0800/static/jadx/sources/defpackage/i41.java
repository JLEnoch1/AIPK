package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.location.Location;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationAccuracy;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsStates;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
class i41 implements ex1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cx1 f22092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k41 f22093c;
    private final int d = q();

    @Nullable
    private final hy1 e;

    @Nullable
    private Activity f;

    @Nullable
    private gp0 g;

    @Nullable
    private ly2 h;

    class a extends cx1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f22094a;

        a(Context context) {
            this.f22094a = context;
        }

        @Override // defpackage.cx1
        public synchronized void a(LocationAvailability locationAvailability) {
            if (!locationAvailability.q() && !i41.this.p(this.f22094a) && i41.this.g != null) {
                i41.this.g.a(ErrorCodes.locationServicesDisabled);
            }
        }

        @Override // defpackage.cx1
        public synchronized void b(LocationResult locationResult) {
            if (locationResult != null) {
                if (i41.this.h != null) {
                    i41.this.h.a(locationResult.q());
                    return;
                }
            }
            Log.e("Geolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
            i41.this.f22093c.y(i41.this.f22092b);
            if (i41.this.g != null) {
                i41.this.g.a(ErrorCodes.errorWhileAcquiringPosition);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22096a;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            f22096a = iArr;
            try {
                iArr[LocationAccuracy.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22096a[LocationAccuracy.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22096a[LocationAccuracy.medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public i41(@NonNull Context context, @Nullable hy1 hy1Var) {
        this.f22091a = context;
        this.f22093c = ry1.a(context);
        this.e = hy1Var;
        this.f22092b = new a(context);
    }

    private static LocationRequest n(@Nullable hy1 hy1Var) {
        LocationRequest locationRequest = new LocationRequest();
        if (hy1Var != null) {
            locationRequest.A(w(hy1Var.a()));
            locationRequest.w(hy1Var.c());
            locationRequest.r(hy1Var.c() / 2);
            locationRequest.D(hy1Var.b());
        }
        return locationRequest;
    }

    private static LocationSettingsRequest o(LocationRequest locationRequest) {
        LocationSettingsRequest.a aVar = new LocationSettingsRequest.a();
        aVar.a(locationRequest);
        return aVar.b();
    }

    private synchronized int q() {
        return new Random().nextInt(65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(gp0 gp0Var, Exception exc) {
        Log.e("Geolocator", "Error trying to get last the last known GPS location");
        if (gp0Var != null) {
            gp0Var.a(ErrorCodes.errorWhileAcquiringPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(qy1 qy1Var, Task1 task1) {
        if (task1.n()) {
            sy1 sy1Var = (sy1) task1.k();
            if (sy1Var == null) {
                qy1Var.b(ErrorCodes.locationServicesDisabled);
            } else {
                LocationSettingsStates locationSettingsStatesB = sy1Var.b();
                qy1Var.a(locationSettingsStatesB.D() || locationSettingsStatesB.F());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(sy1 sy1Var) {
        v(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Activity activity, gp0 gp0Var, Exception exc) {
        if (!(exc instanceof ResolvableApiException)) {
            if (((ApiException) exc).getStatusCode() == 8502) {
                v(this.e);
                return;
            } else {
                gp0Var.a(ErrorCodes.locationServicesDisabled);
                return;
            }
        }
        if (activity == null) {
            gp0Var.a(ErrorCodes.locationServicesDisabled);
            return;
        }
        ResolvableApiException resolvableApiException = (ResolvableApiException) exc;
        if (resolvableApiException.getStatusCode() != 6) {
            gp0Var.a(ErrorCodes.locationServicesDisabled);
            return;
        }
        try {
            resolvableApiException.startResolutionForResult(activity, this.d);
        } catch (IntentSender.SendIntentException unused) {
            gp0Var.a(ErrorCodes.locationServicesDisabled);
        }
    }

    @SuppressLint({"MissingPermission"})
    private void v(hy1 hy1Var) {
        this.f22093c.z(n(hy1Var), this.f22092b, Looper.getMainLooper());
    }

    private static int w(LocationAccuracy locationAccuracy) {
        int i = b.f22096a[locationAccuracy.ordinal()];
        if (i == 1) {
            return 105;
        }
        if (i != 2) {
            return i != 3 ? 100 : 102;
        }
        return 104;
    }

    @Override // defpackage.ex1
    @SuppressLint({"MissingPermission"})
    public void a(@Nullable final Activity activity, @NonNull ly2 ly2Var, @NonNull final gp0 gp0Var) {
        this.f = activity;
        this.h = ly2Var;
        this.g = gp0Var;
        ry1.b(this.f22091a).x(o(n(this.e))).f(new bn2() { // from class: g41
            @Override // defpackage.bn2
            public final void onSuccess(Object obj) {
                this.f21443a.t((sy1) obj);
            }
        }).d(new lm2() { // from class: h41
            @Override // defpackage.lm2
            public final void onFailure(Exception exc) {
                this.f21742a.u(activity, gp0Var, exc);
            }
        });
    }

    @Override // defpackage.ex1
    @SuppressLint({"MissingPermission"})
    public void b(final ly2 ly2Var, final gp0 gp0Var) {
        Task1<Location> task1X = this.f22093c.x();
        Objects.requireNonNull(ly2Var);
        task1X.f(new bn2() { // from class: e41
            @Override // defpackage.bn2
            public final void onSuccess(Object obj) {
                ly2Var.a((Location) obj);
            }
        }).d(new lm2() { // from class: f41
            @Override // defpackage.lm2
            public final void onFailure(Exception exc) {
                i41.r(gp0Var, exc);
            }
        });
    }

    @Override // defpackage.ex1
    public boolean c(int i, int i2) {
        if (i == this.d) {
            if (i2 == -1) {
                hy1 hy1Var = this.e;
                if (hy1Var == null || this.h == null || this.g == null) {
                    return false;
                }
                v(hy1Var);
                return true;
            }
            gp0 gp0Var = this.g;
            if (gp0Var != null) {
                gp0Var.a(ErrorCodes.locationServicesDisabled);
            }
        }
        return false;
    }

    @Override // defpackage.ex1
    public void d(final qy1 qy1Var) {
        ry1.b(this.f22091a).x(new LocationSettingsRequest.a().b()).b(new hm2() { // from class: d41
            @Override // defpackage.hm2
            public final void onComplete(Task1 task1) {
                i41.s(qy1Var, task1);
            }
        });
    }

    @Override // defpackage.ex1
    public void e() {
        this.f22093c.y(this.f22092b);
    }

    public /* synthetic */ boolean p(Context context) {
        return dx1.a(this, context);
    }
}
