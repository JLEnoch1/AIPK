package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b11 implements PlatformView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1972a = "PreviewPlatformView";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f1973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MethodChannel f1974c;
    private String d;
    private final String e;
    private final Context f;

    class a implements MethodChannel.MethodCallHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1975a;

        a(Context context) {
            this.f1975a = context;
        }

        @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
            if (methodCall.method.equals("openByOtherApp")) {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.setAction("android.intent.action.VIEW");
                String str = (String) methodCall.argument("filePath");
                if (str == null || str.isEmpty()) {
                    return;
                }
                File file = new File(str);
                if (file.exists()) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent.addFlags(1);
                        intent.setDataAndType(FileProvider.getUriForFile(this.f1975a, this.f1975a.getApplicationContext().getPackageName() + ".zcy.app.fileprovider", file), b11.this.b(str));
                    } else {
                        intent.setDataAndType(Uri.fromFile(file), b11.this.b(str));
                    }
                    this.f1975a.startActivity(intent);
                    Intent.createChooser(intent, "请选择对应的软件打开该附件！");
                }
            }
        }
    }

    public b11(Context context, BinaryMessenger binaryMessenger, int i, Map<String, Object> map) {
        this.d = String.valueOf(map.get(FileAttachment.KEY_PATH));
        this.e = String.valueOf(map.get("fileName"));
        xs3.f27859a = String.valueOf(map.get("tbsLicenseKey"));
        this.f = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f1973b = frameLayout;
        frameLayout.setBackgroundColor(-1);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "FilePreviewFlutterPlatformView");
        this.f1974c = methodChannel;
        methodChannel.setMethodCallHandler(new a(context));
        c(new File(this.d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 1522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b11.b(java.lang.String):java.lang.String");
    }

    private void c(File file) {
        if (file == null || TextUtils.isEmpty(file.toString())) {
            Log.e("PreviewPlatformView", "文件路径无效！");
            return;
        }
        File file2 = new File("/storage/emulated/0/TbsReaderTemp");
        if (!file2.exists()) {
            Log.d("PreviewPlatformView", "准备创建/storage/emulated/0/TbsReaderTemp！！");
            if (!file2.mkdir()) {
                Log.e("PreviewPlatformView", "创建/storage/emulated/0/TbsReaderTemp失败！！！！！");
            }
        }
        if (!file.exists()) {
            Log.e("PreviewPlatformView", "文件不存在，" + file.getPath());
        }
        Bundle bundle = new Bundle();
        bundle.putString("filePath", file.getPath());
        Log.e("PreviewPlatformView", (String) bundle.get("filePath"));
        bundle.putString("tempPath", Environment.getExternalStorageDirectory() + "/TbsReaderTemp");
        Log.e("PreviewPlatformView", (String) bundle.get("tempPath"));
        xs3.a(this.f);
        String str = this.e;
        bundle.putString("fileExt", (str == null || str.length() <= 0) ? nv0.b(nv0.b(file.toString())) : nv0.b(this.e));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        this.f1973b.removeAllViews();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    @Nullable
    public View getView() {
        return this.f1973b;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onFlutterViewAttached(View view) {
        bx2.a(this, view);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onFlutterViewDetached() {
        bx2.b(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionLocked() {
        bx2.c(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionUnlocked() {
        bx2.d(this);
    }
}
