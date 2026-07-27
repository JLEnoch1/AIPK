package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f13405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f13406f;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i6) {
            return new d[i6];
        }
    }

    d(Parcel parcel) {
        super("CTOC");
        this.f13402b = (String) s0.j(parcel.readString());
        this.f13403c = parcel.readByte() != 0;
        this.f13404d = parcel.readByte() != 0;
        this.f13405e = (String[]) s0.j(parcel.createStringArray());
        int i6 = parcel.readInt();
        this.f13406f = new i[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            this.f13406f[i7] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f13403c == dVar.f13403c && this.f13404d == dVar.f13404d && s0.c(this.f13402b, dVar.f13402b) && Arrays.equals(this.f13405e, dVar.f13405e) && Arrays.equals(this.f13406f, dVar.f13406f);
    }

    public int hashCode() {
        int i6 = (((527 + (this.f13403c ? 1 : 0)) * 31) + (this.f13404d ? 1 : 0)) * 31;
        String str = this.f13402b;
        return i6 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13402b);
        parcel.writeByte(this.f13403c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13404d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f13405e);
        parcel.writeInt(this.f13406f.length);
        for (i iVar : this.f13406f) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public d(String str, boolean z5, boolean z6, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f13402b = str;
        this.f13403c = z5;
        this.f13404d = z6;
        this.f13405e = strArr;
        this.f13406f = iVarArr;
    }
}
