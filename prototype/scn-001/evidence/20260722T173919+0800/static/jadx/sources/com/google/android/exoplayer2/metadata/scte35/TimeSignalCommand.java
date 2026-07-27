package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cq2;
import defpackage.wx3;

/* JADX INFO: loaded from: classes3.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9631b;

    class a implements Parcelable.Creator<TimeSignalCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i) {
            return new TimeSignalCommand[i];
        }
    }

    /* synthetic */ TimeSignalCommand(long j, long j2, a aVar) {
        this(j, j2);
    }

    static TimeSignalCommand a(cq2 cq2Var, long j, wx3 wx3Var) {
        long jB = b(cq2Var, j);
        return new TimeSignalCommand(jB, wx3Var.b(jB));
    }

    static long b(cq2 cq2Var, long j) {
        long jF = cq2Var.F();
        if ((128 & jF) != 0) {
            return 8589934591L & ((((jF & 1) << 32) | cq2Var.H()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9630a);
        parcel.writeLong(this.f9631b);
    }

    private TimeSignalCommand(long j, long j2) {
        this.f9630a = j;
        this.f9631b = j2;
    }
}
