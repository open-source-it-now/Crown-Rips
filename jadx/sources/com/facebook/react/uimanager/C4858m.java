package com.facebook.react.uimanager;

/* JADX INFO: renamed from: com.facebook.react.uimanager.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4858m {

    /* JADX INFO: renamed from: a */
    public static final C4858m f19318a = new C4858m();

    private C4858m() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m21177a(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) && Float.isNaN(f11);
        }
        return Math.abs(f11 - f10) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21178b(Float f10, Float f11) {
        if (f10 == null) {
            return f11 == null;
        }
        if (f11 == null) {
            return false;
        }
        return m21177a(f10.floatValue(), f11.floatValue());
    }
}
