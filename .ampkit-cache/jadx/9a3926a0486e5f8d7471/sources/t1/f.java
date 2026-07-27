package t1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends t1.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13631a;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i6) {
            return new f[i6];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13633b;

        private b(int i6, long j6) {
            this.f13632a = i6;
            this.f13633b = j6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f13632a);
            parcel.writeLong(this.f13633b);
        }

        /* synthetic */ b(int i6, long j6, a aVar) {
            this(i6, j6);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f13636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f13637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f13638e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f13639f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f13640g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f13641h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f13642i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f13643j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f13644k;

        private c(long j6, boolean z5, boolean z6, boolean z7, List list, long j7, boolean z8, long j8, int i6, int i7, int i8) {
            this.f13634a = j6;
            this.f13635b = z5;
            this.f13636c = z6;
            this.f13637d = z7;
            this.f13639f = Collections.unmodifiableList(list);
            this.f13638e = j7;
            this.f13640g = z8;
            this.f13641h = j8;
            this.f13642i = i6;
            this.f13643j = i7;
            this.f13644k = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(y yVar) {
            ArrayList arrayList;
            boolean z5;
            long j6;
            boolean z6;
            long j7;
            int i6;
            int i7;
            int iA;
            boolean z7;
            boolean z8;
            long jC;
            long jC2 = yVar.C();
            boolean z9 = (yVar.A() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z9) {
                arrayList = arrayList2;
                z5 = false;
                j6 = -9223372036854775807L;
                z6 = false;
                j7 = -9223372036854775807L;
                i6 = 0;
                i7 = 0;
                iA = 0;
                z7 = false;
            } else {
                int iA2 = yVar.A();
                boolean z10 = (iA2 & 128) != 0;
                boolean z11 = (iA2 & 64) != 0;
                boolean z12 = (iA2 & 32) != 0;
                long jC3 = z11 ? yVar.C() : -9223372036854775807L;
                if (!z11) {
                    int iA3 = yVar.A();
                    ArrayList arrayList3 = new ArrayList(iA3);
                    for (int i8 = 0; i8 < iA3; i8++) {
                        arrayList3.add(new b(yVar.A(), yVar.C(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z12) {
                    long jA = yVar.A();
                    boolean z13 = (128 & jA) != 0;
                    jC = ((((jA & 1) << 32) | yVar.C()) * 1000) / 90;
                    z8 = z13;
                } else {
                    z8 = false;
                    jC = -9223372036854775807L;
                }
                int iG = yVar.G();
                int iA4 = yVar.A();
                z7 = z11;
                iA = yVar.A();
                j7 = jC;
                arrayList = arrayList2;
                long j8 = jC3;
                i6 = iG;
                i7 = iA4;
                j6 = j8;
                boolean z14 = z10;
                z6 = z8;
                z5 = z14;
            }
            return new c(jC2, z9, z5, z7, arrayList, j6, z6, j7, i6, i7, iA);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f13634a);
            parcel.writeByte(this.f13635b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f13636c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f13637d ? (byte) 1 : (byte) 0);
            int size = this.f13639f.size();
            parcel.writeInt(size);
            for (int i6 = 0; i6 < size; i6++) {
                ((b) this.f13639f.get(i6)).d(parcel);
            }
            parcel.writeLong(this.f13638e);
            parcel.writeByte(this.f13640g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f13641h);
            parcel.writeInt(this.f13642i);
            parcel.writeInt(this.f13643j);
            parcel.writeInt(this.f13644k);
        }

        private c(Parcel parcel) {
            this.f13634a = parcel.readLong();
            this.f13635b = parcel.readByte() == 1;
            this.f13636c = parcel.readByte() == 1;
            this.f13637d = parcel.readByte() == 1;
            int i6 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                arrayList.add(b.c(parcel));
            }
            this.f13639f = Collections.unmodifiableList(arrayList);
            this.f13638e = parcel.readLong();
            this.f13640g = parcel.readByte() == 1;
            this.f13641h = parcel.readLong();
            this.f13642i = parcel.readInt();
            this.f13643j = parcel.readInt();
            this.f13644k = parcel.readInt();
        }
    }

    private f(Parcel parcel) {
        int i6 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList.add(c.d(parcel));
        }
        this.f13631a = Collections.unmodifiableList(arrayList);
    }

    static f e(y yVar) {
        int iA = yVar.A();
        ArrayList arrayList = new ArrayList(iA);
        for (int i6 = 0; i6 < iA; i6++) {
            arrayList.add(c.e(yVar));
        }
        return new f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int size = this.f13631a.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            ((c) this.f13631a.get(i7)).f(parcel);
        }
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    private f(List list) {
        this.f13631a = Collections.unmodifiableList(list);
    }
}
