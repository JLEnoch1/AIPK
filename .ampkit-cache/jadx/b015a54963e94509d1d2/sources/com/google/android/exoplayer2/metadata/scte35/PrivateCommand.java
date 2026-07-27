package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cq2;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f9617c;

    class a implements Parcelable.Creator<PrivateCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i) {
            return new PrivateCommand[i];
        }
    }

    /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static PrivateCommand a(cq2 cq2Var, int i, long j) {
        long jH = cq2Var.H();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        cq2Var.j(bArr, 0, i2);
        return new PrivateCommand(jH, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9615a);
        parcel.writeLong(this.f9616b);
        parcel.writeByteArray(this.f9617c);
    }

    private PrivateCommand(long j, byte[] bArr, long j2) {
        this.f9615a = j2;
        this.f9616b = j;
        this.f9617c = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f9615a = parcel.readLong();
        this.f9616b = parcel.readLong();
        this.f9617c = (byte[]) p54.j(parcel.createByteArray());
    }
}
