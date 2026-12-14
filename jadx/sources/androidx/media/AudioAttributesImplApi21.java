package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    AudioAttributes f15014a;

    /* JADX INFO: renamed from: b */
    int f15015b = -1;

    AudioAttributesImplApi21() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f15014a.equals(((AudioAttributesImplApi21) obj).f15014a);
        }
        return false;
    }

    public int hashCode() {
        return this.f15014a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f15014a;
    }
}
