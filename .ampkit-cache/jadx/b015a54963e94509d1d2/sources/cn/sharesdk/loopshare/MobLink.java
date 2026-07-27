package cn.sharesdk.loopshare;

import android.app.Activity;
import android.content.Intent;
import cn.sharesdk.loopshare.utils.MobLinkImpl;
import com.mob.tools.proguard.ProtectedMemberKeeper;
import com.mob.tools.proguard.PublicMemberKeeper;

/* JADX INFO: loaded from: classes.dex */
public class MobLink implements ProtectedMemberKeeper, PublicMemberKeeper {
    public static final boolean DEBUGGABLE = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MobLinkImpl f2901a;

    static {
        a();
    }

    private static synchronized void a() {
        if (f2901a == null) {
            f2901a = new MobLinkImpl();
        }
    }

    public static void getMobID(Scene scene, ActionListener<String> actionListener) {
        a();
        f2901a.a(scene, actionListener);
    }

    public static String getSdkTag() {
        return "MOBLINK";
    }

    public static int getSdkVersion() {
        int i = 0;
        for (String str : "3.10.33".split("\\.")) {
            i = (i * 100) + Integer.parseInt(str);
        }
        return i;
    }

    public static void registerSpecifiedSchemeListener(String str, RestoreSceneListener restoreSceneListener) {
        a();
        f2901a.a(str, restoreSceneListener);
    }

    public static void setActivityDelegate(Activity activity, SceneRestorable sceneRestorable) {
        a();
        f2901a.a(activity, sceneRestorable);
    }

    public static void setRestoreSceneListener(RestoreSceneListener restoreSceneListener) {
        a();
        f2901a.a(restoreSceneListener);
    }

    public static void skipRestoreSceneFromWx(Class<? extends Activity>... clsArr) {
        a();
        f2901a.a(clsArr);
    }

    public static void updateNewIntent(Intent intent, Activity activity) {
        a();
        f2901a.a(intent, activity);
    }
}
