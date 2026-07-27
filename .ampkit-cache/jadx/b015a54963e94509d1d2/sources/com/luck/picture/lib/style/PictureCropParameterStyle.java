package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes4.dex */
public class PictureCropParameterStyle implements Parcelable {
    public static final Parcelable.Creator<PictureCropParameterStyle> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColorInt
    public int f13123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColorInt
    public int f13124c;

    @ColorInt
    public int d;

    @ColorInt
    public int e;

    class a implements Parcelable.Creator<PictureCropParameterStyle> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureCropParameterStyle createFromParcel(Parcel parcel) {
            return new PictureCropParameterStyle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureCropParameterStyle[] newArray(int i) {
            return new PictureCropParameterStyle[i];
        }
    }

    public PictureCropParameterStyle() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f13122a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f13123b);
        parcel.writeInt(this.f13124c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
    }

    protected PictureCropParameterStyle(Parcel parcel) {
        this.f13122a = parcel.readByte() != 0;
        this.f13123b = parcel.readInt();
        this.f13124c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
    }
}
