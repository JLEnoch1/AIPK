package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.simform.audio_waveforms.DurationType;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ei implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f20488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaRecorder f20489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f20490c;
    private qh d;
    private String e;
    private int f;
    private int g;
    private Context j;
    private int h = 16000;
    private int i = 64000;
    private Map<String, mh> k = new LinkedHashMap();

    @RequiresApi(21)
    private final void a(MethodChannel.Result result, int i, int i2, int i3, int i4) {
        qh qhVar;
        qh qhVar2;
        try {
            this.f20489b = new MediaRecorder();
        } catch (Exception unused) {
            Log.e("AudioWaveforms", "Failed to initialise Recorder");
        }
        if (this.e != null) {
            qh qhVar3 = this.d;
            if (qhVar3 == null) {
                pn1.x("audioRecorder");
                qhVar = null;
            } else {
                qhVar = qhVar3;
            }
            String str = this.e;
            pn1.c(str);
            qhVar.e(str, result, this.f20489b, i, i2, i3, i4);
            return;
        }
        Activity activity = this.f20490c;
        try {
            this.e = File.createTempFile(new SimpleDateFormat("dd-MM-yy-hh-mm-ss", Locale.US).format(new Date()), ".aac", activity != null ? activity.getCacheDir() : null).getPath();
            qh qhVar4 = this.d;
            if (qhVar4 == null) {
                pn1.x("audioRecorder");
                qhVar2 = null;
            } else {
                qhVar2 = qhVar4;
            }
            String str2 = this.e;
            pn1.c(str2);
            qhVar2.e(str2, result, this.f20489b, i, i2, i3, i4);
        } catch (IOException unused2) {
            Log.e("AudioWaveforms", "Failed to create file");
        }
    }

    private final void b(String str) {
        if (this.k.get(str) == null) {
            Context context = this.j;
            MethodChannel methodChannel = null;
            if (context == null) {
                pn1.x("applicationContext");
                context = null;
            }
            MethodChannel methodChannel2 = this.f20488a;
            if (methodChannel2 == null) {
                pn1.x("channel");
            } else {
                methodChannel = methodChannel2;
            }
            this.k.put(str, new mh(context, methodChannel, str));
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.f20490c = activityPluginBinding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "simform_audio_waveforms_plugin/methods");
        this.f20488a = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.d = new qh();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.applicationContext");
        this.j = applicationContext;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        MediaRecorder mediaRecorder = this.f20489b;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        this.f20489b = null;
        this.f20490c = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f20490c = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f20488a;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    @RequiresApi(24)
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        String str = methodCall.method;
        if (str != null) {
            qh qhVar = null;
            qh qhVar2 = null;
            qh qhVar3 = null;
            qh qhVar4 = null;
            qh qhVar5 = null;
            switch (str.hashCode()) {
                case -1959921181:
                    if (str.equals("startPlayer")) {
                        Integer num = (Integer) methodCall.argument("finishMode");
                        String str2 = (String) methodCall.argument("playerKey");
                        if (str2 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        mh mhVar = this.k.get(str2);
                        if (mhVar != null) {
                            mhVar.o(result, Integer.valueOf(num != null ? num.intValue() : 2));
                            return;
                        }
                        return;
                    }
                    break;
                case -1899438985:
                    if (str.equals("pausePlayer")) {
                        String str3 = (String) methodCall.argument("playerKey");
                        if (str3 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        mh mhVar2 = this.k.get(str3);
                        if (mhVar2 != null) {
                            mhVar2.k(result);
                            return;
                        }
                        return;
                    }
                    break;
                case -1715853748:
                    if (str.equals("getDecibel")) {
                        qh qhVar6 = this.d;
                        if (qhVar6 == null) {
                            pn1.x("audioRecorder");
                        } else {
                            qhVar = qhVar6;
                        }
                        qhVar.b(result, this.f20489b);
                        return;
                    }
                    break;
                case -1442839165:
                    if (str.equals("stopPlayer")) {
                        String str4 = (String) methodCall.argument("playerKey");
                        if (str4 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        mh mhVar3 = this.k.get(str4);
                        if (mhVar3 != null) {
                            mhVar3.q(result);
                            return;
                        }
                        return;
                    }
                    break;
                case -1421947749:
                    if (str.equals("pauseRecording")) {
                        qh qhVar7 = this.d;
                        if (qhVar7 == null) {
                            pn1.x("audioRecorder");
                        } else {
                            qhVar5 = qhVar7;
                        }
                        qhVar5.g(result, this.f20489b);
                        return;
                    }
                    break;
                case -1335475597:
                    if (str.equals("stopAllPlayers")) {
                        Iterator<Map.Entry<String, mh>> it = this.k.entrySet().iterator();
                        while (it.hasNext()) {
                            String key = it.next().getKey();
                            mh mhVar4 = this.k.get(key);
                            if (mhVar4 != null) {
                                mhVar4.q(result);
                            }
                            this.k.put(key, null);
                        }
                        result.success(Boolean.TRUE);
                        return;
                    }
                    break;
                case -1018136561:
                    if (str.equals("stopRecording")) {
                        qh qhVar8 = this.d;
                        if (qhVar8 == null) {
                            pn1.x("audioRecorder");
                            qhVar8 = null;
                        }
                        MediaRecorder mediaRecorder = this.f20489b;
                        String str5 = this.e;
                        pn1.c(str5);
                        qhVar8.j(result, mediaRecorder, str5);
                        this.f20489b = null;
                        return;
                    }
                    break;
                case -906224877:
                    if (str.equals("seekTo")) {
                        if (Build.VERSION.SDK_INT < 26) {
                            Log.e("AudioWaveforms", "Minimum android O is required for seekTo function to works");
                            return;
                        }
                        Integer num2 = (Integer) methodCall.argument(NotificationCompat.CATEGORY_PROGRESS);
                        String str6 = (String) methodCall.argument("playerKey");
                        if (str6 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        mh mhVar5 = this.k.get(str6);
                        if (mhVar5 != null) {
                            mhVar5.m(result, num2 != null ? Long.valueOf(num2.intValue()) : null);
                            return;
                        }
                        return;
                    }
                    break;
                case 85887754:
                    if (str.equals("getDuration")) {
                        Integer num3 = (Integer) methodCall.argument("durationType");
                        DurationType durationType = (num3 != null && num3.intValue() == 0) ? DurationType.Current : DurationType.Max;
                        String str7 = (String) methodCall.argument("playerKey");
                        if (str7 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        mh mhVar6 = this.k.get(str7);
                        if (mhVar6 != null) {
                            mhVar6.j(result, durationType);
                            return;
                        }
                        return;
                    }
                    break;
                case 639215535:
                    if (str.equals("startRecording")) {
                        qh qhVar9 = this.d;
                        if (qhVar9 == null) {
                            pn1.x("audioRecorder");
                        } else {
                            qhVar4 = qhVar9;
                        }
                        qhVar4.i(result, this.f20489b);
                        return;
                    }
                    break;
                case 670514716:
                    if (str.equals("setVolume")) {
                        Float f = (Float) methodCall.argument("volume");
                        String str8 = (String) methodCall.argument("playerKey");
                        if (str8 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        mh mhVar7 = this.k.get(str8);
                        if (mhVar7 != null) {
                            mhVar7.n(f, result);
                            return;
                        }
                        return;
                    }
                    break;
                case 686218487:
                    if (str.equals("checkPermission")) {
                        qh qhVar10 = this.d;
                        if (qhVar10 == null) {
                            pn1.x("audioRecorder");
                        } else {
                            qhVar3 = qhVar10;
                        }
                        qhVar3.a(result, this.f20490c);
                        return;
                    }
                    break;
                case 1111930948:
                    if (str.equals("resumeRecording")) {
                        qh qhVar11 = this.d;
                        if (qhVar11 == null) {
                            pn1.x("audioRecorder");
                        } else {
                            qhVar2 = qhVar11;
                        }
                        qhVar2.h(result, this.f20489b);
                        return;
                    }
                    break;
                case 1115124424:
                    if (str.equals("preparePlayer")) {
                        String str9 = (String) methodCall.argument(FileAttachment.KEY_PATH);
                        Double d = (Double) methodCall.argument("volume");
                        String str10 = (String) methodCall.argument("playerKey");
                        if (str10 == null) {
                            result.error("AudioWaveforms", "Player key can't be null", "");
                            return;
                        }
                        b(str10);
                        mh mhVar8 = this.k.get(str10);
                        if (mhVar8 != null) {
                            mhVar8.l(result, str9, d != null ? Float.valueOf((float) d.doubleValue()) : null);
                            return;
                        }
                        return;
                    }
                    break;
                case 1467638254:
                    if (str.equals("initRecorder")) {
                        this.e = (String) methodCall.argument(FileAttachment.KEY_PATH);
                        Integer num4 = (Integer) methodCall.argument("encoder");
                        this.f = num4 != null ? num4.intValue() : 0;
                        Integer num5 = (Integer) methodCall.argument("outputFormat");
                        this.g = num5 != null ? num5.intValue() : 0;
                        Integer num6 = (Integer) methodCall.argument("sampleRate");
                        this.h = num6 != null ? num6.intValue() : 16000;
                        Integer num7 = (Integer) methodCall.argument("bitRate");
                        int iIntValue = num7 != null ? num7.intValue() : 64000;
                        this.i = iIntValue;
                        a(result, this.f, this.g, this.h, iIntValue);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.f20490c = activityPluginBinding.getActivity();
    }
}
