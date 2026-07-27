package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Map;
import java.util.Objects;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.apm.b.b<com.netease.nimlib.apm.b.c> {
    public static final Parcelable.Creator<g> CREATOR = new Parcelable.Creator<g>() { // from class: com.netease.nimlib.n.e.g.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i) {
            return new g[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15607c;
    private long d;
    private long e;
    private long f;
    private long g;
    private String h;
    private String i;
    private String j;
    private int k;
    private long l;
    private String m;
    private int n;
    private String o;

    public g() {
    }

    public static g s() {
        g gVar = new g();
        gVar.q();
        return gVar;
    }

    public String A() {
        return e();
    }

    public String B() {
        return this.h;
    }

    public String C() {
        return this.i;
    }

    public String D() {
        return this.j;
    }

    public int E() {
        return this.k;
    }

    public long F() {
        return this.l;
    }

    public String G() {
        return this.m;
    }

    public int H() {
        return this.n;
    }

    public String I() {
        return this.o;
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        if (t() != null) {
            map.put("msgId", t());
        }
        if (u() != null) {
            map.put("clientId", u());
        }
        map.put("apiCallingTime", Long.valueOf(v()));
        map.put("attachUploadDuration", Long.valueOf(w()));
        map.put(RemoteMessageConst.SEND_TIME, Long.valueOf(x()));
        map.put("apiCallbackTime", Long.valueOf(z()));
        map.put("msgTime", Long.valueOf(y()));
        if (A() != null) {
            map.put("fromAccid", A());
        }
        if (B() != null) {
            map.put("toAccid", B());
        }
        if (C() != null) {
            map.put("deviceId", C());
        }
        if (D() != null) {
            map.put("eid", D());
        }
        map.put("type", Integer.valueOf(E()));
        if (F() > 0) {
            map.put("roomId", Long.valueOf(F()));
        }
        if (G() != null) {
            map.put(AgooConstants.MESSAGE_BODY_GROUP, G());
        }
        map.put("rt", Long.valueOf(h()));
        map.put("result", Integer.valueOf(H()));
        if (I() != null) {
            map.put("failReason", I());
        }
        if (k() != null) {
            map.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, Integer.valueOf(k().a()));
        }
        if (l() != null) {
            map.put("net_connect", l());
        }
        return map;
    }

    public void b(int i) {
        this.k = i;
    }

    public void c(long j) {
        this.f15607c = j;
        a(j);
    }

    public void d(String str) {
        this.f15605a = str;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f15606b = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g) || !super.equals(obj)) {
            return false;
        }
        g gVar = (g) obj;
        return this.k == gVar.k && this.l == gVar.l && this.n == gVar.n && Objects.equals(this.f15605a, gVar.f15605a) && Objects.equals(this.f15606b, gVar.f15606b) && Objects.equals(Long.valueOf(this.f15607c), Long.valueOf(gVar.f15607c)) && Objects.equals(Long.valueOf(this.d), Long.valueOf(gVar.d)) && Objects.equals(Long.valueOf(this.e), Long.valueOf(gVar.e)) && Objects.equals(Long.valueOf(this.f), Long.valueOf(gVar.f)) && Objects.equals(Long.valueOf(this.g), Long.valueOf(gVar.g)) && Objects.equals(this.h, gVar.h) && Objects.equals(this.i, gVar.i) && Objects.equals(this.j, gVar.j) && Objects.equals(this.m, gVar.m) && Objects.equals(this.o, gVar.o);
    }

    public void f(long j) {
        this.f = j;
    }

    public void g(long j) {
        this.g = j;
    }

    public void h(String str) {
        this.i = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f15605a, this.f15606b, Long.valueOf(this.f15607c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, this.i, this.j, Integer.valueOf(this.k), Long.valueOf(this.l), this.m, Integer.valueOf(this.n), this.o);
    }

    public void i(String str) {
        this.j = str;
    }

    public void j(String str) {
        this.m = str;
    }

    public void k(String str) {
        this.o = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "msgSend";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.apm.b.c> r() {
        return com.netease.nimlib.apm.b.c.CREATOR;
    }

    public String t() {
        return this.f15605a;
    }

    public String u() {
        return this.f15606b;
    }

    public long v() {
        return this.f15607c;
    }

    public long w() {
        return this.d;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f15605a);
        parcel.writeString(this.f15606b);
        parcel.writeLong(this.f15607c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeLong(this.l);
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeString(this.o);
    }

    public long x() {
        return this.e;
    }

    public long y() {
        return this.f;
    }

    public long z() {
        return this.g;
    }

    protected g(Parcel parcel) {
        super(parcel);
        this.f15605a = parcel.readString();
        this.f15606b = parcel.readString();
        this.f15607c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readInt();
        this.l = parcel.readLong();
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.o = parcel.readString();
    }

    public void d(long j) {
        this.d = j;
    }

    public void e(long j) {
        this.e = j;
    }

    public void f(String str) {
        a(str);
    }

    public void g(String str) {
        this.h = str;
    }

    public void h(long j) {
        this.l = j;
    }

    public void c(int i) {
        this.n = i;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15605a = parcel.readString();
        this.f15606b = parcel.readString();
        this.f15607c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readInt();
        this.l = parcel.readLong();
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.o = parcel.readString();
    }
}
