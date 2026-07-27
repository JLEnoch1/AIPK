package com.ss.android.socialbase.downloader.ae;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class up implements Parcelable, Comparable {
    public static final Parcelable.Creator<up> CREATOR = new Parcelable.Creator<up>() { // from class: com.ss.android.socialbase.downloader.ae.up.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public up createFromParcel(Parcel parcel) {
            return new up(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public up[] newArray(int i) {
            return new up[i];
        }
    };
    private final String j;
    private final String xt;

    public up(String str, String str2) {
        this.j = str;
        this.xt = str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof up)) {
            return 1;
        }
        up upVar = (up) obj;
        if (TextUtils.equals(this.j, upVar.j())) {
            return 0;
        }
        String str = this.j;
        if (str == null) {
            return -1;
        }
        int iCompareTo = str.compareTo(upVar.j());
        if (iCompareTo > 0) {
            return 1;
        }
        return iCompareTo < 0 ? -1 : 0;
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
            up upVar = (up) obj;
            if (TextUtils.equals(this.j, upVar.j) && TextUtils.equals(this.xt, upVar.xt)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.j;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.xt;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String j() {
        return this.j;
    }

    public String toString() {
        return "HttpHeader{name='" + this.j + "', value='" + this.xt + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.j);
        parcel.writeString(this.xt);
    }

    public String xt() {
        return this.xt;
    }

    protected up(Parcel parcel) {
        this.j = parcel.readString();
        this.xt = parcel.readString();
    }
}
