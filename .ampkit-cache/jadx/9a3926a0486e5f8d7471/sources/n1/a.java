package n1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0198a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f12395a;

    /* JADX INFO: renamed from: n1.a$a, reason: collision with other inner class name */
    class C0198a implements Parcelable.Creator {
        C0198a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i6) {
            return new a[i6];
        }
    }

    public interface b extends Parcelable {
        s0 b();

        byte[] d();
    }

    a(Parcel parcel) {
        this.f12395a = new b[parcel.readInt()];
        int i6 = 0;
        while (true) {
            b[] bVarArr = this.f12395a;
            if (i6 >= bVarArr.length) {
                return;
            }
            bVarArr[i6] = (b) parcel.readParcelable(b.class.getClassLoader());
            i6++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a e(b... bVarArr) {
        return bVarArr.length == 0 ? this : new a((b[]) com.google.android.exoplayer2.util.s0.x0(this.f12395a, bVarArr));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f12395a, ((a) obj).f12395a);
    }

    public a f(a aVar) {
        return aVar == null ? this : e(aVar.f12395a);
    }

    public b g(int i6) {
        return this.f12395a[i6];
    }

    public int h() {
        return this.f12395a.length;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f12395a);
    }

    public String toString() {
        String strValueOf = String.valueOf(Arrays.toString(this.f12395a));
        return strValueOf.length() != 0 ? "entries=".concat(strValueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f12395a.length);
        for (b bVar : this.f12395a) {
            parcel.writeParcelable(bVar, 0);
        }
    }

    public a(List list) {
        this.f12395a = (b[]) list.toArray(new b[0]);
    }

    public a(b... bVarArr) {
        this.f12395a = bVarArr;
    }
}
