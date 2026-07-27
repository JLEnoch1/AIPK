package com.bytedance.msdk.core.admanager.reward.rewardagain;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class GMRewardAgainDialogActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(kt.ae(this, "reward_again_dialog"));
        ImageView imageView = (ImageView) findViewById(kt.m(this, "ra_pic"));
        TextView textView = (TextView) findViewById(kt.m(this, "ra_title"));
        TextView textView2 = (TextView) findViewById(kt.m(this, "ra_btn_ok"));
        TextView textView3 = (TextView) findViewById(kt.m(this, "ra_btn_cancel"));
        xt xtVar = cw.cw().j;
        if (xtVar != null) {
            textView.setText(xtVar.xt());
            textView2.setText(xtVar.r());
            textView3.setText(xtVar.up());
            if (!TextUtils.isEmpty(xtVar.cw())) {
                new com.bytedance.msdk.j.up.xt(imageView).j((Object[]) new String[]{xtVar.cw()});
            }
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.GMRewardAgainDialogActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GMRewardAgainDialogActivity.this.finish();
                Runnable runnable = cw.cw().xt;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.GMRewardAgainDialogActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GMRewardAgainDialogActivity.this.finish();
                Runnable runnable = cw.cw().cw;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
