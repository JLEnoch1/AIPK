package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeCloseImageReaderProxy f1341a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f1341a.safeClose();
    }
}
