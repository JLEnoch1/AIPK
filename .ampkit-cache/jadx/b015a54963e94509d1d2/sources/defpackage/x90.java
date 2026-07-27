package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;

/* JADX INFO: loaded from: classes3.dex */
public interface x90<I, O, E extends DecoderException> {
    @Nullable
    O b() throws DecoderException;

    void c(I i) throws DecoderException;

    @Nullable
    I d() throws DecoderException;

    void flush();

    void release();
}
