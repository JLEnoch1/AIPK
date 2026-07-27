package defpackage;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gz3 implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f21694c = p54.t0(0);
    private static final String d = p54.t0(1);
    public static final g.a<gz3> e = new g.a() { // from class: fz3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return gz3.b(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xy3 f21695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList<Integer> f21696b;

    public gz3(xy3 xy3Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= xy3Var.f27904a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f21695a = xy3Var;
        this.f21696b = ImmutableList.copyOf((Collection) list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gz3 b(Bundle bundle) {
        return new gz3((xy3) xy3.h.a((Bundle) mf.e(bundle.getBundle(f21694c))), Ints.c((int[]) mf.e(bundle.getIntArray(d))));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gz3.class != obj.getClass()) {
            return false;
        }
        gz3 gz3Var = (gz3) obj;
        return this.f21695a.equals(gz3Var.f21695a) && this.f21696b.equals(gz3Var.f21696b);
    }

    public int getType() {
        return this.f21695a.f27906c;
    }

    public int hashCode() {
        return this.f21695a.hashCode() + (this.f21696b.hashCode() * 31);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f21694c, this.f21695a.toBundle());
        bundle.putIntArray(d, Ints.n(this.f21696b));
        return bundle;
    }
}
