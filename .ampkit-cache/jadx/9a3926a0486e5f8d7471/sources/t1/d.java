package t1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.k0;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends t1.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f13621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f13622h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f13623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f13624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f13625m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f13626n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f13627o;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i6) {
            return new d[i6];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f13630c;

        private b(int i6, long j6, long j7) {
            this.f13628a = i6;
            this.f13629b = j6;
            this.f13630c = j7;
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f13628a);
            parcel.writeLong(this.f13629b);
            parcel.writeLong(this.f13630c);
        }

        /* synthetic */ b(int i6, long j6, long j7, a aVar) {
            this(i6, j6, j7);
        }
    }

    private d(long j6, boolean z5, boolean z6, boolean z7, boolean z8, long j7, long j8, List list, boolean z9, long j9, int i6, int i7, int i8) {
        this.f13615a = j6;
        this.f13616b = z5;
        this.f13617c = z6;
        this.f13618d = z7;
        this.f13619e = z8;
        this.f13620f = j7;
        this.f13621g = j8;
        this.f13622h = Collections.unmodifiableList(list);
        this.f13623k = z9;
        this.f13624l = j9;
        this.f13625m = i6;
        this.f13626n = i7;
        this.f13627o = i8;
    }

    static d e(y yVar, long j6, k0 k0Var) {
        List list;
        boolean z5;
        boolean z6;
        long j7;
        boolean z7;
        long j8;
        int iG;
        int iA;
        int iA2;
        boolean z8;
        boolean z9;
        long jC;
        long jC2 = yVar.C();
        boolean z10 = (yVar.A() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z10) {
            list = listEmptyList;
            z5 = false;
            z6 = false;
            j7 = -9223372036854775807L;
            z7 = false;
            j8 = -9223372036854775807L;
            iG = 0;
            iA = 0;
            iA2 = 0;
            z8 = false;
        } else {
            int iA3 = yVar.A();
            boolean z11 = (iA3 & 128) != 0;
            boolean z12 = (iA3 & 64) != 0;
            boolean z13 = (iA3 & 32) != 0;
            boolean z14 = (iA3 & 16) != 0;
            long jF = (!z12 || z14) ? -9223372036854775807L : g.f(yVar, j6);
            if (!z12) {
                int iA4 = yVar.A();
                ArrayList arrayList = new ArrayList(iA4);
                for (int i6 = 0; i6 < iA4; i6++) {
                    int iA5 = yVar.A();
                    long jF2 = !z14 ? g.f(yVar, j6) : -9223372036854775807L;
                    arrayList.add(new b(iA5, jF2, k0Var.b(jF2), null));
                }
                listEmptyList = arrayList;
            }
            if (z13) {
                long jA = yVar.A();
                boolean z15 = (128 & jA) != 0;
                jC = ((((jA & 1) << 32) | yVar.C()) * 1000) / 90;
                z9 = z15;
            } else {
                z9 = false;
                jC = -9223372036854775807L;
            }
            iG = yVar.G();
            z8 = z12;
            iA = yVar.A();
            iA2 = yVar.A();
            list = listEmptyList;
            long j9 = jF;
            z7 = z9;
            j8 = jC;
            z6 = z14;
            z5 = z11;
            j7 = j9;
        }
        return new d(jC2, z10, z5, z8, z6, j7, k0Var.b(j7), list, z7, j8, iG, iA, iA2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f13615a);
        parcel.writeByte(this.f13616b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13617c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13618d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13619e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f13620f);
        parcel.writeLong(this.f13621g);
        int size = this.f13622h.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            ((b) this.f13622h.get(i7)).b(parcel);
        }
        parcel.writeByte(this.f13623k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f13624l);
        parcel.writeInt(this.f13625m);
        parcel.writeInt(this.f13626n);
        parcel.writeInt(this.f13627o);
    }

    private d(Parcel parcel) {
        this.f13615a = parcel.readLong();
        this.f13616b = parcel.readByte() == 1;
        this.f13617c = parcel.readByte() == 1;
        this.f13618d = parcel.readByte() == 1;
        this.f13619e = parcel.readByte() == 1;
        this.f13620f = parcel.readLong();
        this.f13621g = parcel.readLong();
        int i6 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList.add(b.a(parcel));
        }
        this.f13622h = Collections.unmodifiableList(arrayList);
        this.f13623k = parcel.readByte() == 1;
        this.f13624l = parcel.readLong();
        this.f13625m = parcel.readInt();
        this.f13626n = parcel.readInt();
        this.f13627o = parcel.readInt();
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }
}
