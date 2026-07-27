package o2;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.util.s0;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f12675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f12676g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12681e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i6) {
            return new l[i6];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f12682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f12683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12685d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12686e;

        public b() {
            this.f12682a = null;
            this.f12683b = null;
            this.f12684c = 0;
            this.f12685d = false;
            this.f12686e = 0;
        }

        private void c(Context context) {
            CaptioningManager captioningManager;
            if ((s0.f4801a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f12684c = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f12683b = s0.S(locale);
                }
            }
        }

        public l a() {
            return new l(this.f12682a, this.f12683b, this.f12684c, this.f12685d, this.f12686e);
        }

        public b b(Context context) {
            if (s0.f4801a >= 19) {
                c(context);
            }
            return this;
        }

        public b(Context context) {
            this();
            b(context);
        }
    }

    static {
        l lVarA = new b().a();
        f12675f = lVarA;
        f12676g = lVarA;
        CREATOR = new a();
    }

    l(Parcel parcel) {
        this.f12677a = parcel.readString();
        this.f12678b = parcel.readString();
        this.f12679c = parcel.readInt();
        this.f12680d = s0.D0(parcel);
        this.f12681e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return TextUtils.equals(this.f12677a, lVar.f12677a) && TextUtils.equals(this.f12678b, lVar.f12678b) && this.f12679c == lVar.f12679c && this.f12680d == lVar.f12680d && this.f12681e == lVar.f12681e;
    }

    public int hashCode() {
        String str = this.f12677a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f12678b;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f12679c) * 31) + (this.f12680d ? 1 : 0)) * 31) + this.f12681e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f12677a);
        parcel.writeString(this.f12678b);
        parcel.writeInt(this.f12679c);
        s0.X0(parcel, this.f12680d);
        parcel.writeInt(this.f12681e);
    }

    l(String str, String str2, int i6, boolean z5, int i7) {
        this.f12677a = s0.v0(str);
        this.f12678b = s0.v0(str2);
        this.f12679c = i6;
        this.f12680d = z5;
        this.f12681e = i7;
    }
}
