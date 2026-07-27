package cn.sharesdk.loopshare.beans;

import cn.sharesdk.loopshare.Scene;
import com.mob.tools.proguard.PrivateMemberKeeper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SceneData extends ServerData {
    private Res res;

    public static class Res extends Scene implements PrivateMemberKeeper {
        private String action;
        private HashMap<String, Object> browser;
        private String link;

        public String getAction() {
            return this.action;
        }

        public String getLink() {
            return this.link;
        }
    }

    public Res a() {
        return this.res;
    }

    @Override // cn.sharesdk.loopshare.beans.ServerData
    public boolean a_() {
        boolean zA_ = super.a_();
        if (!zA_) {
            return zA_;
        }
        Res resA = a();
        return (resA == null || resA.getPath() == null) ? false : true;
    }
}
