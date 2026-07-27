package kotlin.io.path;

import defpackage.k34;
import defpackage.pn1;
import defpackage.qq0;
import defpackage.t31;
import defpackage.w40;
import defpackage.wx;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes5.dex */
class h extends g {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23476b;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23475a = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f23476b = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult c(t31<? super w40, ? super Path, ? super Path, ? extends CopyActionResult> t31Var, Path path, Path path2, t31<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> t31Var2, Path path3, BasicFileAttributes basicFileAttributes) {
        try {
            return m(t31Var.invoke(kotlin.io.path.a.f23462a, path3, d(path, path2, path3)));
        } catch (Exception e) {
            return e(t31Var2, path, path2, path3, e);
        }
    }

    private static final Path d(Path path, Path path2, Path path3) {
        Path pathResolve = path2.resolve(i.o(path3, path).toString());
        pn1.e(pathResolve, "target.resolve(relativePath.pathString)");
        return pathResolve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult e(t31<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> t31Var, Path path, Path path2, Path path3, Exception exc) {
        return n(t31Var.invoke(path3, d(path, path2, path3), exc));
    }

    public static final void f(Path path) throws IOException {
        pn1.f(path, "<this>");
        List<Exception> listG = g(path);
        if (!listG.isEmpty()) {
            FileSystemException fileSystemException = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                qq0.a(fileSystemException, (Exception) it.next());
            }
            throw fileSystemException;
        }
    }

    private static final List<Exception> g(Path path) throws IOException {
        DirectoryStream directoryStreamNewDirectoryStream;
        boolean z = false;
        boolean z2 = true;
        c cVar = new c(0, 1, null);
        Path parent = path.getParent();
        if (parent != null) {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    if (directoryStreamNewDirectoryStream instanceof SecureDirectoryStream) {
                        cVar.f(parent);
                        Path fileName = path.getFileName();
                        pn1.e(fileName, "this.fileName");
                        i((SecureDirectoryStream) directoryStreamNewDirectoryStream, fileName, cVar);
                    } else {
                        z = true;
                    }
                    k34 k34Var = k34.f23233a;
                    wx.a(directoryStreamNewDirectoryStream, null);
                    z2 = z;
                } finally {
                }
            }
        }
        if (z2) {
            k(path, cVar);
        }
        return cVar.d();
    }

    private static final void h(SecureDirectoryStream<Path> secureDirectoryStream, Path path, c cVar) {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e) {
                cVar.a(e);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            Iterator it = secureDirectoryStreamNewDirectoryStream.iterator();
            while (it.hasNext()) {
                Path fileName = ((Path) it.next()).getFileName();
                pn1.e(fileName, "entry.fileName");
                i(secureDirectoryStreamNewDirectoryStream, fileName, cVar);
            }
            k34 k34Var = k34.f23233a;
            wx.a(secureDirectoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    private static final void i(SecureDirectoryStream<Path> secureDirectoryStream, Path path, c cVar) {
        cVar.b(path);
        try {
            try {
                if (l(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
                    int iE = cVar.e();
                    h(secureDirectoryStream, path, cVar);
                    if (iE == cVar.e()) {
                        secureDirectoryStream.deleteDirectory(path);
                        k34 k34Var = k34.f23233a;
                    }
                } else {
                    secureDirectoryStream.deleteFile(path);
                    k34 k34Var2 = k34.f23233a;
                }
            } catch (NoSuchFileException unused) {
            }
        } catch (Exception e) {
            cVar.a(e);
        }
        cVar.c(path);
    }

    private static final void j(Path path, c cVar) {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e) {
                cVar.a(e);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            for (Path path2 : directoryStreamNewDirectoryStream) {
                pn1.e(path2, "entry");
                k(path2, cVar);
            }
            k34 k34Var = k34.f23233a;
            wx.a(directoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    private static final void k(Path path, c cVar) {
        try {
            if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                int iE = cVar.e();
                j(path, cVar);
                if (iE == cVar.e()) {
                    Files.deleteIfExists(path);
                }
            } else {
                Files.deleteIfExists(path);
            }
        } catch (Exception e) {
            cVar.a(e);
        }
    }

    private static final boolean l(SecureDirectoryStream<Path> secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(((BasicFileAttributeView) secureDirectoryStream.getFileAttributeView(path, BasicFileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    private static final FileVisitResult m(CopyActionResult copyActionResult) {
        int i = a.f23475a[copyActionResult.ordinal()];
        if (i == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final FileVisitResult n(OnErrorResult onErrorResult) {
        int i = a.f23476b[onErrorResult.ordinal()];
        if (i == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
