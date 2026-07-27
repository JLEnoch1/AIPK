package defpackage;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r10 extends n83 {
    private final MethodCall f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(MethodCall methodCall, MethodChannel.Result result) {
        super(result);
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        this.f = methodCall;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(r10 r10Var, Context context) throws IOException {
        int i;
        pn1.f(r10Var, "this$0");
        pn1.f(context, "$context");
        Object obj = r10Var.f.arguments;
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        int iC = 0;
        Object obj2 = list.get(0);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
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
        Object obj11 = list.get(9);
        pn1.d(obj11, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue7 = ((Integer) obj11).intValue();
        v11 v11VarA = x11.f27617a.a(iIntValue5);
        if (v11VarA == null) {
            cz1.a("No support format.");
            r10Var.c(null);
            return;
        }
        if (zBooleanValue) {
            iC = hr0.f21976a.c(sw0.a(new File(str)));
        }
        if (iC == 90 || iC == 270) {
            i = iIntValue;
        } else {
            i = iIntValue2;
            iIntValue2 = iIntValue;
        }
        int i2 = iIntValue4 + iC;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                v11VarA.b(context, str, byteArrayOutputStream, iIntValue2, i, iIntValue3, i2, zBooleanValue2, iIntValue6, iIntValue7);
                r10Var.c(byteArrayOutputStream.toByteArray());
            } catch (Exception e) {
                if (ii1.f22247c.a()) {
                    e.printStackTrace();
                }
                r10Var.c(null);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x011b: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:284), block:B:34:0x011b */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(r10 r10Var, Context context) throws Throwable {
        FileOutputStream fileOutputStream;
        OutputStream outputStream;
        pn1.f(r10Var, "this$0");
        pn1.f(context, "$context");
        Object obj = r10Var.f.arguments;
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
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
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj6;
        Object obj7 = list.get(5);
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue4 = ((Integer) obj7).intValue();
        Object obj8 = list.get(6);
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Boolean");
        int iB = ((Boolean) obj8).booleanValue() ? hr0.f21976a.b(new File(str)) : 0;
        Object obj9 = list.get(7);
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue5 = ((Integer) obj9).intValue();
        Object obj10 = list.get(8);
        pn1.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj10).booleanValue();
        Object obj11 = list.get(9);
        pn1.d(obj11, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue6 = ((Integer) obj11).intValue();
        Object obj12 = list.get(10);
        pn1.d(obj12, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue7 = ((Integer) obj12).intValue();
        v11 v11VarA = x11.f27617a.a(iIntValue5);
        OutputStream outputStream2 = null;
        if (v11VarA == null) {
            cz1.a("No support format.");
            r10Var.c(null);
            return;
        }
        if (iB == 90 || iB == 270) {
            iIntValue2 = iIntValue;
            iIntValue = iIntValue2;
        }
        int i = iIntValue4 + iB;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(str2));
                try {
                    v11VarA.b(context, str, fileOutputStream, iIntValue, iIntValue2, iIntValue3, i, zBooleanValue, iIntValue6, iIntValue7);
                    r10Var.c(str2);
                } catch (Exception e) {
                    e = e;
                    if (ii1.f22247c.a()) {
                        e.printStackTrace();
                    }
                    r10Var.c(null);
                    if (fileOutputStream == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                outputStream2 = outputStream;
                if (outputStream2 != null) {
                    outputStream2.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (outputStream2 != null) {
            }
            throw th;
        }
        fileOutputStream.close();
    }

    public final void g(final Context context) {
        pn1.f(context, f.X);
        n83.f24519c.a().execute(new Runnable() { // from class: p10
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                r10.h(this.f25101a, context);
            }
        });
    }

    public final void i(final Context context) {
        pn1.f(context, f.X);
        n83.f24519c.a().execute(new Runnable() { // from class: q10
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                r10.j(this.f25408a, context);
            }
        });
    }
}
