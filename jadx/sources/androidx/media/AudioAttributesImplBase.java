package androidx.media;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    int f15016a = 0;

    /* JADX INFO: renamed from: b */
    int f15017b = 0;

    /* JADX INFO: renamed from: c */
    int f15018c = 0;

    /* JADX INFO: renamed from: d */
    int f15019d = -1;

    AudioAttributesImplBase() {
    }

    /* JADX INFO: renamed from: a */
    public int m16354a() {
        return this.f15017b;
    }

    /* JADX INFO: renamed from: b */
    public int m16355b() {
        int i10 = this.f15018c;
        int iM16356c = m16356c();
        if (iM16356c == 6) {
            i10 |= 4;
        } else if (iM16356c == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    /* JADX INFO: renamed from: c */
    public int m16356c() {
        int i10 = this.f15019d;
        return i10 != -1 ? i10 : AudioAttributesCompat.m16352a(false, this.f15018c, this.f15016a);
    }

    /* JADX INFO: renamed from: d */
    public int m16357d() {
        return this.f15016a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f15017b == audioAttributesImplBase.m16354a() && this.f15018c == audioAttributesImplBase.m16355b() && this.f15016a == audioAttributesImplBase.m16357d() && this.f15019d == audioAttributesImplBase.f15019d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15017b), Integer.valueOf(this.f15018c), Integer.valueOf(this.f15016a), Integer.valueOf(this.f15019d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f15019d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f15019d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.m16353b(this.f15016a));
        sb2.append(" content=");
        sb2.append(this.f15017b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f15018c).toUpperCase());
        return sb2.toString();
    }
}
