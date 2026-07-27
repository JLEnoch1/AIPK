package okio;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ForwardingFileSystem extends FileSystem {
    private final FileSystem delegate;

    /* JADX INFO: renamed from: okio.ForwardingFileSystem$listRecursively$1, reason: invalid class name */
    static final class AnonymousClass1 extends kotlin.jvm.internal.m implements p4.l {
        AnonymousClass1() {
            super(1);
        }

        @Override // p4.l
        public final Path invoke(Path path) {
            kotlin.jvm.internal.l.d(path, "it");
            return ForwardingFileSystem.this.onPathResult(path, "listRecursively");
        }
    }

    public ForwardingFileSystem(FileSystem fileSystem) {
        kotlin.jvm.internal.l.d(fileSystem, "delegate");
        this.delegate = fileSystem;
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z5) {
        kotlin.jvm.internal.l.d(path, "file");
        return this.delegate.appendingSink(onPathParameter(path, "appendingSink", "file"), z5);
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) {
        kotlin.jvm.internal.l.d(path, "source");
        kotlin.jvm.internal.l.d(path2, "target");
        this.delegate.atomicMove(onPathParameter(path, "atomicMove", "source"), onPathParameter(path2, "atomicMove", "target"));
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) {
        kotlin.jvm.internal.l.d(path, "path");
        return onPathResult(this.delegate.canonicalize(onPathParameter(path, "canonicalize", "path")), "canonicalize");
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z5) {
        kotlin.jvm.internal.l.d(path, "dir");
        this.delegate.createDirectory(onPathParameter(path, "createDirectory", "dir"), z5);
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) {
        kotlin.jvm.internal.l.d(path, "source");
        kotlin.jvm.internal.l.d(path2, "target");
        this.delegate.createSymlink(onPathParameter(path, "createSymlink", "source"), onPathParameter(path2, "createSymlink", "target"));
    }

    public final FileSystem delegate() {
        return this.delegate;
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z5) {
        kotlin.jvm.internal.l.d(path, "path");
        this.delegate.delete(onPathParameter(path, "delete", "path"), z5);
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) {
        kotlin.jvm.internal.l.d(path, "dir");
        List<Path> list = this.delegate.list(onPathParameter(path, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "list"));
        }
        kotlin.collections.r.q(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        kotlin.jvm.internal.l.d(path, "dir");
        List<Path> listListOrNull = this.delegate.listOrNull(onPathParameter(path, "listOrNull", "dir"));
        if (listListOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listListOrNull.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "listOrNull"));
        }
        kotlin.collections.r.q(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public t4.d listRecursively(Path path, boolean z5) {
        kotlin.jvm.internal.l.d(path, "dir");
        return t4.l.i(this.delegate.listRecursively(onPathParameter(path, "listRecursively", "dir"), z5), new AnonymousClass1());
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        kotlin.jvm.internal.l.d(path, "path");
        FileMetadata fileMetadataMetadataOrNull = this.delegate.metadataOrNull(onPathParameter(path, "metadataOrNull", "path"));
        if (fileMetadataMetadataOrNull == null) {
            return null;
        }
        return fileMetadataMetadataOrNull.getSymlinkTarget() == null ? fileMetadataMetadataOrNull : fileMetadataMetadataOrNull.copy((251 & 1) != 0 ? fileMetadataMetadataOrNull.isRegularFile : false, (251 & 2) != 0 ? fileMetadataMetadataOrNull.isDirectory : false, (251 & 4) != 0 ? fileMetadataMetadataOrNull.symlinkTarget : onPathResult(fileMetadataMetadataOrNull.getSymlinkTarget(), "metadataOrNull"), (251 & 8) != 0 ? fileMetadataMetadataOrNull.size : null, (251 & 16) != 0 ? fileMetadataMetadataOrNull.createdAtMillis : null, (251 & 32) != 0 ? fileMetadataMetadataOrNull.lastModifiedAtMillis : null, (251 & 64) != 0 ? fileMetadataMetadataOrNull.lastAccessedAtMillis : null, (251 & 128) != 0 ? fileMetadataMetadataOrNull.extras : null);
    }

    public Path onPathParameter(Path path, String str, String str2) {
        kotlin.jvm.internal.l.d(path, "path");
        kotlin.jvm.internal.l.d(str, "functionName");
        kotlin.jvm.internal.l.d(str2, "parameterName");
        return path;
    }

    public Path onPathResult(Path path, String str) {
        kotlin.jvm.internal.l.d(path, "path");
        kotlin.jvm.internal.l.d(str, "functionName");
        return path;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) {
        kotlin.jvm.internal.l.d(path, "file");
        return this.delegate.openReadOnly(onPathParameter(path, "openReadOnly", "file"));
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z5, boolean z6) {
        kotlin.jvm.internal.l.d(path, "file");
        return this.delegate.openReadWrite(onPathParameter(path, "openReadWrite", "file"), z5, z6);
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z5) {
        kotlin.jvm.internal.l.d(path, "file");
        return this.delegate.sink(onPathParameter(path, "sink", "file"), z5);
    }

    @Override // okio.FileSystem
    public Source source(Path path) {
        kotlin.jvm.internal.l.d(path, "file");
        return this.delegate.source(onPathParameter(path, "source", "file"));
    }

    public String toString() {
        return kotlin.jvm.internal.s.b(getClass()).d() + '(' + this.delegate + ')';
    }
}
