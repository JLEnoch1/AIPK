package com.netease.nimlib.apm.b;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.netease.nimlib.apm.b.a;
import com.netease.nimlib.n.b.h;
import com.netease.nimlib.network.f;
import com.netease.nimlib.o.p;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import xyz.adscope.common.v2.CommonConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T extends a> implements Parcelable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14223b;
    private List<T> f;
    private Boolean l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14222a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14224c = null;
    private boolean d = false;
    private Integer e = null;
    private long g = 0;
    private long h = 0;
    private boolean i = false;
    private d j = d.STAT_NET_TYPE_UNKNOWN;
    private Boolean k = null;

    public b() {
    }

    public Boolean a() {
        return this.l;
    }

    public abstract Map<String, Object> a(Map<String, Object> map);

    public boolean b() {
        return this.i;
    }

    public long c() {
        return this.g;
    }

    public long d() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f14222a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.d == bVar.d && this.g == bVar.g && this.h == bVar.h && Objects.equals(this.f14222a, bVar.f14222a) && Objects.equals(this.f14223b, bVar.f14223b) && Objects.equals(this.f14224c, bVar.f14224c) && Objects.equals(this.e, bVar.e) && Objects.equals(this.f, bVar.f) && Objects.equals(this.l, bVar.l);
    }

    public String f() {
        return this.f14223b;
    }

    public String g() {
        return this.f14224c;
    }

    public long h() {
        return this.h - this.g;
    }

    public int hashCode() {
        return Objects.hash(this.f14222a, this.f14223b, this.f14224c, Boolean.valueOf(this.d), this.e, this.f, Long.valueOf(this.g), Long.valueOf(this.h), this.l);
    }

    public boolean i() {
        return this.d;
    }

    public Integer j() {
        return this.e;
    }

    public d k() {
        return this.j;
    }

    public Boolean l() {
        return this.k;
    }

    public List<T> m() {
        return this.f;
    }

    public Map<String, Object> n() {
        HashMap map = new HashMap();
        if (e() != null) {
            map.put("user_id", e());
        }
        if (f() != null) {
            map.put("trace_id", f());
        }
        Boolean boolA = a();
        if (boolA != null) {
            map.put(CommonConstants.COMMON_PACKAGE_VERSION, boolA);
        }
        return a(map);
    }

    public long o() {
        return 0L;
    }

    public abstract String p();

    protected void q() {
        Context contextB = com.netease.nimlib.c.b();
        this.j = d.b(p.j(contextB));
        this.k = Boolean.valueOf(f.a(contextB));
    }

    public abstract Parcelable.Creator<T> r();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14222a);
        parcel.writeString(this.f14223b);
        parcel.writeString(this.f14224c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.e);
        parcel.writeLong(this.g);
        parcel.writeLong(this.h);
        parcel.writeTypedList(this.f);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.l);
    }

    public void a(boolean z) {
        this.l = Boolean.valueOf(z);
    }

    public void b(boolean z) {
        this.i = z;
    }

    public void c(String str) {
        this.f14224c = str;
    }

    public void a(long j) {
        this.g = j;
    }

    public void b(long j) {
        this.h = j;
    }

    public void c(boolean z) {
        this.d = z;
        this.e = Integer.valueOf((z ? h.kSucceed : h.kFailed).a());
    }

    public void a(String str) {
        this.f14222a = str;
    }

    public void b(String str) {
        this.f14223b = str;
    }

    public void a(int i) {
        this.e = Integer.valueOf(i);
        this.d = i == h.kSucceed.a();
    }

    public void a(List<T> list) {
        this.f = list;
    }

    public void a(Parcel parcel) {
        this.f14222a = parcel.readString();
        this.f14223b = parcel.readString();
        this.f14224c = parcel.readString();
        this.d = parcel.readByte() != 0;
        this.e = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.g = parcel.readLong();
        this.h = parcel.readLong();
        this.f = parcel.createTypedArrayList(r());
        this.i = parcel.readByte() != 0;
        this.l = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
    }

    protected b(Parcel parcel) {
        a(parcel);
    }
}
