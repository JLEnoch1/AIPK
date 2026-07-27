package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.v0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface bs0 extends ez3 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final xy3 f2234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f2235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2236c;

        public a(xy3 xy3Var, int... iArr) {
            this(xy3Var, iArr, 0);
        }

        public a(xy3 xy3Var, int[] iArr, int i) {
            if (iArr.length == 0) {
                yy1.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f2234a = xy3Var;
            this.f2235b = iArr;
            this.f2236c = i;
        }
    }

    public interface b {
        bs0[] a(a[] aVarArr, xj xjVar, o.b bVar, h2 h2Var);
    }

    void e();

    int f();

    boolean g(long j, qw qwVar, List<? extends g22> list);

    @Override // defpackage.ez3
    /* synthetic */ int getType();

    boolean h(int i, long j);

    boolean i(int i, long j);

    void j(float f);

    @Nullable
    Object k();

    void l();

    void m(long j, long j2, long j3, List<? extends g22> list, h22[] h22VarArr);

    void n(boolean z);

    void o();

    int p(long j, List<? extends g22> list);

    int r();

    v0 s();

    int t();

    void u();
}
