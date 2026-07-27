package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ll0<T extends Drawable> implements g73<T>, zk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f23940a;

    public ll0(T t) {
        this.f23940a = (T) pz2.d(t);
    }

    @Override // defpackage.g73
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f23940a.getConstantState();
        return constantState == null ? this.f23940a : (T) constantState.newDrawable();
    }

    public void initialize() {
        T t = this.f23940a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).e().prepareToDraw();
        }
    }
}
