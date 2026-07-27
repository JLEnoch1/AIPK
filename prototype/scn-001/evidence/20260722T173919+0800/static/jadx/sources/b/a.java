package b;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import c.d;
import c.f;
import com.hisign.ivs.easy.view.BackgroundLayout;
import defpackage.w65;
import defpackage.y35;
import defpackage.zx4;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogC0020a f1956a;
    public Context d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1957b = -1325400064;
    public int e = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1958c = 10.0f;
    public boolean f = false;

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    public class DialogC0020a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public zx4 f1959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w65 f1960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f1961c;
        public TextView d;
        public TextView e;
        public String f;
        public String g;
        public FrameLayout h;
        public BackgroundLayout i;
        public int j;
        public int k;
        public Context l;

        public DialogC0020a(Context context) {
            super(context);
            this.j = -1;
            this.k = -1;
            this.l = context;
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            requestWindowFeature(1);
            setContentView(y35.a(this.l, ResIdentify.RES_TYPE_LAYOUT, "htjc_progresshud_hud"));
            Window window = getWindow();
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            a.this.getClass();
            attributes.dimAmount = 0.0f;
            attributes.gravity = 17;
            window.setAttributes(attributes);
            setCanceledOnTouchOutside(false);
            BackgroundLayout backgroundLayout = (BackgroundLayout) findViewById(y35.a(this.l, "id", "htjc_background"));
            this.i = backgroundLayout;
            backgroundLayout.setBaseColor(a.this.f1957b);
            this.i.setCornerRadius(a.this.f1958c);
            this.h = (FrameLayout) findViewById(y35.a(this.l, "id", "htjc_container"));
            View view = this.f1961c;
            if (view != null) {
                this.h.addView(view, new ViewGroup.LayoutParams(-2, -2));
            }
            zx4 zx4Var = this.f1959a;
            if (zx4Var != null) {
                a.this.getClass();
                zx4Var.a(0);
            }
            w65 w65Var = this.f1960b;
            if (w65Var != null) {
                w65Var.a(a.this.e);
            }
            TextView textView = (TextView) findViewById(y35.a(this.l, "id", "htjc_label"));
            this.d = textView;
            String str = this.f;
            int i = this.j;
            this.f = str;
            this.j = i;
            if (textView != null) {
                if (str != null) {
                    textView.setText(str);
                    this.d.setTextColor(i);
                    this.d.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
            }
            TextView textView2 = (TextView) findViewById(y35.a(this.l, "id", "htjc_details_label"));
            this.e = textView2;
            String str2 = this.g;
            int i2 = this.k;
            this.g = str2;
            this.k = i2;
            if (textView2 != null) {
                if (str2 == null) {
                    textView2.setVisibility(8);
                    return;
                }
                textView2.setText(str2);
                this.e.setTextColor(i2);
                this.e.setVisibility(0);
            }
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1962a;

        static {
            int[] iArr = new int[sign.values().length];
            f1962a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1962a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1962a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1962a[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum sign {
        SPIN_INDETERMINATE,
        /* JADX INFO: Fake field, exist only in values array */
        PIE_DETERMINATE,
        /* JADX INFO: Fake field, exist only in values array */
        ANNULAR_DETERMINATE,
        /* JADX INFO: Fake field, exist only in values array */
        BAR_DETERMINATE
    }

    public a(Context context) {
        this.d = context;
        this.f1956a = new DialogC0020a(context);
        a(sign.SPIN_INDETERMINATE);
    }

    public a a(sign signVar) {
        int i = b.f1962a[signVar.ordinal()];
        View fVar = i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new f(this.d) : new d(this.d) : new c.a(this.d) : new c.b(this.d);
        DialogC0020a dialogC0020a = this.f1956a;
        dialogC0020a.getClass();
        if (fVar != null) {
            if (fVar instanceof zx4) {
                dialogC0020a.f1959a = (zx4) fVar;
            }
            if (fVar instanceof w65) {
                dialogC0020a.f1960b = (w65) fVar;
            }
            dialogC0020a.f1961c = fVar;
            if (dialogC0020a.isShowing()) {
                dialogC0020a.h.removeAllViews();
                dialogC0020a.h.addView(fVar, new ViewGroup.LayoutParams(-2, -2));
            }
        }
        return this;
    }
}
