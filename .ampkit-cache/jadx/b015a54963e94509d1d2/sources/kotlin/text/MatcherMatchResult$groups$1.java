package kotlin.text;

import defpackage.e31;
import defpackage.em1;
import defpackage.k12;
import defpackage.l12;
import defpackage.pn1;
import java.util.Iterator;
import kotlin.collections.AbstractCollection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class MatcherMatchResult$groups$1 extends AbstractCollection<k12> implements l12 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MatcherMatchResult f23496a;

    MatcherMatchResult$groups$1(MatcherMatchResult matcherMatchResult) {
        this.f23496a = matcherMatchResult;
    }

    public /* bridge */ boolean a(k12 k12Var) {
        return super.contains(k12Var);
    }

    public k12 c(int i) {
        em1 em1VarI = f.i(this.f23496a.c(), i);
        if (em1VarI.getStart().intValue() < 0) {
            return null;
        }
        String strGroup = this.f23496a.c().group(i);
        pn1.e(strGroup, "matchResult.group(index)");
        return new k12(strGroup, em1VarI);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof k12) {
            return a((k12) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.f23496a.c().groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<k12> iterator() {
        return SequencesKt___SequencesKt.u(CollectionsKt___CollectionsKt.H(kotlin.collections.o.k(this)), new e31<Integer, k12>() { // from class: kotlin.text.MatcherMatchResult$groups$1$iterator$1
            {
                super(1);
            }

            public final k12 invoke(int i) {
                return this.this$0.c(i);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k12 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }).iterator();
    }
}
