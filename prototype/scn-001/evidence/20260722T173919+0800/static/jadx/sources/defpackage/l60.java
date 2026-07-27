package defpackage;

import android.os.Bundle;
import com.google.android.exoplayer2.g;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l60 implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l60 f23823c = new l60(ImmutableList.of(), 0);
    private static final String d = p54.t0(0);
    private static final String e = p54.t0(1);
    public static final g.a<l60> f = new g.a() { // from class: k60
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return l60.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList<h60> f23824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23825b;

    public l60(List<h60> list, long j) {
        this.f23824a = ImmutableList.copyOf((Collection) list);
        this.f23825b = j;
    }

    private static ImmutableList<h60> b(List<h60> list) {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).d == null) {
                aVarBuilder.a(list.get(i));
            }
        }
        return aVarBuilder.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l60 c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d);
        return new l60(parcelableArrayList == null ? ImmutableList.of() : pq.b(h60.J, parcelableArrayList), bundle.getLong(e));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(d, pq.d(b(this.f23824a)));
        bundle.putLong(e, this.f23825b);
        return bundle;
    }
}
