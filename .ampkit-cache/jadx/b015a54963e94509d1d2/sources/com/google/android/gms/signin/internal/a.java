package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.zat;
import com.huawei.hms.api.HuaweiApiClientImpl;
import defpackage.fo5;
import defpackage.go5;
import defpackage.mx;
import defpackage.mz2;
import defpackage.pp3;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.google.android.gms.common.internal.c<c> implements fo5 {
    public static final /* synthetic */ int M = 0;
    private final boolean I;
    private final mx J;
    private final Bundle K;

    @Nullable
    private final Integer L;

    public a(@NonNull Context context, @NonNull Looper looper, boolean z, @NonNull mx mxVar, @NonNull Bundle bundle, @NonNull c.a aVar, @NonNull c.b bVar) {
        super(context, looper, 44, mxVar, aVar, bVar);
        this.I = true;
        this.J = mxVar;
        this.K = bundle;
        this.L = mxVar.g();
    }

    @NonNull
    public static Bundle f0(@NonNull mx mxVar) {
        mxVar.f();
        Integer numG = mxVar.g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", mxVar.a());
        if (numG != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numG.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final String A() {
        return "com.google.android.gms.signin.service.START";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fo5
    public final void b(go5 go5Var) {
        mz2.l(go5Var, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.J.b();
            ((c) y()).l(new zai(1, new zat(accountB, ((Integer) mz2.k(this.L)).intValue(), HuaweiApiClientImpl.DEFAULT_ACCOUNT.equals(accountB.name) ? pp3.a(getContext()).b() : null)), go5Var);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                go5Var.g(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final boolean f() {
        return this.I;
    }

    @Override // defpackage.fo5
    public final void g() {
        d(new b.d());
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final /* synthetic */ IInterface o(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final Bundle v() {
        if (!getContext().getPackageName().equals(this.J.d())) {
            this.K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.J.d());
        }
        return this.K;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final String z() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }
}
