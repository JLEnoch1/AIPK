package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.internal.h;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.c;
import com.google.android.gms.common.moduleinstall.internal.i;
import com.google.android.gms.common.moduleinstall.internal.j;
import defpackage.Task1;
import defpackage.ar3;
import defpackage.i53;
import defpackage.jo2;
import defpackage.jp5;
import defpackage.mz2;
import defpackage.ns3;
import defpackage.rl1;
import defpackage.vb2;
import defpackage.vs3;
import defpackage.wb2;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.google.android.gms.common.api.b implements vb2 {
    private static final a.g k;
    private static final a.AbstractC0442a l;
    private static final com.google.android.gms.common.api.a m;
    public static final /* synthetic */ int n = 0;

    static {
        a.g gVar = new a.g();
        k = gVar;
        f fVar = new f();
        l = fVar;
        m = new com.google.android.gms.common.api.a("ModuleInstall.API", fVar, gVar);
    }

    public i(Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) m, a.d.h0, b.a.f10350c);
    }

    static final ApiFeatureRequest x(boolean z, jo2... jo2VarArr) {
        mz2.l(jo2VarArr, "Requested APIs must not be null.");
        mz2.b(jo2VarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (jo2 jo2Var : jo2VarArr) {
            mz2.l(jo2Var, "Requested API must not be null.");
        }
        return ApiFeatureRequest.r(Arrays.asList(jo2VarArr), z);
    }

    @Override // defpackage.vb2
    public final Task1<ModuleAvailabilityResponse> b(jo2... jo2VarArr) {
        final ApiFeatureRequest apiFeatureRequestX = x(false, jo2VarArr);
        if (apiFeatureRequestX.q().isEmpty()) {
            return vs3.d(new ModuleAvailabilityResponse(true, 0));
        }
        h.a aVarA = com.google.android.gms.common.api.internal.h.a();
        aVarA.d(jp5.f23142a);
        aVarA.e(27301);
        aVarA.c(false);
        aVarA.b(new i53() { // from class: so5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.i53
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((c) ((j) obj).y()).l(new ep5(this.f26280a, (ns3) obj2), apiFeatureRequestX);
            }
        });
        return h(aVarA.a());
    }

    @Override // defpackage.vb2
    public final Task1<ModuleInstallResponse> c(wb2 wb2Var) {
        final ApiFeatureRequest apiFeatureRequestD = ApiFeatureRequest.d(wb2Var);
        final rl1 rl1VarB = wb2Var.b();
        Executor executorC = wb2Var.c();
        if (apiFeatureRequestD.q().isEmpty()) {
            return vs3.d(new ModuleInstallResponse(0));
        }
        if (rl1VarB == null) {
            h.a aVarA = com.google.android.gms.common.api.internal.h.a();
            aVarA.d(jp5.f23142a);
            aVarA.c(true);
            aVarA.e(27304);
            aVarA.b(new i53() { // from class: yo5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.i53
                public final void accept(Object obj, Object obj2) throws RemoteException {
                    ((c) ((j) obj).y()).n(new hp5(this.f28478a, (ns3) obj2), apiFeatureRequestD, null);
                }
            });
            return h(aVarA.a());
        }
        mz2.k(rl1VarB);
        com.google.android.gms.common.api.internal.d dVarR = executorC == null ? r(rl1VarB, rl1.class.getSimpleName()) : com.google.android.gms.common.api.internal.e.b(rl1VarB, executorC, rl1.class.getSimpleName());
        final b bVar = new b(dVarR);
        final AtomicReference atomicReference = new AtomicReference();
        i53 i53Var = new i53() { // from class: com.google.android.gms.common.moduleinstall.internal.d
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.i53
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((c) ((j) obj).y()).n(new g(this.f10552a, atomicReference, (ns3) obj2, rl1VarB), apiFeatureRequestD, bVar);
            }
        };
        i53 i53Var2 = new i53() { // from class: com.google.android.gms.common.moduleinstall.internal.e
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.i53
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((c) ((j) obj).y()).o(new h(this.f10555a, (ns3) obj2), bVar);
            }
        };
        g.a aVarA2 = com.google.android.gms.common.api.internal.g.a();
        aVarA2.g(dVarR);
        aVarA2.d(jp5.f23142a);
        aVarA2.c(true);
        aVarA2.b(i53Var);
        aVarA2.f(i53Var2);
        aVarA2.e(27305);
        return k(aVarA2.a()).o(new ar3() { // from class: qo5
            @Override // defpackage.ar3
            public final Task1 then(Object obj) {
                int i = i.n;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? vs3.d((ModuleInstallResponse) atomicReference2.get()) : vs3.c(new ApiException(Status.h));
            }
        });
    }
}
