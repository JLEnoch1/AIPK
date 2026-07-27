package com.bytedance.sdk.openadsdk.i.j;

import android.util.Pair;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.mediation.bridge.MediationAdClassLoader;
import com.bytedance.sdk.openadsdk.tj.j.j.j.cw;
import com.bytedance.sdk.openadsdk.tj.j.j.j.m;
import com.bytedance.sdk.openadsdk.tj.j.j.j.r;
import com.bytedance.sdk.openadsdk.tj.j.j.j.up;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.i.j.j$j, reason: collision with other inner class name */
    public static class C0378j implements TTAdNative {
        private final j j;

        protected C0378j(j jVar) {
            this.j = jVar;
        }

        private ValueSet j(AdSlot adSlot) {
            xy4 xy4VarJ = xy4.j(com.bytedance.sdk.openadsdk.i.j.cw.xt.j(adSlot));
            xy4VarJ.g(8302, MediationAdClassLoader.getInstance());
            return xy4VarJ.k();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadBannerExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.j.g(j(adSlot), new up(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    nativeExpressAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadDrawFeedAd(AdSlot adSlot, TTAdNative.DrawFeedAdListener drawFeedAdListener) {
            try {
                this.j.cw(j(adSlot), new com.bytedance.sdk.openadsdk.tj.j.j.j.j(drawFeedAdListener));
            } catch (Exception e) {
                if (drawFeedAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    drawFeedAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadExpressDrawFeedAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.j.tl(j(adSlot), new up(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    nativeExpressAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFeedAd(AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
            try {
                this.j.j(j(adSlot), new com.bytedance.sdk.openadsdk.tj.j.j.j.xt(feedAdListener));
            } catch (Exception e) {
                if (feedAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    feedAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFullScreenVideoAd(AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
            try {
                this.j.m(j(adSlot), new cw(fullScreenVideoAdListener));
            } catch (Exception e) {
                if (fullScreenVideoAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    fullScreenVideoAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeAd(AdSlot adSlot, TTAdNative.NativeAdListener nativeAdListener) {
            try {
                this.j.r(j(adSlot), new r(nativeAdListener));
            } catch (Exception e) {
                if (nativeAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    nativeAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.j.ae(j(adSlot), new up(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    nativeExpressAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadRewardVideoAd(AdSlot adSlot, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
            try {
                this.j.up(j(adSlot), new m(rewardVideoAdListener));
            } catch (Exception e) {
                if (rewardVideoAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    rewardVideoAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadSplashAd(AdSlot adSlot, TTAdNative.CSJSplashAdListener cSJSplashAdListener, int i) {
            try {
                this.j.j(j(adSlot), new xt(cSJSplashAdListener), i);
            } catch (Exception e) {
                if (cSJSplashAdListener != null) {
                    final Pair<Integer, String> pairJ = this.j.j(e);
                    cSJSplashAdListener.onSplashLoadFail(new CSJAdError() { // from class: com.bytedance.sdk.openadsdk.i.j.j.j.1
                        @Override // com.bytedance.sdk.openadsdk.CSJAdError
                        public int getCode() {
                            return ((Integer) pairJ.first).intValue();
                        }

                        @Override // com.bytedance.sdk.openadsdk.CSJAdError
                        public String getMsg() {
                            return (String) pairJ.second;
                        }
                    });
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadStream(AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
            try {
                this.j.xt(j(adSlot), new com.bytedance.sdk.openadsdk.tj.j.j.j.xt(feedAdListener));
            } catch (Exception e) {
                if (feedAdListener != null) {
                    Pair<Integer, String> pairJ = this.j.j(e);
                    feedAdListener.onError(((Integer) pairJ.first).intValue(), (String) pairJ.second);
                }
            }
        }
    }

    public abstract void ae(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void cw(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void g(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract Pair<Integer, String> j(Exception exc);

    public TTAdNative j() {
        return new C0378j(this);
    }

    public abstract void j(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void j(ValueSet valueSet, Function<SparseArray<Object>, Object> function, int i);

    public abstract void m(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void r(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void tl(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void up(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void xt(ValueSet valueSet, Function<SparseArray<Object>, Object> function);
}
