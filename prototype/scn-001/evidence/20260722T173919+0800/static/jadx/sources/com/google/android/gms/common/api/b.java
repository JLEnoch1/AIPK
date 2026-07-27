package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.internal.h;
import com.google.android.gms.common.api.internal.i;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.internal.t;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.InlineMe;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.Task1;
import defpackage.f83;
import defpackage.j9;
import defpackage.mx;
import defpackage.mz2;
import defpackage.np3;
import defpackage.ns3;
import defpackage.pb;
import defpackage.rf2;
import defpackage.rl2;
import defpackage.rn5;
import defpackage.xm5;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b<O extends a.d> implements d<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f10349c;
    private final a.d d;
    private final pb e;
    private final Looper f;
    private final int g;

    @NotOnlyInitialized
    private final c h;
    private final np3 i;

    @NonNull
    protected final com.google.android.gms.common.api.internal.c j;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public static final a f10350c = new C0444a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final np3 f10351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final Looper f10352b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.b$a$a, reason: collision with other inner class name */
        public static class C0444a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private np3 f10353a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f10354b;

            /* JADX WARN: Multi-variable type inference failed */
            @NonNull
            public a a() {
                if (this.f10353a == null) {
                    this.f10353a = new j9();
                }
                if (this.f10354b == null) {
                    this.f10354b = Looper.getMainLooper();
                }
                return new a(this.f10353a, this.f10354b);
            }

            @NonNull
            @CanIgnoreReturnValue
            public C0444a b(@NonNull np3 np3Var) {
                mz2.l(np3Var, "StatusExceptionMapper must not be null.");
                this.f10353a = np3Var;
                return this;
            }
        }

        private a(np3 np3Var, Account account, Looper looper) {
            this.f10351a = np3Var;
            this.f10352b = looper;
        }
    }

    private b(@NonNull Context context, @Nullable Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        mz2.l(context, "Null context is not permitted.");
        mz2.l(aVar, "Api must not be null.");
        mz2.l(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) mz2.l(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f10347a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : n(context);
        this.f10348b = attributionTag;
        this.f10349c = aVar;
        this.d = dVar;
        this.f = aVar2.f10352b;
        pb pbVarA = pb.a(aVar, dVar, attributionTag);
        this.e = pbVarA;
        this.h = new xm5(this);
        com.google.android.gms.common.api.internal.c cVarT = com.google.android.gms.common.api.internal.c.t(context2);
        this.j = cVarT;
        this.g = cVarT.k();
        this.i = aVar2.f10351a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            m.t(activity, cVarT, pbVarA);
        }
        cVarT.G(this);
    }

    private final com.google.android.gms.common.api.internal.b v(int i, @NonNull com.google.android.gms.common.api.internal.b bVar) {
        bVar.i();
        this.j.B(this, i, bVar);
        return bVar;
    }

    private final Task1 w(int i, @NonNull h hVar) {
        ns3 ns3Var = new ns3();
        this.j.C(this, i, hVar, ns3Var, this.i);
        return ns3Var.a();
    }

    @Override // com.google.android.gms.common.api.d
    @NonNull
    public final pb<O> d() {
        return this.e;
    }

    @NonNull
    public c e() {
        return this.h;
    }

    @NonNull
    protected mx.a f() {
        Account account;
        GoogleSignInAccount googleSignInAccountH;
        GoogleSignInAccount googleSignInAccountH2;
        mx.a aVar = new mx.a();
        a.d dVar = this.d;
        if (!(dVar instanceof a.d.b) || (googleSignInAccountH2 = ((a.d.b) dVar).h()) == null) {
            a.d dVar2 = this.d;
            account = dVar2 instanceof a.d.InterfaceC0443a ? ((a.d.InterfaceC0443a) dVar2).getAccount() : null;
        } else {
            account = googleSignInAccountH2.getAccount();
        }
        aVar.d(account);
        a.d dVar3 = this.d;
        Set<Scope> setEmptySet = (!(dVar3 instanceof a.d.b) || (googleSignInAccountH = ((a.d.b) dVar3).h()) == null) ? Collections.emptySet() : googleSignInAccountH.H();
        aVar.c(setEmptySet);
        aVar.e(this.f10347a.getClass().getName());
        aVar.b(this.f10347a.getPackageName());
        return aVar;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> Task1<TResult> g(@NonNull h<A, TResult> hVar) {
        return w(2, hVar);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> Task1<TResult> h(@NonNull h<A, TResult> hVar) {
        return w(0, hVar);
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.b<? extends f83, A>> T i(@NonNull T t) {
        v(0, t);
        return t;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @Deprecated
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.f<A, ?>, U extends i<A, ?>> Task1<Void> j(@NonNull T t, @NonNull U u) {
        mz2.k(t);
        mz2.k(u);
        mz2.l(t.b(), "Listener has already been released.");
        mz2.l(u.a(), "Listener has already been released.");
        mz2.b(rl2.a(t.b(), u.a()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.j.v(this, t, u, new Runnable() { // from class: un5
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <A extends a.b> Task1<Void> k(@NonNull g<A, ?> gVar) {
        mz2.k(gVar);
        mz2.l(gVar.f10377a.b(), "Listener has already been released.");
        mz2.l(gVar.f10378b.a(), "Listener has already been released.");
        return this.j.v(this, gVar.f10377a, gVar.f10378b, gVar.f10379c);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public Task1<Boolean> l(@NonNull d.a<?> aVar) {
        return m(aVar, 0);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public Task1<Boolean> m(@NonNull d.a<?> aVar, int i) {
        mz2.l(aVar, "Listener key cannot be null.");
        return this.j.w(this, aVar, i);
    }

    @Nullable
    protected String n(@NonNull Context context) {
        return null;
    }

    @NonNull
    public Context o() {
        return this.f10347a;
    }

    @Nullable
    protected String p() {
        return this.f10348b;
    }

    @NonNull
    public Looper q() {
        return this.f;
    }

    @NonNull
    public <L> com.google.android.gms.common.api.internal.d<L> r(@NonNull L l, @NonNull String str) {
        return com.google.android.gms.common.api.internal.e.a(l, this.f, str);
    }

    public final int s() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public final a.f t(Looper looper, t tVar) {
        mx mxVarA = f().a();
        a.f fVarB = ((a.AbstractC0442a) mz2.k(this.f10349c.a())).b(this.f10347a, looper, mxVarA, this.d, tVar, tVar);
        String strP = p();
        if (strP != null && (fVarB instanceof com.google.android.gms.common.internal.b)) {
            ((com.google.android.gms.common.internal.b) fVarB).K(strP);
        }
        if (strP != null && (fVarB instanceof rf2)) {
            ((rf2) fVarB).o(strP);
        }
        return fVarB;
    }

    public final rn5 u(Context context, Handler handler) {
        return new rn5(context, handler, f().a());
    }

    public b(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, @NonNull a aVar2) {
        this(context, null, aVar, o, aVar2);
    }

    @InlineMe(imports = {"com.google.android.gms.common.api.GoogleApi.Settings"}, replacement = "this(context, api, options, new Settings.Builder().setMapper(mapper).build())")
    @Deprecated
    public b(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, @NonNull np3 np3Var) {
        a.C0444a c0444a = new a.C0444a();
        c0444a.b(np3Var);
        this(context, aVar, o, c0444a.a());
    }
}
