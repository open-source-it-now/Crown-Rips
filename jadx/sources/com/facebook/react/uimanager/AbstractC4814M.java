package com.facebook.react.uimanager;

import com.facebook.yoga.AbstractC5085b;
import com.facebook.yoga.AbstractC5099p;
import com.facebook.yoga.C5086c;
import com.facebook.yoga.C5089f;
import com.facebook.yoga.C5100q;
import com.facebook.yoga.EnumC5084a;
import com.facebook.yoga.EnumC5090g;
import com.facebook.yoga.EnumC5091h;
import com.facebook.yoga.EnumC5092i;
import com.facebook.yoga.EnumC5093j;
import com.facebook.yoga.EnumC5094k;
import com.facebook.yoga.EnumC5095l;
import com.facebook.yoga.EnumC5102s;
import com.facebook.yoga.EnumC5103t;
import com.facebook.yoga.EnumC5105v;
import java.util.Arrays;
import p353d3.AbstractC6007a;
import p580v3.C9228b;
import p580v3.EnumC9227a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4814M implements InterfaceC4813L {

    /* JADX INFO: renamed from: k */
    private static final AbstractC5085b f19254k;

    /* JADX INFO: renamed from: a */
    private int f19255a;

    /* JADX INFO: renamed from: b */
    private String f19256b;

    /* JADX INFO: renamed from: c */
    private C4831X f19257c;

    /* JADX INFO: renamed from: d */
    private boolean f19258d;

    /* JADX INFO: renamed from: h */
    private final float[] f19262h;

    /* JADX INFO: renamed from: j */
    private AbstractC5099p f19264j;

    /* JADX INFO: renamed from: e */
    private boolean f19259e = true;

    /* JADX INFO: renamed from: f */
    private int f19260f = 0;

    /* JADX INFO: renamed from: i */
    private final boolean[] f19263i = new boolean[9];

    /* JADX INFO: renamed from: g */
    private final C4828V f19261g = new C4828V(0.0f);

    static {
        AbstractC5085b abstractC5085bM22278a = C5086c.m22278a();
        f19254k = abstractC5085bM22278a;
        abstractC5085bM22278a.mo22277b(0.0f);
        abstractC5085bM22278a.mo22276a(EnumC5092i.ALL);
        C9228b.m39638a("ReactShadowNodeImpl", EnumC9227a.ERROR);
    }

    public AbstractC4814M() {
        float[] fArr = new float[9];
        this.f19262h = fArr;
        if (m21017c()) {
            this.f19264j = null;
            return;
        }
        AbstractC5099p abstractC5099pM22297a = C5100q.m22297a(f19254k);
        this.f19264j = abstractC5099pM22297a;
        abstractC5099pM22297a.mo22254f(this);
        Arrays.fill(fArr, C5089f.f20243b);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX INFO: renamed from: S */
    private void m20996S() {
        for (int i10 = 0; i10 <= 8; i10++) {
            if (i10 == 0 || i10 == 2 || i10 == 4 || i10 == 5) {
                if (C5089f.m22280a(this.f19262h[i10]) && C5089f.m22280a(this.f19262h[6]) && C5089f.m22280a(this.f19262h[8])) {
                    this.f19264j.mo22239I(EnumC5091h.m22284b(i10), this.f19261g.m21055b(i10));
                } else if (this.f19263i[i10]) {
                    this.f19264j.mo22240J(EnumC5091h.m22284b(i10), this.f19262h[i10]);
                } else {
                    this.f19264j.mo22239I(EnumC5091h.m22284b(i10), this.f19262h[i10]);
                }
            } else if (i10 == 1 || i10 == 3) {
                if (C5089f.m22280a(this.f19262h[i10]) && C5089f.m22280a(this.f19262h[7]) && C5089f.m22280a(this.f19262h[8])) {
                    this.f19264j.mo22239I(EnumC5091h.m22284b(i10), this.f19261g.m21055b(i10));
                } else if (this.f19263i[i10]) {
                    this.f19264j.mo22240J(EnumC5091h.m22284b(i10), this.f19262h[i10]);
                } else {
                    this.f19264j.mo22239I(EnumC5091h.m22284b(i10), this.f19262h[i10]);
                }
            } else if (C5089f.m22280a(this.f19262h[i10])) {
                this.f19264j.mo22239I(EnumC5091h.m22284b(i10), this.f19261g.m21055b(i10));
            } else if (this.f19263i[i10]) {
                this.f19264j.mo22240J(EnumC5091h.m22284b(i10), this.f19262h[i10]);
            } else {
                this.f19264j.mo22239I(EnumC5091h.m22284b(i10), this.f19262h[i10]);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public void m20997A(EnumC5103t enumC5103t) {
        this.f19264j.mo22243M(enumC5103t);
    }

    /* JADX INFO: renamed from: B */
    public void m20998B(float f10) {
        this.f19264j.mo22263q(EnumC5094k.ROW, f10);
    }

    /* JADX INFO: renamed from: C */
    public void m20999C(float f10) {
        this.f19264j.mo22264r(EnumC5094k.ROW, f10);
    }

    /* JADX INFO: renamed from: D */
    public void m21000D(float f10) {
        this.f19264j.mo22252d(f10);
    }

    /* JADX INFO: renamed from: E */
    public void m21001E(float f10) {
        this.f19264j.mo22265s(f10);
    }

    /* JADX INFO: renamed from: F */
    public void m21002F() {
        this.f19264j.mo22266t();
    }

    /* JADX INFO: renamed from: G */
    public void m21003G(float f10) {
        this.f19264j.mo22267u(f10);
    }

    /* JADX INFO: renamed from: H */
    public void m21004H(float f10) {
        this.f19264j.mo22272z(f10);
    }

    /* JADX INFO: renamed from: I */
    public void m21005I(float f10) {
        this.f19264j.mo22231A(f10);
    }

    /* JADX INFO: renamed from: J */
    public void m21006J(float f10) {
        this.f19264j.mo22232B(f10);
    }

    /* JADX INFO: renamed from: K */
    public void m21007K(float f10) {
        this.f19264j.mo22233C(f10);
    }

    /* JADX INFO: renamed from: L */
    public void m21008L(float f10) {
        this.f19264j.mo22234D(f10);
    }

    /* JADX INFO: renamed from: M */
    public void m21009M(float f10) {
        this.f19264j.mo22235E(f10);
    }

    /* JADX INFO: renamed from: N */
    public void m21010N(float f10) {
        this.f19264j.mo22236F(f10);
    }

    /* JADX INFO: renamed from: O */
    public void m21011O(float f10) {
        this.f19264j.mo22237G(f10);
    }

    /* JADX INFO: renamed from: P */
    public void m21012P(float f10) {
        this.f19264j.mo22244N(f10);
    }

    /* JADX INFO: renamed from: Q */
    public void m21013Q() {
        this.f19264j.mo22245O();
    }

    /* JADX INFO: renamed from: R */
    public void m21014R(float f10) {
        this.f19264j.mo22246P(f10);
    }

    /* JADX INFO: renamed from: a */
    public final int m21015a() {
        return this.f19255a;
    }

    /* JADX INFO: renamed from: b */
    public final C4831X m21016b() {
        return (C4831X) AbstractC6007a.m25537c(this.f19257c);
    }

    /* JADX INFO: renamed from: c */
    public boolean m21017c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m21018d(EnumC5084a enumC5084a) {
        this.f19264j.mo22249a(enumC5084a);
    }

    /* JADX INFO: renamed from: e */
    public void m21019e(EnumC5084a enumC5084a) {
        this.f19264j.mo22250b(enumC5084a);
    }

    /* JADX INFO: renamed from: f */
    public void m21020f(EnumC5084a enumC5084a) {
        this.f19264j.mo22251c(enumC5084a);
    }

    /* JADX INFO: renamed from: g */
    public void m21021g(int i10, float f10) {
        this.f19264j.mo22253e(EnumC5091h.m22284b(i10), f10);
    }

    /* JADX INFO: renamed from: h */
    public void m21022h(float f10) {
        this.f19264j.mo22263q(EnumC5094k.COLUMN, f10);
    }

    /* JADX INFO: renamed from: i */
    public void m21023i(float f10) {
        this.f19264j.mo22264r(EnumC5094k.COLUMN, f10);
    }

    /* JADX INFO: renamed from: j */
    public void m21024j(EnumC5090g enumC5090g) {
        this.f19264j.mo22255h(enumC5090g);
    }

    /* JADX INFO: renamed from: k */
    public void m21025k(float f10) {
        this.f19264j.mo22257k(f10);
    }

    /* JADX INFO: renamed from: l */
    public void m21026l() {
        this.f19264j.mo22258l();
    }

    /* JADX INFO: renamed from: m */
    public void m21027m(float f10) {
        this.f19264j.mo22259m(f10);
    }

    /* JADX INFO: renamed from: n */
    public void m21028n(EnumC5093j enumC5093j) {
        this.f19264j.mo22260n(enumC5093j);
    }

    /* JADX INFO: renamed from: o */
    public void m21029o(EnumC5105v enumC5105v) {
        this.f19264j.mo22247Q(enumC5105v);
    }

    /* JADX INFO: renamed from: p */
    public void m21030p(float f10) {
        this.f19264j.mo22263q(EnumC5094k.ALL, f10);
    }

    /* JADX INFO: renamed from: q */
    public void m21031q(float f10) {
        this.f19264j.mo22263q(EnumC5094k.ALL, f10);
    }

    /* JADX INFO: renamed from: r */
    public void m21032r(EnumC5095l enumC5095l) {
        this.f19264j.mo22268v(enumC5095l);
    }

    /* JADX INFO: renamed from: s */
    public void m21033s(int i10, float f10) {
        this.f19264j.mo22269w(EnumC5091h.m22284b(i10), f10);
    }

    public void setFlex(float f10) {
        this.f19264j.mo22256j(f10);
    }

    public void setFlexGrow(float f10) {
        this.f19264j.mo22261o(f10);
    }

    public void setFlexShrink(float f10) {
        this.f19264j.mo22262p(f10);
    }

    public void setShouldNotifyOnLayout(boolean z10) {
        this.f19258d = z10;
    }

    /* JADX INFO: renamed from: t */
    public void m21034t(int i10) {
        this.f19264j.mo22270x(EnumC5091h.m22284b(i10));
    }

    public String toString() {
        return "[" + this.f19256b + " " + m21015a() + "]";
    }

    /* JADX INFO: renamed from: u */
    public void m21035u(int i10, float f10) {
        this.f19264j.mo22271y(EnumC5091h.m22284b(i10), f10);
    }

    /* JADX INFO: renamed from: v */
    public void m21036v(EnumC5102s enumC5102s) {
        this.f19264j.mo22238H(enumC5102s);
    }

    /* JADX INFO: renamed from: w */
    public void m21037w(int i10, float f10) {
        this.f19262h[i10] = f10;
        this.f19263i[i10] = false;
        m20996S();
    }

    /* JADX INFO: renamed from: x */
    public void m21038x(int i10, float f10) {
        this.f19262h[i10] = f10;
        this.f19263i[i10] = !C5089f.m22280a(f10);
        m20996S();
    }

    /* JADX INFO: renamed from: y */
    public void m21039y(int i10, float f10) {
        this.f19264j.mo22241K(EnumC5091h.m22284b(i10), f10);
    }

    /* JADX INFO: renamed from: z */
    public void m21040z(int i10, float f10) {
        this.f19264j.mo22242L(EnumC5091h.m22284b(i10), f10);
    }
}
