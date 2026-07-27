package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0047a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f5290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f5291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f5292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f5293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5295f;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    static class C0047a implements Parcelable.Creator {
        C0047a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a((i) parcel.readParcelable(i.class.getClassLoader()), (i) parcel.readParcelable(i.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (i) parcel.readParcelable(i.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i6) {
            return new a[i6];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f5296e = s.a(i.f(1900, 0).f5326f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f5297f = s.a(i.f(2100, 11).f5326f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f5298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f5299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f5300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f5301d;

        b(a aVar) {
            this.f5298a = f5296e;
            this.f5299b = f5297f;
            this.f5301d = g.e(Long.MIN_VALUE);
            this.f5298a = aVar.f5290a.f5326f;
            this.f5299b = aVar.f5291b.f5326f;
            this.f5300c = Long.valueOf(aVar.f5293d.f5326f);
            this.f5301d = aVar.f5292c;
        }

        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f5301d);
            i iVarG = i.g(this.f5298a);
            i iVarG2 = i.g(this.f5299b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l6 = this.f5300c;
            return new a(iVarG, iVarG2, cVar, l6 == null ? null : i.g(l6.longValue()), null);
        }

        public b b(long j6) {
            this.f5300c = Long.valueOf(j6);
            return this;
        }
    }

    public interface c extends Parcelable {
        boolean a(long j6);
    }

    private a(i iVar, i iVar2, c cVar, i iVar3) {
        this.f5290a = iVar;
        this.f5291b = iVar2;
        this.f5293d = iVar3;
        this.f5292c = cVar;
        if (iVar3 != null && iVar.compareTo(iVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (iVar3 != null && iVar3.compareTo(iVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f5295f = iVar.o(iVar2) + 1;
        this.f5294e = (iVar2.f5323c - iVar.f5323c) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5290a.equals(aVar.f5290a) && this.f5291b.equals(aVar.f5291b) && d0.d.a(this.f5293d, aVar.f5293d) && this.f5292c.equals(aVar.f5292c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5290a, this.f5291b, this.f5293d, this.f5292c});
    }

    public c i() {
        return this.f5292c;
    }

    i j() {
        return this.f5291b;
    }

    int k() {
        return this.f5295f;
    }

    i l() {
        return this.f5293d;
    }

    i m() {
        return this.f5290a;
    }

    int n() {
        return this.f5294e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f5290a, 0);
        parcel.writeParcelable(this.f5291b, 0);
        parcel.writeParcelable(this.f5293d, 0);
        parcel.writeParcelable(this.f5292c, 0);
    }

    /* synthetic */ a(i iVar, i iVar2, c cVar, i iVar3, C0047a c0047a) {
        this(iVar, iVar2, cVar, iVar3);
    }
}
