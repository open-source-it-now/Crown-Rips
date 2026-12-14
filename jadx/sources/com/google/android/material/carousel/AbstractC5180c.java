package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import p233T4.InterfaceC2364a;

/* JADX INFO: renamed from: com.google.android.material.carousel.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5180c {

    /* JADX INFO: renamed from: a */
    private float f20657a;

    /* JADX INFO: renamed from: b */
    private float f20658b;

    /* JADX INFO: renamed from: com.google.android.material.carousel.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum a {
        CONTAINED,
        UNCONTAINED
    }

    /* JADX INFO: renamed from: a */
    static int[] m22736a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = iArr[i10] * 2;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static float m22737b(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    /* JADX INFO: renamed from: c */
    public float m22738c() {
        return this.f20658b;
    }

    /* JADX INFO: renamed from: d */
    public float m22739d() {
        return this.f20657a;
    }

    /* JADX INFO: renamed from: e */
    a m22740e() {
        return a.CONTAINED;
    }

    /* JADX INFO: renamed from: f */
    void m22741f(Context context) {
        float fM22752h = this.f20657a;
        if (fM22752h <= 0.0f) {
            fM22752h = AbstractC5181d.m22752h(context);
        }
        this.f20657a = fM22752h;
        float fM22751g = this.f20658b;
        if (fM22751g <= 0.0f) {
            fM22751g = AbstractC5181d.m22751g(context);
        }
        this.f20658b = fM22751g;
    }

    /* JADX INFO: renamed from: g */
    public abstract C5182e mo22742g(InterfaceC2364a interfaceC2364a, View view);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo22743h(InterfaceC2364a interfaceC2364a, int i10);
}
