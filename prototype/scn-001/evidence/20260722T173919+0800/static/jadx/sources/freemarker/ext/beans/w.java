package freemarker.ext.beans;

import java.lang.ref.WeakReference;
import org.zeroturnaround.javarebel.ClassEventListener;
import org.zeroturnaround.javarebel.ReloaderFactory;

/* JADX INFO: loaded from: classes5.dex */
class w implements m {

    private static class a implements ClassEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f21282a;

        a(n nVar) {
            this.f21282a = new WeakReference(nVar);
        }
    }

    w() {
    }

    @Override // freemarker.ext.beans.m
    public void a(n nVar) {
        ReloaderFactory.getInstance().addClassReloadListener(new a(nVar));
    }
}
