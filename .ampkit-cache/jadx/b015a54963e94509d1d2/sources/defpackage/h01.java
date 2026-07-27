package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.litepal_n.parser.LitePalParser;
import com.umeng.analytics.pro.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class h01 implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f21703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f21704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f21705c;
    private i01 d;
    private in1 e;
    private FlutterPlugin.FlutterPluginBinding f;

    private final void a(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        String str = methodCall.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            in1 in1Var = null;
            Context context = null;
            i01 i01Var = null;
            if (iHashCode == -739839683) {
                if (str.equals("pickFile")) {
                    in1 in1Var2 = this.e;
                    if (in1Var2 == null) {
                        pn1.x("internalFilePickerPlugin");
                    } else {
                        in1Var = in1Var2;
                    }
                    in1Var.g(methodCall, result);
                    return;
                }
                return;
            }
            if (iHashCode == -505062682) {
                if (str.equals("openFile")) {
                    i01 i01Var2 = this.d;
                    if (i01Var2 == null) {
                        pn1.x("previewPlugin");
                    } else {
                        i01Var = i01Var2;
                    }
                    i01Var.a(methodCall, result);
                    return;
                }
                return;
            }
            if (iHashCode == 422297682 && str.equals("openByOtherApp")) {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.setAction("android.intent.action.VIEW");
                String str2 = (String) methodCall.argument("filePath");
                if (str2 != null) {
                    if (str2.length() == 0) {
                        return;
                    }
                    File file = new File(str2);
                    if (file.exists()) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                            Context context2 = this.f21704b;
                            if (context2 == null) {
                                pn1.x(f.X);
                                context2 = null;
                            }
                            StringBuilder sb = new StringBuilder();
                            Context context3 = this.f21704b;
                            if (context3 == null) {
                                pn1.x(f.X);
                                context3 = null;
                            }
                            sb.append(context3.getApplicationContext().getPackageName());
                            sb.append(".zcy.app.fileprovider");
                            Uri uriForFile = FileProvider.getUriForFile(context2, sb.toString(), file);
                            pn1.e(uriForFile, "getUriForFile(context, c….app.fileprovider\", file)");
                            intent.setDataAndType(uriForFile, b(str2));
                        } else {
                            intent.setDataAndType(Uri.fromFile(file), b(str2));
                        }
                        Context context4 = this.f21704b;
                        if (context4 == null) {
                            pn1.x(f.X);
                        } else {
                            context = context4;
                        }
                        context.startActivity(intent);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01a3, code lost:
    
        if (r10.equals("mpg") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01ad, code lost:
    
        if (r10.equals("mpe") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01d6, code lost:
    
        if (r10.equals("mp4") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01e3, code lost:
    
        if (r10.equals("mp3") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01ed, code lost:
    
        if (r10.equals("mp2") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01fa, code lost:
    
        if (r10.equals("log") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0220, code lost:
    
        if (r10.equals("m4p") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x022a, code lost:
    
        if (r10.equals("m4b") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0234, code lost:
    
        if (r10.equals("m4a") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x025d, code lost:
    
        if (r10.equals("jpg") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0278, code lost:
    
        if (r10.equals("htm") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r10.equals("prop") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x02c7, code lost:
    
        if (r10.equals("cpp") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0316, code lost:
    
        if (r10.equals("sh") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x031f, code lost:
    
        if (r10.equals("rc") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x034c, code lost:
    
        if (r10.equals("h") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0355, code lost:
    
        if (r10.equals(com.umeng.analytics.pro.bt.aD) == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r10.equals("mpg4") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        if (r10.equals("mpeg") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r10.equals("jpeg") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
    
        if (r10.equals("java") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0099, code lost:
    
        if (r10.equals("html") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bf, code lost:
    
        if (r10.equals("conf") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d7, code lost:
    
        if (r10.equals("xml") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0123, code lost:
    
        if (r10.equals("txt") == false) goto L256;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String b(String str) {
        String strA = h03.a(str);
        if (strA != null) {
            switch (strA.hashCode()) {
                case -1137141488:
                    if (!strA.equals("torrent")) {
                    }
                    break;
                case 99:
                    break;
                case 104:
                    break;
                case 122:
                    if (!strA.equals("z")) {
                    }
                    break;
                case 3315:
                    if (!strA.equals("gz")) {
                    }
                    break;
                case 3401:
                    if (!strA.equals("js")) {
                    }
                    break;
                case 3633:
                    break;
                case 3669:
                    break;
                case 52316:
                    if (!strA.equals("3gp")) {
                    }
                    break;
                case 96884:
                    if (!strA.equals("asf")) {
                    }
                    break;
                case 96980:
                    if (!strA.equals("avi")) {
                    }
                    break;
                case 97543:
                    if (!strA.equals("bin")) {
                    }
                    break;
                case 97669:
                    if (!strA.equals("bmp")) {
                    }
                    break;
                case 98723:
                    break;
                case 98822:
                    if (!strA.equals("csv")) {
                    }
                    break;
                case 99640:
                    if (!strA.equals("doc")) {
                    }
                    break;
                case 100882:
                    if (!strA.equals("exe")) {
                    }
                    break;
                case 102340:
                    if (!strA.equals("gif")) {
                    }
                    break;
                case 102575:
                    if (!strA.equals("gpx")) {
                    }
                    break;
                case 103649:
                    break;
                case 104987:
                    if (!strA.equals("jar")) {
                    }
                    break;
                case 105441:
                    break;
                case 106314:
                    if (!strA.equals("kml")) {
                    }
                    break;
                case 106447:
                    if (!strA.equals("m3u")) {
                    }
                    break;
                case 106458:
                    break;
                case 106459:
                    break;
                case 106473:
                    break;
                case 106478:
                    if (!strA.equals("m4u")) {
                    }
                    break;
                case 106479:
                    if (!strA.equals("m4v")) {
                    }
                    break;
                case 107332:
                    break;
                case 108271:
                    break;
                case 108272:
                    break;
                case 108273:
                    break;
                case 108308:
                    if (!strA.equals("mov")) {
                    }
                    break;
                case 108320:
                    if (!strA.equals("mpc")) {
                    }
                    break;
                case 108322:
                    break;
                case 108324:
                    break;
                case 108417:
                    if (!strA.equals("msg")) {
                    }
                    break;
                case 109967:
                    if (!strA.equals("ogg")) {
                    }
                    break;
                case 110834:
                    if (!strA.equals("pdf")) {
                    }
                    break;
                case 111145:
                    if (!strA.equals("png")) {
                    }
                    break;
                case 111219:
                    if (!strA.equals("pps")) {
                    }
                    break;
                case 111220:
                    if (!strA.equals("ppt")) {
                    }
                    break;
                case 113252:
                    if (!strA.equals("rtf")) {
                    }
                    break;
                case 114597:
                    if (!strA.equals("tar")) {
                    }
                    break;
                case 114791:
                    if (!strA.equals("tgz")) {
                    }
                    break;
                case 115312:
                    break;
                case 117484:
                    if (!strA.equals("wav")) {
                    }
                    break;
                case 117835:
                    if (!strA.equals("wma")) {
                    }
                    break;
                case 117856:
                    if (!strA.equals("wmv")) {
                    }
                    break;
                case 117946:
                    if (!strA.equals("wps")) {
                    }
                    break;
                case 118783:
                    if (!strA.equals("xls")) {
                    }
                    break;
                case 118807:
                    break;
                case 120609:
                    if (!strA.equals("zip")) {
                    }
                    break;
                case 3059492:
                    break;
                case 3088960:
                    if (!strA.equals("docx")) {
                    }
                    break;
                case 3183070:
                    if (!strA.equals("gtar")) {
                    }
                    break;
                case 3213227:
                    break;
                case 3254818:
                    break;
                case 3268712:
                    break;
                case 3358085:
                    break;
                case 3358096:
                    break;
                case 3358141:
                    if (!strA.equals("mpga")) {
                    }
                    break;
                case 3447940:
                    if (!strA.equals("pptx")) {
                    }
                    break;
                case 3449699:
                    break;
                case 3504679:
                    if (!strA.equals("rmvb")) {
                    }
                    break;
                case 3682393:
                    if (!strA.equals("xlsx")) {
                    }
                    break;
                case 94742904:
                    if (!strA.equals(LitePalParser.ATTR_CLASS)) {
                    }
                    break;
            }
            return "application/vnd.ms-powerpoint";
        }
        return "application/*";
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        Activity activity = activityPluginBinding.getActivity();
        pn1.e(activity, "binding.activity");
        this.f21705c = activity;
        MethodChannel methodChannel = this.f21703a;
        in1 in1Var = null;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        Context context = this.f21704b;
        if (context == null) {
            pn1.x(f.X);
            context = null;
        }
        Activity activity2 = this.f21705c;
        if (activity2 == null) {
            pn1.x("activity");
            activity2 = null;
        }
        this.d = new i01(methodChannel, context, activity2);
        MethodChannel methodChannel2 = this.f21703a;
        if (methodChannel2 == null) {
            pn1.x("channel");
            methodChannel2 = null;
        }
        in1 in1Var2 = new in1(methodChannel2, this);
        this.e = in1Var2;
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.f;
        if (flutterPluginBinding == null) {
            pn1.x("flutterPluginBinding");
            flutterPluginBinding = null;
        }
        in1Var2.c(flutterPluginBinding);
        in1 in1Var3 = this.e;
        if (in1Var3 == null) {
            pn1.x("internalFilePickerPlugin");
        } else {
            in1Var = in1Var3;
        }
        in1Var.b(activityPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "flutterPluginBinding.binaryMessenger");
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "app_zcy_file_picker_plugin");
        this.f21703a = methodChannel;
        methodChannel.setMethodCallHandler(this);
        flutterPluginBinding.getPlatformViewRegistry().registerViewFactory("plugins.flutter.io/flutter_preview_platform_view", new a11(binaryMessenger));
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.applicationContext");
        this.f21704b = applicationContext;
        this.f = flutterPluginBinding;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        in1 in1Var = this.e;
        if (in1Var == null) {
            pn1.x("internalFilePickerPlugin");
            in1Var = null;
        }
        in1Var.d();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        in1 in1Var = this.e;
        if (in1Var == null) {
            pn1.x("internalFilePickerPlugin");
            in1Var = null;
        }
        in1Var.e();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f21703a;
        in1 in1Var = null;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        in1 in1Var2 = this.e;
        if (in1Var2 == null) {
            pn1.x("internalFilePickerPlugin");
        } else {
            in1Var = in1Var2;
        }
        in1Var.f(flutterPluginBinding);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        a(methodCall, result);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        in1 in1Var = this.e;
        if (in1Var == null) {
            pn1.x("internalFilePickerPlugin");
            in1Var = null;
        }
        in1Var.h(activityPluginBinding);
    }
}
