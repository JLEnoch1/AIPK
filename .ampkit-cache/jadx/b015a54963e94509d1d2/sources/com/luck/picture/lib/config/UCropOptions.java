package com.luck.picture.lib.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.yalantis.ucrop.UCrop;

/* JADX INFO: loaded from: classes4.dex */
public class UCropOptions extends UCrop.Options implements Parcelable {
    public static final Parcelable.Creator<UCropOptions> CREATOR = new a();

    class a implements Parcelable.Creator<UCropOptions> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UCropOptions createFromParcel(Parcel parcel) {
            return new UCropOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UCropOptions[] newArray(int i) {
            return new UCropOptions[i];
        }
    }

    public UCropOptions() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    protected UCropOptions(Parcel parcel) {
    }
}
