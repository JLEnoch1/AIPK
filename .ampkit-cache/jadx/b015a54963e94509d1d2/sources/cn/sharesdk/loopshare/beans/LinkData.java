package cn.sharesdk.loopshare.beans;

import cn.sharesdk.loopshare.beans.ServerData;

/* JADX INFO: loaded from: classes.dex */
public class LinkData extends ServerData {
    private Res res;

    public static class Res extends ServerData.Res {
        private String domain;
        private String link;
    }

    public String a() {
        Res res = this.res;
        return res != null ? res.link : "";
    }
}
