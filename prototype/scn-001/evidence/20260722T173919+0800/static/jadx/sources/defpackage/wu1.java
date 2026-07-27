package defpackage;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.collections.g0;
import kotlin.collections.h0;

/* JADX INFO: loaded from: classes5.dex */
public final class wu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wu1 f27556a = new wu1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final LinkOption[] f27557b = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LinkOption[] f27558c = new LinkOption[0];
    private static final Set<FileVisitOption> d = h0.d();
    private static final Set<FileVisitOption> e = g0.c(FileVisitOption.FOLLOW_LINKS);

    private wu1() {
    }

    public final LinkOption[] a(boolean z) {
        return z ? f27558c : f27557b;
    }

    public final Set<FileVisitOption> b(boolean z) {
        return z ? e : d;
    }
}
