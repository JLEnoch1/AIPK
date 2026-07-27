package defpackage;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.e;
import com.google.android.gms.internal.location.zzad;
import com.google.android.gms.internal.location.zzbd;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes3.dex */
public class k41 extends b<a.d.c> {

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends tr5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ns3<Void> f23239a;

        public a(ns3<Void> ns3Var) {
            this.f23239a = ns3Var;
        }

        @Override // defpackage.or5
        public final void T(zzad zzadVar) {
            us3.a(zzadVar.getStatus(), this.f23239a);
        }
    }

    public k41(@NonNull Context context) {
        super(context, ry1.f26031c, (a.d) null, new j9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final or5 B(ns3<Boolean> ns3Var) {
        return new am6(this, ns3Var);
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public Task1<Location> x() {
        return h(new bf6(this));
    }

    public Task1<Void> y(cx1 cx1Var) {
        return us3.c(l(e.c(cx1Var, cx1.class.getSimpleName())));
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public Task1<Void> z(LocationRequest locationRequest, cx1 cx1Var, @Nullable Looper looper) {
        zzbd zzbdVarD = zzbd.d(locationRequest);
        d dVarA = e.a(cx1Var, av5.a(looper), cx1.class.getSimpleName());
        return j(new pj6(this, dVarA, zzbdVarD, dVarA), new rk6(this, dVarA.b()));
    }
}
