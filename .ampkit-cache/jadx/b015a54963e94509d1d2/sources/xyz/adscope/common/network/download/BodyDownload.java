package xyz.adscope.common.network.download;

import xyz.adscope.common.network.BodyRequest;
import xyz.adscope.common.network.Canceller;
import xyz.adscope.common.network.RequestMethod;
import xyz.adscope.common.network.Url;
import xyz.adscope.common.network.download.Download;

/* JADX INFO: loaded from: classes6.dex */
public class BodyDownload extends BodyRequest implements Download {
    private final String l;
    private final String m;
    private final Download.ProgressBar n;
    private final Download.Policy o;

    public static class Api extends BodyRequest.Api<Api> {
        private String l;
        private String m;
        private Download.ProgressBar n;
        private Download.Policy o;

        public Api directory(String str) {
            this.l = str;
            return this;
        }

        public Api fileName(String str) {
            this.m = str;
            return this;
        }

        public Api onProgress(Download.ProgressBar progressBar) {
            this.n = progressBar;
            return this;
        }

        public String perform() {
            return new BodyWorker(new BodyDownload(this)).call();
        }

        public Api policy(Download.Policy policy) {
            this.o = policy;
            return this;
        }

        private Api(Url url, RequestMethod requestMethod) {
            super(url, requestMethod);
        }

        public Canceller perform(Callback callback) {
            return DownloadManager.getInstance().perform(new BodyDownload(this), callback);
        }
    }

    public static Api newApi(Url url, RequestMethod requestMethod) {
        return new Api(url, requestMethod);
    }

    @Override // xyz.adscope.common.network.download.Download
    public String directory() {
        return this.l;
    }

    @Override // xyz.adscope.common.network.download.Download
    public String fileName() {
        return this.m;
    }

    @Override // xyz.adscope.common.network.download.Download
    public Download.Policy policy() {
        return this.o;
    }

    @Override // xyz.adscope.common.network.download.Download
    public Download.ProgressBar progressBar() {
        return this.n;
    }

    private BodyDownload(Api api) {
        super(api);
        this.l = api.l;
        this.m = api.m;
        this.n = api.n == null ? Download.ProgressBar.DEFAULT : api.n;
        this.o = api.o == null ? Download.Policy.DEFAULT : api.o;
    }
}
