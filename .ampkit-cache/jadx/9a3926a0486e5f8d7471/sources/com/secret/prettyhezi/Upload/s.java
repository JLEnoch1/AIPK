package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Upload.r;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class s extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f7631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f7632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f7633d;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7634d;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Upload.s$a$a, reason: collision with other inner class name */
        class C0113a extends Yclh4J3zF.s {
            C0113a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                r.c();
            }
        }

        a(Yclh4J3zF yclh4J3zF) {
            this.f7634d = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            this.f7634d.C("取消上传此内容？", new C0113a(), true);
        }
    }

    public s(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        setOrientation(0);
        setGravity(16);
        setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f7631b = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f7632c = g4.d.a(yclh4J3zF, 14.0f, -65536);
        linearLayout.addView(this.f7631b, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(10.0f);
        linearLayout.addView(this.f7632c, layoutParams);
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, yclh4J3zF.t0(R.string.cancel), 17);
        this.f7633d = textViewC;
        textViewC.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#333333"), 5.0f)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(40.0f));
        layoutParams2.leftMargin = g4.h.r(12.0f);
        addView(this.f7633d, layoutParams2);
        this.f7633d.setOnClickListener(new a(yclh4J3zF));
    }

    static String b(String str) {
        return str.equals("ErrNameFormat") ? "标题格式不对" : str.equals("RRVideoContentFormat") ? "简介格式不对" : str.equals("RRVideoVideoSizeFormat") ? "视频文件大小不符合要求" : str.equals("RRVideoVideoDurationFormat") ? "视频时长不符合要求" : str.equals("RRVideoVideoHeigtOrWidthFormat") ? "视频分辨率太高或太低" : str.equals("RRVideoNameIsEXits") ? "内容重复冲突，操作失败" : str.equals("RRVideoVhashIsEXits") ? "视频已被上传过" : str.equals("RRVideoPhashIsEXits") ? "缩略图重复，请重新选择缩略图" : str.equals("NotPermission") ? "没有上传权限" : (str.equals("InvalidAccountOrPassword") || str.equals("InvalidCredentials")) ? "账号或密码错误" : str.equals("InsufficientAmount") ? "已超过上传限额，请明天再试" : str.equals("IsExits") ? "已被上传过" : str.equals("ErrBoxNotFound") ? "盒子不存在" : str;
    }

    public void a() {
        String strB;
        r.g gVar = r.f7622b;
        if (gVar == null) {
            return;
        }
        this.f7631b.setText(gVar.title);
        if (gVar.deleted) {
            strB = "等待删除";
        } else {
            String str = gVar.err;
            if (str != null) {
                strB = b(str);
            } else {
                int i6 = gVar.status;
                if (i6 == 0) {
                    strB = "等待上传";
                } else if (i6 == 1) {
                    strB = "正在处理";
                } else if (i6 != 206) {
                    strB = (i6 == 210 || i6 == 300) ? "上传失败" : i6 != 304 ? HttpUrl.FRAGMENT_ENCODE_SET : "网络超时，下次登陆app会重试...";
                } else {
                    r.f fVar = gVar.zip;
                    if (fVar == null) {
                        fVar = gVar.audio;
                    }
                    strB = "正在上传 " + ((fVar.offset * 100) / fVar.encryptedSize) + "%";
                }
            }
        }
        this.f7632c.setText(strB);
    }
}
