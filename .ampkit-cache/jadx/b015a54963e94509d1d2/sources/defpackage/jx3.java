package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class jx3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jx3 f23187a = new jx3();

    private jx3() {
    }

    public final void a(Context context) {
        pn1.f(context, f.X);
        a.d(context).b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Context context, of ofVar, int i, int i2, Bitmap.CompressFormat compressFormat, int i3, long j, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(ofVar, "entity");
        pn1.f(compressFormat, "format");
        o83 o83Var = new o83(result, null, 2, null);
        try {
            Bitmap bitmap = (Bitmap) a.t(context).b().a(new v63().h(j).a0(Priority.IMMEDIATE)).E0(ofVar.m()).h0(new hl2(Long.valueOf(ofVar.i()))).K0(i, i2).get();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(compressFormat, i3, byteArrayOutputStream);
            o83Var.i(byteArrayOutputStream.toByteArray());
        } catch (Exception e) {
            o83.l(o83Var, "Thumbnail request error", e.toString(), null, 4, null);
        }
    }

    public final m41<Bitmap> c(Context context, String str, cx3 cx3Var) {
        pn1.f(context, f.X);
        pn1.f(str, FileAttachment.KEY_PATH);
        pn1.f(cx3Var, "thumbLoadOption");
        m41<Bitmap> m41VarK0 = a.t(context).b().a(new v63().h(cx3Var.b()).a0(Priority.LOW)).G0(str).K0(cx3Var.e(), cx3Var.c());
        pn1.e(m41VarK0, "with(context)\n          …, thumbLoadOption.height)");
        return m41VarK0;
    }
}
