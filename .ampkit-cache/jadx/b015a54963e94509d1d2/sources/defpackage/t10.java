package defpackage;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.fluttercandies.flutter_image_compress.exception.CompressError;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class t10 extends n83 {
    private final MethodCall f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t10(MethodCall methodCall, MethodChannel.Result result) {
        super(result);
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        this.f = methodCall;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(t10 t10Var, Context context) throws IOException {
        int i;
        pn1.f(t10Var, "this$0");
        pn1.f(context, "$context");
        Object obj = t10Var.f.arguments;
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
        byte[] bArr = (byte[]) obj2;
        Object obj3 = list.get(1);
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj3).intValue();
        Object obj4 = list.get(2);
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) obj4).intValue();
        Object obj5 = list.get(3);
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue3 = ((Integer) obj5).intValue();
        Object obj6 = list.get(4);
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue4 = ((Integer) obj6).intValue();
        Object obj7 = list.get(5);
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj7).booleanValue();
        Object obj8 = list.get(6);
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue5 = ((Integer) obj8).intValue();
        Object obj9 = list.get(7);
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue2 = ((Boolean) obj9).booleanValue();
        Object obj10 = list.get(8);
        pn1.d(obj10, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue6 = ((Integer) obj10).intValue();
        int iC = zBooleanValue ? hr0.f21976a.c(bArr) : 0;
        if (iC == 90 || iC == 270) {
            i = iIntValue2;
        } else {
            i = iIntValue;
            iIntValue = iIntValue2;
        }
        v11 v11VarA = x11.f27617a.a(iIntValue5);
        if (v11VarA == null) {
            cz1.a("No support format.");
            t10Var.c(null);
            return;
        }
        int i2 = iIntValue4 + iC;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    v11VarA.a(context, bArr, byteArrayOutputStream, i, iIntValue, iIntValue3, i2, zBooleanValue2, iIntValue6);
                    t10Var.c(byteArrayOutputStream.toByteArray());
                } catch (Exception e) {
                    if (ii1.f22247c.a()) {
                        e.printStackTrace();
                    }
                    t10Var.c(null);
                }
            } catch (CompressError e2) {
                cz1.a(e2.getMessage());
                if (ii1.f22247c.a()) {
                    e2.printStackTrace();
                }
                t10Var.c(null);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    public final void f(final Context context) {
        pn1.f(context, f.X);
        n83.f24519c.a().execute(new Runnable() { // from class: s10
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                t10.g(this.f26061a, context);
            }
        });
    }
}
