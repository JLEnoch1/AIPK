package xyz.adscope.common.network.download;

import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.Url;

/* JADX INFO: loaded from: classes6.dex */
public interface Download {

    public interface Policy {
        public static final Policy DEFAULT = new Policy() { // from class: xyz.adscope.common.network.download.Download.Policy.1
            @Override // xyz.adscope.common.network.download.Download.Policy
            public boolean allowDownload(int i, Headers headers) {
                return true;
            }

            @Override // xyz.adscope.common.network.download.Download.Policy
            public boolean isRange() {
                return true;
            }

            @Override // xyz.adscope.common.network.download.Download.Policy
            public boolean oldAvailable(String str, int i, Headers headers) {
                return false;
            }
        };

        boolean allowDownload(int i, Headers headers);

        boolean isRange();

        boolean oldAvailable(String str, int i, Headers headers);
    }

    public interface ProgressBar {
        public static final ProgressBar DEFAULT = new ProgressBar() { // from class: xyz.adscope.common.network.download.Download.ProgressBar.1
            @Override // xyz.adscope.common.network.download.Download.ProgressBar
            public void onProgress(int i, long j, long j2) {
            }
        };

        void onProgress(int i, long j, long j2);
    }

    String directory();

    String fileName();

    Headers headers();

    Policy policy();

    ProgressBar progressBar();

    Url url();
}
