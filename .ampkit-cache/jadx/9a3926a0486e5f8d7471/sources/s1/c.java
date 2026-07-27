package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f13401g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i6) {
            return new c[i6];
        }
    }

    c(Parcel parcel) {
        super("CHAP");
        this.f13396b = (String) s0.j(parcel.readString());
        this.f13397c = parcel.readInt();
        this.f13398d = parcel.readInt();
        this.f13399e = parcel.readLong();
        this.f13400f = parcel.readLong();
        int i6 = parcel.readInt();
        this.f13401g = new i[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            this.f13401g[i7] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }

    @Override // s1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f13397c == cVar.f13397c && this.f13398d == cVar.f13398d && this.f13399e == cVar.f13399e && this.f13400f == cVar.f13400f && s0.c(this.f13396b, cVar.f13396b) && Arrays.equals(this.f13401g, cVar.f13401g);
    }

    public int hashCode() {
        int i6 = (((((((527 + this.f13397c) * 31) + this.f13398d) * 31) + ((int) this.f13399e)) * 31) + ((int) this.f13400f)) * 31;
        String str = this.f13396b;
        return i6 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13396b);
        parcel.writeInt(this.f13397c);
        parcel.writeInt(this.f13398d);
        parcel.writeLong(this.f13399e);
        parcel.writeLong(this.f13400f);
        parcel.writeInt(this.f13401g.length);
        for (i iVar : this.f13401g) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public c(String str, int i6, int i7, long j6, long j7, i[] iVarArr) {
        super("CHAP");
        this.f13396b = str;
        this.f13397c = i6;
        this.f13398d = i7;
        this.f13399e = j6;
        this.f13400f = j7;
        this.f13401g = iVarArr;
    }
}
