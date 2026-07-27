package com.ss.android.downloadlib.j.j;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class xt implements Parcelable {
    public static final Parcelable.Creator<xt> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17784c;
    public int d;
    public String e;
    public String f;

    static class a implements Parcelable.Creator<xt> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public xt createFromParcel(Parcel parcel) {
            return new xt(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public xt[] newArray(int i) {
            return new xt[i];
        }
    }

    public xt() {
        this.f17784c = "";
        this.e = "";
        this.f = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            xt xtVar = (xt) obj;
            if (this.f17782a == xtVar.f17782a && this.f17783b == xtVar.f17783b) {
                String str = this.f17784c;
                if (str != null) {
                    return str.equals(xtVar.f17784c);
                }
                if (xtVar.f17784c == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.f17782a * 31) + this.f17783b) * 31;
        String str = this.f17784c;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f17782a);
        parcel.writeInt(this.f17783b);
        parcel.writeString(this.f17784c);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.d);
    }

    protected xt(Parcel parcel) {
        this.f17784c = "";
        this.e = "";
        this.f = "";
        this.f17782a = parcel.readInt();
        this.f17783b = parcel.readInt();
        this.f17784c = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.d = parcel.readInt();
    }
}
