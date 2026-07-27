package com.baseflow.permissionhandler;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baseflow.permissionhandler.a;
import com.baseflow.permissionhandler.n;
import com.baseflow.permissionhandler.p;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class l implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f6229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f6230c;
    private final p d;

    @Nullable
    private Activity e;

    l(Context context, a aVar, n nVar, p pVar) {
        this.f6228a = context;
        this.f6229b = aVar;
        this.f6230c = nVar;
        this.d = pVar;
    }

    public void i(@Nullable Activity activity) {
        this.e = activity;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull final MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "checkServiceStatus":
                int i = Integer.parseInt(methodCall.arguments.toString());
                p pVar = this.d;
                Context context = this.f6228a;
                Objects.requireNonNull(result);
                pVar.a(i, context, new p.a() { // from class: com.baseflow.permissionhandler.c
                    @Override // com.baseflow.permissionhandler.p.a
                    public final void a(int i2) {
                        result.success(Integer.valueOf(i2));
                    }
                }, new b() { // from class: com.baseflow.permissionhandler.d
                    @Override // com.baseflow.permissionhandler.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, null);
                    }
                });
                break;
            case "shouldShowRequestPermissionRationale":
                int i2 = Integer.parseInt(methodCall.arguments.toString());
                n nVar = this.f6230c;
                Activity activity = this.e;
                Objects.requireNonNull(result);
                nVar.g(i2, activity, new n.c() { // from class: com.baseflow.permissionhandler.h
                    @Override // com.baseflow.permissionhandler.n.c
                    public final void a(boolean z) {
                        result.success(Boolean.valueOf(z));
                    }
                }, new b() { // from class: com.baseflow.permissionhandler.i
                    @Override // com.baseflow.permissionhandler.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, null);
                    }
                });
                break;
            case "checkPermissionStatus":
                int i3 = Integer.parseInt(methodCall.arguments.toString());
                n nVar2 = this.f6230c;
                Context context2 = this.f6228a;
                Objects.requireNonNull(result);
                nVar2.c(i3, context2, new n.a() { // from class: com.baseflow.permissionhandler.e
                    @Override // com.baseflow.permissionhandler.n.a
                    public final void a(int i4) {
                        result.success(Integer.valueOf(i4));
                    }
                });
                break;
            case "openAppSettings":
                a aVar = this.f6229b;
                Context context3 = this.f6228a;
                Objects.requireNonNull(result);
                aVar.a(context3, new a.InterfaceC0125a() { // from class: com.baseflow.permissionhandler.j
                    @Override // com.baseflow.permissionhandler.a.InterfaceC0125a
                    public final void a(boolean z) {
                        result.success(Boolean.valueOf(z));
                    }
                }, new b() { // from class: com.baseflow.permissionhandler.k
                    @Override // com.baseflow.permissionhandler.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, null);
                    }
                });
                break;
            case "requestPermissions":
                List<Integer> list = (List) methodCall.arguments();
                n nVar3 = this.f6230c;
                Activity activity2 = this.e;
                Objects.requireNonNull(result);
                nVar3.requestPermissions(list, activity2, new n.b() { // from class: com.baseflow.permissionhandler.f
                    @Override // com.baseflow.permissionhandler.n.b
                    public final void onSuccess(Map map) {
                        result.success(map);
                    }
                }, new b() { // from class: com.baseflow.permissionhandler.g
                    @Override // com.baseflow.permissionhandler.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, null);
                    }
                });
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
