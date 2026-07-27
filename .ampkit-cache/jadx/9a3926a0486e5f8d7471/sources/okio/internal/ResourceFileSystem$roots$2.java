package okio.internal;

import h4.j;
import java.util.List;
import kotlin.jvm.internal.m;
import p4.a;

/* JADX INFO: loaded from: classes.dex */
final class ResourceFileSystem$roots$2 extends m implements a {
    final /* synthetic */ ClassLoader $classLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResourceFileSystem$roots$2(ClassLoader classLoader) {
        super(0);
        this.$classLoader = classLoader;
    }

    @Override // p4.a
    public final List<j> invoke() {
        return ResourceFileSystem.Companion.toClasspathRoots(this.$classLoader);
    }
}
