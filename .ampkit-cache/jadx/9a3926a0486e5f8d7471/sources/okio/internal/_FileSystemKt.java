package okio.internal;

import h4.b;
import h4.l;
import h4.q;
import j4.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.n;
import kotlin.coroutines.intrinsics.d;
import kotlin.coroutines.jvm.internal.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.coroutines.jvm.internal.j;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Source;
import p4.p;
import t4.f;
import t4.h;

/* JADX INFO: loaded from: classes.dex */
public final class _FileSystemKt {

    /* JADX INFO: renamed from: okio.internal._FileSystemKt$collectRecursively$1, reason: invalid class name */
    @e(c = "okio.internal._FileSystemKt", f = "-FileSystem.kt", l = {113, 132, 142}, m = "collectRecursively")
    static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(a aVar) {
            super(aVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return _FileSystemKt.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal._FileSystemKt$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "okio.internal._FileSystemKt$commonListRecursively$1", f = "-FileSystem.kt", l = {93}, m = "invokeSuspend")
    static final class C03881 extends j implements p {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03881(Path path, FileSystem fileSystem, boolean z5, a aVar) {
            super(2, aVar);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final a create(Object obj, a aVar) {
            C03881 c03881 = new C03881(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, aVar);
            c03881.L$0 = obj;
            return c03881;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C03881 c03881;
            f fVar;
            kotlin.collections.e eVar;
            Iterator<Path> it;
            Object objB = d.b();
            int i6 = this.label;
            if (i6 == 0) {
                l.b(obj);
                f fVar2 = (f) this.L$0;
                kotlin.collections.e eVar2 = new kotlin.collections.e();
                eVar2.d(this.$dir);
                c03881 = this;
                fVar = fVar2;
                eVar = eVar2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                kotlin.collections.e eVar3 = (kotlin.collections.e) this.L$1;
                f fVar3 = (f) this.L$0;
                l.b(obj);
                c03881 = this;
                eVar = eVar3;
                fVar = fVar3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                FileSystem fileSystem = c03881.$this_commonListRecursively;
                boolean z5 = c03881.$followSymlinks;
                c03881.L$0 = fVar;
                c03881.L$1 = eVar;
                c03881.L$2 = it;
                c03881.label = 1;
                if (_FileSystemKt.collectRecursively(fVar, fileSystem, eVar, next, z5, false, c03881) == objB) {
                    return objB;
                }
            }
            return q.f10980a;
        }

        @Override // p4.p
        public final Object invoke(f fVar, a aVar) {
            return ((C03881) create(fVar, aVar)).invokeSuspend(q.f10980a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e1, code lost:
    
        if (r0 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e3, code lost:
    
        if (r14 != 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e5, code lost:
    
        r6.d(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ec, code lost:
    
        r13 = r12;
        r12 = r11;
        r11 = r6;
        r6 = r1;
        r1 = r0;
        r0 = r2;
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0130, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0131, code lost:
    
        r11 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object collectRecursively(f fVar, FileSystem fileSystem, kotlin.collections.e eVar, Path path, boolean z5, boolean z6, a aVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        FileSystem fileSystem2;
        kotlin.collections.e eVar2;
        boolean z7;
        f fVar2;
        boolean z8;
        FileSystem fileSystem3;
        Path path2 = path;
        boolean z9 = z6;
        if (aVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) aVar;
            int i6 = anonymousClass1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i6 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(aVar);
            }
        }
        Object obj = anonymousClass1.result;
        Object objB = d.b();
        int i7 = anonymousClass1.label;
        if (i7 == 0) {
            l.b(obj);
            if (z9) {
                fileSystem2 = fileSystem;
                eVar2 = eVar;
                z7 = z5;
            } else {
                anonymousClass1.L$0 = fVar;
                fileSystem2 = fileSystem;
                anonymousClass1.L$1 = fileSystem2;
                eVar2 = eVar;
                anonymousClass1.L$2 = eVar2;
                anonymousClass1.L$3 = path2;
                z7 = z5;
                anonymousClass1.Z$0 = z7;
                anonymousClass1.Z$1 = z9;
                anonymousClass1.label = 1;
                if (fVar.a(path2, anonymousClass1) == objB) {
                    return objB;
                }
            }
            fVar2 = fVar;
            z8 = z7;
            fileSystem3 = fileSystem2;
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                    return q.f10980a;
                }
                boolean z10 = anonymousClass1.Z$1;
                boolean z11 = anonymousClass1.Z$0;
                Iterator<Path> it = (Iterator) anonymousClass1.L$4;
                Path path3 = (Path) anonymousClass1.L$3;
                kotlin.collections.e eVar3 = (kotlin.collections.e) anonymousClass1.L$2;
                FileSystem fileSystem4 = (FileSystem) anonymousClass1.L$1;
                f fVar3 = (f) anonymousClass1.L$0;
                try {
                    l.b(obj);
                    while (it.hasNext()) {
                        Path next = it.next();
                        boolean z12 = z10;
                        anonymousClass1.L$0 = fVar3;
                        anonymousClass1.L$1 = fileSystem4;
                        anonymousClass1.L$2 = eVar3;
                        anonymousClass1.L$3 = path3;
                        anonymousClass1.L$4 = it;
                        anonymousClass1.Z$0 = z11;
                        anonymousClass1.Z$1 = z10;
                        anonymousClass1.label = 2;
                        if (collectRecursively(fVar3, fileSystem4, eVar3, next, z11, z12, anonymousClass1) == objB) {
                            return objB;
                        }
                    }
                    eVar3.m();
                    z9 = z10;
                    path2 = path3;
                    fVar2 = fVar3;
                    if (z9) {
                        return q.f10980a;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    if (fVar2.a(path2, anonymousClass1) == objB) {
                        return objB;
                    }
                    return q.f10980a;
                } catch (Throwable th) {
                    th = th;
                    eVar3.m();
                    throw th;
                }
            }
            boolean z13 = anonymousClass1.Z$1;
            boolean z14 = anonymousClass1.Z$0;
            Path path4 = (Path) anonymousClass1.L$3;
            eVar2 = (kotlin.collections.e) anonymousClass1.L$2;
            fileSystem3 = (FileSystem) anonymousClass1.L$1;
            fVar2 = (f) anonymousClass1.L$0;
            l.b(obj);
            z9 = z13;
            z8 = z14;
            path2 = path4;
        }
        List<Path> listListOrNull = fileSystem3.listOrNull(path2);
        if (listListOrNull == null) {
            listListOrNull = n.f();
        }
        if (!listListOrNull.isEmpty()) {
            Path path5 = path2;
            int i8 = 0;
            while (true) {
                if (z8 && eVar2.contains(path5)) {
                    throw new IOException("symlink cycle at " + path2);
                }
                Path pathSymlinkTarget = symlinkTarget(fileSystem3, path5);
                if (pathSymlinkTarget == null) {
                    break;
                }
                i8++;
                path5 = pathSymlinkTarget;
            }
        }
        if (z9) {
        }
    }

    public static final void commonCopy(FileSystem fileSystem, Path path, Path path2) {
        Long lValueOf;
        Long lValueOf2;
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "source");
        kotlin.jvm.internal.l.d(path2, "target");
        Source source = fileSystem.source(path);
        Throwable th = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path2));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source));
                th = null;
            } catch (Throwable th2) {
                th = th2;
                lValueOf2 = null;
            }
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    } else {
                        b.a(th, th3);
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            lValueOf = null;
        }
        if (th != null) {
            throw th;
        }
        kotlin.jvm.internal.l.b(lValueOf2);
        lValueOf = Long.valueOf(lValueOf2.longValue());
        if (source != null) {
            try {
                source.close();
            } catch (Throwable th5) {
                if (th == null) {
                    th = th5;
                } else {
                    b.a(th, th5);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        kotlin.jvm.internal.l.b(lValueOf);
    }

    public static final void commonCreateDirectories(FileSystem fileSystem, Path path, boolean z5) {
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "dir");
        kotlin.collections.e eVar = new kotlin.collections.e();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            eVar.c(pathParent);
        }
        if (z5 && eVar.isEmpty()) {
            throw new IOException(path + " already exist.");
        }
        Iterator<E> it = eVar.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(FileSystem fileSystem, Path path, boolean z5) {
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "fileOrDirectory");
        Iterator it = h.b(new _FileSystemKt$commonDeleteRecursively$sequence$1(fileSystem, path, null)).iterator();
        while (it.hasNext()) {
            fileSystem.delete((Path) it.next(), z5 && !it.hasNext());
        }
    }

    public static final boolean commonExists(FileSystem fileSystem, Path path) {
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final t4.d commonListRecursively(FileSystem fileSystem, Path path, boolean z5) {
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "dir");
        return h.b(new C03881(path, fileSystem, z5, null));
    }

    public static final FileMetadata commonMetadata(FileSystem fileSystem, Path path) throws FileNotFoundException {
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public static final Path symlinkTarget(FileSystem fileSystem, Path path) {
        kotlin.jvm.internal.l.d(fileSystem, "<this>");
        kotlin.jvm.internal.l.d(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        kotlin.jvm.internal.l.b(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
