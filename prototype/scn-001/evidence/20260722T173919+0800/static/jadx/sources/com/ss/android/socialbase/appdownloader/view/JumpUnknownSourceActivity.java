package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vl;
import defpackage.f65;
import defpackage.ia5;
import defpackage.mj5;
import defpackage.qf5;
import defpackage.uk5;
import defpackage.wy4;
import defpackage.ya5;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class JumpUnknownSourceActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mj5 f17842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f17843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Intent f17844c;
    private int d;
    private JSONObject e;

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (JumpUnknownSourceActivity.this.f17844c != null) {
                JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                uk5.r(jumpUnknownSourceActivity, jumpUnknownSourceActivity.f17844c, true);
            }
            uk5.B(JumpUnknownSourceActivity.this.d, JumpUnknownSourceActivity.this.e);
            JumpUnknownSourceActivity.this.finish();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (JumpUnknownSourceActivity.this.f17844c != null) {
                JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
                uk5.r(jumpUnknownSourceActivity, jumpUnknownSourceActivity.f17844c, true);
            }
            uk5.B(JumpUnknownSourceActivity.this.d, JumpUnknownSourceActivity.this.e);
            JumpUnknownSourceActivity.this.finish();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            JumpUnknownSourceActivity jumpUnknownSourceActivity = JumpUnknownSourceActivity.this;
            if (uk5.p(jumpUnknownSourceActivity, jumpUnknownSourceActivity.f17844c, JumpUnknownSourceActivity.this.d, JumpUnknownSourceActivity.this.e)) {
                uk5.a(JumpUnknownSourceActivity.this.d, JumpUnknownSourceActivity.this.e);
            } else {
                JumpUnknownSourceActivity jumpUnknownSourceActivity2 = JumpUnknownSourceActivity.this;
                uk5.r(jumpUnknownSourceActivity2, jumpUnknownSourceActivity2.f17844c, true);
            }
            uk5.h(JumpUnknownSourceActivity.this.d, JumpUnknownSourceActivity.this.e);
            JumpUnknownSourceActivity.this.finish();
        }
    }

    private void c() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void e() {
        if (this.f17842a != null || this.f17843b == null) {
            return;
        }
        try {
            qf5 qf5VarX = com.ss.android.socialbase.appdownloader.a.L().X();
            ya5 ya5VarJ = qf5VarX != null ? qf5VarX.j(this) : null;
            if (ya5VarJ == null) {
                ya5VarJ = new ia5(this);
            }
            int iB = f65.b(this, "tt_appdownloader_tip");
            int iB2 = f65.b(this, "tt_appdownloader_label_ok");
            int iB3 = f65.b(this, "tt_appdownloader_label_cancel");
            String strOptString = this.e.optString("jump_unknown_source_tips");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = getString(f65.b(this, "tt_appdownloader_jump_unknown_source_tips"));
            }
            ya5VarJ.j(iB).j(strOptString).a(iB2, new c()).b(iB3, new b()).c(new a()).j(false);
            this.f17842a = ya5VarJ.j();
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        c();
        com.ss.android.socialbase.appdownloader.b.f().h(this);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        com.ss.android.socialbase.appdownloader.b.f().h(this);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Intent intent = getIntent();
        this.f17843b = intent;
        if (intent != null) {
            this.f17844c = (Intent) intent.getParcelableExtra("intent");
            this.d = intent.getIntExtra("id", -1);
            try {
                this.e = new JSONObject(intent.getStringExtra("config"));
            } catch (Exception e) {
                vl.j(e);
            }
        }
        if (this.e == null) {
            wy4.u(this);
            return;
        }
        e();
        mj5 mj5Var = this.f17842a;
        if (mj5Var != null && !mj5Var.xt()) {
            this.f17842a.j();
        } else if (this.f17842a == null) {
            finish();
        }
    }
}
