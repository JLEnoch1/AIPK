package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f10994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PendingIntent f10995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10996c;

    zzal(@Nullable List<String> list, @Nullable PendingIntent pendingIntent, String str) {
        this.f10994a = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f10995b = pendingIntent;
        this.f10996c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.s(parcel, 1, this.f10994a, false);
        jb3.o(parcel, 2, this.f10995b, i, false);
        jb3.q(parcel, 3, this.f10996c, false);
        jb3.b(parcel, iA);
    }
}
