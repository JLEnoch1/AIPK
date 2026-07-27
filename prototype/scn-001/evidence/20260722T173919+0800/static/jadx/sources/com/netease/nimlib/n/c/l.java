package com.netease.nimlib.n.c;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.netease.nimlib.n.b.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.apm.b.a {
    public static final Parcelable.Creator<l> CREATOR = new Parcelable.Creator<l>() { // from class: com.netease.nimlib.n.c.l.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i) {
            return new l[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15573a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15574b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15575c = 0;
    private long d = 0;
    private long e = 0;
    private String f = null;
    private List<m> g = null;

    public l() {
    }

    public void a(r rVar) {
        if (rVar != null) {
            this.f15573a = rVar.a();
        }
    }

    public void b(String str) {
        this.f = str;
    }

    @Override // com.netease.nimlib.apm.b.a
    public Map<String, Object> d() {
        Map<String, Object> mapD = super.d();
        mapD.put("sync_type", Integer.valueOf(this.f15573a));
        mapD.put("times", Integer.valueOf(this.f15574b));
        mapD.put("total", Integer.valueOf(this.f15575c));
        mapD.put("sync_duration", Long.valueOf(this.d));
        mapD.put("proc_duration", Long.valueOf(this.e));
        if (!TextUtils.isEmpty(this.f)) {
            mapD.put("description", this.f);
        }
        if (this.g != null) {
            ArrayList arrayList = new ArrayList();
            for (m mVar : this.g) {
                if (mVar != null) {
                    arrayList.add(mVar.a());
                }
            }
            mapD.put("items", arrayList);
        }
        return mapD;
    }

    @Override // com.netease.nimlib.apm.b.a, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f15573a;
    }

    @Override // com.netease.nimlib.apm.b.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return super.equals(obj) && this.f15573a == lVar.f15573a && this.f15574b == lVar.f15574b && this.f15575c == lVar.f15575c && this.d == lVar.d && this.e == lVar.e && Objects.equals(this.f, lVar.f) && Objects.equals(this.g, lVar.g);
    }

    public List<m> f() {
        return this.g;
    }

    @Override // com.netease.nimlib.apm.b.a
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f15573a), Integer.valueOf(this.f15574b), Integer.valueOf(this.f15575c), Long.valueOf(this.d), Long.valueOf(this.e), this.f, this.g);
    }

    public String toString() {
        return d().toString();
    }

    @Override // com.netease.nimlib.apm.b.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f15573a);
        parcel.writeInt(this.f15574b);
        parcel.writeInt(this.f15575c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
        parcel.writeString(this.f);
        parcel.writeTypedList(this.g);
    }

    public void a(m mVar) {
        if (mVar == null) {
            return;
        }
        this.f15574b++;
        List<m> list = this.g;
        if (list == null) {
            this.g = new ArrayList();
        } else if (!list.isEmpty()) {
            mVar.a(this.g.get(r0.size() - 1).c());
        }
        this.g.add(mVar);
        this.f15575c += mVar.b();
        this.d += mVar.d();
        this.e += mVar.e();
    }

    protected l(Parcel parcel) {
        a(parcel);
    }

    @Override // com.netease.nimlib.apm.b.a
    public boolean a(com.netease.nimlib.apm.b.a aVar) {
        if (aVar instanceof l) {
            return super.a(aVar) && this.f15573a == ((l) aVar).f15573a;
        }
        return false;
    }

    @Override // com.netease.nimlib.apm.b.a
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15573a = parcel.readInt();
        this.f15574b = parcel.readInt();
        this.f15575c = parcel.readInt();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        this.f = parcel.readString();
        this.g = parcel.createTypedArrayList(m.CREATOR);
    }
}
