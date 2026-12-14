package com.facebook.yoga;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class YogaNodeJNIBase extends AbstractC5099p implements Cloneable {

    /* JADX INFO: renamed from: a */
    private YogaNodeJNIBase f20212a;
    private float[] arr;

    /* JADX INFO: renamed from: b */
    private AbstractC5085b f20213b;

    /* JADX INFO: renamed from: c */
    private List f20214c;

    /* JADX INFO: renamed from: d */
    protected long f20215d;

    /* JADX INFO: renamed from: e */
    private Object f20216e;

    /* JADX INFO: renamed from: f */
    private boolean f20217f;
    private int mLayoutDirection;

    private YogaNodeJNIBase(long j10) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f20217f = true;
        if (j10 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f20215d = j10;
    }

    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i10) {
        List list = this.f20214c;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i10);
        this.f20214c.add(i10, yogaNodeJNIBase);
        yogaNodeJNIBase.f20212a = this;
        return yogaNodeJNIBase.f20215d;
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: A */
    public void mo22231A(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: B */
    public void mo22232B(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: C */
    public void mo22233C(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: D */
    public void mo22234D(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: E */
    public void mo22235E(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: F */
    public void mo22236F(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: G */
    public void mo22237G(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: H */
    public void mo22238H(EnumC5102s enumC5102s) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.f20215d, enumC5102s.m22300b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: I */
    public void mo22239I(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: J */
    public void mo22240J(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: K */
    public void mo22241K(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: L */
    public void mo22242L(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: M */
    public void mo22243M(EnumC5103t enumC5103t) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f20215d, enumC5103t.m22302b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: N */
    public void mo22244N(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: O */
    public void mo22245O() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f20215d);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: P */
    public void mo22246P(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: Q */
    public void mo22247Q(EnumC5105v enumC5105v) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f20215d, enumC5105v.m22306b());
    }

    /* JADX INFO: renamed from: R */
    public boolean m22248R() {
        return false;
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: a */
    public void mo22249a(EnumC5084a enumC5084a) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f20215d, enumC5084a.m22275b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: b */
    public void mo22250b(EnumC5084a enumC5084a) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f20215d, enumC5084a.m22275b());
    }

    public final float baseline(float f10, float f11) {
        throw null;
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: c */
    public void mo22251c(EnumC5084a enumC5084a) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f20215d, enumC5084a.m22275b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: d */
    public void mo22252d(float f10) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: e */
    public void mo22253e(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: f */
    public void mo22254f(Object obj) {
        this.f20216e = obj;
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: h */
    public void mo22255h(EnumC5090g enumC5090g) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.f20215d, enumC5090g.m22282b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: j */
    public void mo22256j(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: k */
    public void mo22257k(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: l */
    public void mo22258l() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f20215d);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: m */
    public void mo22259m(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(this.f20215d, f10);
    }

    public final long measure(float f10, int i10, float f11, int i11) {
        if (!m22248R()) {
            throw new RuntimeException("Measure function isn't defined!");
        }
        EnumC5097n.m22295b(i10);
        EnumC5097n.m22295b(i11);
        throw null;
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: n */
    public void mo22260n(EnumC5093j enumC5093j) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f20215d, enumC5093j.m22289b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: o */
    public void mo22261o(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: p */
    public void mo22262p(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: q */
    public void mo22263q(EnumC5094k enumC5094k, float f10) {
        YogaNative.jni_YGNodeStyleSetGapJNI(this.f20215d, enumC5094k.m22291b(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: r */
    public void mo22264r(EnumC5094k enumC5094k, float f10) {
        YogaNative.jni_YGNodeStyleSetGapPercentJNI(this.f20215d, enumC5094k.m22291b(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: s */
    public void mo22265s(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: t */
    public void mo22266t() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f20215d);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: u */
    public void mo22267u(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f20215d, f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: v */
    public void mo22268v(EnumC5095l enumC5095l) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f20215d, enumC5095l.m22293b());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: w */
    public void mo22269w(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: x */
    public void mo22270x(EnumC5091h enumC5091h) {
        YogaNative.jni_YGNodeStyleSetMarginAutoJNI(this.f20215d, enumC5091h.m22285c());
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: y */
    public void mo22271y(EnumC5091h enumC5091h, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(this.f20215d, enumC5091h.m22285c(), f10);
    }

    @Override // com.facebook.yoga.AbstractC5099p
    /* JADX INFO: renamed from: z */
    public void mo22272z(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f20215d, f10);
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    YogaNodeJNIBase(AbstractC5085b abstractC5085b) {
        this(YogaNative.jni_YGNodeNewWithConfigJNI(((AbstractC5087d) abstractC5085b).f20241c));
        this.f20213b = abstractC5085b;
    }
}
