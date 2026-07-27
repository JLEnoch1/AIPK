package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.b;
import defpackage.j20;
import defpackage.jm2;
import defpackage.lm5;
import defpackage.mx;
import defpackage.mz2;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0442a f10344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f10345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10346c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0442a<T extends f, O> extends e<T, O> {
        @NonNull
        public T a(@NonNull Context context, @NonNull Looper looper, @NonNull mx mxVar, @NonNull O o, @NonNull j20 j20Var, @NonNull jm2 jm2Var) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        @NonNull
        @Deprecated
        public T b(@NonNull Context context, @NonNull Looper looper, @NonNull mx mxVar, @NonNull O o, @NonNull c.a aVar, @NonNull c.b bVar) {
            return (T) a(context, looper, mxVar, o, aVar, bVar);
        }
    }

    public interface b {
    }

    public static class c<C extends b> {
    }

    public interface d {

        @NonNull
        public static final c h0 = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        public interface InterfaceC0443a extends d {
            @NonNull
            Account getAccount();
        }

        public interface b extends d {
            @Nullable
            GoogleSignInAccount h();
        }

        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(lm5 lm5Var) {
            }
        }
    }

    @VisibleForTesting
    public static abstract class e<T extends b, O> {
    }

    public interface f extends b {
        void a(@NonNull String str);

        @NonNull
        String c();

        void d(@NonNull b.c cVar);

        void disconnect();

        boolean e();

        boolean f();

        @NonNull
        Set<Scope> h();

        void i(@Nullable com.google.android.gms.common.internal.e eVar, @Nullable Set<Scope> set);

        boolean isConnected();

        boolean isConnecting();

        void j(@NonNull b.e eVar);

        int k();

        @NonNull
        Feature[] l();

        @Nullable
        String m();
    }

    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(@NonNull String str, @NonNull AbstractC0442a<C, O> abstractC0442a, @NonNull g<C> gVar) {
        mz2.l(abstractC0442a, "Cannot construct an Api with a null ClientBuilder");
        mz2.l(gVar, "Cannot construct an Api with a null ClientKey");
        this.f10346c = str;
        this.f10344a = abstractC0442a;
        this.f10345b = gVar;
    }

    @NonNull
    public final AbstractC0442a a() {
        return this.f10344a;
    }

    @NonNull
    public final c b() {
        return this.f10345b;
    }

    @NonNull
    public final String c() {
        return this.f10346c;
    }
}
