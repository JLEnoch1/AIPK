package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class fa1 implements m73<GifDrawable> {
    @Override // defpackage.m73
    @NonNull
    public EncodeStrategy b(@NonNull po2 po2Var) {
        return EncodeStrategy.SOURCE;
    }

    @Override // defpackage.no0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull g73<GifDrawable> g73Var, @NonNull File file, @NonNull po2 po2Var) throws Throwable {
        try {
            er.f(g73Var.get().c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
