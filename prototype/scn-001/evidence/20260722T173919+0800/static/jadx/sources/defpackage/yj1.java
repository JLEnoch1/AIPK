package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public interface yj1 {
    void a();

    Point b(Context context, Uri uri) throws Exception;

    Bitmap c(Rect rect, int i);

    boolean isReady();
}
