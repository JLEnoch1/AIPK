package defpackage;

import freemarker.ext.beans.f;
import freemarker.template.a;

/* JADX INFO: loaded from: classes5.dex */
public class tj4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f26518b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f26519a;

    public static tj4 a() {
        Object obj = f26518b.get();
        return obj != null ? (tj4) obj : new tj4();
    }

    public f b() {
        if (this.f26519a == null) {
            this.f26519a = new f(a.H0);
        }
        return this.f26519a;
    }
}
