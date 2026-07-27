package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class lw1 extends cw1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Resources f24038c;

    public lw1(Executor executor, dy2 dy2Var, Resources resources) {
        super(executor, dy2Var);
        this.f24038c = resources;
    }

    private int f(ImageRequest imageRequest) {
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = null;
        try {
            assetFileDescriptorOpenRawResourceFd = this.f24038c.openRawResourceFd(g(imageRequest));
            int length = (int) assetFileDescriptorOpenRawResourceFd.getLength();
            try {
                assetFileDescriptorOpenRawResourceFd.close();
            } catch (IOException unused) {
            }
            return length;
        } catch (Resources.NotFoundException unused2) {
            if (assetFileDescriptorOpenRawResourceFd == null) {
                return -1;
            }
            try {
                assetFileDescriptorOpenRawResourceFd.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        } catch (Throwable th) {
            if (assetFileDescriptorOpenRawResourceFd != null) {
                try {
                    assetFileDescriptorOpenRawResourceFd.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    private static int g(ImageRequest imageRequest) {
        return Integer.parseInt(imageRequest.o().getPath().substring(1));
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        return d(this.f24038c.openRawResource(g(imageRequest)), f(imageRequest));
    }

    @Override // defpackage.cw1
    protected String e() {
        return "LocalResourceFetchProducer";
    }
}
