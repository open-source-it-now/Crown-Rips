package p017B4;

import java.util.Arrays;
import p632z4.C9486c;

/* JADX INFO: renamed from: B4.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0158h {

    /* JADX INFO: renamed from: a */
    private final C9486c f605a;

    /* JADX INFO: renamed from: b */
    private final byte[] f606b;

    public C0158h(C9486c c9486c, byte[] bArr) {
        if (c9486c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f605a = c9486c;
        this.f606b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m664a() {
        return this.f606b;
    }

    /* JADX INFO: renamed from: b */
    public C9486c m665b() {
        return this.f605a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0158h)) {
            return false;
        }
        C0158h c0158h = (C0158h) obj;
        if (this.f605a.equals(c0158h.f605a)) {
            return Arrays.equals(this.f606b, c0158h.f606b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f606b) ^ ((this.f605a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f605a + ", bytes=[...]}";
    }
}
