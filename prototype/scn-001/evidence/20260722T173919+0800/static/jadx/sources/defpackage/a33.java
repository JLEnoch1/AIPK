package defpackage;

import android.content.ContentResolver;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class a33 extends cw1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f1164c;

    public a33(Executor executor, dy2 dy2Var, ContentResolver contentResolver) {
        super(executor, dy2Var);
        this.f1164c = contentResolver;
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        return d(this.f1164c.openInputStream(imageRequest.o()), -1);
    }

    @Override // defpackage.cw1
    protected String e() {
        return "QualifiedResourceFetchProducer";
    }
}
