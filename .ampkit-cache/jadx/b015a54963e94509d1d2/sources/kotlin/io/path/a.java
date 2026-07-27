package kotlin.io.path;

import defpackage.pn1;
import defpackage.w40;
import defpackage.wu1;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class a implements w40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23462a = new a();

    private a() {
    }

    @Override // defpackage.w40
    public CopyActionResult a(Path path, Path path2, boolean z) {
        pn1.f(path, "<this>");
        pn1.f(path2, "target");
        LinkOption[] linkOptionArrA = wu1.f27556a.a(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrA, linkOptionArrA.length);
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !Files.isDirectory(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            CopyOption[] copyOptionArr = (CopyOption[]) Arrays.copyOf(linkOptionArrA, linkOptionArrA.length);
            pn1.e(Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(this, target, *options)");
        }
        return CopyActionResult.CONTINUE;
    }
}
