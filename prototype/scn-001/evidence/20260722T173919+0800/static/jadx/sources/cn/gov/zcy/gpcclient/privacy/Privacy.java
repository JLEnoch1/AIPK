package cn.gov.zcy.gpcclient.privacy;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.privacy.Privacy;
import cn.gov.zcy.gpcclient.utils.AppType;
import com.example.config.ConfigUtils;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.k34;
import defpackage.ke;
import defpackage.pn1;
import defpackage.s31;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class Privacy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Privacy f2557a = new Privacy();

    public static final class a extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s31<String, String, k34> f2558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2560c;

        /* JADX WARN: Multi-variable type inference failed */
        a(s31<? super String, ? super String, k34> s31Var, String str, String str2) {
            this.f2558a = s31Var;
            this.f2559b = str;
            this.f2560c = str2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            pn1.f(view, "widget");
            s31<String, String, k34> s31Var = this.f2558a;
            if (s31Var != null) {
                s31Var.invoke(this.f2559b, this.f2560c);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            pn1.f(textPaint, "ds");
            textPaint.setUnderlineText(false);
        }
    }

    private Privacy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Activity activity, c31<k34> c31Var, AlertDialog alertDialog) {
        activity.getSharedPreferences("FlutterSharedPreferences", 0).edit().putBoolean("flutter.sp_has——confirmed_policy", true).apply();
        alertDialog.dismiss();
        if (c31Var != null) {
            c31Var.invoke();
        }
    }

    private final void h(AlertDialog alertDialog, Activity activity) {
        Window window = alertDialog.getWindow();
        if (window != null) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (((double) defaultDisplay.getWidth()) * 0.85d);
            window.setAttributes(attributes);
        }
    }

    private final void i(SpannableStringBuilder spannableStringBuilder, Activity activity, String str, String str2, String str3, TextView textView, s31<? super String, ? super String, k34> s31Var) {
        int iL = StringsKt__StringsKt.L(str, str2, 0, false, 6, null);
        int length = str2.length() + iL;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(activity, R.color.colorPrivacyLink)), iL, length, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        spannableStringBuilder.setSpan(new a(s31Var, str2, str3), iL, length, 33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(final AlertDialog alertDialog, final Activity activity, c31 c31Var, final c31 c31Var2, View view) {
        pn1.f(activity, "$context");
        alertDialog.dismiss();
        f2557a.m(activity, c31Var, new c31<k34>() { // from class: cn.gov.zcy.gpcclient.privacy.Privacy$showDialog$1$1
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
                Privacy privacy = Privacy.f2557a;
                Activity activity2 = activity;
                c31<k34> c31Var3 = c31Var2;
                AlertDialog alertDialog2 = alertDialog;
                pn1.e(alertDialog2, "dialog");
                privacy.g(activity2, c31Var3, alertDialog2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(Activity activity, c31 c31Var, AlertDialog alertDialog, View view) {
        pn1.f(activity, "$context");
        Privacy privacy = f2557a;
        pn1.e(alertDialog, "dialog");
        privacy.g(activity, c31Var, alertDialog);
    }

    private final void m(Activity activity, final c31<k34> c31Var, final c31<k34> c31Var2) {
        AlertDialog.Builder cancelable = new AlertDialog.Builder(activity).setCancelable(false);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.dialog_privacy_disagree, (ViewGroup) null);
        final AlertDialog alertDialogCreate = cancelable.setView(viewInflate).create();
        ((TextView) viewInflate.findViewById(R.id.tvExitApp)).setOnClickListener(new View.OnClickListener() { // from class: u03
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Privacy.n(alertDialogCreate, c31Var, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tvAgree)).setOnClickListener(new View.OnClickListener() { // from class: v03
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Privacy.o(alertDialogCreate, c31Var2, view);
            }
        });
        alertDialogCreate.show();
        pn1.e(alertDialogCreate, "dialog");
        h(alertDialogCreate, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(AlertDialog alertDialog, c31 c31Var, View view) {
        alertDialog.dismiss();
        if (c31Var != null) {
            c31Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(AlertDialog alertDialog, c31 c31Var, View view) {
        alertDialog.dismiss();
        if (c31Var != null) {
            c31Var.invoke();
        }
    }

    public final boolean f(Context context) {
        pn1.f(context, f.X);
        return context.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.sp_has——confirmed_policy", false) || ke.f23322a.b() == AppType.DS.getValue();
    }

    public final void j(final Activity activity, final c31<k34> c31Var, final c31<k34> c31Var2, s31<? super String, ? super String, k34> s31Var) {
        pn1.f(activity, f.X);
        AlertDialog.Builder cancelable = new AlertDialog.Builder(activity).setCancelable(false);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.dialog_privacy, (ViewGroup) null);
        final AlertDialog alertDialogCreate = cancelable.setView(viewInflate).create();
        ((TextView) viewInflate.findViewById(R.id.tvDisagree)).setOnClickListener(new View.OnClickListener() { // from class: s03
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Privacy.k(alertDialogCreate, activity, c31Var, c31Var2, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tvAgree)).setOnClickListener(new View.OnClickListener() { // from class: t03
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Privacy.l(activity, c31Var2, alertDialogCreate, view);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvLink);
        Map<String, String> mapA = cn.gov.zcy.gpcclient.privacy.a.a(ConfigUtils.INSTANCE.getJson("flutter_assets/packages/config/assets/runtimeConfig.json"));
        pn1.e(mapA, "allPrivacyList");
        if (!(!mapA.isEmpty())) {
            pn1.e(alertDialogCreate, "dialog");
            g(activity, c31Var2, alertDialogCreate);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("点击同意即表示已阅读");
        Iterator<Map.Entry<String, String>> it = mapA.entrySet().iterator();
        while (it.hasNext()) {
            sb.append((char) 12298 + it.next().getKey() + "》和");
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        pn1.e(strSubstring, "linkDesSb.substring(0,linkDesSb.length-1)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strSubstring);
        for (Map.Entry<String, String> entry : mapA.entrySet()) {
            Privacy privacy = f2557a;
            String str = (char) 12298 + entry.getKey() + (char) 12299;
            String value = entry.getValue();
            pn1.e(value, "it.value");
            pn1.e(textView, "tvLink");
            privacy.i(spannableStringBuilder, activity, strSubstring, str, value, textView, s31Var);
        }
        textView.setText(spannableStringBuilder);
        alertDialogCreate.show();
        pn1.e(alertDialogCreate, "dialog");
        h(alertDialogCreate, activity);
    }
}
