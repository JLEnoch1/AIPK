package s1;

import com.google.android.exoplayer2.s0;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13419a;

    public i(String str) {
        this.f13419a = str;
    }

    @Override // n1.a.b
    public /* synthetic */ s0 b() {
        return n1.b.b(this);
    }

    @Override // n1.a.b
    public /* synthetic */ byte[] d() {
        return n1.b.a(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f13419a;
    }
}
