package defpackage;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class hi3 extends cl {
    public hi3(ImageRequest imageRequest, c13 c13Var) {
        this(imageRequest, c13Var.getId(), c13Var.e(), c13Var.a(), c13Var.f(), c13Var.d(), c13Var.b(), c13Var.getPriority());
    }

    public hi3(ImageRequest imageRequest, String str, f13 f13Var, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority) {
        super(imageRequest, str, f13Var, obj, requestLevel, z, z2, priority);
    }
}
