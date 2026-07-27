package kotlin.io;

import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class FilesKt__UtilsKt$copyRecursively$2 extends Lambda implements s31<File, IOException, k34> {
    final /* synthetic */ s31<File, IOException, OnErrorAction> $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FilesKt__UtilsKt$copyRecursively$2(s31<? super File, ? super IOException, ? extends OnErrorAction> s31Var) {
        super(2);
        this.$onError = s31Var;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ k34 invoke(File file, IOException iOException) throws TerminateException {
        invoke2(file, iOException);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(File file, IOException iOException) throws TerminateException {
        pn1.f(file, "f");
        pn1.f(iOException, "e");
        if (this.$onError.invoke(file, iOException) == OnErrorAction.TERMINATE) {
            throw new TerminateException(file);
        }
    }
}
