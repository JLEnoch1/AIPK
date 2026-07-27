package defpackage;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class ua2 extends bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final MethodCall f26739b;

    class a implements on2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MethodChannel.Result f26740a;

        a(MethodChannel.Result result) {
            this.f26740a = result;
        }

        @Override // defpackage.on2
        public void error(String str, String str2, Object obj) {
            this.f26740a.error(str, str2, obj);
        }

        @Override // defpackage.on2
        public void success(Object obj) {
            this.f26740a.success(obj);
        }
    }

    public ua2(MethodCall methodCall, MethodChannel.Result result) {
        this.f26739b = methodCall;
        this.f26738a = new a(result);
    }

    @Override // defpackage.nn2
    public <T> T a(String str) {
        return (T) this.f26739b.argument(str);
    }

    @Override // defpackage.nn2
    public boolean c(String str) {
        return this.f26739b.hasArgument(str);
    }

    @Override // defpackage.nn2
    public String getMethod() {
        return this.f26739b.method;
    }

    @Override // defpackage.bl
    public on2 k() {
        return this.f26738a;
    }
}
