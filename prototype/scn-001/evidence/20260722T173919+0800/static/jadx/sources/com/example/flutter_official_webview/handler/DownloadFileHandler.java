package com.example.flutter_official_webview.handler;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.download.b;
import com.example.flutter_official_webview.download.c;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.xv0;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class DownloadFileHandler implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(final Context context, String str, final Object obj, final MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        d(context, obj, result, new c31<k34>() { // from class: com.example.flutter_official_webview.handler.DownloadFileHandler$handle$1

            public static final class a implements b.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ MethodChannel.Result f8972a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ DownloadFileHandler f8973b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ String f8974c;
                final /* synthetic */ Context d;
                final /* synthetic */ String e;

                a(MethodChannel.Result result, DownloadFileHandler downloadFileHandler, String str, Context context, String str2) {
                    this.f8972a = result;
                    this.f8973b = downloadFileHandler;
                    this.f8974c = str;
                    this.d = context;
                    this.e = str2;
                }

                @Override // com.example.flutter_official_webview.download.b.c
                public void a(float f) {
                }

                @Override // com.example.flutter_official_webview.download.b.c
                public void b(String str) {
                    xv0.a(this.e);
                    MethodChannel.Result result = this.f8972a;
                    if (result != null) {
                        result.success(this.f8973b.b(-3, this.f8974c + " 文件下载失败, " + str));
                    }
                }

                @Override // com.example.flutter_official_webview.download.b.c
                public void onComplete(String str) {
                    xv0.e(this.d, this.e, str);
                    MethodChannel.Result result = this.f8972a;
                    if (result != null) {
                        result.success(this.f8973b.e(0, ' ' + this.f8974c + " 文件下载完成"));
                    }
                }

                @Override // com.example.flutter_official_webview.download.b.c
                public void onStart() {
                    MethodChannel.Result result = this.f8972a;
                    if (result != null) {
                        result.success(this.f8973b.e(0, ' ' + this.f8974c + " 文件下载中"));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                String string;
                String string2;
                Object obj2 = obj;
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Object obj3 = ((Map) obj).get(FileAttachment.KEY_PATH);
                String str2 = "";
                if (obj3 == null || (string = obj3.toString()) == null) {
                    string = "";
                }
                Object obj4 = ((Map) obj).get("filename");
                String string3 = obj4 != null ? obj4.toString() : null;
                Object obj5 = ((Map) obj).get("ext");
                if (obj5 != null && (string2 = obj5.toString()) != null) {
                    str2 = string2;
                }
                if (this.c(context)) {
                    if (!xv0.d(string)) {
                        xv0.f(string);
                        Context context2 = context;
                        c.b(context2, string, string3, str2, new a(result, this, string3, context2, string));
                        return;
                    }
                    MethodChannel.Result result2 = result;
                    if (result2 != null) {
                        result2.success(this.e(0, ' ' + string3 + " 文件正在下载中"));
                    }
                }
            }
        });
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public Object b(int i, String str) {
        return LocalMethodCallHandler.DefaultImpls.b(this, i, str);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public boolean c(Context context) {
        return LocalMethodCallHandler.DefaultImpls.d(this, context);
    }

    public void d(Context context, Object obj, MethodChannel.Result result, c31<k34> c31Var) {
        LocalMethodCallHandler.DefaultImpls.a(this, context, obj, result, c31Var);
    }

    public Object e(int i, Object obj) {
        return LocalMethodCallHandler.DefaultImpls.c(this, i, obj);
    }
}
