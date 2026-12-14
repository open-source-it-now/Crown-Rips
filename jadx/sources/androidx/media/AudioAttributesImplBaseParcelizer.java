package androidx.media;

import androidx.versionedparcelable.AbstractC3917a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC3917a abstractC3917a) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f15016a = abstractC3917a.m17760p(audioAttributesImplBase.f15016a, 1);
        audioAttributesImplBase.f15017b = abstractC3917a.m17760p(audioAttributesImplBase.f15017b, 2);
        audioAttributesImplBase.f15018c = abstractC3917a.m17760p(audioAttributesImplBase.f15018c, 3);
        audioAttributesImplBase.f15019d = abstractC3917a.m17760p(audioAttributesImplBase.f15019d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC3917a abstractC3917a) {
        abstractC3917a.m17768x(false, false);
        abstractC3917a.m17740F(audioAttributesImplBase.f15016a, 1);
        abstractC3917a.m17740F(audioAttributesImplBase.f15017b, 2);
        abstractC3917a.m17740F(audioAttributesImplBase.f15018c, 3);
        abstractC3917a.m17740F(audioAttributesImplBase.f15019d, 4);
    }
}
