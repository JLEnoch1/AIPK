package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
public class fi5 extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private yf5 f20832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lz4 f20833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20834c;
    private boolean d;
    private Activity e;
    private String f;
    private String g;
    private String h;
    private String i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fi5.this.delete();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fi5.this.g();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fi5.this.d();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Activity f20838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f20840c;
        private String d;
        private String e;
        private boolean f;
        private yf5 g;
        private lz4 h;

        public d(Activity activity) {
            this.f20838a = activity;
        }

        public d a(String str) {
            this.d = str;
            return this;
        }

        public d b(lz4 lz4Var) {
            this.h = lz4Var;
            return this;
        }

        public d c(String str) {
            this.f20839b = str;
            return this;
        }

        public d d(yf5 yf5Var) {
            this.g = yf5Var;
            return this;
        }

        public d e(boolean z) {
            this.f = z;
            return this;
        }

        public fi5 f() {
            return new fi5(this.f20838a, this.f20839b, this.f20840c, this.d, this.e, this.f, this.g, this.h);
        }

        public d g(String str) {
            this.e = str;
            return this;
        }

        public d h(String str) {
            this.f20840c = str;
            return this;
        }
    }

    public fi5(@NonNull Activity activity, String str, String str2, String str3, String str4, boolean z, @NonNull yf5 yf5Var, lz4 lz4Var) {
        super(activity);
        this.e = activity;
        this.f20832a = yf5Var;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.f20833b = lz4Var;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCanceledOnTouchOutside(z);
        e(this.e);
    }

    private static int b(Context context, int i) {
        return wa5.f(context, i);
    }

    private static GradientDrawable c(Context context, String str, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setCornerRadius(b(context, i));
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f20834c = true;
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delete() {
        this.d = true;
        dismiss();
    }

    private void e(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(b(context, MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET), -2);
        linearLayout2.setBackgroundColor(Color.parseColor("#ffffff"));
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setBackground(c(context, "#ffffff", 4));
        linearLayout2.setOrientation(1);
        int iB = b(context, 16);
        TextView textView = new TextView(context);
        textView.setTextSize(2, 16.0f);
        textView.setText("是否在WiFi环境下恢复下载？");
        textView.setTextColor(Color.parseColor("#222222"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(iB, iB, iB, iB);
        textView.setLayoutParams(layoutParams3);
        if (!TextUtils.isEmpty(this.f)) {
            textView.setText(this.f);
        }
        linearLayout2.addView(textView);
        LinearLayout linearLayout3 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = b(context, 26);
        layoutParams4.bottomMargin = iB;
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutParams(layoutParams4);
        TextView textView2 = new TextView(context);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(b(context, 70), b(context, 33)));
        textView2.setText("管理");
        textView2.setTextColor(Color.parseColor("#CFCFCF"));
        textView2.setTextSize(2, 13.0f);
        textView2.setGravity(17);
        if (!TextUtils.isEmpty(this.i)) {
            textView2.setText(this.i);
            linearLayout3.addView(textView2);
            textView2.setOnClickListener(new a());
        }
        LinearLayout linearLayout4 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout4.setOrientation(0);
        layoutParams5.rightMargin = b(context, 16);
        linearLayout4.setGravity(5);
        linearLayout4.setLayoutParams(layoutParams5);
        TextView textView3 = new TextView(context);
        textView3.setLayoutParams(new LinearLayout.LayoutParams(b(context, 70), b(context, 33)));
        textView3.setTextColor(Color.parseColor("#CFCFCF"));
        textView3.setText("不，谢谢");
        textView3.setTextSize(2, 13.0f);
        textView3.setGravity(17);
        if (!TextUtils.isEmpty(this.h)) {
            textView3.setText(this.h);
        }
        textView3.setOnClickListener(new b());
        linearLayout4.addView(textView3);
        TextView textView4 = new TextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(b(context, 70), b(context, 33));
        layoutParams6.leftMargin = b(context, 8);
        layoutParams6.gravity = 5;
        textView4.setLayoutParams(layoutParams6);
        textView4.setTextColor(Color.parseColor("#ffffff"));
        textView4.setTextSize(2, 13.0f);
        textView4.setText("好的");
        textView4.setGravity(17);
        if (!TextUtils.isEmpty(this.g)) {
            textView4.setText(this.g);
        }
        textView4.setBackground(c(context, "#2A90D7", 2));
        textView4.setOnClickListener(new c());
        linearLayout4.addView(textView4);
        linearLayout3.addView(linearLayout4);
        linearLayout2.addView(linearLayout3);
        linearLayout.addView(linearLayout2);
        setContentView(linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.e.isFinishing()) {
            this.e.finish();
        }
        if (this.f20834c) {
            this.f20832a.j();
        } else if (this.d) {
            this.f20833b.delete();
        } else {
            this.f20832a.xt();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }
}
