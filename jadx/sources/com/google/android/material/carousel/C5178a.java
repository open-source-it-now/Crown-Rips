package com.google.android.material.carousel;

import p072G.AbstractC0760a;

/* JADX INFO: renamed from: com.google.android.material.carousel.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5178a {

    /* JADX INFO: renamed from: a */
    final int f20646a;

    /* JADX INFO: renamed from: b */
    float f20647b;

    /* JADX INFO: renamed from: c */
    int f20648c;

    /* JADX INFO: renamed from: d */
    int f20649d;

    /* JADX INFO: renamed from: e */
    float f20650e;

    /* JADX INFO: renamed from: f */
    float f20651f;

    /* JADX INFO: renamed from: g */
    final int f20652g;

    /* JADX INFO: renamed from: h */
    final float f20653h;

    public C5178a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f20646a = i10;
        this.f20647b = AbstractC0760a.m2997a(f10, f11, f12);
        this.f20648c = i11;
        this.f20650e = f13;
        this.f20649d = i12;
        this.f20651f = f14;
        this.f20652g = i13;
        m22720d(f15, f11, f12, f14);
        this.f20653h = m22718b(f14);
    }

    /* JADX INFO: renamed from: a */
    private float m22717a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i10;
        float f13 = i11 / 2.0f;
        return (f10 - ((f12 + f13) * f11)) / (i12 + f13);
    }

    /* JADX INFO: renamed from: b */
    private float m22718b(float f10) {
        if (m22722g()) {
            return Math.abs(f10 - this.f20651f) * this.f20646a;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public static C5178a m22719c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        C5178a c5178a = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    C5178a c5178a2 = new C5178a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (c5178a == null || c5178a2.f20653h < c5178a.f20653h) {
                        if (c5178a2.f20653h == 0.0f) {
                            return c5178a2;
                        }
                        c5178a = c5178a2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return c5178a;
    }

    /* JADX INFO: renamed from: d */
    private void m22720d(float f10, float f11, float f12, float f13) {
        float fM22721f = f10 - m22721f();
        int i10 = this.f20648c;
        if (i10 > 0 && fM22721f > 0.0f) {
            float f14 = this.f20647b;
            this.f20647b = f14 + Math.min(fM22721f / i10, f12 - f14);
        } else if (i10 > 0 && fM22721f < 0.0f) {
            float f15 = this.f20647b;
            this.f20647b = f15 + Math.max(fM22721f / i10, f11 - f15);
        }
        int i11 = this.f20648c;
        float f16 = i11 > 0 ? this.f20647b : 0.0f;
        this.f20647b = f16;
        float fM22717a = m22717a(f10, i11, f16, this.f20649d, this.f20652g);
        this.f20651f = fM22717a;
        float f17 = (this.f20647b + fM22717a) / 2.0f;
        this.f20650e = f17;
        int i12 = this.f20649d;
        if (i12 <= 0 || fM22717a == f13) {
            return;
        }
        float f18 = (f13 - fM22717a) * this.f20652g;
        float fMin = Math.min(Math.abs(f18), f17 * 0.1f * i12);
        if (f18 > 0.0f) {
            this.f20650e -= fMin / this.f20649d;
            this.f20651f += fMin / this.f20652g;
        } else {
            this.f20650e += fMin / this.f20649d;
            this.f20651f -= fMin / this.f20652g;
        }
    }

    /* JADX INFO: renamed from: f */
    private float m22721f() {
        return (this.f20651f * this.f20652g) + (this.f20650e * this.f20649d) + (this.f20647b * this.f20648c);
    }

    /* JADX INFO: renamed from: g */
    private boolean m22722g() {
        int i10 = this.f20652g;
        if (i10 <= 0 || this.f20648c <= 0 || this.f20649d <= 0) {
            return i10 <= 0 || this.f20648c <= 0 || this.f20651f > this.f20647b;
        }
        float f10 = this.f20651f;
        float f11 = this.f20650e;
        return f10 > f11 && f11 > this.f20647b;
    }

    /* JADX INFO: renamed from: e */
    int m22723e() {
        return this.f20648c + this.f20649d + this.f20652g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f20646a + ", smallCount=" + this.f20648c + ", smallSize=" + this.f20647b + ", mediumCount=" + this.f20649d + ", mediumSize=" + this.f20650e + ", largeCount=" + this.f20652g + ", largeSize=" + this.f20651f + ", cost=" + this.f20653h + "]";
    }
}
