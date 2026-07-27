package cn.sharesdk.framework;

import android.graphics.Bitmap;
import cn.sharesdk.framework.b.b.f;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class Platform {
    public static final int ACTION_AUTHORIZING = 1;
    protected static final int ACTION_CUSTOMER = 655360;
    public static final int ACTION_FOLLOWING_USER = 6;
    protected static final int ACTION_GETTING_BILATERAL_LIST = 10;
    protected static final int ACTION_GETTING_FOLLOWER_LIST = 11;
    public static final int ACTION_GETTING_FRIEND_LIST = 2;
    public static final int ACTION_SENDING_DIRECT_MESSAGE = 5;
    public static final int ACTION_SHARE = 9;
    public static final int ACTION_TIMELINE = 7;
    public static final int ACTION_USER_INFOR = 8;
    public static final int CUSTOMER_ACTION_MASK = 65535;
    public static final int GGP_REFUSE = 21;
    public static final int INSTAGRAM_FRIEND = 13;
    public static final int KAKAO_COMMERCE_TEMPLATE = 18;
    public static final int KAKAO_CUSTOM_TEMPLATE = 20;
    public static final int KAKAO_FEED_TEMPLATE = 16;
    public static final int KAKAO_TEXT_TEMPLATE = 19;
    public static final int KAKAO_URL_TEMPLATE = 17;
    public static final int OPEN_WXMINIPROGRAM = 12;
    public static final int QQ_MINI_PROGRAM = 15;
    public static final int SHARE_APPS = 7;
    public static final int SHARE_EMOJI = 9;
    public static final int SHARE_FILE = 8;
    public static final int SHARE_IMAGE = 2;
    public static final int SHARE_LINKCARD = 14;
    public static final int SHARE_MUSIC = 5;
    public static final int SHARE_TEXT = 1;
    public static final int SHARE_VIDEO = 6;
    public static final int SHARE_WEBPAGE = 4;
    public static final int SHARE_WXMINIPROGRAM = 11;
    public static final int SHARE_ZHIFUBAO = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f2639a;
    protected final PlatformDb db;
    protected PlatformActionListener listener;

    public static class ShareParams extends InnerShareParams {
        public ShareParams() {
        }

        public ShareParams(HashMap<String, Object> map) {
            super(map);
        }

        public ShareParams(String str) {
            super(str);
        }
    }

    public Platform() {
        f fVar = new f(this);
        this.f2639a = fVar;
        this.db = fVar.g();
        this.listener = this.f2639a.i();
    }

    public void SSOSetting(boolean z) {
        this.f2639a.a(z);
    }

    void a() {
        this.f2639a.a(false);
        this.f2639a.a(getName());
    }

    protected void afterRegister(int i, Object obj) {
        this.f2639a.b(i, obj);
    }

    public void authorize() {
        authorize(null);
    }

    boolean b() {
        return this.f2639a.f();
    }

    protected abstract boolean checkAuthorize(int i, Object obj);

    protected void copyDevinfo(String str, String str2) {
        ShareSDK.a(str, str2);
    }

    protected void copyNetworkDevinfo(int i, int i2) {
        ShareSDK.a(i, i2);
    }

    public void customerProtocol(String str, String str2, short s, HashMap<String, Object> map, HashMap<String, String> map2) {
        this.f2639a.a(str, str2, s, map, map2);
    }

    protected abstract void doAuthorize(String[] strArr);

    protected abstract void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> map, HashMap<String, String> map2);

    protected abstract void doShare(ShareParams shareParams);

    protected abstract HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> map);

    protected abstract f.a filterShareContent(ShareParams shareParams, HashMap<String, Object> map);

    protected abstract void follow(String str);

    public void followFriend(String str) {
        this.f2639a.b(str);
    }

    protected abstract HashMap<String, Object> getBilaterals(int i, int i2, String str);

    public PlatformDb getDb() {
        return this.db;
    }

    public String getDevinfo(String str) {
        return getDevinfo(getName(), str);
    }

    protected abstract HashMap<String, Object> getFollowers(int i, int i2, String str);

    protected abstract HashMap<String, Object> getFollowings(int i, int i2, String str);

    protected abstract void getFriendList(int i, int i2, String str);

    public int getId() {
        return this.f2639a.a();
    }

    public abstract String getName();

    protected String getNetworkDevinfo(String str, String str2) {
        return getNetworkDevinfo(getPlatformId(), str, str2);
    }

    public PlatformActionListener getPlatformActionListener() {
        return this.f2639a.c();
    }

    protected abstract int getPlatformId();

    public String getShortLintk(String str, boolean z) {
        return this.f2639a.a(str, z);
    }

    public int getSortId() {
        return this.f2639a.b();
    }

    public void getTimeLine(String str, int i, int i2) {
        this.f2639a.a(str, i, i2);
    }

    public abstract int getVersion();

    public abstract boolean hasShareCallback();

    protected abstract void initDevInfo(String str);

    protected void innerAuthorize(int i, Object obj) {
        this.f2639a.a(i, obj);
    }

    public boolean isAuthValid() {
        return this.f2639a.d();
    }

    public boolean isClientValid() {
        return false;
    }

    public boolean isSSODisable() {
        return this.f2639a.e();
    }

    public void listFriend(int i, int i2, String str) {
        this.f2639a.a(i, i2, str);
    }

    public void removeAccount(boolean z) {
        this.f2639a.h();
        ShareSDK.removeCookieOnAuthorize(z);
    }

    protected abstract void setNetworkDevinfo();

    public void setPlatformActionListener(PlatformActionListener platformActionListener) {
        this.f2639a.a(platformActionListener);
    }

    public void share(ShareParams shareParams) {
        this.f2639a.b(shareParams);
    }

    public void showUser(String str) {
        this.f2639a.c(str);
    }

    public void subscribeAuth(ShareParams shareParams) {
        this.f2639a.a(shareParams);
    }

    protected abstract void timeline(int i, int i2, String str);

    protected String uploadImageToFileServer(String str) {
        return this.f2639a.d(str);
    }

    protected abstract void userInfor(String str);

    public void authorize(String[] strArr) {
        this.f2639a.a(strArr);
    }

    public String getDevinfo(String str, String str2) {
        return ShareSDK.getDevinfo(str, str2);
    }

    protected String getNetworkDevinfo(int i, String str, String str2) {
        return this.f2639a.a(i, str, str2);
    }

    protected String uploadImageToFileServer(Bitmap bitmap) {
        return this.f2639a.a(bitmap);
    }
}
