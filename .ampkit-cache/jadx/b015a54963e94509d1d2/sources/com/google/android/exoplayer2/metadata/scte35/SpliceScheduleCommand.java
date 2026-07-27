package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cq2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f9624a;

    class a implements Parcelable.Creator<SpliceScheduleCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9626b;

        /* synthetic */ b(int i, long j, a aVar) {
            this(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f9625a);
            parcel.writeLong(this.f9626b);
        }

        private b(int i, long j) {
            this.f9625a = i;
            this.f9626b = j;
        }
    }

    /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static SpliceScheduleCommand a(cq2 cq2Var) {
        int iF = cq2Var.F();
        ArrayList arrayList = new ArrayList(iF);
        for (int i = 0; i < iF; i++) {
            arrayList.add(c.e(cq2Var));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f9624a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f9624a.get(i2).f(parcel);
        }
    }

    private SpliceScheduleCommand(List<c> list) {
        this.f9624a = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(c.d(parcel));
        }
        this.f9624a = Collections.unmodifiableList(arrayList);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f9628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f9629c;
        public final boolean d;
        public final long e;
        public final List<b> f;
        public final boolean g;
        public final long h;
        public final int i;
        public final int j;
        public final int k;

        private c(long j, boolean z, boolean z2, boolean z3, List<b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f9627a = j;
            this.f9628b = z;
            this.f9629c = z2;
            this.d = z3;
            this.f = Collections.unmodifiableList(list);
            this.e = j2;
            this.g = z4;
            this.h = j3;
            this.i = i;
            this.j = i2;
            this.k = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(cq2 cq2Var) {
            ArrayList arrayList;
            boolean z;
            long j;
            boolean z2;
            long j2;
            int i;
            int i2;
            int iF;
            boolean z3;
            boolean z4;
            long jH;
            long jH2 = cq2Var.H();
            boolean z5 = (cq2Var.F() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z5) {
                arrayList = arrayList2;
                z = false;
                j = -9223372036854775807L;
                z2 = false;
                j2 = -9223372036854775807L;
                i = 0;
                i2 = 0;
                iF = 0;
                z3 = false;
            } else {
                int iF2 = cq2Var.F();
                boolean z6 = (iF2 & 128) != 0;
                boolean z7 = (iF2 & 64) != 0;
                boolean z8 = (iF2 & 32) != 0;
                long jH3 = z7 ? cq2Var.H() : -9223372036854775807L;
                if (!z7) {
                    int iF3 = cq2Var.F();
                    ArrayList arrayList3 = new ArrayList(iF3);
                    for (int i3 = 0; i3 < iF3; i3++) {
                        arrayList3.add(new b(cq2Var.F(), cq2Var.H(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long jF = cq2Var.F();
                    boolean z9 = (128 & jF) != 0;
                    jH = ((((jF & 1) << 32) | cq2Var.H()) * 1000) / 90;
                    z4 = z9;
                } else {
                    z4 = false;
                    jH = -9223372036854775807L;
                }
                int iL = cq2Var.L();
                int iF4 = cq2Var.F();
                z3 = z7;
                iF = cq2Var.F();
                j2 = jH;
                arrayList = arrayList2;
                long j3 = jH3;
                i = iL;
                i2 = iF4;
                j = j3;
                boolean z10 = z6;
                z2 = z4;
                z = z10;
            }
            return new c(jH2, z5, z, z3, arrayList, j, z2, j2, i, i2, iF);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f9627a);
            parcel.writeByte(this.f9628b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9629c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
            int size = this.f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f.get(i).d(parcel);
            }
            parcel.writeLong(this.e);
            parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }

        private c(Parcel parcel) {
            this.f9627a = parcel.readLong();
            this.f9628b = parcel.readByte() == 1;
            this.f9629c = parcel.readByte() == 1;
            this.d = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(b.c(parcel));
            }
            this.f = Collections.unmodifiableList(arrayList);
            this.e = parcel.readLong();
            this.g = parcel.readByte() == 1;
            this.h = parcel.readLong();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
        }
    }
}
