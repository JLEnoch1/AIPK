package e3;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f9690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0159a f9691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9692c;

    /* JADX INFO: renamed from: e3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0159a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0159a interfaceC0159a, Typeface typeface) {
        this.f9690a = typeface;
        this.f9691b = interfaceC0159a;
    }

    private void d(Typeface typeface) {
        if (this.f9692c) {
            return;
        }
        this.f9691b.a(typeface);
    }

    @Override // e3.f
    public void a(int i6) {
        d(this.f9690a);
    }

    @Override // e3.f
    public void b(Typeface typeface, boolean z5) {
        d(typeface);
    }

    public void c() {
        this.f9692c = true;
    }
}
