package io.sentry.android.replay.viewhierarchy;

import defpackage.e31;
import defpackage.pn1;
import io.sentry.android.replay.viewhierarchy.b;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
final class ViewHierarchyNode$isObscured$2 extends Lambda implements e31<b, Boolean> {
    final /* synthetic */ Ref$BooleanRef $isObscured;
    final /* synthetic */ b $node;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewHierarchyNode$isObscured$2(Ref$BooleanRef ref$BooleanRef, b bVar, b bVar2) {
        super(1);
        this.$isObscured = ref$BooleanRef;
        this.$node = bVar;
        this.this$0 = bVar2;
    }

    @Override // defpackage.e31
    public final Boolean invoke(b bVar) {
        pn1.f(bVar, "otherNode");
        if (bVar.g() == null || this.$isObscured.element) {
            return Boolean.FALSE;
        }
        if (!bVar.j() || !bVar.i() || !bVar.g().contains(this.$node.g())) {
            return Boolean.FALSE;
        }
        if (bVar.d() > this.$node.d()) {
            this.$isObscured.element = true;
            return Boolean.FALSE;
        }
        if (bVar.d() == this.$node.d()) {
            b.d dVarB = this.this$0.b(this.$node, bVar);
            b bVarA = dVarB.a();
            b bVarB = dVarB.b();
            b bVarC = dVarB.c();
            if (!pn1.a(bVarA, bVar) && bVarC != null && bVarB != null) {
                this.$isObscured.element = bVarC.c() > bVarB.c();
                return Boolean.valueOf(!this.$isObscured.element);
            }
        }
        return Boolean.TRUE;
    }
}
