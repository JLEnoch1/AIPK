package com.secret.prettyhezi.User;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class AboLAWQcR extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7638s;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", AboLAWQcR.this.getPackageName(), null));
            AboLAWQcR.this.startActivity(intent);
        }
    }

    public void T0() {
        TextView textViewB = g4.d.b(this, 18.0f, -16777216, "允许存储权限的几种方法：");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(20.0f);
        this.f7638s.addView(textViewB, layoutParams);
        TextView textViewB2 = g4.d.b(this, 16.0f, -16777216, "1.在App弹出是否允许的时候选择始终允许");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewB2, layoutParams2);
        TextView textViewB3 = g4.d.b(this, 16.0f, -16777216, "2.在系统设置中允许访问");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = g4.h.r(20.0f);
        this.f7638s.addView(textViewB3, layoutParams3);
        TextView textViewB4 = g4.d.b(this, 14.0f, -16777216, "若在App弹出的是否允许访问的时候点击了禁止访问，可以在系统设置中打开本应用的存储权限许可");
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewB4, layoutParams4);
        TextView textViewC = g4.d.c(this, 16, -1, "打开设置", 17);
        textViewC.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        textViewC.setOnClickListener(new a());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f));
        layoutParams5.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewC, layoutParams5);
        TextView textViewB5 = g4.d.b(this, 16.0f, -16777216, "3.尝试卸载后重装App");
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = g4.h.r(20.0f);
        this.f7638s.addView(textViewB5, layoutParams6);
        TextView textViewB6 = g4.d.b(this, 14.0f, -16777216, "如果不知道怎么操作第2种方法，可以考虑卸载再重装，当App请求权限的时候选择允许");
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewB6, layoutParams7);
        TextView textViewB7 = g4.d.b(this, 16.0f, -16777216, "4.上网搜索设置权限的方法");
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.topMargin = g4.h.r(20.0f);
        this.f7638s.addView(textViewB7, layoutParams8);
        TextView textViewB8 = g4.d.b(this, 14.0f, -16777216, "如果还是设置不了，可能你的手机需要特别的设置方法，请上网搜索解决方法");
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewB8, layoutParams9);
    }

    public void U0() {
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "以下操作需要用户提供存储权限：\n\n1.绑定设备；\n2.保存/下载图片或者视频到设备；\n3.上传图片或者视频。\n");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(2.0f);
        this.f7638s.addView(textViewB, layoutParams);
    }

    public void V0() {
        TextView textViewB = g4.d.b(this, 18.0f, -65536, "解除管控!");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewB, layoutParams);
        TextView textViewB2 = g4.d.b(this, 16.0f, -65536, "在有的手机系统里面，应用被管控(本应用不收集任何用户信息或者做对用户有害的事情)，请在设置中搜索 管控，找到 用户管控中心，把本应用解除管控。");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(10.0f);
        this.f7638s.addView(textViewB2, layoutParams2);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7637r = linearLayoutD0;
        N(linearLayoutD0, "权限设置帮助");
        LinearLayout linearLayoutE = e(this.f7637r);
        this.f7638s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7638s.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(20.0f));
        U0();
        W(this.f7638s, Color.parseColor("#cccccc"), 1.0f, 0, 20);
        V0();
        T0();
    }
}
