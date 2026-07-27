package com.bytedance.adsdk.ugeno.widget.frame;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.adsdk.ugeno.xt.j<UGFrameLayout> {
    private UGFrameLayout ll;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.widget.frame.j$j, reason: collision with other inner class name */
    public static class C0203j extends j.C0206j {
        protected int s;

        public C0203j(com.bytedance.adsdk.ugeno.xt.j jVar) {
            super(jVar);
            this.s = -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int xt(String str) {
            str.hashCode();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        public void j(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.j(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.s = j(str2);
            }
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams j() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.j, (int) this.xt);
            layoutParams.leftMargin = (int) this.m;
            layoutParams.rightMargin = (int) this.ae;
            layoutParams.topMargin = (int) this.tl;
            layoutParams.bottomMargin = (int) this.g;
            layoutParams.gravity = this.s;
            return layoutParams;
        }

        private int j(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iXt = 0;
            for (String str2 : strArrSplit) {
                iXt |= xt(str2);
            }
            return iXt;
        }
    }

    public j(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: qb, reason: merged with bridge method [inline-methods] */
    public UGFrameLayout j() {
        UGFrameLayout uGFrameLayout = new UGFrameLayout(this.xt);
        this.ll = uGFrameLayout;
        uGFrameLayout.j(this);
        return this.ll;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public j.C0206j tl() {
        return new C0203j(this);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        this.ll.setEventMap(this.ka);
        super.xt();
    }
}
