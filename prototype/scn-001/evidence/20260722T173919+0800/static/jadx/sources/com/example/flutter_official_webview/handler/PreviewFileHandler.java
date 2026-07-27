package com.example.flutter_official_webview.handler;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.activity.DocumentActivity;
import com.example.flutter_official_webview.activity.PreviewActivity;
import com.example.flutter_official_webview.activity.Type;
import com.example.flutter_official_webview.download.c;
import com.example.flutter_official_webview.image.ImageInfo;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.k34;
import defpackage.ow0;
import defpackage.pn1;
import defpackage.sb1;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes3.dex */
public final class PreviewFileHandler implements LocalMethodCallHandler {
    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(Context context, Object obj, MethodChannel.Result result) {
        String string;
        String string2;
        String string3;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get("ext");
            String str = "";
            if (obj2 == null || (string = obj2.toString()) == null) {
                string = "";
            }
            Object obj3 = map.get(FileAttachment.KEY_PATH);
            if (obj3 == null || (string2 = obj3.toString()) == null) {
                string2 = "";
            }
            Object obj4 = map.get("filename");
            if (obj4 != null && (string3 = obj4.toString()) != null) {
                str = string3;
            }
            if (ow0.i(string)) {
                ImageInfo imageInfo = new ImageInfo();
                imageInfo.setIndex(0);
                ImageInfo.Info info = new ImageInfo.Info();
                imageInfo.setUrls(o.f(info));
                info.setName(str);
                info.setUrl(string2);
                if (result != null) {
                    result.success(f(0, "正在预览 " + str));
                }
                if (c(context)) {
                    PreviewActivity.a aVar = PreviewActivity.f8961c;
                    String strR = new sb1().r(imageInfo);
                    pn1.e(strR, "Gson().toJson(imageInfo)");
                    aVar.startActivity(context, strR);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(final Context context, String str, final Object obj, final MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        e(context, obj, result, new c31<k34>() { // from class: com.example.flutter_official_webview.handler.PreviewFileHandler$handle$1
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
                String string3;
                Object obj2 = obj;
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                if (this.g(context, obj, result)) {
                    return;
                }
                Object obj3 = ((Map) obj).get(FileAttachment.KEY_PATH);
                String str2 = (obj3 == null || (string3 = obj3.toString()) == null) ? "" : string3;
                Object obj4 = ((Map) obj).get("filename");
                String str3 = (obj4 == null || (string2 = obj4.toString()) == null) ? "" : string2;
                Object obj5 = ((Map) obj).get("ext");
                String str4 = (obj5 == null || (string = obj5.toString()) == null) ? "" : string;
                if (!c.c(str2, str4)) {
                    MethodChannel.Result result2 = result;
                    if (result2 != null) {
                        result2.success(this.b(-2, str3 + "不存在"));
                        return;
                    }
                    return;
                }
                MethodChannel.Result result3 = result;
                if (result3 != null) {
                    result3.success(this.f(0, "预览 " + str3 + " 文件"));
                }
                DocumentActivity.h.startActivity(context, str2, str3, str4, true, Type.PREVIEW);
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

    public void e(Context context, Object obj, MethodChannel.Result result, c31<k34> c31Var) {
        LocalMethodCallHandler.DefaultImpls.a(this, context, obj, result, c31Var);
    }

    public Object f(int i, Object obj) {
        return LocalMethodCallHandler.DefaultImpls.c(this, i, obj);
    }
}
