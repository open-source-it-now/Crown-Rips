package com.facebook.react.views.text;

import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.views.text.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4966l {

    /* JADX INFO: renamed from: h */
    public static final a f19830h = new a(null);

    /* JADX INFO: renamed from: a */
    private boolean f19831a = true;

    /* JADX INFO: renamed from: b */
    private float f19832b = Float.NaN;

    /* JADX INFO: renamed from: c */
    private float f19833c = Float.NaN;

    /* JADX INFO: renamed from: d */
    private float f19834d = Float.NaN;

    /* JADX INFO: renamed from: e */
    private float f19835e = Float.NaN;

    /* JADX INFO: renamed from: f */
    public EnumC4970p f19836f = EnumC4970p.UNSET;

    /* JADX INFO: renamed from: g */
    private float f19837g = Float.NaN;

    /* JADX INFO: renamed from: com.facebook.react.views.text.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m21777a() {
        return this.f19831a;
    }

    /* JADX INFO: renamed from: b */
    public final int m21778b() {
        float f10 = !Float.isNaN(this.f19832b) ? this.f19832b : 14.0f;
        return (int) (this.f19831a ? Math.ceil(C4878z.m21284l(f10, m21781e())) : Math.ceil(C4878z.m21281i(f10)));
    }

    /* JADX INFO: renamed from: c */
    public final float m21779c() {
        if (Float.isNaN(this.f19834d)) {
            return Float.NaN;
        }
        return (this.f19831a ? C4878z.m21284l(this.f19834d, m21781e()) : C4878z.m21281i(this.f19834d)) / m21778b();
    }

    /* JADX INFO: renamed from: d */
    public final float m21780d() {
        if (Float.isNaN(this.f19833c)) {
            return Float.NaN;
        }
        float fM21284l = this.f19831a ? C4878z.m21284l(this.f19833c, m21781e()) : C4878z.m21281i(this.f19833c);
        if (!Float.isNaN(this.f19835e)) {
            float f10 = this.f19835e;
            if (f10 > fM21284l) {
                return f10;
            }
        }
        return fM21284l;
    }

    /* JADX INFO: renamed from: e */
    public final float m21781e() {
        if (Float.isNaN(this.f19837g)) {
            return 0.0f;
        }
        return this.f19837g;
    }

    /* JADX INFO: renamed from: f */
    public final float m21782f() {
        return this.f19837g;
    }

    /* JADX INFO: renamed from: g */
    public final void m21783g(boolean z10) {
        this.f19831a = z10;
    }

    /* JADX INFO: renamed from: h */
    public final void m21784h(float f10) {
        this.f19832b = f10;
    }

    /* JADX INFO: renamed from: i */
    public final void m21785i(float f10) {
        this.f19834d = f10;
    }

    /* JADX INFO: renamed from: j */
    public final void m21786j(float f10) {
        this.f19833c = f10;
    }

    /* JADX INFO: renamed from: k */
    public final void m21787k(float f10) {
        if (f10 == 0.0f || f10 >= 1.0f || Float.isNaN(f10)) {
            this.f19837g = f10;
        } else {
            AbstractC1026a.m3944F("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            this.f19837g = Float.NaN;
        }
    }

    public String toString() {
        return StringsKt.m35001j("\n        TextAttributes {\n          getAllowFontScaling(): " + this.f19831a + "\n          getFontSize(): " + this.f19832b + "\n          getEffectiveFontSize(): " + m21778b() + "\n          getHeightOfTallestInlineViewOrImage(): " + this.f19835e + "\n          getLetterSpacing(): " + this.f19834d + "\n          getEffectiveLetterSpacing(): " + m21779c() + "\n          getLineHeight(): " + this.f19833c + "\n          getEffectiveLineHeight(): " + m21780d() + "\n          getTextTransform(): " + this.f19836f + "\n          getMaxFontSizeMultiplier(): " + this.f19837g + "\n          getEffectiveMaxFontSizeMultiplier(): " + m21781e() + "\n        }\n      ");
    }
}
