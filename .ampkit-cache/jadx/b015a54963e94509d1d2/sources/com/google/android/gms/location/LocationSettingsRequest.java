package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<LocationRequest> f10974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10976c;
    private zzae d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<LocationRequest> f10977a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10978b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10979c = false;
        private zzae d = null;

        public final a a(@NonNull LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.f10977a.add(locationRequest);
            }
            return this;
        }

        public final LocationSettingsRequest b() {
            return new LocationSettingsRequest(this.f10977a, this.f10978b, this.f10979c, null);
        }
    }

    LocationSettingsRequest(List<LocationRequest> list, boolean z, boolean z2, zzae zzaeVar) {
        this.f10974a = list;
        this.f10975b = z;
        this.f10976c = z2;
        this.d = zzaeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, Collections.unmodifiableList(this.f10974a), false);
        jb3.c(parcel, 2, this.f10975b);
        jb3.c(parcel, 3, this.f10976c);
        jb3.o(parcel, 5, this.d, i, false);
        jb3.b(parcel, iA);
    }
}
