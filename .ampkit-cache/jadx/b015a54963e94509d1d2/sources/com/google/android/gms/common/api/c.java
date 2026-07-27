package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import defpackage.f83;
import defpackage.j20;
import defpackage.jm2;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("allClients")
    private static final Set f10355a = Collections.newSetFromMap(new WeakHashMap());

    @Deprecated
    public interface a extends j20 {
    }

    @Deprecated
    public interface b extends jm2 {
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <A extends a.b, R extends f83, T extends com.google.android.gms.common.api.internal.b<R, A>> T a(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public Looper b() {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public Context getContext() {
        throw new UnsupportedOperationException();
    }
}
