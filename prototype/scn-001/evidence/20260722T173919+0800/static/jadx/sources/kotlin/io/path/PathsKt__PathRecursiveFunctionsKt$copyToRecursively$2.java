package kotlin.io.path;

import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.pn1;
import defpackage.t31;
import defpackage.un3;
import defpackage.w40;
import defpackage.wu1;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2 extends Lambda implements t31<w40, Path, Path, CopyActionResult> {
    final /* synthetic */ boolean $followLinks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2(boolean z) {
        super(3);
        this.$followLinks = z;
    }

    @Override // defpackage.t31
    public final CopyActionResult invoke(w40 w40Var, Path path, Path path2) throws IOException {
        pn1.f(w40Var, "$this$copyToRecursively");
        pn1.f(path, MapBundleKey.MapObjKey.OBJ_SRC);
        pn1.f(path2, "dst");
        LinkOption[] linkOptionArrA = wu1.f27556a.a(this.$followLinks);
        boolean zIsDirectory = Files.isDirectory(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrA, linkOptionArrA.length);
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                h.f(path2);
            }
            un3 un3Var = new un3(2);
            un3Var.b(linkOptionArrA);
            un3Var.a(StandardCopyOption.REPLACE_EXISTING);
            CopyOption[] copyOptionArr = (CopyOption[]) un3Var.d(new CopyOption[un3Var.c()]);
            pn1.e(Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(this, target, *options)");
        }
        return CopyActionResult.CONTINUE;
    }
}
