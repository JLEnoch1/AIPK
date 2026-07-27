package com.netease.nimlib.apm.b;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.netease.nimlib.network.f;
import com.netease.nimlib.o.p;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Parcelable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f14219a = d.STAT_NET_TYPE_UNKNOWN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f14220b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14221c = null;

    protected a() {
    }

    public void a() {
        Context contextB = com.netease.nimlib.c.b();
        this.f14219a = d.b(p.j(contextB));
        this.f14220b = Boolean.valueOf(f.a(contextB));
    }

    public d b() {
        return this.f14219a;
    }

    public Boolean c() {
        return this.f14220b;
    }

    public Map<String, Object> d() {
        HashMap map = new HashMap();
        d dVar = this.f14219a;
        if (dVar != null) {
            map.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, Integer.valueOf(dVar.a()));
        }
        Boolean bool = this.f14220b;
        if (bool != null) {
            map.put("net_connect", bool);
        }
        String str = this.f14221c;
        if (str != null) {
            map.put("detect_task_id", str);
        }
        return map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f14219a, aVar.f14219a) && Objects.equals(this.f14220b, aVar.f14220b) && Objects.equals(this.f14221c, aVar.f14221c);
    }

    public int hashCode() {
        return Objects.hash(this.f14219a, this.f14220b, this.f14221c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        d dVar = this.f14219a;
        if (dVar == null) {
            dVar = d.STAT_NET_TYPE_UNKNOWN;
        }
        parcel.writeInt(dVar.a());
        parcel.writeByte(Boolean.TRUE.equals(this.f14220b) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f14221c);
    }

    public void a(String str) {
        this.f14221c = str;
    }

    public boolean a(a aVar) {
        if (aVar == null) {
            return false;
        }
        if (equals(aVar)) {
            return true;
        }
        return Objects.equals(this.f14219a, aVar.f14219a) && Objects.equals(this.f14220b, aVar.f14220b) && Objects.equals(this.f14221c, aVar.f14221c);
    }

    public void a(Parcel parcel) {
        this.f14219a = d.a(parcel.readInt());
        this.f14220b = Boolean.valueOf(parcel.readByte() > 0);
        this.f14221c = parcel.readString();
    }
}
