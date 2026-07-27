package cn.sharesdk.framework;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.core.view.ViewCompat;
import cn.sharesdk.framework.loopshare.LoopSharePasswordListener;
import cn.sharesdk.framework.loopshare.LoopShareResultListener;
import cn.sharesdk.framework.loopshare.MobLinkAPI;
import cn.sharesdk.framework.loopshare.MoblinkActionListener;
import cn.sharesdk.framework.loopshare.watermark.FirstPic;
import cn.sharesdk.framework.loopshare.watermark.ReadQrImageListener;
import cn.sharesdk.framework.loopshare.watermark.WaterMarkListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.j;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.mob.commons.eventrecoder.EventRecorder;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static ArrayList<Platform> a() {
        ArrayList<Platform> arrayListF = f();
        a(arrayListF);
        return arrayListF;
    }

    public static Activity b() {
        return cn.sharesdk.framework.authorize.b.c().b();
    }

    public static boolean c() {
        return cn.sharesdk.framework.authorize.b.c().a();
    }

    public static boolean d() {
        return cn.sharesdk.framework.authorize.f.c().a();
    }

    public static HashMap<String, Object> e() {
        MobLinkAPI.a();
        return MobLinkAPI.d();
    }

    private static ArrayList<Platform> f() {
        String[] strArr = {"cn.sharesdk.douban.Douban", "cn.sharesdk.evernote.Evernote", "cn.sharesdk.facebook.Facebook", "cn.sharesdk.renren.Renren", "cn.sharesdk.sina.weibo.SinaWeibo", "cn.sharesdk.kaixin.KaiXin", "cn.sharesdk.linkedin.LinkedIn", "cn.sharesdk.system.email.Email", "cn.sharesdk.system.text.ShortMessage", "cn.sharesdk.tencent.qq.QQ", "cn.sharesdk.tencent.qzone.QZone", "cn.sharesdk.tencent.weibo.TencentWeibo", "cn.sharesdk.twitter.Twitter", "cn.sharesdk.wechat.friends.Wechat", "cn.sharesdk.wechat.moments.WechatMoments", "cn.sharesdk.wechat.favorite.WechatFavorite", "cn.sharesdk.youdao.YouDao", "cn.sharesdk.google.GooglePlus", "cn.sharesdk.foursquare.FourSquare", "cn.sharesdk.pinterest.Pinterest", "cn.sharesdk.flickr.Flickr", "cn.sharesdk.tumblr.Tumblr", "cn.sharesdk.dropbox.Dropbox", "cn.sharesdk.vkontakte.VKontakte", "cn.sharesdk.instagram.Instagram", "cn.sharesdk.yixin.friends.Yixin", "cn.sharesdk.yixin.moments.YixinMoments", "cn.sharesdk.mingdao.Mingdao", "cn.sharesdk.line.Line", "cn.sharesdk.kakao.story.KakaoStory", "cn.sharesdk.kakao.talk.KakaoTalk", "cn.sharesdk.whatsapp.WhatsApp", "cn.sharesdk.pocket.Pocket", "cn.sharesdk.instapaper.Instapaper", "cn.sharesdk.facebookmessenger.FacebookMessenger", "cn.sharesdk.alipay.friends.Alipay", "cn.sharesdk.alipay.moments.AlipayMoments", "cn.sharesdk.dingding.friends.Dingding", "cn.sharesdk.youtube.Youtube", "cn.sharesdk.meipai.Meipai", "cn.sharesdk.telegram.Telegram", "cn.sharesdk.cmcc.Cmcc", "cn.sharesdk.reddit.Reddit", "cn.sharesdk.telecom.Telecom", "cn.sharesdk.accountkit.Accountkit", "cn.sharesdk.douyin.Douyin", "cn.sharesdk.wework.Wework", "cn.sharesdk.oasis.Oasis", "cn.sharesdk.hwaccount.HWAccount", "cn.sharesdk.xmaccount.XMAccount", "cn.sharesdk.snapchat.Snapchat", "cn.sharesdk.littleredbook.Littleredbook", "cn.sharesdk.kuaishou.Kuaishou", "cn.sharesdk.watermelonvideo.Watermelonvideo", "cn.sharesdk.tiktok.Tiktok", "cn.sharesdk.yinxiang.YinXiang"};
        ArrayList<Platform> arrayList = new ArrayList<>();
        for (int i = 0; i < 56; i++) {
            try {
                arrayList.add((Platform) ReflectHelper.newInstance(ReflectHelper.importClass(strArr[i]), new Object[0]));
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public static void a(ArrayList<Platform> arrayList) {
        if (arrayList == null) {
            return;
        }
        Collections.sort(arrayList, new Comparator<Platform>() { // from class: cn.sharesdk.framework.h.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Platform platform, Platform platform2) {
                int platformId;
                int platformId2;
                if (platform.getSortId() != platform2.getSortId()) {
                    platformId = platform.getSortId();
                    platformId2 = platform2.getSortId();
                } else {
                    platformId = platform.getPlatformId();
                    platformId2 = platform2.getPlatformId();
                }
                return platformId - platformId2;
            }
        });
    }

    public static void b(boolean z) {
        cn.sharesdk.framework.authorize.f fVarC = cn.sharesdk.framework.authorize.f.c();
        if (fVarC != null) {
            fVarC.a(z);
        }
    }

    public static void a(Activity activity) {
        cn.sharesdk.framework.authorize.b bVarC = cn.sharesdk.framework.authorize.b.c();
        if (bVarC != null) {
            bVarC.a(activity);
        }
    }

    public static void a(boolean z) {
        cn.sharesdk.framework.authorize.b bVarC = cn.sharesdk.framework.authorize.b.c();
        if (bVarC != null) {
            bVarC.a(z);
        }
    }

    public static void a(Context context, ReadQrImageListener readQrImageListener) {
        FirstPic.a(context, readQrImageListener);
    }

    public static void a(String str, String str2, String str3, String str4, WaterMarkListener waterMarkListener) {
        cn.sharesdk.framework.loopshare.watermark.c.a(str, str2, str3, str4, waterMarkListener);
    }

    public static Bitmap a(String str, int i, int i2) {
        j.a();
        return j.a(str, i, i2, "UTF_8", "H", "2", ViewCompat.MEASURED_STATE_MASK, -1);
    }

    public static void a(HashMap<String, Object> map, MoblinkActionListener moblinkActionListener) {
        try {
            MobLinkAPI.a();
            MobLinkAPI.a(map, moblinkActionListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCore mobLinkGetMobID " + th, new Object[0]);
        }
    }

    public static void a(HashMap<String, Object> map, String str, LoopSharePasswordListener loopSharePasswordListener) {
        try {
            MobLinkAPI.a();
            MobLinkAPI.a(map, str, loopSharePasswordListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCore preparePassWord " + th, new Object[0]);
        }
    }

    public static void a(boolean z, LoopSharePasswordListener loopSharePasswordListener) {
        try {
            MobLinkAPI.a();
            MobLinkAPI.a(z, loopSharePasswordListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCore readPassWord " + th, new Object[0]);
        }
    }

    public static void a(LoopShareResultListener loopShareResultListener) {
        try {
            MobLinkAPI.a();
            MobLinkAPI.b(loopShareResultListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCore prepareLoopShare " + th, new Object[0]);
        }
    }

    public static void a(Handler handler) {
        cn.sharesdk.framework.b.d dVarA = cn.sharesdk.framework.b.d.a();
        if (dVarA != null) {
            dVarA.a(handler);
            dVarA.e();
        }
    }

    public static void a(int i, Platform platform) {
        cn.sharesdk.framework.b.b.d dVar = new cn.sharesdk.framework.b.b.d();
        if (i == 1) {
            dVar.f2703a = "SHARESDK_ENTER_SHAREMENU";
        } else if (i == 2) {
            dVar.f2703a = "SHARESDK_CANCEL_SHAREMENU";
        } else if (i == 3) {
            dVar.f2703a = "SHARESDK_EDIT_SHARE";
        } else if (i == 4) {
            dVar.f2703a = "SHARESDK_FAILED_SHARE";
        } else if (i == 5) {
            dVar.f2703a = "SHARESDK_CANCEL_SHARE";
        }
        if (platform != null) {
            dVar.f2704b = platform.getPlatformId();
        }
        cn.sharesdk.framework.b.d dVarA = cn.sharesdk.framework.b.d.a();
        if (dVarA != null) {
            dVarA.a(dVar);
        }
    }

    public static void a(String str, int i) {
        cn.sharesdk.framework.b.d dVarA = cn.sharesdk.framework.b.d.a();
        if (dVarA == null) {
            return;
        }
        cn.sharesdk.framework.b.b.a aVar = new cn.sharesdk.framework.b.b.a();
        aVar.f2699b = str;
        aVar.f2698a = i;
        dVarA.a(aVar);
    }

    public static HashMap<Integer, HashMap<String, Object>> a(HashMap<String, Object> map) {
        int i;
        HashMap<Integer, HashMap<String, Object>> map2 = null;
        if (map != null && map.size() > 0) {
            ArrayList<HashMap<String, Object>> arrayList = (ArrayList) map.get("fakelist");
            if (arrayList == null) {
                return null;
            }
            map2 = new HashMap<>();
            EventRecorder.addBegin(OnekeyShare.SHARESDK_TAG, "parseDevInfo");
            for (HashMap<String, Object> map3 : arrayList) {
                if (map3 != null) {
                    try {
                        i = ResHelper.parseInt(String.valueOf(map3.get("snsplat")));
                    } catch (Throwable th) {
                        SSDKLog.b().w(th);
                        i = -1;
                    }
                    if (i != -1) {
                        map2.put(Integer.valueOf(i), map3);
                    }
                }
            }
            EventRecorder.addEnd(OnekeyShare.SHARESDK_TAG, "parseDevInfo");
        }
        return map2;
    }
}
