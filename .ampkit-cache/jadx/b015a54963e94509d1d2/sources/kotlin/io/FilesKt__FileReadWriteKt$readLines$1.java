package kotlin.io;

import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class FilesKt__FileReadWriteKt$readLines$1 extends Lambda implements e31<String, k34> {
    final /* synthetic */ ArrayList<String> $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FilesKt__FileReadWriteKt$readLines$1(ArrayList<String> arrayList) {
        super(1);
        this.$result = arrayList;
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(String str) {
        invoke2(str);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        pn1.f(str, "it");
        this.$result.add(str);
    }
}
