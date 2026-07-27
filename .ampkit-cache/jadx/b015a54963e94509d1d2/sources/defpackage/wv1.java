package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class wv1 extends cw1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AssetManager f27563c;

    public wv1(Executor executor, dy2 dy2Var, AssetManager assetManager) {
        super(executor, dy2Var);
        this.f27563c = assetManager;
    }

    private static String f(ImageRequest imageRequest) {
        return imageRequest.o().getPath().substring(1);
    }

    private int g(ImageRequest imageRequest) {
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        try {
            assetFileDescriptorOpenFd = this.f27563c.openFd(f(imageRequest));
            int length = (int) assetFileDescriptorOpenFd.getLength();
            try {
                assetFileDescriptorOpenFd.close();
            } catch (IOException unused) {
            }
            return length;
        } catch (IOException unused2) {
            if (assetFileDescriptorOpenFd == null) {
                return -1;
            }
            try {
                assetFileDescriptorOpenFd.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        } catch (Throwable th) {
            if (assetFileDescriptorOpenFd != null) {
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        return d(this.f27563c.open(f(imageRequest), 2), g(imageRequest));
    }

    @Override // defpackage.cw1
    protected String e() {
        return "LocalAssetFetchProducer";
    }
}
