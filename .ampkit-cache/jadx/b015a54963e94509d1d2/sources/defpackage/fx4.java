package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;

/* JADX INFO: loaded from: classes5.dex */
public final class fx4 {
    public static int a() {
        MediaCodecInfo codecInfoAt;
        int codecCount = MediaCodecList.getCodecCount();
        int i = 0;
        loop0: while (true) {
            if (i >= codecCount) {
                codecInfoAt = null;
                break;
            }
            codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase("video/avc")) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        if (codecInfoAt == null) {
            return -1;
        }
        for (int i2 : codecInfoAt.getCapabilitiesForType("video/avc").colorFormats) {
            if (i2 == 19 || i2 == 21 || i2 == 39 || i2 == 20) {
                return i2;
            }
        }
        return -1;
    }

    public static MediaCodec b(int i, int i2, int i3, int i4) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i2, i3);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", i);
        mediaFormatCreateAudioFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_BIT_RATE, i4);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            return mediaCodecCreateEncoderByType;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static MediaCodec c(int i, int i2, int i3, int i4, int i5) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        mediaFormatCreateVideoFormat.setInteger("color-format", i3);
        mediaFormatCreateVideoFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_BIT_RATE, i4);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i5);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
        mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            return mediaCodecCreateEncoderByType;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
