package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC3917a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC3917a abstractC3917a) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f15014a = (AudioAttributes) abstractC3917a.m17762r(audioAttributesImplApi21.f15014a, 1);
        audioAttributesImplApi21.f15015b = abstractC3917a.m17760p(audioAttributesImplApi21.f15015b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC3917a abstractC3917a) {
        abstractC3917a.m17768x(false, false);
        abstractC3917a.m17742H(audioAttributesImplApi21.f15014a, 1);
        abstractC3917a.m17740F(audioAttributesImplApi21.f15015b, 2);
    }
}
