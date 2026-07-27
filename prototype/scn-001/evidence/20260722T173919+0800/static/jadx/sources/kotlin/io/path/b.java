package kotlin.io.path;

import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.pn1;
import defpackage.wu1;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class b extends SimpleFileVisitor<Path> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f23464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kotlin.collections.f<d> f23465c = new kotlin.collections.f<>();

    public b(boolean z) {
        this.f23463a = z;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        pn1.f(path, MapBundleKey.MapObjKey.OBJ_DIR);
        pn1.f(basicFileAttributes, "attrs");
        this.f23465c.add(new d(path, basicFileAttributes.fileKey(), this.f23464b));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        pn1.e(fileVisitResultPreVisitDirectory, "super.preVisitDirectory(dir, attrs)");
        return fileVisitResultPreVisitDirectory;
    }

    public final List<d> b(d dVar) throws IOException {
        pn1.f(dVar, "directoryNode");
        this.f23464b = dVar;
        Files.walkFileTree(dVar.d(), wu1.f27556a.b(this.f23463a), 1, this);
        this.f23465c.removeFirst();
        kotlin.collections.f<d> fVar = this.f23465c;
        this.f23465c = new kotlin.collections.f<>();
        return fVar;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        pn1.f(path, "file");
        pn1.f(basicFileAttributes, "attrs");
        this.f23465c.add(new d(path, null, this.f23464b));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(path, basicFileAttributes);
        pn1.e(fileVisitResultVisitFile, "super.visitFile(file, attrs)");
        return fileVisitResultVisitFile;
    }
}
