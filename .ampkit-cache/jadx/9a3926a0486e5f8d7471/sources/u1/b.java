package u1;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f13687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f13689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f13690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f13691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f13692g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i6) {
            return new b[i6];
        }
    }

    b(Parcel parcel) {
        this.f13686a = (String) s0.j(parcel.readString());
        this.f13687b = Uri.parse((String) s0.j(parcel.readString()));
        this.f13688c = parcel.readString();
        int i6 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList.add((e) parcel.readParcelable(e.class.getClassLoader()));
        }
        this.f13689d = Collections.unmodifiableList(arrayList);
        this.f13690e = parcel.createByteArray();
        this.f13691f = parcel.readString();
        this.f13692g = (byte[]) s0.j(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13686a.equals(bVar.f13686a) && this.f13687b.equals(bVar.f13687b) && s0.c(this.f13688c, bVar.f13688c) && this.f13689d.equals(bVar.f13689d) && Arrays.equals(this.f13690e, bVar.f13690e) && s0.c(this.f13691f, bVar.f13691f) && Arrays.equals(this.f13692g, bVar.f13692g);
    }

    public final int hashCode() {
        int iHashCode = ((this.f13686a.hashCode() * 31 * 31) + this.f13687b.hashCode()) * 31;
        String str = this.f13688c;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f13689d.hashCode()) * 31) + Arrays.hashCode(this.f13690e)) * 31;
        String str2 = this.f13691f;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f13692g);
    }

    public String toString() {
        String str = this.f13688c;
        String str2 = this.f13686a;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13686a);
        parcel.writeString(this.f13687b.toString());
        parcel.writeString(this.f13688c);
        parcel.writeInt(this.f13689d.size());
        for (int i7 = 0; i7 < this.f13689d.size(); i7++) {
            parcel.writeParcelable((Parcelable) this.f13689d.get(i7), 0);
        }
        parcel.writeByteArray(this.f13690e);
        parcel.writeString(this.f13691f);
        parcel.writeByteArray(this.f13692g);
    }
}
