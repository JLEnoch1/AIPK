package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;
import com.umeng.analytics.pro.bx;
import java.io.IOException;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zv1 extends cw1 implements fx3<io0> {
    private static final Class<?> d = zv1.class;
    private static final String[] e = {bx.d, "_data"};
    private static final String[] f = {"_data"};
    private static final Rect g = new Rect(0, 0, 512, 384);
    private static final Rect h = new Rect(0, 0, 96, 96);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f28793c;

    public zv1(Executor executor, dy2 dy2Var, ContentResolver contentResolver) {
        super(executor, dy2Var);
        this.f28793c = contentResolver;
    }

    @Nullable
    private io0 f(Uri uri, b73 b73Var) throws IOException {
        Cursor cursorQuery = this.f28793c.query(uri, e, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (cursorQuery.getCount() == 0) {
                return null;
            }
            cursorQuery.moveToFirst();
            cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        Uri uriO = imageRequest.o();
        if (r44.f(uriO)) {
            imageRequest.l();
            io0 io0VarF = f(uriO, null);
            if (io0VarF != null) {
                return io0VarF;
            }
        }
        return null;
    }

    @Override // defpackage.cw1
    protected String e() {
        return "LocalContentUriThumbnailFetchProducer";
    }
}
