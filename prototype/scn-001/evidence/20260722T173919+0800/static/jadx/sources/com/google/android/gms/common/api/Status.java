package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import defpackage.f83;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.rl2;
import defpackage.wz;

/* JADX INFO: loaded from: classes3.dex */
public final class Status extends AbstractSafeParcelable implements f83, ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final PendingIntent f10343c;

    @Nullable
    private final ConnectionResult d;

    @NonNull
    public static final Status e = new Status(-1);

    @NonNull
    public static final Status f = new Status(0);

    @NonNull
    public static final Status g = new Status(14);

    @NonNull
    public static final Status h = new Status(8);

    @NonNull
    public static final Status i = new Status(15);

    @NonNull
    public static final Status j = new Status(16);

    @NonNull
    public static final Status l = new Status(17);

    @NonNull
    public static final Status k = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new f();

    public Status(int i2) {
        this(i2, (String) null);
    }

    Status(int i2, @Nullable String str, @Nullable PendingIntent pendingIntent, @Nullable ConnectionResult connectionResult) {
        this.f10341a = i2;
        this.f10342b = str;
        this.f10343c = pendingIntent;
        this.d = connectionResult;
    }

    @ResultIgnorabilityUnspecified
    public int A() {
        return this.f10341a;
    }

    @Nullable
    public String D() {
        return this.f10342b;
    }

    public boolean E() {
        return this.f10343c != null;
    }

    @CheckReturnValue
    public boolean F() {
        return this.f10341a <= 0;
    }

    public void H(@NonNull Activity activity, int i2) throws IntentSender.SendIntentException {
        if (E()) {
            PendingIntent pendingIntent = this.f10343c;
            mz2.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i2, null, 0, 0, 0);
        }
    }

    @NonNull
    public final String I() {
        String str = this.f10342b;
        return str != null ? str : wz.a(this.f10341a);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f10341a == status.f10341a && rl2.a(this.f10342b, status.f10342b) && rl2.a(this.f10343c, status.f10343c) && rl2.a(this.d, status.d);
    }

    @Override // defpackage.f83
    @NonNull
    @CanIgnoreReturnValue
    public Status getStatus() {
        return this;
    }

    public int hashCode() {
        return rl2.b(Integer.valueOf(this.f10341a), this.f10342b, this.f10343c, this.d);
    }

    @Nullable
    public ConnectionResult q() {
        return this.d;
    }

    @NonNull
    public String toString() {
        rl2.a aVarC = rl2.c(this);
        aVarC.a(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, I());
        aVarC.a("resolution", this.f10343c);
        return aVarC.toString();
    }

    @Nullable
    public PendingIntent w() {
        return this.f10343c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, A());
        jb3.q(parcel, 2, D(), false);
        jb3.o(parcel, 3, this.f10343c, i2, false);
        jb3.o(parcel, 4, q(), i2, false);
        jb3.b(parcel, iA);
    }

    public Status(@NonNull ConnectionResult connectionResult, @NonNull String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i2, @Nullable String str) {
        this(i2, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(@NonNull ConnectionResult connectionResult, @NonNull String str, int i2) {
        this(i2, str, connectionResult.A(), connectionResult);
    }

    public Status(int i2, @Nullable String str, @Nullable PendingIntent pendingIntent) {
        this(i2, str, pendingIntent, null);
    }
}
