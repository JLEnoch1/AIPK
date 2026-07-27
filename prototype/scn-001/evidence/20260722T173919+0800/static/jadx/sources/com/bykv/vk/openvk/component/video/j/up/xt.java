package com.bykv.vk.openvk.component.video.j.up;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import androidx.media2.session.MediaUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.j.up.xt$xt, reason: collision with other inner class name */
    public interface InterfaceC0187xt {
        void j(Bitmap bitmap);
    }

    public static void j(long j2, String str, InterfaceC0187xt interfaceC0187xt) {
        new j(interfaceC0187xt, j2).j((Object[]) new String[]{str});
    }

    public static class j extends com.bytedance.sdk.component.oq.r.xt<String, Integer, Bitmap> {
        private long cw;
        private InterfaceC0187xt xt;

        public j(InterfaceC0187xt interfaceC0187xt, long j) {
            this.xt = interfaceC0187xt;
            this.cw = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            Bitmap frameAtTime = null;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                String str = strArr[0];
                if (str.startsWith("http")) {
                    mediaMetadataRetriever.setDataSource(str, new HashMap());
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(this.cw * 1000, 3);
                mediaMetadataRetriever.release();
                return frameAtTime;
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw(MediaUtils.TAG, "MediaUtils doInBackground : ", th);
                return frameAtTime;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            InterfaceC0187xt interfaceC0187xt = this.xt;
            if (interfaceC0187xt != null) {
                interfaceC0187xt.j(bitmap);
            }
        }
    }
}
