package com.bytedance.msdk.cw.cw.xt.j.xt;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class cw {

    private static class j extends com.bytedance.msdk.xt.cw {
        com.bytedance.sdk.openadsdk.ch.j.xt.j.j g = new com.bytedance.sdk.openadsdk.ch.j.xt.j.j(0 == true ? 1 : 0) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.cw.j.3
            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(View view, jy jyVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).m != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).m.j(view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void xt(View view, jy jyVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).m != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).m.j(view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(jy jyVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).m != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).m.j();
                }
            }
        };
        com.bytedance.sdk.openadsdk.v.j.xt.j.j oq = new com.bytedance.sdk.openadsdk.v.j.xt.j.j(0 == true ? 1 : 0) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.cw.j.4
            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void cw(com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.cw();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void j(com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void r(com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void up(com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.up();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void xt(com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.xt();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void j(int i, int i2) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.j(new com.bytedance.msdk.api.j(i, "Android MediaPlay Error Code :".concat(String.valueOf(i2))));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.j
            public void j(long j, long j2) {
                if (((com.bytedance.msdk.xt.cw) j.this).xt != null) {
                    ((com.bytedance.msdk.xt.cw) j.this).xt.j(j, j2);
                }
            }
        };
        private com.bytedance.sdk.openadsdk.i.cw.xt.g qv;
        private int vl;

        /* JADX WARN: Multi-variable type inference failed */
        j(com.bytedance.sdk.openadsdk.i.cw.xt.g gVar, boolean z) {
            Map<String, Object> mapF;
            this.qv = gVar;
            com.bytedance.sdk.openadsdk.i.cw.xt.cw cwVarMi = gVar.mi();
            if (cwVarMi != null) {
                f(cwVarMi.j());
                v(cwVarMi.cw());
                ch(cwVarMi.r());
                s(cwVarMi.xt());
                HashMap map = new HashMap();
                Map<String, String> mapUp = cwVarMi.up();
                if (mapUp != null && mapUp.size() > 0) {
                    map.putAll(mapUp);
                }
                up(map);
                if (com.bytedance.msdk.j.cw.xt.j("5.1.0.0")) {
                    x(cwVarMi.m());
                }
                if (com.bytedance.msdk.j.cw.xt.j("5.4.0.3")) {
                    vl(cwVarMi.ae());
                }
                if (com.bytedance.msdk.j.cw.xt.j("6.8.1.6")) {
                    oq(cwVarMi.tl());
                }
                qv(cwVarMi.g());
            }
            la(gVar.ae());
            gq(gVar.tl());
            p(gVar.g());
            a(gVar.ws() != null ? gVar.ws().cw() : null);
            qv(gVar.i());
            vl(gVar.av());
            rn(gVar.jy());
            r(gVar.oq());
            tl(gVar.av() == 4);
            ae(false);
            if (gVar.i() == 16 || gVar.i() == 3 || gVar.i() == 2 || gVar.i() == 131) {
                if (gVar.az() != null && !gVar.az().isEmpty() && gVar.az().get(0) != null) {
                    com.bytedance.sdk.openadsdk.i.cw.xt.vl vlVar = gVar.az().get(0);
                    l(vlVar.cw());
                    mi(vlVar.j());
                    w(vlVar.xt());
                }
            } else if (gVar.i() != 4) {
                com.bytedance.sdk.openadsdk.i.cw.xt.vl vlVarUp = gVar.up();
                if (vlVarUp == null && gVar.az() != null && !gVar.az().isEmpty() && gVar.az().get(0) != null) {
                    vlVarUp = gVar.az().get(0);
                }
                if (vlVarUp != null) {
                    l(vlVarUp.cw());
                    mi(vlVarUp.j());
                    w(vlVarUp.xt());
                }
            } else if (gVar.az() != null && gVar.az().size() > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<com.bytedance.sdk.openadsdk.i.cw.xt.vl> it = gVar.az().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().cw());
                }
                j((List<String>) arrayList);
            }
            if (z && (mapF = gVar.f()) != null) {
                double dJ = com.bytedance.msdk.j.cw.xt.j(mapF.get("price"));
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_ECMP", "pangle draw 返回的 cpm价格：".concat(String.valueOf(dJ)));
                j(dJ <= 0.0d ? 0.0d : dJ);
            }
            this.qv.j(this.oq);
            j(MediationConstant.EXTRA_ADID, Long.valueOf(yb()));
            j(MediationConstant.EXTRA_CID, Long.valueOf(ig()));
            j("duration", Double.valueOf(this.qv.j()));
            Map<String, Object> mapF2 = this.qv.f();
            if (mapF2 != null) {
                r(mapF2);
                j(MediationConstant.EXTRA_LOG_EXTRA, mapF2.toString());
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.up by() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar == null) {
                return super.by();
            }
            com.bytedance.sdk.openadsdk.i.cw.xt.up upVarKt = gVar.kt();
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getDownloadStatusController = ".concat(String.valueOf(upVarKt)));
            return upVarKt;
        }

        @Override // com.bytedance.msdk.xt.cw
        public int el() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                return gVar.cw();
            }
            return 0;
        }

        @Override // com.bytedance.msdk.xt.cw
        public int fs() {
            if (this.qv == null) {
                return super.fs();
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getAppCommentNum = " + this.qv.qv());
            return this.qv.qv();
        }

        @Override // com.bytedance.msdk.xt.cw
        public int hu() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                return gVar.r();
            }
            return 0;
        }

        @Override // com.bytedance.msdk.xt.cw
        public double hw() {
            if (this.qv == null) {
                return super.hw();
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getVideoDuration = " + this.qv.j());
            return this.qv.j();
        }

        @Override // com.bytedance.msdk.xt.cw
        public long ig() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                return com.bytedance.msdk.j.cw.xt.j(gVar.f());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public Bitmap ja() {
            if (this.qv == null) {
                return super.ja();
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getAdLogo = " + this.qv.m());
            return this.qv.m();
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.r kk() {
            if (this.qv == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getDislikeInfo");
            return this.qv.w();
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean kt() {
            return true;
        }

        @Override // com.bytedance.msdk.xt.cw
        public String o() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            return gVar != null ? com.bytedance.msdk.j.cw.xt.cw(gVar.f()) : "";
        }

        @Override // com.bytedance.msdk.xt.cw
        public Map<String, Object> p() {
            Map<String, Object> mapF;
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar == null || (mapF = gVar.f()) == null) {
                return null;
            }
            cw(mapF);
            return super.p();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void uf(String str) {
            if (this.qv != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.qv.j(str);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public long yb() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                return com.bytedance.msdk.j.cw.xt.xt(gVar.f());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.vl zk() {
            if (this.qv == null) {
                return super.zk();
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getVideoCoverImage = " + this.qv.up());
            return this.qv.up();
        }

        private void xt(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                try {
                    gVar.j(new com.bytedance.sdk.openadsdk.v.j.xt.j.xt(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.cw.j.1
                        @Override // com.bytedance.sdk.openadsdk.v.j.xt.j.xt
                        public void j(int i) {
                            if (((com.bytedance.msdk.xt.cw) j.this).up != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).up.j(i);
                            }
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
                this.qv.j(viewGroup, list, list2, list3, list4, view, this.g);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public String ae() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar;
            if (!uf() || (gVar = this.qv) == null || gVar.xt() == null) {
                return null;
            }
            return this.qv.xt().j();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void cw() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar == null || gVar.kt() == null) {
                return;
            }
            this.qv.kt().xt();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            super.j(viewGroup, list, list2, list3, list4, view);
            xt(viewGroup, list, list2, list3, list4, view);
        }

        @Override // com.bytedance.msdk.xt.cw
        public View oq() {
            if (this.qv == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getVideoView = " + this.qv.tj());
            return this.qv.tj();
        }

        @Override // com.bytedance.msdk.xt.cw
        public int r() {
            return this.vl;
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.msdk.api.r.j.ae.up tl() {
            if (uf()) {
                return new com.bytedance.msdk.api.r.j.ae.up() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.cw.j.2
                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void cw(long j) {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().cw(j);
                    }

                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void j(long j) {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().j(j);
                    }

                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void xt(long j) {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().xt(j);
                    }

                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void j() {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().cw();
                    }

                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void xt() {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().r();
                    }

                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void j(int i, int i2) {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().j(i, i2);
                    }

                    @Override // com.bytedance.msdk.api.r.j.ae.up
                    public void j(long j, int i, int i2) {
                        if (j.this.qv == null || j.this.qv.xt() == null) {
                            return;
                        }
                        j.this.qv.xt().j(j, i, i2);
                    }
                };
            }
            return null;
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean up() {
            return this.qv == null;
        }

        @Override // com.bytedance.msdk.xt.cw
        public void w() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                gVar.j((com.bytedance.sdk.openadsdk.v.j.xt.j.j) null);
                this.qv = null;
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.msdk.api.r.j.ae.oq oqVar, List<View> list4) {
            FrameLayout frameLayout;
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar;
            View viewTj;
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar2;
            View viewFindViewById;
            super.j(activity, viewGroup, list, list2, list3, oqVar, list4);
            xt(viewGroup, null, list, list2, list3, null);
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar3 = this.qv;
            if (gVar3 != null && gVar3.m() != null && oqVar != null && (viewFindViewById = viewGroup.findViewById(oqVar.vl)) != null) {
                viewFindViewById.setVisibility(0);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    imageView.setImageBitmap(this.qv.m());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.width = com.bytedance.msdk.j.up.ae.xt(viewGroup.getContext(), 38.0f);
                    layoutParams.height = com.bytedance.msdk.j.up.ae.xt(viewGroup.getContext(), 38.0f);
                    viewFindViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (viewFindViewById instanceof ImageView) {
                    ((ImageView) viewFindViewById).setImageBitmap(this.qv.m());
                }
            }
            if ((uf() && (gVar2 = this.qv) != null && gVar2.xt() != null && !TextUtils.isEmpty(this.qv.xt().j())) || oqVar == null || (frameLayout = (FrameLayout) viewGroup.findViewById(oqVar.ae)) == null || (gVar = this.qv) == null || (viewTj = gVar.tj()) == null) {
                return;
            }
            xt(viewTj);
            frameLayout.removeAllViews();
            frameLayout.addView(viewTj, -1, -1);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void oq(boolean z) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : setCanInterruptVideoPlay b = ".concat(String.valueOf(z)));
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                gVar.j(z);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void xt() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar == null || gVar.kt() == null || this.vl != 3) {
                return;
            }
            this.qv.kt().j();
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.ae xt(Dialog dialog, Integer[] numArr) {
            if (this.qv == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.qv.j(dialog, numArr);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void xt(Activity activity) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : setActivityForDownloadApp  activity = ".concat(String.valueOf(activity)));
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                gVar.xt(activity);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j() {
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar == null || gVar.kt() == null || this.vl != 2) {
                return;
            }
            this.qv.kt().j();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
            if (this.qv != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw :  activity = " + activity + " pluginDislikeInteractionCallback:" + jVar);
                this.qv.j(activity, jVar);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Dialog dialog, Integer[] numArr) {
            if (this.qv != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw :  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.qv.xt(dialog, numArr);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
            if (this.qv != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : getDislikeDialog = ".concat(String.valueOf(activity)));
                return this.qv.j(activity);
            }
            return super.j(activity);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Bitmap bitmap, int i) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : setPauseIcon bitmap = " + bitmap + " i = " + i);
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                gVar.j(bitmap, i);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : setDrawVideoListener pluginDrawVideoListener = ".concat(String.valueOf(jVar)));
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                gVar.j(jVar);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle draw : setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(cwVar)));
            com.bytedance.sdk.openadsdk.i.cw.xt.g gVar = this.qv;
            if (gVar != null) {
                gVar.j(cwVar);
            }
        }
    }

    public void j(final boolean z, gq gqVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final com.bytedance.msdk.cw.cw.xt.j.xt xtVar2) {
        if (gqVar == null || xtVar2 == null) {
            return;
        }
        gqVar.j(xtVar, new com.bytedance.sdk.openadsdk.tj.j.xt.j.xt(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.cw.1
            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.xt
            public void j(int i, String str) {
                xtVar2.j(new com.bytedance.msdk.api.j(i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.xt
            public void j(List<com.bytedance.sdk.openadsdk.i.cw.xt.g> list) {
                if (list == null || list.isEmpty()) {
                    xtVar2.j(new com.bytedance.msdk.api.j(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load成功但返回广告是空"));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<com.bytedance.sdk.openadsdk.i.cw.xt.g> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new j(it.next(), z));
                }
                xtVar2.j(arrayList);
            }
        });
    }
}
