package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.AnimRes;
import com.luck.picture.lib.R;

/* JADX INFO: loaded from: classes4.dex */
public class PictureWindowAnimationStyle implements Parcelable {
    public static final Parcelable.Creator<PictureWindowAnimationStyle> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @AnimRes
    public int f13125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @AnimRes
    public int f13126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @AnimRes
    public int f13127c;

    @AnimRes
    public int d;

    @AnimRes
    public int e;

    @AnimRes
    public int f;

    class a implements Parcelable.Creator<PictureWindowAnimationStyle> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureWindowAnimationStyle createFromParcel(Parcel parcel) {
            return new PictureWindowAnimationStyle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureWindowAnimationStyle[] newArray(int i) {
            return new PictureWindowAnimationStyle[i];
        }
    }

    public PictureWindowAnimationStyle() {
    }

    public static PictureWindowAnimationStyle a() {
        return new PictureWindowAnimationStyle(R.anim.picture_anim_enter, R.anim.picture_anim_exit);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f13125a);
        parcel.writeInt(this.f13126b);
        parcel.writeInt(this.f13127c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
    }

    public PictureWindowAnimationStyle(@AnimRes int i, @AnimRes int i2) {
        this.f13125a = i;
        this.f13126b = i2;
        this.f13127c = i;
        this.d = i2;
        this.e = i;
        this.f = i2;
    }

    protected PictureWindowAnimationStyle(Parcel parcel) {
        this.f13125a = parcel.readInt();
        this.f13126b = parcel.readInt();
        this.f13127c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }
}
