package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.session.ac;
import java.util.Map;
import java.util.Objects;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.apm.b.b<com.netease.nimlib.apm.b.c> {
    public static final Parcelable.Creator<f> CREATOR = new Parcelable.Creator<f>() { // from class: com.netease.nimlib.n.e.f.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i) {
            return new f[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15604c;
    private long d;
    private long e;
    private long f;
    private int g;
    private long h;
    private String i;
    private String j;
    private String k;
    private String l;
    private int m;
    private long n;
    private String o;
    private int p;
    private String q;
    private boolean r;
    private long s;
    private long t;
    private long u;

    public f() {
    }

    public String A() {
        return this.j;
    }

    public String B() {
        return this.k;
    }

    public String C() {
        return this.l;
    }

    public int D() {
        return this.m;
    }

    public long E() {
        return this.n;
    }

    public String F() {
        return this.o;
    }

    public int G() {
        return this.p;
    }

    public String H() {
        return this.q;
    }

    public boolean I() {
        return this.r;
    }

    public long J() {
        return w() - this.f;
    }

    public boolean K() {
        if (com.netease.nimlib.abtest.b.a()) {
            return u() - this.f <= com.netease.nimlib.abtest.b.b();
        }
        return true;
    }

    public JSONObject L() {
        JSONObject jSONObject = new JSONObject();
        try {
            long j = this.s;
            if (j > 0) {
                jSONObject.put("reference_delay", j);
            }
            long j2 = this.t;
            if (j2 > 0) {
                jSONObject.put("last_fg_switch_time", j2);
            }
            long j3 = this.u;
            if (j3 > 0) {
                jSONObject.put("last_bg_switch_time", j3);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgReceiveEventModel", "getContext error", th);
        }
        return jSONObject;
    }

    public void a(ac acVar) {
        if (acVar == null) {
            return;
        }
        long jA = acVar.a();
        if (jA > 0) {
            c(jA);
        }
        long jC = acVar.c();
        if (jC > 0) {
            d(jC);
        }
        long jB = acVar.b();
        if (jB > 0) {
            e(jB);
        }
    }

    public void b(int i) {
        this.g = i;
    }

    public void c(long j) {
        this.f15604c = j;
    }

    public void d(String str) {
        this.f15602a = str;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f15603b = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f) || !super.equals(obj)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f == fVar.f && this.g == fVar.g && this.h == fVar.h && this.m == fVar.m && this.n == fVar.n && this.p == fVar.p && Objects.equals(this.f15602a, fVar.f15602a) && Objects.equals(this.f15603b, fVar.f15603b) && Objects.equals(Long.valueOf(this.f15604c), Long.valueOf(fVar.f15604c)) && Objects.equals(Long.valueOf(this.d), Long.valueOf(fVar.d)) && Objects.equals(Long.valueOf(this.e), Long.valueOf(fVar.e)) && Objects.equals(this.i, fVar.i) && Objects.equals(this.j, fVar.j) && Objects.equals(this.k, fVar.k) && Objects.equals(this.l, fVar.l) && Objects.equals(this.o, fVar.o) && Objects.equals(this.q, fVar.q) && this.r == fVar.r && this.s == fVar.s && this.t == fVar.t && this.u == fVar.u;
    }

    public void f(long j) {
        a(j);
    }

    public void g(long j) {
        this.f = j;
    }

    public void h(long j) {
        b(j);
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f15602a, this.f15603b, Long.valueOf(this.f15604c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Integer.valueOf(this.g), Long.valueOf(this.h), this.i, this.j, this.k, this.l, Integer.valueOf(this.m), Long.valueOf(this.n), this.o, Integer.valueOf(this.p), this.q, Boolean.valueOf(this.r), Long.valueOf(this.s), Long.valueOf(this.t), Long.valueOf(this.u));
    }

    public void i(long j) {
        this.h = j;
    }

    public void j(long j) {
        this.n = j;
    }

    public void k(String str) {
        this.q = str;
    }

    public void l(long j) {
        this.t = j;
    }

    public void m(long j) {
        this.u = j;
    }

    @Override // com.netease.nimlib.apm.b.b
    public long o() {
        return -10000L;
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "msgReceive";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.apm.b.c> r() {
        return com.netease.nimlib.apm.b.c.CREATOR;
    }

    public String s() {
        return this.f15602a;
    }

    public String t() {
        return this.f15603b;
    }

    public long u() {
        return c();
    }

    public long v() {
        return this.f;
    }

    public long w() {
        return d();
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f15602a);
        parcel.writeString(this.f15603b);
        parcel.writeLong(this.f15604c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeInt(this.g);
        parcel.writeLong(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m);
        parcel.writeLong(this.n);
        parcel.writeString(this.o);
        parcel.writeInt(this.p);
        parcel.writeString(this.q);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.s);
        parcel.writeLong(this.t);
        parcel.writeLong(this.u);
    }

    public int x() {
        return this.g;
    }

    public long y() {
        return this.h;
    }

    public String z() {
        return this.i;
    }

    protected f(Parcel parcel) {
        super(parcel);
        this.f15602a = parcel.readString();
        this.f15603b = parcel.readString();
        this.f15604c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readInt();
        this.h = parcel.readLong();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readInt();
        this.n = parcel.readLong();
        this.o = parcel.readString();
        this.p = parcel.readInt();
        this.q = parcel.readString();
        this.r = parcel.readByte() != 0;
        this.s = parcel.readLong();
        this.t = parcel.readLong();
        this.u = parcel.readLong();
    }

    public void c(int i) {
        this.m = i;
    }

    public void d(long j) {
        this.d = j;
    }

    public void e(long j) {
        this.e = j;
    }

    public void f(String str) {
        this.i = str;
    }

    public void g(String str) {
        this.j = str;
    }

    public void h(String str) {
        this.k = str;
    }

    public void i(String str) {
        this.l = str;
    }

    public void j(String str) {
        this.o = str;
    }

    public void k(long j) {
        this.s = j;
    }

    public void d(int i) {
        this.p = i;
    }

    public void d(boolean z) {
        this.r = z;
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        if (s() != null) {
            map.put("msgId", s());
        }
        if (t() != null) {
            map.put("clientId", t());
        }
        long j = this.f15604c;
        if (j > 0) {
            map.put("apiCallingTime", Long.valueOf(j));
            map.put("attachUploadDuration", Long.valueOf(this.d));
            map.put(RemoteMessageConst.SEND_TIME, Long.valueOf(this.e));
        }
        map.put("serverTime", Long.valueOf(v()));
        map.put("receiveTime", Long.valueOf(u()));
        map.put("callbackTime", Long.valueOf(w()));
        map.put("queueSize", Integer.valueOf(x()));
        map.put("preHandleTime", Long.valueOf(y()));
        if (z() != null) {
            map.put("fromAccid", z());
        }
        if (A() != null) {
            map.put("toAccid", A());
        }
        if (B() != null) {
            map.put("deviceId", B());
        }
        if (C() != null) {
            map.put("eid", C());
        }
        map.put("type", Integer.valueOf(D()));
        if (E() > 0) {
            map.put("roomId", Long.valueOf(E()));
        }
        if (F() != null) {
            map.put(AgooConstants.MESSAGE_BODY_GROUP, F());
        }
        map.put("rt", Long.valueOf(J()));
        map.put("result", Integer.valueOf(G()));
        if (H() != null) {
            map.put("failReason", H());
        }
        map.put("is_ignored", Boolean.valueOf(I()));
        if (com.netease.nimlib.abtest.b.a()) {
            map.put("is_dt_reliable", Integer.valueOf(K() ? 1 : 0));
            map.put(com.umeng.analytics.pro.f.X, L().toString());
        }
        return map;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15602a = parcel.readString();
        this.f15603b = parcel.readString();
        this.f15604c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readInt();
        this.h = parcel.readLong();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readInt();
        this.n = parcel.readLong();
        this.o = parcel.readString();
        this.p = parcel.readInt();
        this.q = parcel.readString();
        this.r = parcel.readByte() != 0;
        this.s = parcel.readLong();
        this.t = parcel.readLong();
        this.u = parcel.readLong();
    }
}
