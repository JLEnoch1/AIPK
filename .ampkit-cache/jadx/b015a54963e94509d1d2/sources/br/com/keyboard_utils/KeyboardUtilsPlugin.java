package br.com.keyboard_utils;

import android.app.Activity;
import br.com.keyboard_utils.manager.KeyboardUtilsImpl;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.jt1;
import defpackage.k34;
import defpackage.ks0;
import defpackage.lt1;
import defpackage.pn1;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: classes.dex */
public final class KeyboardUtilsPlugin implements FlutterPlugin, ActivityAware, EventChannel.StreamHandler {
    public static final a f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private lt1 f2216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlutterPlugin.FlutterPluginBinding f2217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityPluginBinding f2218c;
    private Activity d;
    private EventChannel e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final void a(Activity activity, BinaryMessenger binaryMessenger) {
        if (this.e == null) {
            EventChannel eventChannel = new EventChannel(binaryMessenger, "keyboard_utils");
            this.e = eventChannel;
            eventChannel.setStreamHandler(this);
        }
        this.d = activity;
        if (activity != null) {
            lt1 lt1Var = this.f2216a;
            if (lt1Var != null) {
                lt1Var.dispose();
            }
            Activity activity2 = this.d;
            pn1.c(activity2);
            KeyboardUtilsImpl keyboardUtilsImpl = new KeyboardUtilsImpl(activity2);
            this.f2216a = keyboardUtilsImpl;
            keyboardUtilsImpl.start();
        }
    }

    private final void b() {
        this.e = null;
        this.f2218c = null;
        lt1 lt1Var = this.f2216a;
        if (lt1Var != null) {
            lt1Var.dispose();
        }
        this.f2216a = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.f2218c = activityPluginBinding;
        if (this.f2217b != null) {
            Activity activity = activityPluginBinding.getActivity();
            FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.f2217b;
            pn1.c(flutterPluginBinding);
            BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
            pn1.e(binaryMessenger, "flutterPluginBinding!!.binaryMessenger");
            a(activity, binaryMessenger);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        this.f2217b = flutterPluginBinding;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "binding.binaryMessenger");
        a(null, binaryMessenger);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        b();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        this.f2217b = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, final EventChannel.EventSink eventSink) {
        final Activity activity = this.d;
        if (activity != null) {
            lt1 lt1Var = this.f2216a;
            if (lt1Var != null) {
                lt1Var.a(new e31<Integer, k34>() { // from class: br.com.keyboard_utils.KeyboardUtilsPlugin$onListen$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
                        invoke(num.intValue());
                        return k34.f23233a;
                    }

                    public final void invoke(int i) {
                        jt1 jt1Var = new jt1(true, ks0.a(i, activity));
                        EventChannel.EventSink eventSink2 = eventSink;
                        if (eventSink2 != null) {
                            eventSink2.success(jt1Var.a());
                        }
                    }
                });
            }
            lt1 lt1Var2 = this.f2216a;
            if (lt1Var2 != null) {
                lt1Var2.b(new c31<k34>() { // from class: br.com.keyboard_utils.KeyboardUtilsPlugin$onListen$1$2
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        jt1 jt1Var = new jt1(false, 0);
                        EventChannel.EventSink eventSink2 = eventSink;
                        if (eventSink2 != null) {
                            eventSink2.success(jt1Var.a());
                        }
                    }
                });
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        onAttachedToActivity(activityPluginBinding);
    }
}
