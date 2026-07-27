package com.mob.apc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public Object d;
    public Bundle e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13199a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13200b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13201c = -1;
    public int f = -1;

    public void a(Parcel parcel, int i) {
        parcel.writeInt(this.f13199a);
        parcel.writeInt(this.f13200b);
        parcel.writeInt(this.f13201c);
        Object obj = this.d;
        if (obj != null) {
            if (obj instanceof Serializable) {
                parcel.writeInt(2);
                parcel.writeSerializable((Serializable) this.d);
            } else if (obj instanceof Parcelable) {
                parcel.writeInt(3);
                parcel.writeParcelable((Parcelable) this.d, i);
            }
        }
        if (this.e == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeBundle(this.e);
        }
    }

    public String toString() {
        return "APCMessage{what=" + this.f13199a + ", arg1=" + this.f13200b + ", arg2=" + this.f13201c + ", obj=" + this.d + ", data=" + this.e + '}';
    }

    public a a(Parcel parcel) {
        this.f13199a = parcel.readInt();
        this.f13200b = parcel.readInt();
        this.f13201c = parcel.readInt();
        int i = parcel.readInt();
        if (i == 2) {
            this.d = parcel.readSerializable();
            i = parcel.readInt();
        } else if (i == 3) {
            this.d = parcel.readParcelable(getClass().getClassLoader());
            i = parcel.readInt();
        }
        if (i == 1) {
            this.e = parcel.readBundle();
        }
        return this;
    }
}
