package kotlin.collections;

import defpackage.b00;
import defpackage.e31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class CollectionsKt__CollectionsKt$binarySearchBy$1 extends Lambda implements e31<Object, Integer> {
    final /* synthetic */ Comparable<Object> $key;
    final /* synthetic */ e31<Object, Comparable<Object>> $selector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionsKt__CollectionsKt$binarySearchBy$1(e31<Object, Comparable<Object>> e31Var, Comparable<Object> comparable) {
        super(1);
        this.$selector = e31Var;
        this.$key = comparable;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.e31
    public final Integer invoke(Object obj) {
        return Integer.valueOf(b00.a(this.$selector.invoke(obj), this.$key));
    }
}
