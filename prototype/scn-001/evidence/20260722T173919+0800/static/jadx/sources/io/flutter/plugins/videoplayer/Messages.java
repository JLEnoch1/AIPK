package io.flutter.plugins.videoplayer;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.common.Constants;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class Messages {

    public interface AndroidVideoPlayerApi {
        @NonNull
        TextureMessage create(@NonNull CreateMessage createMessage);

        void dispose(@NonNull TextureMessage textureMessage);

        void initialize();

        void pause(@NonNull TextureMessage textureMessage);

        void play(@NonNull TextureMessage textureMessage);

        @NonNull
        PositionMessage position(@NonNull TextureMessage textureMessage);

        void seekTo(@NonNull PositionMessage positionMessage);

        void setLooping(@NonNull LoopingMessage loopingMessage);

        void setMixWithOthers(@NonNull MixWithOthersMessage mixWithOthersMessage);

        void setPlaybackSpeed(@NonNull PlaybackSpeedMessage playbackSpeedMessage);

        void setVolume(@NonNull VolumeMessage volumeMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class AndroidVideoPlayerApiCodec extends StandardMessageCodec {
        public static final AndroidVideoPlayerApiCodec INSTANCE = new AndroidVideoPlayerApiCodec();

        private AndroidVideoPlayerApiCodec() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected Object readValueOfType(byte b2, ByteBuffer byteBuffer) {
            switch (b2) {
                case -128:
                    return CreateMessage.fromMap((Map) readValue(byteBuffer));
                case -127:
                    return LoopingMessage.fromMap((Map) readValue(byteBuffer));
                case -126:
                    return MixWithOthersMessage.fromMap((Map) readValue(byteBuffer));
                case -125:
                    return PlaybackSpeedMessage.fromMap((Map) readValue(byteBuffer));
                case -124:
                    return PositionMessage.fromMap((Map) readValue(byteBuffer));
                case -123:
                    return TextureMessage.fromMap((Map) readValue(byteBuffer));
                case -122:
                    return VolumeMessage.fromMap((Map) readValue(byteBuffer));
                default:
                    return super.readValueOfType(b2, byteBuffer);
            }
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof CreateMessage) {
                byteArrayOutputStream.write(128);
                writeValue(byteArrayOutputStream, ((CreateMessage) obj).toMap());
                return;
            }
            if (obj instanceof LoopingMessage) {
                byteArrayOutputStream.write(129);
                writeValue(byteArrayOutputStream, ((LoopingMessage) obj).toMap());
                return;
            }
            if (obj instanceof MixWithOthersMessage) {
                byteArrayOutputStream.write(130);
                writeValue(byteArrayOutputStream, ((MixWithOthersMessage) obj).toMap());
                return;
            }
            if (obj instanceof PlaybackSpeedMessage) {
                byteArrayOutputStream.write(131);
                writeValue(byteArrayOutputStream, ((PlaybackSpeedMessage) obj).toMap());
                return;
            }
            if (obj instanceof PositionMessage) {
                byteArrayOutputStream.write(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
                writeValue(byteArrayOutputStream, ((PositionMessage) obj).toMap());
            } else if (obj instanceof TextureMessage) {
                byteArrayOutputStream.write(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START);
                writeValue(byteArrayOutputStream, ((TextureMessage) obj).toMap());
            } else if (!(obj instanceof VolumeMessage)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
                writeValue(byteArrayOutputStream, ((VolumeMessage) obj).toMap());
            }
        }
    }

    public static class CreateMessage {

        @Nullable
        private String asset;

        @Nullable
        private String formatHint;

        @NonNull
        private Map<String, String> httpHeaders;

        @Nullable
        private String packageName;

        @Nullable
        private String uri;

        public static class Builder {

            @Nullable
            private String asset;

            @Nullable
            private String formatHint;

            @Nullable
            private Map<String, String> httpHeaders;

            @Nullable
            private String packageName;

            @Nullable
            private String uri;

            @NonNull
            public CreateMessage build() {
                CreateMessage createMessage = new CreateMessage();
                createMessage.setAsset(this.asset);
                createMessage.setUri(this.uri);
                createMessage.setPackageName(this.packageName);
                createMessage.setFormatHint(this.formatHint);
                createMessage.setHttpHeaders(this.httpHeaders);
                return createMessage;
            }

            @NonNull
            public Builder setAsset(@Nullable String str) {
                this.asset = str;
                return this;
            }

            @NonNull
            public Builder setFormatHint(@Nullable String str) {
                this.formatHint = str;
                return this;
            }

            @NonNull
            public Builder setHttpHeaders(@NonNull Map<String, String> map) {
                this.httpHeaders = map;
                return this;
            }

            @NonNull
            public Builder setPackageName(@Nullable String str) {
                this.packageName = str;
                return this;
            }

            @NonNull
            public Builder setUri(@Nullable String str) {
                this.uri = str;
                return this;
            }
        }

        private CreateMessage() {
        }

        @NonNull
        static CreateMessage fromMap(@NonNull Map<String, Object> map) {
            CreateMessage createMessage = new CreateMessage();
            createMessage.setAsset((String) map.get("asset"));
            createMessage.setUri((String) map.get("uri"));
            createMessage.setPackageName((String) map.get(Constants.KEY_PACKAGE_NAME));
            createMessage.setFormatHint((String) map.get("formatHint"));
            createMessage.setHttpHeaders((Map) map.get("httpHeaders"));
            return createMessage;
        }

        @Nullable
        public String getAsset() {
            return this.asset;
        }

        @Nullable
        public String getFormatHint() {
            return this.formatHint;
        }

        @NonNull
        public Map<String, String> getHttpHeaders() {
            return this.httpHeaders;
        }

        @Nullable
        public String getPackageName() {
            return this.packageName;
        }

        @Nullable
        public String getUri() {
            return this.uri;
        }

        public void setAsset(@Nullable String str) {
            this.asset = str;
        }

        public void setFormatHint(@Nullable String str) {
            this.formatHint = str;
        }

        public void setHttpHeaders(@NonNull Map<String, String> map) {
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"httpHeaders\" is null.");
            }
            this.httpHeaders = map;
        }

        public void setPackageName(@Nullable String str) {
            this.packageName = str;
        }

        public void setUri(@Nullable String str) {
            this.uri = str;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("asset", this.asset);
            map.put("uri", this.uri);
            map.put(Constants.KEY_PACKAGE_NAME, this.packageName);
            map.put("formatHint", this.formatHint);
            map.put("httpHeaders", this.httpHeaders);
            return map;
        }
    }

    public static class LoopingMessage {

        @NonNull
        private Boolean isLooping;

        @NonNull
        private Long textureId;

        public static class Builder {

            @Nullable
            private Boolean isLooping;

            @Nullable
            private Long textureId;

            @NonNull
            public LoopingMessage build() {
                LoopingMessage loopingMessage = new LoopingMessage();
                loopingMessage.setTextureId(this.textureId);
                loopingMessage.setIsLooping(this.isLooping);
                return loopingMessage;
            }

            @NonNull
            public Builder setIsLooping(@NonNull Boolean bool) {
                this.isLooping = bool;
                return this;
            }

            @NonNull
            public Builder setTextureId(@NonNull Long l) {
                this.textureId = l;
                return this;
            }
        }

        private LoopingMessage() {
        }

        @NonNull
        static LoopingMessage fromMap(@NonNull Map<String, Object> map) {
            Long lValueOf;
            LoopingMessage loopingMessage = new LoopingMessage();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            loopingMessage.setTextureId(lValueOf);
            loopingMessage.setIsLooping((Boolean) map.get("isLooping"));
            return loopingMessage;
        }

        @NonNull
        public Boolean getIsLooping() {
            return this.isLooping;
        }

        @NonNull
        public Long getTextureId() {
            return this.textureId;
        }

        public void setIsLooping(@NonNull Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"isLooping\" is null.");
            }
            this.isLooping = bool;
        }

        public void setTextureId(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.textureId = l;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("textureId", this.textureId);
            map.put("isLooping", this.isLooping);
            return map;
        }
    }

    public static class MixWithOthersMessage {

        @NonNull
        private Boolean mixWithOthers;

        public static class Builder {

            @Nullable
            private Boolean mixWithOthers;

            @NonNull
            public MixWithOthersMessage build() {
                MixWithOthersMessage mixWithOthersMessage = new MixWithOthersMessage();
                mixWithOthersMessage.setMixWithOthers(this.mixWithOthers);
                return mixWithOthersMessage;
            }

            @NonNull
            public Builder setMixWithOthers(@NonNull Boolean bool) {
                this.mixWithOthers = bool;
                return this;
            }
        }

        private MixWithOthersMessage() {
        }

        @NonNull
        static MixWithOthersMessage fromMap(@NonNull Map<String, Object> map) {
            MixWithOthersMessage mixWithOthersMessage = new MixWithOthersMessage();
            mixWithOthersMessage.setMixWithOthers((Boolean) map.get("mixWithOthers"));
            return mixWithOthersMessage;
        }

        @NonNull
        public Boolean getMixWithOthers() {
            return this.mixWithOthers;
        }

        public void setMixWithOthers(@NonNull Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"mixWithOthers\" is null.");
            }
            this.mixWithOthers = bool;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("mixWithOthers", this.mixWithOthers);
            return map;
        }
    }

    public static class PlaybackSpeedMessage {

        @NonNull
        private Double speed;

        @NonNull
        private Long textureId;

        public static class Builder {

            @Nullable
            private Double speed;

            @Nullable
            private Long textureId;

            @NonNull
            public PlaybackSpeedMessage build() {
                PlaybackSpeedMessage playbackSpeedMessage = new PlaybackSpeedMessage();
                playbackSpeedMessage.setTextureId(this.textureId);
                playbackSpeedMessage.setSpeed(this.speed);
                return playbackSpeedMessage;
            }

            @NonNull
            public Builder setSpeed(@NonNull Double d) {
                this.speed = d;
                return this;
            }

            @NonNull
            public Builder setTextureId(@NonNull Long l) {
                this.textureId = l;
                return this;
            }
        }

        private PlaybackSpeedMessage() {
        }

        @NonNull
        static PlaybackSpeedMessage fromMap(@NonNull Map<String, Object> map) {
            Long lValueOf;
            PlaybackSpeedMessage playbackSpeedMessage = new PlaybackSpeedMessage();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            playbackSpeedMessage.setTextureId(lValueOf);
            playbackSpeedMessage.setSpeed((Double) map.get("speed"));
            return playbackSpeedMessage;
        }

        @NonNull
        public Double getSpeed() {
            return this.speed;
        }

        @NonNull
        public Long getTextureId() {
            return this.textureId;
        }

        public void setSpeed(@NonNull Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"speed\" is null.");
            }
            this.speed = d;
        }

        public void setTextureId(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.textureId = l;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("textureId", this.textureId);
            map.put("speed", this.speed);
            return map;
        }
    }

    public static class PositionMessage {

        @NonNull
        private Long position;

        @NonNull
        private Long textureId;

        public static class Builder {

            @Nullable
            private Long position;

            @Nullable
            private Long textureId;

            @NonNull
            public PositionMessage build() {
                PositionMessage positionMessage = new PositionMessage();
                positionMessage.setTextureId(this.textureId);
                positionMessage.setPosition(this.position);
                return positionMessage;
            }

            @NonNull
            public Builder setPosition(@NonNull Long l) {
                this.position = l;
                return this;
            }

            @NonNull
            public Builder setTextureId(@NonNull Long l) {
                this.textureId = l;
                return this;
            }
        }

        private PositionMessage() {
        }

        @NonNull
        static PositionMessage fromMap(@NonNull Map<String, Object> map) {
            Long lValueOf;
            PositionMessage positionMessage = new PositionMessage();
            Object obj = map.get("textureId");
            Long lValueOf2 = null;
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            positionMessage.setTextureId(lValueOf);
            Object obj2 = map.get("position");
            if (obj2 != null) {
                lValueOf2 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            positionMessage.setPosition(lValueOf2);
            return positionMessage;
        }

        @NonNull
        public Long getPosition() {
            return this.position;
        }

        @NonNull
        public Long getTextureId() {
            return this.textureId;
        }

        public void setPosition(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"position\" is null.");
            }
            this.position = l;
        }

        public void setTextureId(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.textureId = l;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("textureId", this.textureId);
            map.put("position", this.position);
            return map;
        }
    }

    public static class TextureMessage {

        @NonNull
        private Long textureId;

        public static class Builder {

            @Nullable
            private Long textureId;

            @NonNull
            public TextureMessage build() {
                TextureMessage textureMessage = new TextureMessage();
                textureMessage.setTextureId(this.textureId);
                return textureMessage;
            }

            @NonNull
            public Builder setTextureId(@NonNull Long l) {
                this.textureId = l;
                return this;
            }
        }

        private TextureMessage() {
        }

        @NonNull
        static TextureMessage fromMap(@NonNull Map<String, Object> map) {
            Long lValueOf;
            TextureMessage textureMessage = new TextureMessage();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            textureMessage.setTextureId(lValueOf);
            return textureMessage;
        }

        @NonNull
        public Long getTextureId() {
            return this.textureId;
        }

        public void setTextureId(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.textureId = l;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("textureId", this.textureId);
            return map;
        }
    }

    public static class VolumeMessage {

        @NonNull
        private Long textureId;

        @NonNull
        private Double volume;

        public static class Builder {

            @Nullable
            private Long textureId;

            @Nullable
            private Double volume;

            @NonNull
            public VolumeMessage build() {
                VolumeMessage volumeMessage = new VolumeMessage();
                volumeMessage.setTextureId(this.textureId);
                volumeMessage.setVolume(this.volume);
                return volumeMessage;
            }

            @NonNull
            public Builder setTextureId(@NonNull Long l) {
                this.textureId = l;
                return this;
            }

            @NonNull
            public Builder setVolume(@NonNull Double d) {
                this.volume = d;
                return this;
            }
        }

        private VolumeMessage() {
        }

        @NonNull
        static VolumeMessage fromMap(@NonNull Map<String, Object> map) {
            Long lValueOf;
            VolumeMessage volumeMessage = new VolumeMessage();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            volumeMessage.setTextureId(lValueOf);
            volumeMessage.setVolume((Double) map.get("volume"));
            return volumeMessage;
        }

        @NonNull
        public Long getTextureId() {
            return this.textureId;
        }

        @NonNull
        public Double getVolume() {
            return this.volume;
        }

        public void setTextureId(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.textureId = l;
        }

        public void setVolume(@NonNull Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"volume\" is null.");
            }
            this.volume = d;
        }

        @NonNull
        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("textureId", this.textureId);
            map.put("volume", this.volume);
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> wrapError(Throwable th) {
        HashMap map = new HashMap();
        map.put("message", th.toString());
        map.put("code", th.getClass().getSimpleName());
        map.put("details", "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return map;
    }
}
