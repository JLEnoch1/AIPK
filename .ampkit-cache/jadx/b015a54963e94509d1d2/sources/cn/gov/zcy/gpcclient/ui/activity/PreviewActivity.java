package cn.gov.zcy.gpcclient.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.data.domain.response.ImageInfo;
import cn.gov.zcy.gpcclient.ui.activity.PreviewActivity;
import cn.gov.zcy.gpcclient.ui.adapter.ImageAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.f;
import defpackage.ce0;
import defpackage.pn1;
import defpackage.sb1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PreviewActivity extends BaseActivity {
    public static final a e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageInfo f2571c;
    public Map<Integer, View> d = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void startActivity(@NonNull Context context, @NonNull String str) {
            pn1.f(context, f.X);
            pn1.f(str, RemoteMessageConst.MessageBody.PARAM);
            Intent intent = new Intent(context, (Class<?>) PreviewActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString(RemoteMessageConst.MessageBody.PARAM, str);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(PreviewActivity previewActivity, View view) {
        pn1.f(previewActivity, "this$0");
        previewActivity.finish();
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pics_view);
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity
    public void r(Bundle bundle) {
        ArrayList<ImageInfo.Info> urls;
        pn1.f(bundle, "bundle");
        String string = bundle.getString(RemoteMessageConst.MessageBody.PARAM);
        findViewById(R.id.back_tv).setOnClickListener(new View.OnClickListener() { // from class: e03
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewActivity.x(this.f20331a, view);
            }
        });
        if (string != null) {
            ImageInfo imageInfo = (ImageInfo) new sb1().i(string, ImageInfo.class);
            this.f2571c = imageInfo;
            if (imageInfo != null && (urls = imageInfo.getUrls()) != null && urls.size() > 0) {
                String name = urls.get(0).getName();
                if (name != null) {
                    ((TextView) findViewById(R.id.header_title_tv)).setText(name);
                    return;
                }
                return;
            }
        }
        ((TextView) findViewById(R.id.header_title_tv)).setText("图片预览");
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity
    public void s() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.message_pager);
        ImageInfo imageInfo = this.f2571c;
        viewPager.setAdapter(new ImageAdapter(this, imageInfo != null ? imageInfo.getUrls() : null, 0));
        viewPager.setCurrentItem(0, true);
    }
}
