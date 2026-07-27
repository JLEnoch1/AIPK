package com.baidu.mapapi.map.bmsdk.ui;

import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.CollisionBehavior;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.ui.BmRichView;

/* JADX INFO: loaded from: classes.dex */
public class RichView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BmRichView f4907a = new BmRichView();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BmBaseUI f4908b;

    public BmRichView getBmRichView() {
        return this.f4907a;
    }

    public BmBaseUI getView() {
        return this.f4908b;
    }

    public void setAnimation(Animation animation) {
        BmAnimation bmAnimation;
        if (animation == null || (bmAnimation = animation.bmAnimation) == null) {
            return;
        }
        this.f4907a.a(bmAnimation);
    }

    public void setCollisionBehavior(CollisionBehavior collisionBehavior) {
        this.f4907a.a(collisionBehavior.getNumber());
    }

    public void setCollisionPriority(short s) {
        BmRichView bmRichView = this.f4907a;
        if (s < 0) {
            s = 0;
        }
        bmRichView.a(s);
    }

    public void setLocated(Located located) {
        this.f4907a.b(located.getNumber());
    }

    public void setScale(float f) {
        this.f4907a.a(f);
    }

    public void setScaleX(float f) {
        this.f4907a.b(f);
    }

    public void setScaleY(float f) {
        this.f4907a.c(f);
    }

    public void setShowLevel(int i, int i2) {
        this.f4907a.a(i, i2);
    }

    public void setView(BaseUI baseUI) {
        this.f4907a.a(baseUI.getBmBaseUI());
    }

    public void setVisibility(int i) {
        this.f4907a.c(i);
    }
}
