package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.baidu.geofence.model.DistrictItem.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DistrictItem createFromParcel(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DistrictItem[] newArray(int i) {
            return new DistrictItem[0];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3814c;

    private DistrictItem(Parcel parcel) {
        this.f3812a = parcel.readString();
        this.f3813b = parcel.readString();
        this.f3814c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3812a);
        parcel.writeString(this.f3813b);
        parcel.writeString(this.f3814c);
    }
}
