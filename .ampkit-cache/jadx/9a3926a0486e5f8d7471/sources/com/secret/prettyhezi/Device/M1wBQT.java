package com.secret.prettyhezi.Device;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.d;
import g4.e;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class M1wBQT extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6198r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6199s;

    class a extends e {

        /* JADX INFO: renamed from: com.secret.prettyhezi.Device.M1wBQT$a$a, reason: collision with other inner class name */
        class C0068a implements t.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Device.M1wBQT$a$a$a, reason: collision with other inner class name */
            class C0069a extends Yclh4J3zF.s {
                C0069a() {
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    M1wBQT.this.finish();
                }
            }

            C0068a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                M1wBQT.this.E("申请成功，请每日留意系统消息", new C0069a(), false);
            }
        }

        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            M1wBQT.this.J0();
            j.o(v.f7323a + "user/loss/cert/json", true, new t.e(M1wBQT.this, new C0068a()));
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f6198r = linearLayoutD0;
        N(linearLayoutD0, "已经绑定其他账号");
        LinearLayout linearLayoutE = e(this.f6198r);
        this.f6199s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f6199s.setPadding(h.r(12.0f), h.r(20.0f), h.r(12.0f), h.r(20.0f));
        this.f6199s.addView(d.c(this, 14, -16777216, "每个设备只支持绑定一个账户，如果你的设备曾经绑定过别的账号，首先要先解绑那个账号才能绑定新的账号。\n\n如果你无法登陆绑定的账号，有两种方案可以尝试：\n1. 设置->注销登录->登录页面->忘记密码, 可以在修改密码页面补充完整账号，设置新的登录密码，你就可以找回丢失的账号信息。\n2. 如果无法找回以前的绑定账号，可以点击下方的按钮申请解除本设备的绑定关系。系统经过一段时间分析，如果认为已绑定的账号不再使用本设备，则解除绑定关系。", 3), new LinearLayout.LayoutParams(-1, -2));
        V(this.f6199s, "申请解除本设备的绑定账号", 40, 40).setOnClickListener(new a());
    }
}
