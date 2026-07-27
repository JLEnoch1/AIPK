package cn.gov.zcy.gpcclient.data.domain.response;

import androidx.annotation.Keep;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ImageInfo {
    private int index;
    private ArrayList<Info> urls;

    @Keep
    public static final class Info {
        private String name;
        private String url;

        public Info() {
        }

        public Info(String str, String str2) {
            this.url = str;
            this.name = str2;
        }

        public final String getName() {
            return this.name;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setUrl(String str) {
            this.url = str;
        }
    }

    public ImageInfo() {
    }

    public ImageInfo(int i, ArrayList<Info> arrayList) {
        this.index = i;
        this.urls = arrayList;
    }

    public final int getIndex() {
        return this.index;
    }

    public final ArrayList<Info> getUrls() {
        return this.urls;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setUrls(ArrayList<Info> arrayList) {
        this.urls = arrayList;
    }
}
