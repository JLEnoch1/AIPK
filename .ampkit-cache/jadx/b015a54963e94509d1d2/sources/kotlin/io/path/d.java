package kotlin.io.path;

import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import defpackage.pn1;
import java.nio.file.Path;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f23469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f23470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f23471c;
    private Iterator<d> d;

    public d(Path path, Object obj, d dVar) {
        pn1.f(path, FileAttachment.KEY_PATH);
        this.f23469a = path;
        this.f23470b = obj;
        this.f23471c = dVar;
    }

    public final Iterator<d> a() {
        return this.d;
    }

    public final Object b() {
        return this.f23470b;
    }

    public final d c() {
        return this.f23471c;
    }

    public final Path d() {
        return this.f23469a;
    }

    public final void e(Iterator<d> it) {
        this.d = it;
    }
}
