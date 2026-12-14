package p367e4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C4858m;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4875w;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p405h4.AbstractC6714e;
import p405h4.C6710a;
import p405h4.C6711b;
import p405h4.C6712c;
import p405h4.C6717h;
import p405h4.C6719j;
import p405h4.C6725p;
import p405h4.C6726q;
import p405h4.EnumC6713d;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: e4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6158b extends Drawable {

    /* JADX INFO: renamed from: a */
    private final Context f23433a;

    /* JADX INFO: renamed from: b */
    private C6719j f23434b;

    /* JADX INFO: renamed from: c */
    private C6717h f23435c;

    /* JADX INFO: renamed from: d */
    private boolean f23436d;

    /* JADX INFO: renamed from: e */
    private Path f23437e;

    /* JADX INFO: renamed from: f */
    private RectF f23438f;

    /* JADX INFO: renamed from: g */
    private RectF f23439g;

    /* JADX INFO: renamed from: h */
    private List f23440h;

    /* JADX INFO: renamed from: i */
    private List f23441i;

    /* JADX INFO: renamed from: j */
    private List f23442j;

    /* JADX INFO: renamed from: k */
    private List f23443k;

    /* JADX INFO: renamed from: l */
    private final Paint f23444l;

    public C6158b(Context context, C6719j c6719j, C6717h c6717h) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23433a = context;
        this.f23434b = c6719j;
        this.f23435c = c6717h;
        this.f23436d = true;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f23444l = paint;
    }

    /* JADX INFO: renamed from: a */
    private final Pair m26375a(float f10, float f11, float f12, float f13, AbstractC6714e abstractC6714e, C6712c c6712c) {
        if (abstractC6714e instanceof AbstractC6714e.b) {
            AbstractC6714e.b bVar = (AbstractC6714e.b) abstractC6714e;
            C4874v c4874vM29480a = bVar.m29479a().m29480a();
            C4874v c4874vM29481b = bVar.m29479a().m29481b();
            if (c4874vM29480a != null && c4874vM29481b != null) {
                f12 = m26379e(c4874vM29480a, f10);
                f13 = m26379e(c4874vM29481b, f11);
            }
        }
        EnumC6713d enumC6713dM29473a = c6712c != null ? c6712c.m29473a() : null;
        EnumC6713d enumC6713d = EnumC6713d.Round;
        if (enumC6713dM29473a == enumC6713d && f12 > 0.0f && !C4858m.m21177a(f10 % f12, 0.0f)) {
            float fRint = (float) Math.rint(f10 / f12);
            if (fRint > 0.0f) {
                f12 = f10 / fRint;
            }
        }
        if ((c6712c != null ? c6712c.m29474b() : null) == enumC6713d && f13 > 0.0f && !C4858m.m21177a(f11 % f13, 0.0f)) {
            float fRint2 = (float) Math.rint(f11 / f13);
            if (fRint2 > 0.0f) {
                f13 = f11 / fRint2;
            }
        }
        return AbstractC8213r.m35247a(Float.valueOf(f12), Float.valueOf(f13));
    }

    /* JADX INFO: renamed from: b */
    private final Pair m26376b(float f10, float f11, C6711b c6711b) {
        float fM26379e;
        float fM26379e2 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        RectF rectF = this.f23438f;
        if (rectF == null) {
            return AbstractC8213r.m35247a(fValueOf, fValueOf);
        }
        float fWidth = rectF.width() - f10;
        float fHeight = rectF.height() - f11;
        if ((c6711b != null ? c6711b.m29469b() : null) != null) {
            fM26379e = m26379e(c6711b.m29469b(), fWidth);
        } else {
            fM26379e = (c6711b != null ? c6711b.m29470c() : null) != null ? fWidth - m26379e(c6711b.m29470c(), fWidth) : 0.0f;
        }
        float f12 = fM26379e + rectF.left;
        if ((c6711b != null ? c6711b.m29471d() : null) != null) {
            fM26379e2 = m26379e(c6711b.m29471d(), fHeight);
        } else {
            if ((c6711b != null ? c6711b.m29468a() : null) != null) {
                fM26379e2 = fHeight - m26379e(c6711b.m29468a(), fHeight);
            }
        }
        return AbstractC8213r.m35247a(Float.valueOf(f12), Float.valueOf(fM26379e2 + rectF.top));
    }

    /* JADX INFO: renamed from: c */
    private final RectF m26377c() {
        float fM21287b;
        float fM21287b2;
        float fM21287b3;
        C6717h c6717h = this.f23435c;
        RectF rectFM29486a = c6717h != null ? c6717h.m29486a(getLayoutDirection(), this.f23433a) : null;
        float fM21287b4 = 0.0f;
        if (rectFM29486a != null) {
            fM21287b = C4878z.f19384a.m21287b(rectFM29486a.left);
        } else {
            fM21287b = 0.0f;
        }
        if (rectFM29486a != null) {
            fM21287b2 = C4878z.f19384a.m21287b(rectFM29486a.top);
        } else {
            fM21287b2 = 0.0f;
        }
        if (rectFM29486a != null) {
            fM21287b3 = C4878z.f19384a.m21287b(rectFM29486a.right);
        } else {
            fM21287b3 = 0.0f;
        }
        if (rectFM29486a != null) {
            fM21287b4 = C4878z.f19384a.m21287b(rectFM29486a.bottom);
        }
        return new RectF(fM21287b, fM21287b2, fM21287b3, fM21287b4);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m26378d(RectF rectF, RectF rectF2) {
        return C4858m.m21177a(rectF.width(), 0.0f) || rectF.width() < 0.0f || C4858m.m21177a(rectF.height(), 0.0f) || rectF.height() < 0.0f || C4858m.m21177a(rectF2.width(), 0.0f) || rectF2.width() < 0.0f || C4858m.m21177a(rectF2.height(), 0.0f) || rectF2.height() < 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private final float m26379e(C4874v c4874v, float f10) {
        return c4874v.m21244a() == EnumC4875w.PERCENT ? c4874v.m21245b(f10) : C4878z.f19384a.m21287b(c4874v.m21245b(f10));
    }

    /* JADX INFO: renamed from: l */
    private final void m26380l() {
        C6725p c6725pM29492c;
        C6726q c6726qM29513a;
        C6726q c6726qM29513a2;
        C6726q c6726qM29514b;
        C6726q c6726qM29514b2;
        C6726q c6726qM29516d;
        C6726q c6726qM29516d2;
        C6726q c6726qM29515c;
        C6726q c6726qM29515c2;
        if (this.f23436d) {
            this.f23436d = false;
            RectF rectFM26377c = m26377c();
            this.f23438f = new RectF(getBounds().left + rectFM26377c.left, getBounds().top + rectFM26377c.top, getBounds().right - rectFM26377c.right, getBounds().bottom - rectFM26377c.bottom);
            this.f23439g = new RectF(getBounds());
            C6719j c6719j = this.f23434b;
            if (c6719j != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.f23433a;
                C4878z c4878z = C4878z.f19384a;
                c6725pM29492c = c6719j.m29492c(layoutDirection, context, c4878z.m21290f(getBounds().width()), c4878z.m21290f(getBounds().height()));
            } else {
                c6725pM29492c = null;
            }
            C6719j c6719j2 = this.f23434b;
            if (c6719j2 == null || !c6719j2.m29491b()) {
                RectF rectF = this.f23439g;
                if (rectF == null) {
                    return;
                }
                Path path = new Path();
                this.f23437e = path;
                path.addRect(rectF, Path.Direction.CW);
                return;
            }
            RectF rectF2 = this.f23439g;
            if (rectF2 == null) {
                return;
            }
            Path path2 = new Path();
            this.f23437e = path2;
            float fM21287b = 0.0f;
            float fM21287b2 = (c6725pM29492c == null || (c6726qM29515c2 = c6725pM29492c.m29515c()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29515c2.m29519a());
            float fM21287b3 = (c6725pM29492c == null || (c6726qM29515c = c6725pM29492c.m29515c()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29515c.m29520b());
            float fM21287b4 = (c6725pM29492c == null || (c6726qM29516d2 = c6725pM29492c.m29516d()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29516d2.m29519a());
            float fM21287b5 = (c6725pM29492c == null || (c6726qM29516d = c6725pM29492c.m29516d()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29516d.m29520b());
            float fM21287b6 = (c6725pM29492c == null || (c6726qM29514b2 = c6725pM29492c.m29514b()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29514b2.m29519a());
            float fM21287b7 = (c6725pM29492c == null || (c6726qM29514b = c6725pM29492c.m29514b()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29514b.m29520b());
            float fM21287b8 = (c6725pM29492c == null || (c6726qM29513a2 = c6725pM29492c.m29513a()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29513a2.m29519a());
            if (c6725pM29492c != null && (c6726qM29513a = c6725pM29492c.m29513a()) != null) {
                fM21287b = C4878z.f19384a.m21287b(c6726qM29513a.m29520b());
            }
            path2.addRoundRect(rectF2, new float[]{fM21287b2, fM21287b3, fM21287b4, fM21287b5, fM21287b6, fM21287b7, fM21287b8, fM21287b}, Path.Direction.CW);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0215  */
    /* JADX WARN: Code duplicated, block: B:105:0x0241  */
    /* JADX WARN: Code duplicated, block: B:109:0x0251  */
    /* JADX WARN: Code duplicated, block: B:111:0x0256 A[LOOP:2: B:110:0x0254->B:111:0x0256, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:88:0x01be  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:97:0x0202  */
    /* JADX WARN: Code duplicated, block: B:99:0x0206  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF;
        int size;
        AbstractC6714e abstractC6714e;
        C6712c c6712c;
        int i10;
        RectF rectF2;
        EnumC6713d enumC6713dM29473a;
        float f10;
        float f11;
        float f12;
        int i11;
        int i12;
        float f13;
        EnumC6713d enumC6713dM29474b;
        float fRint;
        float f14;
        int i13;
        int i14;
        float f15;
        float f16;
        int i15;
        int i16;
        float f17;
        float fRint2;
        C6158b c6158b = this;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        List list = c6158b.f23440h;
        if (list != null) {
            int i17 = 1;
            if (list == null || !list.isEmpty()) {
                c6158b.m26380l();
                RectF rectF3 = c6158b.f23439g;
                if (rectF3 == null || (rectF = c6158b.f23438f) == null || c6158b.m26378d(rectF, rectF3)) {
                    return;
                }
                canvas2.save();
                Path path = c6158b.f23437e;
                if (path != null) {
                    canvas2.clipPath(path);
                }
                List list2 = c6158b.f23440h;
                if (list2 != null && (size = list2.size() - 1) >= 0) {
                    while (true) {
                        int i18 = size - 1;
                        C6710a c6710a = (C6710a) list2.get(size);
                        List list3 = c6158b.f23441i;
                        C6711b c6711b = null;
                        if (list3 == null) {
                            abstractC6714e = null;
                        } else {
                            if (list3.isEmpty()) {
                                list3 = null;
                            }
                            if (list3 != null) {
                                abstractC6714e = (AbstractC6714e) CollectionsKt.m34290l0(list3, size % list3.size());
                            } else {
                                abstractC6714e = null;
                            }
                        }
                        List list4 = c6158b.f23443k;
                        if (list4 == null) {
                            c6712c = null;
                        } else {
                            if (list4.isEmpty()) {
                                list4 = null;
                            }
                            if (list4 != null) {
                                c6712c = (C6712c) CollectionsKt.m34290l0(list4, size % list4.size());
                            } else {
                                c6712c = null;
                            }
                        }
                        List list5 = c6158b.f23442j;
                        if (list5 != null) {
                            if (list5.isEmpty()) {
                                list5 = null;
                            }
                            if (list5 != null) {
                                c6711b = (C6711b) CollectionsKt.m34290l0(list5, size % list5.size());
                            }
                        }
                        C6711b c6711b2 = c6711b;
                        Pair pairM26375a = c6158b.m26375a(rectF.width(), rectF.height(), rectF.width(), rectF.height(), abstractC6714e, c6712c);
                        C6712c c6712c2 = c6712c;
                        C6158b c6158b2 = c6158b;
                        float fFloatValue = ((Number) pairM26375a.getFirst()).floatValue();
                        float fFloatValue2 = ((Number) pairM26375a.getSecond()).floatValue();
                        if (fFloatValue <= 0.0f || fFloatValue2 <= 0.0f) {
                            i10 = i17;
                            rectF2 = rectF3;
                            rectF = rectF;
                        } else {
                            c6158b2.f23444l.setShader(c6710a.m29465a(fFloatValue, fFloatValue2));
                            Pair pairM26376b = c6158b2.m26376b(fFloatValue, fFloatValue2, c6711b2);
                            float fFloatValue3 = ((Number) pairM26376b.getFirst()).floatValue();
                            float fFloatValue4 = ((Number) pairM26376b.getSecond()).floatValue();
                            if (c6712c2 == null || (enumC6713dM29473a = c6712c2.m29473a()) == null) {
                                enumC6713dM29473a = EnumC6713d.Repeat;
                            }
                            EnumC6713d enumC6713d = EnumC6713d.Space;
                            if (enumC6713dM29473a == enumC6713d) {
                                float fWidth = rectF3.width() - (2 * fFloatValue);
                                i10 = i17;
                                RectF rectF4 = rectF3;
                                float fRint3 = (float) Math.rint(fFloatValue);
                                if (fRint3 <= 0.0f || (fWidth <= 0.0f && !C4858m.m21177a(fWidth, 0.0f))) {
                                    f11 = 0.0f;
                                    f10 = fFloatValue4;
                                    rectF2 = rectF4;
                                } else {
                                    f10 = fFloatValue4;
                                    int iFloor = (int) Math.floor(((float) Math.rint(fWidth)) / fRint3);
                                    int i19 = iFloor + 2;
                                    float f18 = (fWidth - (iFloor * fFloatValue)) / (iFloor + 1);
                                    rectF2 = rectF4;
                                    fFloatValue3 = rectF2.left;
                                    c6712c2 = c6712c2;
                                    f12 = 0.0f;
                                    rectF = rectF;
                                    f13 = f18;
                                    i12 = i19;
                                }
                                if (c6712c2 != null || (enumC6713dM29474b = c6712c2.m29474b()) == null) {
                                    enumC6713dM29474b = EnumC6713d.Repeat;
                                }
                                if (enumC6713dM29474b == enumC6713d) {
                                    float fHeight = rectF2.height() - (2 * fFloatValue2);
                                    fRint2 = (float) Math.rint(fFloatValue2);
                                    if (fRint2 <= f12 && (fHeight > f12 || C4858m.m21177a(fHeight, f12))) {
                                        int iFloor2 = (int) Math.floor(((float) Math.rint(fHeight)) / fRint2);
                                        f10 = rectF2.top;
                                        f13 = f13;
                                        i14 = iFloor2 + 2;
                                        f15 = (fHeight - (iFloor2 * fFloatValue2)) / (iFloor2 + 1);
                                    }
                                    f16 = fFloatValue3;
                                    i15 = 0;
                                    while (i15 < i12) {
                                        i16 = 0;
                                        f17 = f10;
                                        while (i16 < i14) {
                                            canvas2.save();
                                            canvas2.translate(f16, f17);
                                            canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                            canvas.restore();
                                            f17 += fFloatValue2 + f15;
                                            i16++;
                                            i12 = i12;
                                            i15 = i15;
                                            canvas2 = canvas;
                                        }
                                        f16 += fFloatValue + f13;
                                        i15++;
                                        i12 = i12;
                                        canvas2 = canvas;
                                    }
                                } else {
                                    if (enumC6713dM29474b != EnumC6713d.Round || enumC6713dM29474b == EnumC6713d.Repeat) {
                                        fRint = (float) Math.rint(fFloatValue2);
                                        if (fRint > 0.0f) {
                                            float f19 = f10;
                                            int iCeil = (int) Math.ceil(((float) Math.rint(f19)) / fRint);
                                            int iCeil2 = ((int) Math.ceil(((float) Math.rint(rectF2.height() - f19)) / fRint)) + iCeil;
                                            f14 = f19 - (iCeil * fFloatValue2);
                                            i13 = iCeil2;
                                        } else {
                                            f14 = f10;
                                            i13 = i10;
                                        }
                                        f10 = f14;
                                        i14 = i13;
                                    }
                                    f15 = 0.0f;
                                    f16 = fFloatValue3;
                                    i15 = 0;
                                    while (i15 < i12) {
                                        i16 = 0;
                                        f17 = f10;
                                        while (i16 < i14) {
                                            canvas2.save();
                                            canvas2.translate(f16, f17);
                                            canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                            canvas.restore();
                                            f17 += fFloatValue2 + f15;
                                            i16++;
                                            i12 = i12;
                                            i15 = i15;
                                            canvas2 = canvas;
                                        }
                                        f16 += fFloatValue + f13;
                                        i15++;
                                        i12 = i12;
                                        canvas2 = canvas;
                                    }
                                }
                                f13 = f13;
                                i14 = i10;
                                f15 = 0.0f;
                                f16 = fFloatValue3;
                                i15 = 0;
                                while (i15 < i12) {
                                    i16 = 0;
                                    f17 = f10;
                                    while (i16 < i14) {
                                        canvas2.save();
                                        canvas2.translate(f16, f17);
                                        canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                        canvas.restore();
                                        f17 += fFloatValue2 + f15;
                                        i16++;
                                        i12 = i12;
                                        i15 = i15;
                                        canvas2 = canvas;
                                    }
                                    f16 += fFloatValue + f13;
                                    i15++;
                                    i12 = i12;
                                    canvas2 = canvas;
                                }
                            } else {
                                f10 = fFloatValue4;
                                i10 = i17;
                                rectF2 = rectF3;
                                f11 = 0.0f;
                                if (enumC6713dM29473a == EnumC6713d.Round || enumC6713dM29473a == EnumC6713d.Repeat) {
                                    float fRint4 = (float) Math.rint(fFloatValue);
                                    if (fRint4 > 0.0f) {
                                        int iCeil3 = (int) Math.ceil(((float) Math.rint(fFloatValue3)) / fRint4);
                                        f12 = 0.0f;
                                        int iCeil4 = ((int) Math.ceil(((float) Math.rint(rectF2.width() - fFloatValue3)) / fRint4)) + iCeil3;
                                        fFloatValue3 -= iCeil3 * fFloatValue;
                                        i11 = iCeil4;
                                    } else {
                                        f12 = 0.0f;
                                        i11 = i10;
                                    }
                                    i12 = i11;
                                }
                                f13 = f12;
                                if (c6712c2 != null) {
                                    enumC6713dM29474b = EnumC6713d.Repeat;
                                } else {
                                    enumC6713dM29474b = EnumC6713d.Repeat;
                                }
                                if (enumC6713dM29474b == enumC6713d) {
                                    float fHeight2 = rectF2.height() - (2 * fFloatValue2);
                                    fRint2 = (float) Math.rint(fFloatValue2);
                                    if (fRint2 <= f12) {
                                    }
                                } else {
                                    if (enumC6713dM29474b != EnumC6713d.Round) {
                                    }
                                    fRint = (float) Math.rint(fFloatValue2);
                                    if (fRint > 0.0f) {
                                        float f110 = f10;
                                        int iCeil5 = (int) Math.ceil(((float) Math.rint(f110)) / fRint);
                                        int iCeil6 = ((int) Math.ceil(((float) Math.rint(rectF2.height() - f110)) / fRint)) + iCeil5;
                                        f14 = f110 - (iCeil5 * fFloatValue2);
                                        i13 = iCeil6;
                                    } else {
                                        f14 = f10;
                                        i13 = i10;
                                    }
                                    f10 = f14;
                                    i14 = i13;
                                    f15 = 0.0f;
                                    f16 = fFloatValue3;
                                    i15 = 0;
                                    while (i15 < i12) {
                                        i16 = 0;
                                        f17 = f10;
                                        while (i16 < i14) {
                                            canvas2.save();
                                            canvas2.translate(f16, f17);
                                            canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                            canvas.restore();
                                            f17 += fFloatValue2 + f15;
                                            i16++;
                                            i12 = i12;
                                            i15 = i15;
                                            canvas2 = canvas;
                                        }
                                        f16 += fFloatValue + f13;
                                        i15++;
                                        i12 = i12;
                                        canvas2 = canvas;
                                    }
                                }
                                f13 = f13;
                                i14 = i10;
                                f15 = 0.0f;
                                f16 = fFloatValue3;
                                i15 = 0;
                                while (i15 < i12) {
                                    i16 = 0;
                                    f17 = f10;
                                    while (i16 < i14) {
                                        canvas2.save();
                                        canvas2.translate(f16, f17);
                                        canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                        canvas.restore();
                                        f17 += fFloatValue2 + f15;
                                        i16++;
                                        i12 = i12;
                                        i15 = i15;
                                        canvas2 = canvas;
                                    }
                                    f16 += fFloatValue + f13;
                                    i15++;
                                    i12 = i12;
                                    canvas2 = canvas;
                                }
                            }
                            c6712c2 = c6712c2;
                            f12 = f11;
                            rectF = rectF;
                            i12 = i10;
                            f13 = f12;
                            if (c6712c2 != null) {
                                enumC6713dM29474b = EnumC6713d.Repeat;
                            } else {
                                enumC6713dM29474b = EnumC6713d.Repeat;
                            }
                            if (enumC6713dM29474b == enumC6713d) {
                                float fHeight3 = rectF2.height() - (2 * fFloatValue2);
                                fRint2 = (float) Math.rint(fFloatValue2);
                                if (fRint2 <= f12) {
                                }
                            } else {
                                if (enumC6713dM29474b != EnumC6713d.Round) {
                                }
                                fRint = (float) Math.rint(fFloatValue2);
                                if (fRint > 0.0f) {
                                    float f111 = f10;
                                    int iCeil7 = (int) Math.ceil(((float) Math.rint(f111)) / fRint);
                                    int iCeil8 = ((int) Math.ceil(((float) Math.rint(rectF2.height() - f111)) / fRint)) + iCeil7;
                                    f14 = f111 - (iCeil7 * fFloatValue2);
                                    i13 = iCeil8;
                                } else {
                                    f14 = f10;
                                    i13 = i10;
                                }
                                f10 = f14;
                                i14 = i13;
                                f15 = 0.0f;
                                f16 = fFloatValue3;
                                i15 = 0;
                                while (i15 < i12) {
                                    i16 = 0;
                                    f17 = f10;
                                    while (i16 < i14) {
                                        canvas2.save();
                                        canvas2.translate(f16, f17);
                                        canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                        canvas.restore();
                                        f17 += fFloatValue2 + f15;
                                        i16++;
                                        i12 = i12;
                                        i15 = i15;
                                        canvas2 = canvas;
                                    }
                                    f16 += fFloatValue + f13;
                                    i15++;
                                    i12 = i12;
                                    canvas2 = canvas;
                                }
                            }
                            f13 = f13;
                            i14 = i10;
                            f15 = 0.0f;
                            f16 = fFloatValue3;
                            i15 = 0;
                            while (i15 < i12) {
                                i16 = 0;
                                f17 = f10;
                                while (i16 < i14) {
                                    canvas2.save();
                                    canvas2.translate(f16, f17);
                                    canvas2.drawRect(0.0f, 0.0f, fFloatValue, fFloatValue2, c6158b2.f23444l);
                                    canvas.restore();
                                    f17 += fFloatValue2 + f15;
                                    i16++;
                                    i12 = i12;
                                    i15 = i15;
                                    canvas2 = canvas;
                                }
                                f16 += fFloatValue + f13;
                                i15++;
                                i12 = i12;
                                canvas2 = canvas;
                            }
                        }
                        if (i18 < 0) {
                            break;
                        }
                        canvas2 = canvas;
                        c6158b = c6158b2;
                        rectF3 = rectF2;
                        size = i18;
                        rectF = rectF;
                        i17 = i10;
                    }
                }
                canvas.restore();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26381f(List list) {
        if (Intrinsics.m34617b(this.f23440h, list)) {
            return;
        }
        this.f23440h = list;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    public final void m26382g(List list) {
        if (Intrinsics.m34617b(this.f23442j, list)) {
            return;
        }
        this.f23442j = list;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f23444l.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    /* JADX INFO: renamed from: h */
    public final void m26383h(List list) {
        if (Intrinsics.m34617b(this.f23443k, list)) {
            return;
        }
        this.f23443k = list;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: i */
    public final void m26384i(List list) {
        if (Intrinsics.m34617b(this.f23441i, list)) {
            return;
        }
        this.f23441i = list;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f23436d = true;
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: j */
    public final void m26385j(C6717h c6717h) {
        this.f23435c = c6717h;
    }

    /* JADX INFO: renamed from: k */
    public final void m26386k(C6719j c6719j) {
        this.f23434b = c6719j;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f23436d = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23444l.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
