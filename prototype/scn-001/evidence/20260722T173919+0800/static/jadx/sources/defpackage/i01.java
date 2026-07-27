package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.zcy.android.lib.filepicker.preview.FileDisplayActivity;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class i01 {
    public static String d;
    public static String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f22053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f22054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f22055c;

    public i01(MethodChannel methodChannel, Context context, Activity activity) {
        this.f22053a = methodChannel;
        this.f22054b = context;
        this.f22055c = activity;
    }

    public void a(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        d = this.f22055c.getCacheDir().getPath();
        String str = methodCall.method;
        str.hashCode();
        if (str.equals("openFile")) {
            e = (String) methodCall.argument(FileAttachment.KEY_PATH);
            String str2 = (String) methodCall.argument(FileAttachment.KEY_PATH);
            String str3 = (String) methodCall.argument("title");
            String str4 = (String) methodCall.argument("fileName");
            xs3.f27859a = (String) methodCall.argument("tbsLicenseKey");
            xs3.a(this.f22054b);
            FileDisplayActivity.s(this.f22054b, str2, str4, true, str3);
            result.success("done");
        }
    }
}
