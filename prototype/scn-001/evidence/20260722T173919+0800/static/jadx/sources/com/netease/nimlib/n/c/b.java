package com.netease.nimlib.n.c;

import android.os.Parcel;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends com.netease.nimlib.apm.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f15566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15568c;
    private String d;
    private boolean e;
    private long f;
    private long g;

    protected b() {
        this.f15566a = null;
        this.f15567b = null;
        this.f15568c = null;
        this.d = null;
        this.e = false;
        this.f = 0L;
        this.g = 0L;
    }

    public void a(int i) {
        this.f15566a = Integer.valueOf(i);
    }

    public void b(String str) {
        this.f15567b = str;
    }

    public void c(String str) {
        this.f15568c = str;
    }

    public void d(String str) {
        this.d = str;
    }

    @Override // com.netease.nimlib.apm.b.a, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f15567b;
    }

    @Override // com.netease.nimlib.apm.b.a
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return super.equals(obj) && Objects.equals(this.f15566a, bVar.f15566a) && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && Objects.equals(this.f15567b, bVar.f15567b) && Objects.equals(this.f15568c, bVar.f15568c) && Objects.equals(this.d, bVar.d);
    }

    public long f() {
        return this.g - this.f;
    }

    @Override // com.netease.nimlib.apm.b.a
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f15566a, this.f15567b, this.f15568c, this.d, Boolean.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g));
    }

    @Override // com.netease.nimlib.apm.b.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.f15566a);
        parcel.writeString(this.f15567b);
        parcel.writeString(this.f15568c);
        parcel.writeString(this.d);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void b(long j) {
        this.g = j;
    }

    @Override // com.netease.nimlib.apm.b.a
    public Map<String, Object> d() {
        Map<String, Object> mapD = super.d();
        mapD.put("succeed", Boolean.valueOf(this.e));
        Integer num = this.f15566a;
        if (num != null) {
            mapD.put("code", num);
        }
        String str = this.f15567b;
        if (str != null) {
            mapD.put("operation_type", str);
        }
        String str2 = this.f15568c;
        if (str2 != null) {
            mapD.put("target", str2);
        }
        String str3 = this.d;
        if (str3 != null) {
            mapD.put("description", str3);
        }
        mapD.put("duration", Long.valueOf(f()));
        return mapD;
    }

    public void a(long j) {
        this.f = j;
    }

    @Override // com.netease.nimlib.apm.b.a
    public boolean a(com.netease.nimlib.apm.b.a aVar) {
        if (!(aVar instanceof b)) {
            return false;
        }
        b bVar = (b) aVar;
        if (equals(bVar)) {
            return true;
        }
        return super.a(aVar) && Objects.equals(this.f15566a, bVar.f15566a) && this.e == bVar.e && Objects.equals(this.f15567b, bVar.f15567b) && Objects.equals(this.f15568c, bVar.f15568c) && Objects.equals(this.d, bVar.d);
    }

    protected b(Integer num, String str, String str2, String str3, long j, boolean z) {
        this.f = 0L;
        this.g = 0L;
        this.f15566a = num;
        this.f15567b = str;
        this.f15568c = str2;
        this.d = str3;
        this.e = z;
    }

    @Override // com.netease.nimlib.apm.b.a
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15566a = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.f15567b = parcel.readString();
        this.f15568c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readByte() != 0;
        this.f = parcel.readLong();
        this.g = parcel.readLong();
    }

    protected b(Parcel parcel) {
        this.f15566a = null;
        this.f15567b = null;
        this.f15568c = null;
        this.d = null;
        this.e = false;
        this.f = 0L;
        this.g = 0L;
        a(parcel);
    }
}
