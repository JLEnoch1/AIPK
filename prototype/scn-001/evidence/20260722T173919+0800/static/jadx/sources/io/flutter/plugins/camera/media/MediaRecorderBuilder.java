package io.flutter.plugins.camera.media;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.media.MediaRecorder;
import androidx.annotation.NonNull;
import io.flutter.plugins.camera.SdkCapabilityChecker;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class MediaRecorderBuilder {
    private final CamcorderProfile camcorderProfile;
    private boolean enableAudio;
    private final EncoderProfiles encoderProfiles;
    private int mediaOrientation;
    private final String outputFilePath;
    private final MediaRecorderFactory recorderFactory;

    static class MediaRecorderFactory {
        MediaRecorderFactory() {
        }

        MediaRecorder makeMediaRecorder() {
            return new MediaRecorder();
        }
    }

    public MediaRecorderBuilder(@NonNull CamcorderProfile camcorderProfile, @NonNull String str) {
        this(camcorderProfile, str, new MediaRecorderFactory());
    }

    @NonNull
    public MediaRecorder build() throws IndexOutOfBoundsException, IOException, NullPointerException {
        EncoderProfiles encoderProfiles;
        MediaRecorder mediaRecorderMakeMediaRecorder = this.recorderFactory.makeMediaRecorder();
        if (this.enableAudio) {
            mediaRecorderMakeMediaRecorder.setAudioSource(1);
        }
        mediaRecorderMakeMediaRecorder.setVideoSource(2);
        if (!SdkCapabilityChecker.supportsEncoderProfiles() || (encoderProfiles = this.encoderProfiles) == null) {
            CamcorderProfile camcorderProfile = this.camcorderProfile;
            if (camcorderProfile != null) {
                mediaRecorderMakeMediaRecorder.setOutputFormat(camcorderProfile.fileFormat);
                if (this.enableAudio) {
                    mediaRecorderMakeMediaRecorder.setAudioEncoder(this.camcorderProfile.audioCodec);
                    mediaRecorderMakeMediaRecorder.setAudioEncodingBitRate(this.camcorderProfile.audioBitRate);
                    mediaRecorderMakeMediaRecorder.setAudioSamplingRate(this.camcorderProfile.audioSampleRate);
                }
                mediaRecorderMakeMediaRecorder.setVideoEncoder(this.camcorderProfile.videoCodec);
                mediaRecorderMakeMediaRecorder.setVideoEncodingBitRate(this.camcorderProfile.videoBitRate);
                mediaRecorderMakeMediaRecorder.setVideoFrameRate(this.camcorderProfile.videoFrameRate);
                CamcorderProfile camcorderProfile2 = this.camcorderProfile;
                mediaRecorderMakeMediaRecorder.setVideoSize(camcorderProfile2.videoFrameWidth, camcorderProfile2.videoFrameHeight);
            }
        } else {
            EncoderProfiles.VideoProfile videoProfile = (EncoderProfiles.VideoProfile) encoderProfiles.getVideoProfiles().get(0);
            EncoderProfiles.AudioProfile audioProfile = (EncoderProfiles.AudioProfile) this.encoderProfiles.getAudioProfiles().get(0);
            mediaRecorderMakeMediaRecorder.setOutputFormat(this.encoderProfiles.getRecommendedFileFormat());
            if (this.enableAudio) {
                mediaRecorderMakeMediaRecorder.setAudioEncoder(audioProfile.getCodec());
                mediaRecorderMakeMediaRecorder.setAudioEncodingBitRate(audioProfile.getBitrate());
                mediaRecorderMakeMediaRecorder.setAudioSamplingRate(audioProfile.getSampleRate());
            }
            mediaRecorderMakeMediaRecorder.setVideoEncoder(videoProfile.getCodec());
            mediaRecorderMakeMediaRecorder.setVideoEncodingBitRate(videoProfile.getBitrate());
            mediaRecorderMakeMediaRecorder.setVideoFrameRate(videoProfile.getFrameRate());
            mediaRecorderMakeMediaRecorder.setVideoSize(videoProfile.getWidth(), videoProfile.getHeight());
        }
        mediaRecorderMakeMediaRecorder.setOutputFile(this.outputFilePath);
        mediaRecorderMakeMediaRecorder.setOrientationHint(this.mediaOrientation);
        mediaRecorderMakeMediaRecorder.prepare();
        return mediaRecorderMakeMediaRecorder;
    }

    @NonNull
    public MediaRecorderBuilder setEnableAudio(boolean z) {
        this.enableAudio = z;
        return this;
    }

    @NonNull
    public MediaRecorderBuilder setMediaOrientation(int i) {
        this.mediaOrientation = i;
        return this;
    }

    public MediaRecorderBuilder(@NonNull EncoderProfiles encoderProfiles, @NonNull String str) {
        this(encoderProfiles, str, new MediaRecorderFactory());
    }

    MediaRecorderBuilder(@NonNull CamcorderProfile camcorderProfile, @NonNull String str, MediaRecorderFactory mediaRecorderFactory) {
        this.outputFilePath = str;
        this.camcorderProfile = camcorderProfile;
        this.encoderProfiles = null;
        this.recorderFactory = mediaRecorderFactory;
    }

    MediaRecorderBuilder(@NonNull EncoderProfiles encoderProfiles, @NonNull String str, MediaRecorderFactory mediaRecorderFactory) {
        this.outputFilePath = str;
        this.encoderProfiles = encoderProfiles;
        this.camcorderProfile = null;
        this.recorderFactory = mediaRecorderFactory;
    }
}
