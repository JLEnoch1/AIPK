package com.mob.apc.a;

import android.os.Parcel;
import com.mob.apc.APCException;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.mob.apc.a f13219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13220b;
    public long e;
    public APCException d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13221c = com.mob.apc.b.a().getPackageName();

    public e(com.mob.apc.a aVar, String str, long j) {
        this.e = -1L;
        this.f13219a = aVar;
        this.f13220b = str;
        this.e = j;
    }

    public void a(Parcel parcel, int i) {
        parcel.writeLong(this.e);
        if (this.f13219a != null) {
            parcel.writeInt(1);
            this.f13219a.a(parcel, i);
        }
        if (this.f13220b != null) {
            parcel.writeInt(2);
            parcel.writeString(this.f13220b);
        }
        this.f13221c = com.mob.apc.b.a().getPackageName();
        parcel.writeInt(3);
        parcel.writeString(this.f13221c);
    }

    public String toString() {
        return "InnerMessage{apcMessage=" + this.f13219a + ", businessID='" + this.f13220b + "', pkg='" + this.f13221c + "'}";
    }

    public static e a(Parcel parcel) {
        e eVar = new e(null, null, parcel.readLong());
        int i = parcel.readInt();
        if (i == 1) {
            eVar.f13219a = new com.mob.apc.a().a(parcel);
            i = parcel.readInt();
        }
        if (i == 2) {
            eVar.f13220b = parcel.readString();
            i = parcel.readInt();
        }
        if (i == 3) {
            eVar.f13221c = parcel.readString();
        }
        return eVar;
    }
}
