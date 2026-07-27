package com.example.flutter_official_webview.handler;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.activity.DocumentActivity;
import com.example.flutter_official_webview.activity.Type;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.k34;
import defpackage.pn1;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class DownloadAndPreviewFileHandler implements LocalMethodCallHandler {
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(final Context context, String str, final Object obj, final MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        d(context, obj, result, new c31<k34>() { // from class: com.example.flutter_official_webview.handler.DownloadAndPreviewFileHandler$handle$1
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
                Object obj2 = obj;
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Object obj3 = ((Map) obj).get("filename");
                String string = obj3 != null ? obj3.toString() : null;
                MethodChannel.Result result2 = result;
                if (result2 != null) {
                    result2.success(this.e(0, "下载并预览 " + string + " 文件"));
                }
                DocumentActivity.a aVar = DocumentActivity.h;
                Context context2 = context;
                Object obj4 = ((Map) obj).get(FileAttachment.KEY_PATH);
                String string2 = obj4 != null ? obj4.toString() : null;
                Object obj5 = ((Map) obj).get("ext");
                aVar.startActivity(context2, string2, string, obj5 != null ? obj5.toString() : null, true, Type.PREVIEW);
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
