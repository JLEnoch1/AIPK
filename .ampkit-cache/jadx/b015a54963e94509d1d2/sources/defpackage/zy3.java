package defpackage;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zy3 implements g {
    public static final zy3 d = new zy3(new xy3[0]);
    private static final String e = p54.t0(0);
    public static final g.a<zy3> f = new g.a() { // from class: yy3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return zy3.d(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImmutableList<xy3> f28814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28815c;

    public zy3(xy3... xy3VarArr) {
        this.f28814b = ImmutableList.copyOf(xy3VarArr);
        this.f28813a = xy3VarArr.length;
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ zy3 d(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(e);
        return parcelableArrayList == null ? new zy3(new xy3[0]) : new zy3((xy3[]) pq.b(xy3.h, parcelableArrayList).toArray(new xy3[0]));
    }

    private void e() {
        int i = 0;
        while (i < this.f28814b.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f28814b.size(); i3++) {
                if (this.f28814b.get(i).equals(this.f28814b.get(i3))) {
                    yy1.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public xy3 b(int i) {
        return this.f28814b.get(i);
    }

    public int c(xy3 xy3Var) {
        int iIndexOf = this.f28814b.indexOf(xy3Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zy3.class != obj.getClass()) {
            return false;
        }
        zy3 zy3Var = (zy3) obj;
        return this.f28813a == zy3Var.f28813a && this.f28814b.equals(zy3Var.f28814b);
    }

    public int hashCode() {
        if (this.f28815c == 0) {
            this.f28815c = this.f28814b.hashCode();
        }
        return this.f28815c;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(e, pq.d(this.f28814b));
        return bundle;
    }
}
