package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.baidu.location.LocationConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.apm.b.b<com.netease.nimlib.n.c.j> {
    public static final Parcelable.Creator<i> CREATOR = new Parcelable.Creator<i>() { // from class: com.netease.nimlib.n.e.i.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int i) {
            return new i[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f15611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f15612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f15613c;
    long d;
    long e;

    public i() {
    }

    public static i s() {
        i iVar = new i();
        iVar.q();
        return iVar;
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        Object objD = com.netease.nimlib.biz.i.a().d();
        if (g() != null) {
            map.put(com.umeng.ccg.a.z, g());
        }
        if (objD != null) {
            map.put("trace_id", objD);
        }
        map.put(com.umeng.analytics.pro.f.p, Long.valueOf(c()));
        map.put("duration", Long.valueOf(h()));
        if (j() != null) {
            map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, j());
        }
        map.put("operation_type", Integer.valueOf(t()));
        map.put("remote_addr", d(""));
        map.put("offset", Long.valueOf(u()));
        map.put("full_size", Long.valueOf(v()));
        map.put("transferred_size", Long.valueOf(w()));
        if (k() != null) {
            map.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, Integer.valueOf(k().a()));
        }
        if (l() != null) {
            map.put("net_connect", l());
        }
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

    public void b(int i) {
        this.f15611a = i;
    }

    public void c(long j) {
        this.f15613c = j;
    }

    public String d(String str) {
        String str2 = this.f15612b;
        return str2 == null ? str : str2;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f15612b = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i) || !super.equals(obj)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f15611a == iVar.f15611a && Objects.equals(this.f15612b, iVar.f15612b) && this.f15613c == iVar.f15613c && this.d == iVar.d && this.e == iVar.e;
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f15611a), this.f15612b, Long.valueOf(this.f15613c), Long.valueOf(this.d), Long.valueOf(this.e));
    }

    @Override // com.netease.nimlib.apm.b.b
    public Integer j() {
        Integer numJ = super.j();
        return numJ == null ? Integer.valueOf(com.netease.nimlib.n.b.h.kUnknown.a()) : numJ;
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "nim_sdk_resources";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.n.c.j> r() {
        return com.netease.nimlib.n.c.j.CREATOR;
    }

    public int t() {
        return this.f15611a;
    }

    public long u() {
        return this.f15613c;
    }

    public long v() {
        return this.d;
    }

    public long w() {
        return this.e;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f15611a);
        parcel.writeString(this.f15612b);
        parcel.writeLong(this.f15613c);
        parcel.writeLong(this.d);
    }

    protected i(Parcel parcel) {
        super(parcel);
        this.f15611a = parcel.readInt();
        this.f15612b = parcel.readString();
        this.f15613c = parcel.readLong();
        this.d = parcel.readLong();
    }

    public void d(long j) {
        this.d = j;
    }

    public void e(long j) {
        this.e = j;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15611a = parcel.readInt();
        this.f15612b = parcel.readString();
        this.f15613c = parcel.readLong();
        this.d = parcel.readLong();
    }
}
