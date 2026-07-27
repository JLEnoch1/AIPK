package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import de.mintware.barcode_scan.ChannelHandler;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;

/* JADX INFO: loaded from: classes5.dex */
public final class ek implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f20510c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private ChannelHandler f20511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private e4 f20512b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        if (this.f20511a == null) {
            return;
        }
        e4 e4Var = this.f20512b;
        pn1.c(e4Var);
        activityPluginBinding.addActivityResultListener(e4Var);
        e4 e4Var2 = this.f20512b;
        pn1.c(e4Var2);
        activityPluginBinding.addRequestPermissionsResultListener(e4Var2);
        e4 e4Var3 = this.f20512b;
        pn1.c(e4Var3);
        e4Var3.b(activityPluginBinding.getActivity());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        e4 e4Var = new e4(flutterPluginBinding.getApplicationContext(), null, 2, null);
        this.f20512b = e4Var;
        pn1.c(e4Var);
        ChannelHandler channelHandler = new ChannelHandler(e4Var);
        this.f20511a = channelHandler;
        pn1.c(channelHandler);
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "flutterPluginBinding.binaryMessenger");
        channelHandler.b(binaryMessenger);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        if (this.f20511a == null) {
            return;
        }
        e4 e4Var = this.f20512b;
        pn1.c(e4Var);
        e4Var.b(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        ChannelHandler channelHandler = this.f20511a;
        if (channelHandler == null) {
            return;
        }
        pn1.c(channelHandler);
        channelHandler.c();
        this.f20511a = null;
        this.f20512b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        onAttachedToActivity(activityPluginBinding);
    }
}
