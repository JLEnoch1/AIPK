package defpackage;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class ga1 extends ll0<GifDrawable> {
    public ga1(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // defpackage.g73
    public void a() {
        ((GifDrawable) this.f23940a).stop();
        ((GifDrawable) this.f23940a).k();
    }

    @Override // defpackage.g73
    @NonNull
    public Class<GifDrawable> b() {
        return GifDrawable.class;
    }

    @Override // defpackage.g73
    public int getSize() {
        return ((GifDrawable) this.f23940a).i();
    }

    @Override // defpackage.ll0, defpackage.zk1
    public void initialize() {
        ((GifDrawable) this.f23940a).e().prepareToDraw();
    }
}
