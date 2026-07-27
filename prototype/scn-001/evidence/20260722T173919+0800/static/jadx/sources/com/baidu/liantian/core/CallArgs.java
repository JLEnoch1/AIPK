package com.baidu.liantian.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class CallArgs implements Parcelable {
    public static final Parcelable.Creator<CallArgs> CREATOR = new Parcelable.Creator<CallArgs>() { // from class: com.baidu.liantian.core.CallArgs.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CallArgs createFromParcel(Parcel parcel) {
            return new CallArgs(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CallArgs[] newArray(int i) {
            return new CallArgs[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3887c;
    public Object[] d;
    public Object[] e;
    public Object f;

    public CallArgs() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3885a);
        parcel.writeInt(this.f3886b);
        parcel.writeString(this.f3887c);
        parcel.writeArray(this.e);
        parcel.writeArray(this.d);
        parcel.writeValue(this.f);
    }

    protected CallArgs(Parcel parcel) {
        this.f3885a = parcel.readInt();
        this.f3886b = parcel.readInt();
        this.f3887c = parcel.readString();
        this.e = parcel.readArray(CallArgs.class.getClassLoader());
        this.d = parcel.readArray(CallArgs.class.getClassLoader());
        this.f = parcel.readValue(CallArgs.class.getClassLoader());
    }
}
