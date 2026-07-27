package com.bytedance.sdk.openadsdk.l;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private AudioManager cw;
    private AudioAttributes j;
    private AudioManager.OnAudioFocusChangeListener r;
    private boolean up;
    private AudioFocusRequest xt;

    public j() {
        this.up = false;
        boolean zL = v.xt().l();
        this.up = zL;
        if (zL) {
            this.r = new AudioManager.OnAudioFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.l.j.1
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public void onAudioFocusChange(int i) {
                }
            };
            this.cw = (AudioManager) v.getContext().getSystemService(MediaFormat.KEY_AUDIO);
        }
    }

    public int j() {
        if (!this.up) {
            return -1;
        }
        int i = Build.VERSION.SDK_INT;
        this.j = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        if (i < 26) {
            AudioManager audioManager = this.cw;
            if (audioManager != null) {
                return audioManager.requestAudioFocus(this.r, 3, 2);
            }
            return -1;
        }
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setWillPauseWhenDucked(true).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.r).setAudioAttributes(this.j).build();
        this.xt = audioFocusRequestBuild;
        AudioManager audioManager2 = this.cw;
        if (audioManager2 != null) {
            return audioManager2.requestAudioFocus(audioFocusRequestBuild);
        }
        return -1;
    }

    public void xt() {
        if (this.up) {
            if (Build.VERSION.SDK_INT >= 26) {
                AudioManager audioManager = this.cw;
                if (audioManager != null) {
                    audioManager.abandonAudioFocusRequest(this.xt);
                    return;
                }
                return;
            }
            AudioManager audioManager2 = this.cw;
            if (audioManager2 != null) {
                audioManager2.abandonAudioFocus(this.r);
            }
        }
    }
}
