package kotlin.io.path;

import defpackage.nh3;
import defpackage.wu1;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.collections.k;

/* JADX INFO: loaded from: classes5.dex */
public final class PathTreeWalk implements nh3<Path> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f23460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathWalkOption[] f23461b;

    private final Iterator<Path> e() {
        return kotlin.sequences.e.a(new PathTreeWalk$bfsIterator$1(this, null));
    }

    private final Iterator<Path> f() {
        return kotlin.sequences.e.a(new PathTreeWalk$dfsIterator$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g() {
        return k.p(this.f23461b, PathWalkOption.FOLLOW_LINKS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        return k.p(this.f23461b, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkOption[] i() {
        return wu1.f27556a.a(g());
    }

    private final boolean j() {
        return k.p(this.f23461b, PathWalkOption.BREADTH_FIRST);
    }

    @Override // defpackage.nh3
    public Iterator<Path> iterator() {
        return j() ? e() : f();
    }
}
