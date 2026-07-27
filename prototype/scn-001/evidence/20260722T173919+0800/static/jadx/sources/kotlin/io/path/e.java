package kotlin.io.path;

import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import defpackage.pn1;
import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.text.p;
import kotlin.text.r;

/* JADX INFO: loaded from: classes5.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f23472a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Path f23473b = Paths.get("", new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Path f23474c = Paths.get("..", new String[0]);

    private e() {
    }

    public final Path a(Path path, Path path2) {
        pn1.f(path, FileAttachment.KEY_PATH);
        pn1.f(path2, "base");
        Path pathNormalize = path2.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i = 0; i < iMin; i++) {
            Path name = pathNormalize.getName(i);
            Path path3 = f23474c;
            if (!pn1.a(name, path3)) {
                break;
            }
            if (!pn1.a(pathNormalize2.getName(i), path3)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (pn1.a(pathNormalize2, pathNormalize) || !pn1.a(pathNormalize, f23473b)) {
            String string = pathRelativize.toString();
            String separator = pathRelativize.getFileSystem().getSeparator();
            pn1.e(separator, "rn.fileSystem.separator");
            pathNormalize2 = p.n(string, separator, false, 2, null) ? pathRelativize.getFileSystem().getPath(r.E0(string, pathRelativize.getFileSystem().getSeparator().length()), new String[0]) : pathRelativize;
        }
        pn1.e(pathNormalize2, "r");
        return pathNormalize2;
    }
}
