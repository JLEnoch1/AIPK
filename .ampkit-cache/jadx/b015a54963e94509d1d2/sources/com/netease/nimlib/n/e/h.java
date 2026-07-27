package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.apm.b.b<com.netease.nimlib.n.c.j> {
    public static final Parcelable.Creator<h> CREATOR = new Parcelable.Creator<h>() { // from class: com.netease.nimlib.n.e.h.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i) {
            return new h[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15610c;

    public h() {
        this.f15608a = 0L;
        this.f15609b = 0L;
        this.f15610c = 0L;
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        Object objD = com.netease.nimlib.biz.i.a().d();
        if (e() != null) {
            map.put("user_id", e());
        }
        if (g() != null) {
            map.put(com.umeng.ccg.a.z, g());
        }
        if (objD != null) {
            map.put("trace_id", objD);
        }
        map.put(com.umeng.analytics.pro.f.p, Long.valueOf(c()));
        map.put("duration", Long.valueOf(h()));
        map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, j());
        List<com.netease.nimlib.n.c.j> listM = m();
        if (listM != null) {
            ArrayList arrayList = new ArrayList();
            for (com.netease.nimlib.n.c.j jVar : listM) {
                if (jVar != null) {
                    arrayList.add(jVar.d());
                }
            }
            map.put("extension", arrayList);
        }
        return map;
    }

    public void c(long j) {
        this.f15609b = j;
    }

    public void d(long j) {
        this.f15610c = j;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f15608a == hVar.f15608a && this.f15609b == hVar.f15609b && this.f15610c == hVar.f15610c;
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Long.valueOf(this.f15608a), Long.valueOf(this.f15609b), Long.valueOf(this.f15610c));
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "nos";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.n.c.j> r() {
        return com.netease.nimlib.n.c.j.CREATOR;
    }

    public long s() {
        return this.f15609b;
    }

    public long t() {
        return this.f15610c;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.f15608a);
        parcel.writeLong(this.f15609b);
        parcel.writeLong(this.f15610c);
    }

    protected h(Parcel parcel) {
        super(parcel);
        this.f15608a = 0L;
        this.f15609b = 0L;
        this.f15610c = 0L;
        this.f15608a = parcel.readLong();
        this.f15609b = parcel.readLong();
        this.f15610c = parcel.readLong();
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15608a = parcel.readLong();
        this.f15609b = parcel.readLong();
        this.f15610c = parcel.readLong();
    }
}
