package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public final class sa2 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Toast f26121b;

    public sa2(Context context) {
        pn1.f(context, f.X);
        this.f26120a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(sa2 sa2Var) {
        pn1.f(sa2Var, "this$0");
        Toast toast = sa2Var.f26121b;
        if (toast == null) {
            pn1.x("mToast");
            toast = null;
        }
        toast.show();
    }

    public final Context getContext() {
        return this.f26120a;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        String str = methodCall.method;
        Toast toast = null;
        if (!pn1.a(str, "showToast")) {
            if (!pn1.a(str, "cancel")) {
                result.notImplemented();
                return;
            }
            Toast toast2 = this.f26121b;
            if (toast2 != null) {
                if (toast2 == null) {
                    pn1.x("mToast");
                } else {
                    toast = toast2;
                }
                toast.cancel();
            }
            result.success(Boolean.TRUE);
            return;
        }
        String strValueOf = String.valueOf(methodCall.argument("msg"));
        String strValueOf2 = String.valueOf(methodCall.argument("length"));
        String strValueOf3 = String.valueOf(methodCall.argument("gravity"));
        Number number = (Number) methodCall.argument("bgcolor");
        Number number2 = (Number) methodCall.argument("textcolor");
        Number number3 = (Number) methodCall.argument("fontSize");
        int i = pn1.a(strValueOf3, "top") ? 48 : pn1.a(strValueOf3, "center") ? 17 : 80;
        boolean zA = pn1.a(strValueOf2, "long");
        if (number == null || Build.VERSION.SDK_INT >= 30) {
            Toast toastMakeText = Toast.makeText(this.f26120a, strValueOf, zA ? 1 : 0);
            pn1.e(toastMakeText, "makeText(context, mMessage, mDuration)");
            this.f26121b = toastMakeText;
            if (Build.VERSION.SDK_INT < 30) {
                if (toastMakeText == null) {
                    try {
                        pn1.x("mToast");
                        toastMakeText = null;
                    } catch (Exception unused) {
                    }
                }
                View view = toastMakeText.getView();
                pn1.c(view);
                View viewFindViewById = view.findViewById(R.id.message);
                pn1.e(viewFindViewById, "mToast.view!!.findViewById(android.R.id.message)");
                TextView textView = (TextView) viewFindViewById;
                if (number3 != null) {
                    textView.setTextSize(number3.floatValue());
                }
                if (number2 != null) {
                    textView.setTextColor(number2.intValue());
                }
            }
        } else {
            Object systemService = this.f26120a.getSystemService("layout_inflater");
            pn1.d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(io.github.ponnamkarthik.toast.flutter_toast.R.layout.toast_custom, (ViewGroup) null);
            TextView textView2 = (TextView) viewInflate.findViewById(io.github.ponnamkarthik.toast.flutter_toast.R.id.text);
            textView2.setText(strValueOf);
            Drawable drawable = this.f26120a.getDrawable(io.github.ponnamkarthik.toast.flutter_toast.R.drawable.corner);
            pn1.c(drawable);
            pn1.e(drawable, "{\n                      …)!!\n                    }");
            drawable.setColorFilter(number.intValue(), PorterDuff.Mode.SRC_IN);
            textView2.setBackground(drawable);
            if (number3 != null) {
                textView2.setTextSize(number3.floatValue());
            }
            if (number2 != null) {
                textView2.setTextColor(number2.intValue());
            }
            Toast toast3 = new Toast(this.f26120a);
            this.f26121b = toast3;
            toast3.setDuration(zA ? 1 : 0);
            Toast toast4 = this.f26121b;
            if (toast4 == null) {
                pn1.x("mToast");
                toast4 = null;
            }
            toast4.setView(viewInflate);
        }
        if (Build.VERSION.SDK_INT < 30) {
            if (i == 17) {
                Toast toast5 = this.f26121b;
                if (toast5 == null) {
                    pn1.x("mToast");
                    toast5 = null;
                }
                toast5.setGravity(i, 0, 0);
            } else if (i != 48) {
                Toast toast6 = this.f26121b;
                if (toast6 == null) {
                    pn1.x("mToast");
                    toast6 = null;
                }
                toast6.setGravity(i, 0, 100);
            } else {
                Toast toast7 = this.f26121b;
                if (toast7 == null) {
                    pn1.x("mToast");
                    toast7 = null;
                }
                toast7.setGravity(i, 0, 100);
            }
        }
        Context context = this.f26120a;
        if (context instanceof Activity) {
            pn1.d(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).runOnUiThread(new Runnable() { // from class: ja2
                @Override // java.lang.Runnable
                public final void run() {
                    sa2.b(this.f22985a);
                }
            });
        } else {
            Toast toast8 = this.f26121b;
            if (toast8 == null) {
                pn1.x("mToast");
            } else {
                toast = toast8;
            }
            toast.show();
        }
        result.success(Boolean.TRUE);
    }
}
