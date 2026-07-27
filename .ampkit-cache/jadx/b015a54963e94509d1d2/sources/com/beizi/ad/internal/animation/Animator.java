package com.beizi.ad.internal.animation;

import android.content.Context;
import android.widget.ViewAnimator;

/* JADX INFO: loaded from: classes2.dex */
public class Animator extends ViewAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f6419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f6420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f6421c;
    private long d;

    public Animator(Context context, h hVar, g gVar, long j) {
        super(context);
        this.f6419a = null;
        this.f6420b = hVar;
        this.f6421c = gVar;
        this.d = j;
        this.f6419a = a.a(hVar, j, gVar);
        setAnimation();
    }

    @Override // android.view.View
    public void clearAnimation() {
        setInAnimation(null);
        setOutAnimation(null);
    }

    public g getTransitionDirection() {
        return this.f6421c;
    }

    public long getTransitionDuration() {
        return this.d;
    }

    public h getTransitionType() {
        return this.f6420b;
    }

    public void setAnimation() {
        f fVar = this.f6419a;
        if (fVar != null) {
            setInAnimation(fVar.a());
            setOutAnimation(this.f6419a.b());
        }
    }

    public void setTransitionDirection(g gVar) {
        if (this.f6421c != gVar) {
            this.f6421c = gVar;
            this.f6419a = a.a(this.f6420b, this.d, gVar);
            setAnimation();
        }
    }

    public void setTransitionDuration(long j) {
        if (this.d != j) {
            this.d = j;
            this.f6419a = a.a(this.f6420b, j, this.f6421c);
            setAnimation();
        }
    }

    public void setTransitionType(h hVar) {
        if (this.f6420b != hVar) {
            this.f6420b = hVar;
            this.f6419a = a.a(hVar, this.d, this.f6421c);
            setAnimation();
        }
    }
}
