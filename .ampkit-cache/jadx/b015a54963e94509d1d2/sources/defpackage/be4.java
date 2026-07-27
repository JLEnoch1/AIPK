package defpackage;

import android.view.Window;

/* JADX INFO: loaded from: classes5.dex */
public class be4 extends ud4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f2086b;

    public be4(Window.Callback callback, Runnable runnable) {
        super(callback);
        this.f2086b = runnable;
    }

    @Override // defpackage.ud4, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        this.f2086b.run();
    }
}
