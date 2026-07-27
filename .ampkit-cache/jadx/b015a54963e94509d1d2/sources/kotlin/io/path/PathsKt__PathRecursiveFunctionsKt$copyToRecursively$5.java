package kotlin.io.path;

import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.pw0;
import defpackage.s31;
import defpackage.t31;
import defpackage.w40;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5 extends Lambda implements e31<pw0, k34> {
    final /* synthetic */ t31<w40, Path, Path, CopyActionResult> $copyAction;
    final /* synthetic */ t31<Path, Path, Exception, OnErrorResult> $onError;
    final /* synthetic */ Path $target;
    final /* synthetic */ Path $this_copyToRecursively;

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Path, BasicFileAttributes, FileVisitResult> {
        final /* synthetic */ t31<w40, Path, Path, CopyActionResult> $copyAction;
        final /* synthetic */ t31<Path, Path, Exception, OnErrorResult> $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(t31<? super w40, ? super Path, ? super Path, ? extends CopyActionResult> t31Var, Path path, Path path2, t31<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> t31Var2) {
            super(2, pn1.a.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            this.$copyAction = t31Var;
            this.$this_copyToRecursively = path;
            this.$target = path2;
            this.$onError = t31Var2;
        }

        @Override // defpackage.s31
        public final FileVisitResult invoke(Path path, BasicFileAttributes basicFileAttributes) {
            pn1.f(path, "p0");
            pn1.f(basicFileAttributes, "p1");
            return h.c(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError, path, basicFileAttributes);
        }
    }

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Path, BasicFileAttributes, FileVisitResult> {
        final /* synthetic */ t31<w40, Path, Path, CopyActionResult> $copyAction;
        final /* synthetic */ t31<Path, Path, Exception, OnErrorResult> $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(t31<? super w40, ? super Path, ? super Path, ? extends CopyActionResult> t31Var, Path path, Path path2, t31<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> t31Var2) {
            super(2, pn1.a.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            this.$copyAction = t31Var;
            this.$this_copyToRecursively = path;
            this.$target = path2;
            this.$onError = t31Var2;
        }

        @Override // defpackage.s31
        public final FileVisitResult invoke(Path path, BasicFileAttributes basicFileAttributes) {
            pn1.f(path, "p0");
            pn1.f(basicFileAttributes, "p1");
            return h.c(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError, path, basicFileAttributes);
        }
    }

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Path, Exception, FileVisitResult> {
        final /* synthetic */ t31<Path, Path, Exception, OnErrorResult> $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(t31<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> t31Var, Path path, Path path2) {
            super(2, pn1.a.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
            this.$onError = t31Var;
            this.$this_copyToRecursively = path;
            this.$target = path2;
        }

        @Override // defpackage.s31
        public final FileVisitResult invoke(Path path, Exception exc) {
            pn1.f(path, "p0");
            pn1.f(exc, "p1");
            return h.e(this.$onError, this.$this_copyToRecursively, this.$target, path, exc);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5(t31<? super w40, ? super Path, ? super Path, ? extends CopyActionResult> t31Var, Path path, Path path2, t31<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> t31Var2) {
        super(1);
        this.$copyAction = t31Var;
        this.$this_copyToRecursively = path;
        this.$target = path2;
        this.$onError = t31Var2;
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(pw0 pw0Var) {
        invoke2(pw0Var);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(pw0 pw0Var) {
        pn1.f(pw0Var, "$this$visitFileTree");
        pw0Var.a(new AnonymousClass1(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError));
        pw0Var.c(new AnonymousClass2(this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError));
        pw0Var.d(new AnonymousClass3(this.$onError, this.$this_copyToRecursively, this.$target));
        final t31<Path, Path, Exception, OnErrorResult> t31Var = this.$onError;
        final Path path = this.$this_copyToRecursively;
        final Path path2 = this.$target;
        pw0Var.b(new s31<Path, IOException, FileVisitResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // defpackage.s31
            public final FileVisitResult invoke(Path path3, IOException iOException) {
                pn1.f(path3, "directory");
                return iOException == null ? FileVisitResult.CONTINUE : h.e(t31Var, path, path2, path3, iOException);
            }
        });
    }
}
