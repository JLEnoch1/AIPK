package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.baidu.mapapi.SDKInitializer;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.apm.b.b<com.netease.nimlib.apm.b.c> {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.netease.nimlib.n.e.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15591c;
    private int d;
    private String e;
    private Integer f;

    public a() {
    }

    public void a(com.netease.nimlib.n.b.h hVar) {
        super.a(hVar.a());
    }

    public void b(int i) {
        this.d = i;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void c(String str) {
        super.c(str);
    }

    public void d(String str) {
        this.f15589a = str;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f15590b = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a) || !super.equals(obj)) {
            return false;
        }
        a aVar = (a) obj;
        return this.d == aVar.d && Objects.equals(this.f15589a, aVar.f15589a) && Objects.equals(this.f15590b, aVar.f15590b) && Objects.equals(this.f15591c, aVar.f15591c) && Objects.equals(this.e, aVar.e) && Objects.equals(this.f, aVar.f);
    }

    public void f(String str) {
        this.f15591c = str;
    }

    public void g(String str) {
        this.e = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f15589a, this.f15590b, this.f15591c, Integer.valueOf(this.d), this.e, this.f);
    }

    @Override // com.netease.nimlib.apm.b.b
    public long o() {
        return -20000L;
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "nim_api_trace";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.apm.b.c> r() {
        return com.netease.nimlib.apm.b.c.CREATOR;
    }

    public String s() {
        return this.f15589a;
    }

    public String t() {
        return this.f15590b;
    }

    public String u() {
        return this.f15591c;
    }

    public int v() {
        return this.d;
    }

    public String w() {
        return this.e;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f15589a);
        parcel.writeString(this.f15590b);
        parcel.writeString(this.f15591c);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
        parcel.writeValue(this.f);
    }

    public Integer x() {
        return this.f;
    }

    protected a(Parcel parcel) {
        super(parcel);
        this.f15589a = parcel.readString();
        this.f15590b = parcel.readString();
        this.f15591c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readString();
        this.f = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }

    public void a(com.netease.nimlib.n.b.a aVar) {
        if (aVar == null) {
            com.netease.nimlib.log.b.H("EMApiTraceAction is null");
        } else {
            c(String.valueOf(aVar.a()));
        }
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        if (g() != null) {
            map.put(com.umeng.ccg.a.z, g());
        }
        map.put(com.umeng.analytics.pro.f.p, Long.valueOf(c()));
        map.put("duration", Long.valueOf(h()));
        if (j() != null) {
            map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, j());
        }
        map.put("class_name", s());
        map.put("api_name", t());
        if (!TextUtils.isEmpty(u())) {
            map.put("error_msg", u());
        }
        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(v()));
        map.put("active_id", w());
        if (x() != null) {
            map.put("lag", x());
        }
        return map;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15589a = parcel.readString();
        this.f15590b = parcel.readString();
        this.f15591c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readString();
        this.f = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }
}
