package kotlin.io.path;

import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.pn1;
import defpackage.t31;
import defpackage.w40;
import java.nio.file.Path;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4 extends Lambda implements t31<w40, Path, Path, CopyActionResult> {
    final /* synthetic */ boolean $followLinks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4(boolean z) {
        super(3);
        this.$followLinks = z;
    }

    @Override // defpackage.t31
    public final CopyActionResult invoke(w40 w40Var, Path path, Path path2) {
        pn1.f(w40Var, "$this$null");
        pn1.f(path, MapBundleKey.MapObjKey.OBJ_SRC);
        pn1.f(path2, "dst");
        return w40Var.a(path, path2, this.$followLinks);
    }
}
