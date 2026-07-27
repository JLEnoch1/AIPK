package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.netease.nimlib.n.b.q;
import com.netease.nimlib.n.c.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.apm.b.b<l> {
    public static final Parcelable.Creator<j> CREATOR = new Parcelable.Creator<j>() { // from class: com.netease.nimlib.n.e.j.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j[] newArray(int i) {
            return new j[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15615b = null;

    public j() {
    }

    public void a(q qVar) {
        if (qVar == null) {
            com.netease.nimlib.log.b.H("EMSyncAction is null");
        } else {
            c(String.valueOf(qVar.a()));
        }
    }

    public void c(long j) {
        a(j);
    }

    public void d(long j) {
        b(j);
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(long j) {
        this.f15614a = j;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j) || !super.equals(obj)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f15614a == jVar.f15614a && Objects.equals(this.f15615b, jVar.f15615b);
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Long.valueOf(this.f15614a), this.f15615b);
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "nim_sdk_sync";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<l> r() {
        return l.CREATOR;
    }

    public long s() {
        return c();
    }

    public long t() {
        return d();
    }

    public long u() {
        return this.f15614a - c();
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.f15614a);
        parcel.writeString(this.f15615b);
    }

    @Override // com.netease.nimlib.apm.b.b
    public void c(String str) {
        super.c(str);
    }

    public void d(String str) {
        this.f15615b = str;
    }

    protected j(Parcel parcel) {
        a(parcel);
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        if (g() != null) {
            map.put(com.umeng.ccg.a.z, g());
        }
        map.put("sync_begin_time", Long.valueOf(c()));
        map.put("sync_end_time", Long.valueOf(d()));
        map.put("sync_duration", Long.valueOf(h()));
        map.put("overall_duration", Long.valueOf(u()));
        if (!TextUtils.isEmpty(this.f15615b)) {
            map.put("description", this.f15615b);
        }
        List<l> listM = m();
        if (listM != null) {
            ArrayList arrayList = new ArrayList();
            for (l lVar : listM) {
                if (lVar != null) {
                    arrayList.add(lVar.d());
                }
            }
            map.put("extension", arrayList);
        }
        return map;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15614a = parcel.readLong();
        this.f15615b = parcel.readString();
    }
}
