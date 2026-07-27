package t1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.k0;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13646b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i6) {
            return new g[i6];
        }
    }

    private g(long j6, long j7) {
        this.f13645a = j6;
        this.f13646b = j7;
    }

    static g e(y yVar, long j6, k0 k0Var) {
        long jF = f(yVar, j6);
        return new g(jF, k0Var.b(jF));
    }

    static long f(y yVar, long j6) {
        long jA = yVar.A();
        if ((128 & jA) != 0) {
            return 8589934591L & ((((jA & 1) << 32) | yVar.C()) + j6);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f13645a);
        parcel.writeLong(this.f13646b);
    }

    /* synthetic */ g(long j6, long j7, a aVar) {
        this(j6, j7);
    }
}
