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
            To view partially-correct add '--show-bad-code' argument
        */
        private int xt(java.lang.String r6) {
            /*
                r5 = this;
                r6.hashCode()
                int r0 = r6.hashCode()
                r1 = 5
                r2 = 3
                r3 = 1
                r4 = -1
                switch(r0) {
                    case -1383228885: goto L52;
                    case -1364013995: goto L47;
                    case -348726240: goto L3c;
                    case 115029: goto L31;
                    case 3317767: goto L26;
                    case 108511772: goto L1b;
                    case 1063616078: goto L10;
                    default: goto Le;
                }
            Le:
                r6 = -1
                goto L5c
            L10:
                java.lang.String r0 = "center_horizontal"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L19
                goto Le
            L19:
                r6 = 6
                goto L5c
            L1b:
                java.lang.String r0 = "right"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L24
                goto Le
            L24:
                r6 = 5
                goto L5c
            L26:
                java.lang.String r0 = "left"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L2f
                goto Le
            L2f:
                r6 = 4
                goto L5c
            L31:
                java.lang.String r0 = "top"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L3a
                goto Le
            L3a:
                r6 = 3
                goto L5c
            L3c:
                java.lang.String r0 = "center_vertical"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L45
                goto Le
            L45:
                r6 = 2
                goto L5c
            L47:
                java.lang.String r0 = "center"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L50
                goto Le
            L50:
                r6 = 1
                goto L5c
            L52:
                java.lang.String r0 = "bottom"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L5b
                goto Le
            L5b:
                r6 = 0
            L5c:
                switch(r6) {
                    case 0: goto L6e;
                    case 1: goto L6b;
                    case 2: goto L68;
                    case 3: goto L65;
                    case 4: goto L63;
                    case 5: goto L70;
                    case 6: goto L61;
                    default: goto L5f;
                }
            L5f:
                r1 = -1
                goto L70
            L61:
                r1 = 1
                goto L70
            L63:
                r1 = 3
                goto L70
            L65:
                r1 = 48
                goto L70
            L68:
                r1 = 16
                goto L70
            L6b:
                r1 = 17
                goto L70
            L6e:
                r1 = 80
            L70:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.widget.frame.j.C0203j.xt(java.lang.String):int");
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
