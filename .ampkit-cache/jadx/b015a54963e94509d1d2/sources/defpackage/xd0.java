package defpackage;

import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class xd0 implements bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static xd0 f27729a;

    protected xd0() {
    }

    public static synchronized xd0 f() {
        if (f27729a == null) {
            f27729a = new xd0();
        }
        return f27729a;
    }

    @Override // defpackage.bs
    public xr a(ImageRequest imageRequest, Object obj) {
        String string = e(imageRequest.o()).toString();
        imageRequest.l();
        return new un(string, null, imageRequest.m(), imageRequest.c(), null, null, obj);
    }

    @Override // defpackage.bs
    public xr b(ImageRequest imageRequest, Uri uri, @Nullable Object obj) {
        return new nl3(e(uri).toString());
    }

    @Override // defpackage.bs
    public xr c(ImageRequest imageRequest, Object obj) {
        xr xrVar;
        String name;
        oy2 oy2VarF = imageRequest.f();
        if (oy2VarF != null) {
            xr xrVarC = oy2VarF.c();
            name = oy2VarF.getClass().getName();
            xrVar = xrVarC;
        } else {
            xrVar = null;
            name = null;
        }
        String string = e(imageRequest.o()).toString();
        imageRequest.l();
        return new un(string, null, imageRequest.m(), imageRequest.c(), xrVar, name, obj);
    }

    @Override // defpackage.bs
    public xr d(ImageRequest imageRequest, @Nullable Object obj) {
        return b(imageRequest, imageRequest.o(), obj);
    }

    protected Uri e(Uri uri) {
        return uri;
    }
}
