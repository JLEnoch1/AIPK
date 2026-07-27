package defpackage;

import com.baseflow.geolocator.errors.ErrorCodes;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes2.dex */
public class u01 implements qy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel.Result f26649a;

    public u01(MethodChannel.Result result) {
        this.f26649a = result;
    }

    @Override // defpackage.qy1
    public void a(boolean z) {
        this.f26649a.success(Boolean.valueOf(z));
    }

    @Override // defpackage.qy1
    public void b(ErrorCodes errorCodes) {
        this.f26649a.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }
}
