package w1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0[] f14515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y0 f14513d = new y0(new x0[0]);
    public static final Parcelable.Creator<y0> CREATOR = new a();

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y0 createFromParcel(Parcel parcel) {
            return new y0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public y0[] newArray(int i6) {
            return new y0[i6];
        }
    }

    y0(Parcel parcel) {
        int i6 = parcel.readInt();
        this.f14514a = i6;
        this.f14515b = new x0[i6];
        for (int i7 = 0; i7 < this.f14514a; i7++) {
            this.f14515b[i7] = (x0) parcel.readParcelable(x0.class.getClassLoader());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public x0 e(int i6) {
        return this.f14515b[i6];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y0.class != obj.getClass()) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f14514a == y0Var.f14514a && Arrays.equals(this.f14515b, y0Var.f14515b);
    }

    public int f(x0 x0Var) {
        for (int i6 = 0; i6 < this.f14514a; i6++) {
            if (this.f14515b[i6] == x0Var) {
                return i6;
            }
        }
        return -1;
    }

    public int hashCode() {
        if (this.f14516c == 0) {
            this.f14516c = Arrays.hashCode(this.f14515b);
        }
        return this.f14516c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f14514a);
        for (int i7 = 0; i7 < this.f14514a; i7++) {
            parcel.writeParcelable(this.f14515b[i7], 0);
        }
    }

    public y0(x0... x0VarArr) {
        this.f14515b = x0VarArr;
        this.f14514a = x0VarArr.length;
    }
}
