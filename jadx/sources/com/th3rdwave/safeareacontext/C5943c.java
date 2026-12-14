package com.th3rdwave.safeareacontext;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5943c {

    /* JADX INFO: renamed from: a */
    private final float f22720a;

    /* JADX INFO: renamed from: b */
    private final float f22721b;

    /* JADX INFO: renamed from: c */
    private final float f22722c;

    /* JADX INFO: renamed from: d */
    private final float f22723d;

    public C5943c(float f10, float f11, float f12, float f13) {
        this.f22720a = f10;
        this.f22721b = f11;
        this.f22722c = f12;
        this.f22723d = f13;
    }

    /* JADX INFO: renamed from: a */
    public final float m25375a() {
        return this.f22723d;
    }

    /* JADX INFO: renamed from: b */
    public final float m25376b() {
        return this.f22722c;
    }

    /* JADX INFO: renamed from: c */
    public final float m25377c() {
        return this.f22720a;
    }

    /* JADX INFO: renamed from: d */
    public final float m25378d() {
        return this.f22721b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5943c)) {
            return false;
        }
        C5943c c5943c = (C5943c) obj;
        return Float.compare(this.f22720a, c5943c.f22720a) == 0 && Float.compare(this.f22721b, c5943c.f22721b) == 0 && Float.compare(this.f22722c, c5943c.f22722c) == 0 && Float.compare(this.f22723d, c5943c.f22723d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f22720a) * 31) + Float.hashCode(this.f22721b)) * 31) + Float.hashCode(this.f22722c)) * 31) + Float.hashCode(this.f22723d);
    }

    public String toString() {
        return "Rect(x=" + this.f22720a + ", y=" + this.f22721b + ", width=" + this.f22722c + ", height=" + this.f22723d + ")";
    }
}
