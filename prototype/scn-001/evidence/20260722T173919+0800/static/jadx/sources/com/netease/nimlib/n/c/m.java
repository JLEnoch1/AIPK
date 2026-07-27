package com.netease.nimlib.n.c;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class m implements Parcelable, Serializable {
    public static final Parcelable.Creator<m> CREATOR = new Parcelable.Creator<m>() { // from class: com.netease.nimlib.n.c.m.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i) {
            return new m[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15576a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15577b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15578c = 0;
    private long d = 0;

    public m() {
    }

    public Map<String, Object> a() {
        HashMap map = new HashMap(6);
        map.put("total", Integer.valueOf(this.f15576a));
        map.put("pre_item_recv_time", Long.valueOf(this.f15577b));
        map.put("cur_item_recv_time", Long.valueOf(this.f15578c));
        map.put("callback_time", Long.valueOf(this.d));
        return map;
    }

    public int b() {
        return this.f15576a;
    }

    public long c() {
        return this.f15578c;
    }

    public long d() {
        return this.f15578c - this.f15577b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        return this.d - this.f15578c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f15576a == mVar.f15576a && this.f15577b == mVar.f15577b && this.f15578c == mVar.f15578c && this.d == mVar.d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f15576a), Long.valueOf(this.f15577b), Long.valueOf(this.f15578c), Long.valueOf(this.d));
    }

    public String toString() {
        return a().toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15576a);
        parcel.writeLong(this.f15577b);
        parcel.writeLong(this.f15578c);
        parcel.writeLong(this.d);
    }

    public void b(long j) {
        this.f15578c = j;
    }

    public void c(long j) {
        this.d = j;
    }

    protected m(Parcel parcel) {
        a(parcel);
    }

    public void a(int i) {
        this.f15576a = i;
    }

    public void a(long j) {
        this.f15577b = j;
    }

    public void a(Parcel parcel) {
        this.f15576a = parcel.readInt();
        this.f15577b = parcel.readLong();
        this.f15578c = parcel.readLong();
        this.d = parcel.readLong();
    }
}
