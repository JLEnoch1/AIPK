package t1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0216a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f13611c;

    /* JADX INFO: renamed from: t1.a$a, reason: collision with other inner class name */
    class C0216a implements Parcelable.Creator {
        C0216a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i6) {
            return new a[i6];
        }
    }

    private a(long j6, byte[] bArr, long j7) {
        this.f13609a = j7;
        this.f13610b = j6;
        this.f13611c = bArr;
    }

    static a e(y yVar, int i6, long j6) {
        long jC = yVar.C();
        int i7 = i6 - 4;
        byte[] bArr = new byte[i7];
        yVar.i(bArr, 0, i7);
        return new a(jC, bArr, j6);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f13609a);
        parcel.writeLong(this.f13610b);
        parcel.writeByteArray(this.f13611c);
    }

    private a(Parcel parcel) {
        this.f13609a = parcel.readLong();
        this.f13610b = parcel.readLong();
        this.f13611c = (byte[]) s0.j(parcel.createByteArray());
    }

    /* synthetic */ a(Parcel parcel, C0216a c0216a) {
        this(parcel);
    }
}
