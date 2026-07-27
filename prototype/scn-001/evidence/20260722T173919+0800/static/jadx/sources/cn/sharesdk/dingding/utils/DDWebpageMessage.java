package cn.sharesdk.dingding.utils;

import android.os.Bundle;
import cn.sharesdk.dingding.utils.DDMediaMessage;

/* JADX INFO: loaded from: classes.dex */
public class DDWebpageMessage implements DDMediaMessage.IMediaObject {
    private static final int MAX_WEBPAGE_URL_LENGTH = 10240;
    public String url;

    @Override // cn.sharesdk.dingding.utils.DDMediaMessage.IMediaObject
    public boolean checkArgs() {
        String str = this.url;
        return (str == null || str.length() == 0 || this.url.length() > 10240) ? false : true;
    }

    @Override // cn.sharesdk.dingding.utils.DDMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString("android.intent.ding.EXTRA_WEB_PAGE_OBJECT_URL", this.url);
    }

    @Override // cn.sharesdk.dingding.utils.DDMediaMessage.IMediaObject
    public int type() {
        return 1;
    }

    @Override // cn.sharesdk.dingding.utils.DDMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
        this.url = bundle.getString("android.intent.ding.EXTRA_WEB_PAGE_OBJECT_URL");
    }
}
