package defpackage;

import com.facebook.imagepipeline.request.ImageRequest;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class dw1 extends cw1 {
    public dw1(Executor executor, dy2 dy2Var) {
        super(executor, dy2Var);
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        return d(new FileInputStream(imageRequest.n().toString()), (int) imageRequest.n().length());
    }

    @Override // defpackage.cw1
    protected String e() {
        return "LocalFileFetchProducer";
    }
}
