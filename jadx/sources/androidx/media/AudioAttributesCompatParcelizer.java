package androidx.media;

import androidx.versionedparcelable.AbstractC3917a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC3917a abstractC3917a) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f15013a = (AudioAttributesImpl) abstractC3917a.m17766v(audioAttributesCompat.f15013a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC3917a abstractC3917a) {
        abstractC3917a.m17768x(false, false);
        abstractC3917a.m17747M(audioAttributesCompat.f15013a, 1);
    }
}
