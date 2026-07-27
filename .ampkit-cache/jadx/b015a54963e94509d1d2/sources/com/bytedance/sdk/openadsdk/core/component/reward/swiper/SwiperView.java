package com.bytedance.sdk.openadsdk.core.component.reward.swiper;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.swiper.BaseSwiper;

/* JADX INFO: loaded from: classes3.dex */
public class SwiperView extends BaseSwiper<ViewGroup> {
    public SwiperView(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.swiper.BaseSwiper
    public View ae(int i) {
        return (ViewGroup) this.j.get(i);
    }

    @Override // com.bytedance.adsdk.ugeno.swiper.BaseSwiper, com.bytedance.adsdk.ugeno.viewpager.ViewPager.r
    public void g(int i) {
        super.g(i);
    }

    @Override // com.bytedance.adsdk.ugeno.swiper.BaseSwiper
    public View j(int i, int i2) {
        if (this.j.isEmpty()) {
            return new View(getContext());
        }
        View viewAe = ae(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewAe instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (viewAe.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewAe.getParent()).removeView(viewAe);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(viewAe, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.swiper.BaseSwiper, com.bytedance.adsdk.ugeno.viewpager.ViewPager.r
    public void tl(int i) {
        super.tl(i);
    }
}
