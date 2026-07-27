package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.co5;
import defpackage.jb3;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new co5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Long f10544c;

    @Nullable
    private final Long d;
    private final int e;

    @Nullable
    private final a f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f10545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f10546b;

        a(long j, long j2) {
            mz2.m(j2);
            this.f10545a = j;
            this.f10546b = j2;
        }
    }

    public ModuleInstallStatusUpdate(int i, int i2, @Nullable Long l, @Nullable Long l2, int i3) {
        this.f10542a = i;
        this.f10543b = i2;
        this.f10544c = l;
        this.d = l2;
        this.e = i3;
        this.f = (l == null || l2 == null || l2.longValue() == 0) ? null : new a(l.longValue(), l2.longValue());
    }

    public int A() {
        return this.f10542a;
    }

    public int q() {
        return this.e;
    }

    public int w() {
        return this.f10543b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, A());
        jb3.j(parcel, 2, w());
        jb3.m(parcel, 3, this.f10544c, false);
        jb3.m(parcel, 4, this.d, false);
        jb3.j(parcel, 5, q());
        jb3.b(parcel, iA);
    }
}
