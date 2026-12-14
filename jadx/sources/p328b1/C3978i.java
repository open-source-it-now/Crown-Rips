package p328b1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.C3495i;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p217S0.C2250L;
import p217S0.C2269c0;
import p217S0.C2277k;
import p217S0.InterfaceC2257T;
import p241U0.C2449d;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p253V0.C2631o;
import p253V0.C2636t;
import p289Y0.C2901b;
import p289Y0.C2902c;
import p289Y0.C2903d;
import p301Z0.C3101a;
import p301Z0.C3102b;
import p301Z0.C3104d;
import p301Z0.C3111k;
import p301Z0.C3112l;
import p301Z0.C3113m;
import p314a1.C3195q;
import p314a1.EnumC3199u;
import p378f1.AbstractC6418p;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: b1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3978i extends AbstractC3971b {

    /* JADX INFO: renamed from: D */
    private final StringBuilder f16433D;

    /* JADX INFO: renamed from: E */
    private final StringBuilder f16434E;

    /* JADX INFO: renamed from: F */
    private final StringBuilder f16435F;

    /* JADX INFO: renamed from: G */
    private final StringBuilder f16436G;

    /* JADX INFO: renamed from: H */
    private final RectF f16437H;

    /* JADX INFO: renamed from: I */
    private final Matrix f16438I;

    /* JADX INFO: renamed from: J */
    private final Paint f16439J;

    /* JADX INFO: renamed from: K */
    private final Paint f16440K;

    /* JADX INFO: renamed from: L */
    private final Map f16441L;

    /* JADX INFO: renamed from: M */
    private final C3495i f16442M;

    /* JADX INFO: renamed from: N */
    private final List f16443N;

    /* JADX INFO: renamed from: O */
    private final List f16444O;

    /* JADX INFO: renamed from: P */
    private final C2631o f16445P;

    /* JADX INFO: renamed from: Q */
    private final C2250L f16446Q;

    /* JADX INFO: renamed from: R */
    private final C2277k f16447R;

    /* JADX INFO: renamed from: S */
    private EnumC3199u f16448S;

    /* JADX INFO: renamed from: T */
    private AbstractC2617a f16449T;

    /* JADX INFO: renamed from: U */
    private AbstractC2617a f16450U;

    /* JADX INFO: renamed from: V */
    private AbstractC2617a f16451V;

    /* JADX INFO: renamed from: W */
    private AbstractC2617a f16452W;

    /* JADX INFO: renamed from: X */
    private AbstractC2617a f16453X;

    /* JADX INFO: renamed from: Y */
    private AbstractC2617a f16454Y;

    /* JADX INFO: renamed from: Z */
    private AbstractC2617a f16455Z;

    /* JADX INFO: renamed from: a0 */
    private AbstractC2617a f16456a0;

    /* JADX INFO: renamed from: b0 */
    private AbstractC2617a f16457b0;

    /* JADX INFO: renamed from: c0 */
    private AbstractC2617a f16458c0;

    /* JADX INFO: renamed from: d0 */
    private AbstractC2617a f16459d0;

    /* JADX INFO: renamed from: e0 */
    private AbstractC2617a f16460e0;

    /* JADX INFO: renamed from: f0 */
    private AbstractC2617a f16461f0;

    /* JADX INFO: renamed from: g0 */
    private AbstractC2617a f16462g0;

    /* JADX INFO: renamed from: b1.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: b1.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: b1.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f16465a;

        static {
            int[] iArr = new int[C2901b.a.values().length];
            f16465a = iArr;
            try {
                iArr[C2901b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16465a[C2901b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16465a[C2901b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    C3978i(C2250L c2250l, C3974e c3974e) {
        C3112l c3112l;
        C3112l c3112l2;
        C3104d c3104d;
        C3112l c3112l3;
        C3104d c3104d2;
        C3112l c3112l4;
        C3104d c3104d3;
        C3113m c3113m;
        C3104d c3104d4;
        C3113m c3113m2;
        C3102b c3102b;
        C3113m c3113m3;
        C3102b c3102b2;
        C3113m c3113m4;
        C3101a c3101a;
        C3113m c3113m5;
        C3101a c3101a2;
        super(c2250l, c3974e);
        this.f16433D = new StringBuilder(2);
        this.f16434E = new StringBuilder(0);
        this.f16435F = new StringBuilder(0);
        this.f16436G = new StringBuilder(0);
        this.f16437H = new RectF();
        this.f16438I = new Matrix();
        this.f16439J = new a(1);
        this.f16440K = new b(1);
        this.f16441L = new HashMap();
        this.f16442M = new C3495i();
        this.f16443N = new ArrayList();
        this.f16444O = new ArrayList();
        this.f16448S = EnumC3199u.INDEX;
        this.f16446Q = c2250l;
        this.f16447R = c3974e.m18128c();
        C2631o c2631oMo12123l = c3974e.m18145t().mo12123l();
        this.f16445P = c2631oMo12123l;
        c2631oMo12123l.m10147a(this);
        m18118j(c2631oMo12123l);
        C3111k c3111kM18146u = c3974e.m18146u();
        if (c3111kM18146u != null && (c3113m5 = c3111kM18146u.f11112a) != null && (c3101a2 = c3113m5.f11118a) != null) {
            AbstractC2617a abstractC2617aMo12123l = c3101a2.mo12123l();
            this.f16449T = abstractC2617aMo12123l;
            abstractC2617aMo12123l.m10147a(this);
            m18118j(this.f16449T);
        }
        if (c3111kM18146u != null && (c3113m4 = c3111kM18146u.f11112a) != null && (c3101a = c3113m4.f11119b) != null) {
            AbstractC2617a abstractC2617aMo12123l2 = c3101a.mo12123l();
            this.f16451V = abstractC2617aMo12123l2;
            abstractC2617aMo12123l2.m10147a(this);
            m18118j(this.f16451V);
        }
        if (c3111kM18146u != null && (c3113m3 = c3111kM18146u.f11112a) != null && (c3102b2 = c3113m3.f11120c) != null) {
            C2620d c2620dMo12123l = c3102b2.mo12123l();
            this.f16453X = c2620dMo12123l;
            c2620dMo12123l.m10147a(this);
            m18118j(this.f16453X);
        }
        if (c3111kM18146u != null && (c3113m2 = c3111kM18146u.f11112a) != null && (c3102b = c3113m2.f11121d) != null) {
            C2620d c2620dMo12123l2 = c3102b.mo12123l();
            this.f16455Z = c2620dMo12123l2;
            c2620dMo12123l2.m10147a(this);
            m18118j(this.f16455Z);
        }
        if (c3111kM18146u != null && (c3113m = c3111kM18146u.f11112a) != null && (c3104d4 = c3113m.f11122e) != null) {
            AbstractC2617a abstractC2617aMo12123l3 = c3104d4.mo12123l();
            this.f16457b0 = abstractC2617aMo12123l3;
            abstractC2617aMo12123l3.m10147a(this);
            m18118j(this.f16457b0);
        }
        if (c3111kM18146u != null && (c3112l4 = c3111kM18146u.f11113b) != null && (c3104d3 = c3112l4.f11114a) != null) {
            AbstractC2617a abstractC2617aMo12123l4 = c3104d3.mo12123l();
            this.f16460e0 = abstractC2617aMo12123l4;
            abstractC2617aMo12123l4.m10147a(this);
            m18118j(this.f16460e0);
        }
        if (c3111kM18146u != null && (c3112l3 = c3111kM18146u.f11113b) != null && (c3104d2 = c3112l3.f11115b) != null) {
            AbstractC2617a abstractC2617aMo12123l5 = c3104d2.mo12123l();
            this.f16461f0 = abstractC2617aMo12123l5;
            abstractC2617aMo12123l5.m10147a(this);
            m18118j(this.f16461f0);
        }
        if (c3111kM18146u != null && (c3112l2 = c3111kM18146u.f11113b) != null && (c3104d = c3112l2.f11116c) != null) {
            AbstractC2617a abstractC2617aMo12123l6 = c3104d.mo12123l();
            this.f16462g0 = abstractC2617aMo12123l6;
            abstractC2617aMo12123l6.m10147a(this);
            m18118j(this.f16462g0);
        }
        if (c3111kM18146u == null || (c3112l = c3111kM18146u.f11113b) == null) {
            return;
        }
        this.f16448S = c3112l.f11117d;
    }

    /* JADX INFO: renamed from: Q */
    private String m18154Q(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m18170g0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f16442M.m14153c(j10)) {
            return (String) this.f16442M.m14154d(j10);
        }
        this.f16433D.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.f16433D.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.f16433D.toString();
        this.f16442M.m14157h(j10, string);
        return string;
    }

    /* JADX INFO: renamed from: R */
    private void m18155R(C2901b c2901b, int i10, int i11) {
        AbstractC2617a abstractC2617a = this.f16450U;
        if (abstractC2617a != null) {
            this.f16439J.setColor(((Integer) abstractC2617a.mo10153h()).intValue());
        } else if (this.f16449T == null || !m18168e0(i11)) {
            this.f16439J.setColor(c2901b.f10397h);
        } else {
            this.f16439J.setColor(((Integer) this.f16449T.mo10153h()).intValue());
        }
        AbstractC2617a abstractC2617a2 = this.f16452W;
        if (abstractC2617a2 != null) {
            this.f16440K.setColor(((Integer) abstractC2617a2.mo10153h()).intValue());
        } else if (this.f16451V == null || !m18168e0(i11)) {
            this.f16440K.setColor(c2901b.f10398i);
        } else {
            this.f16440K.setColor(((Integer) this.f16451V.mo10153h()).intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.f16357x.m10213k() == null ? 100 : ((Integer) this.f16357x.m10213k().mo10153h()).intValue();
        if (this.f16457b0 != null && m18168e0(i11)) {
            iIntValue = ((Integer) this.f16457b0.mo10153h()).intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i10) / 255.0f);
        this.f16439J.setAlpha(iRound);
        this.f16440K.setAlpha(iRound);
        AbstractC2617a abstractC2617a3 = this.f16454Y;
        if (abstractC2617a3 != null) {
            this.f16440K.setStrokeWidth(((Float) abstractC2617a3.mo10153h()).floatValue());
        } else if (this.f16453X == null || !m18168e0(i11)) {
            this.f16440K.setStrokeWidth(c2901b.f10399j * AbstractC6418p.m27375e());
        } else {
            this.f16440K.setStrokeWidth(((Float) this.f16453X.mo10153h()).floatValue());
        }
    }

    /* JADX INFO: renamed from: S */
    private void m18156S(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: T */
    private void m18157T(C2903d c2903d, float f10, C2901b c2901b, Canvas canvas, int i10, int i11) {
        m18155R(c2901b, i11, i10);
        List listM18165b0 = m18165b0(c2903d);
        for (int i12 = 0; i12 < listM18165b0.size(); i12++) {
            Path pathMo9489t = ((C2449d) listM18165b0.get(i12)).mo9489t();
            pathMo9489t.computeBounds(this.f16437H, false);
            this.f16438I.reset();
            this.f16438I.preTranslate(0.0f, (-c2901b.f10396g) * AbstractC6418p.m27375e());
            this.f16438I.preScale(f10, f10);
            pathMo9489t.transform(this.f16438I);
            if (c2901b.f10400k) {
                m18160W(pathMo9489t, this.f16439J, canvas);
                m18160W(pathMo9489t, this.f16440K, canvas);
            } else {
                m18160W(pathMo9489t, this.f16440K, canvas);
                m18160W(pathMo9489t, this.f16439J, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private void m18158U(String str, C2901b c2901b, Canvas canvas, int i10, int i11) {
        m18155R(c2901b, i11, i10);
        if (c2901b.f10400k) {
            m18156S(str, this.f16439J, canvas);
            m18156S(str, this.f16440K, canvas);
        } else {
            m18156S(str, this.f16440K, canvas);
            m18156S(str, this.f16439J, canvas);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m18159V(String str, C2901b c2901b, Canvas canvas, float f10, int i10, int i11) {
        this.f16443N.clear();
        int length = 0;
        while (length < str.length()) {
            String strM18154Q = m18154Q(str, length);
            this.f16443N.add(strM18154Q);
            length += strM18154Q.length();
        }
        int i12 = 0;
        while (i12 < this.f16443N.size()) {
            this.f16434E.setLength(0);
            this.f16434E.append((String) this.f16443N.get(i12));
            int i13 = i12 + 1;
            while (i13 < this.f16443N.size()) {
                String str2 = (String) this.f16443N.get(i13);
                if (!this.m18169f0(str2)) {
                    break;
                }
                this.f16434E.insert(0, str2);
                i13++;
            }
            String string = this.f16434E.toString();
            C3978i c3978i = this;
            c3978i.m18158U(string, c2901b, canvas, i10 + i12, i11);
            canvas.translate(c3978i.f16439J.measureText(string) + f10, 0.0f);
            i12 = i13;
            this = c3978i;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m18160W(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: X */
    private void m18161X(String str, C2901b c2901b, C2902c c2902c, Canvas canvas, float f10, float f11, float f12, int i10) {
        C3978i c3978i;
        C2901b c2901b2;
        Canvas canvas2;
        float f13;
        int i11;
        int i12 = 0;
        while (i12 < str.length()) {
            C2903d c2903d = (C2903d) this.f16447R.m8892c().m14205e(C2903d.m11358c(str.charAt(i12), c2902c.m11353a(), c2902c.m11355c()));
            if (c2903d == null) {
                c3978i = this;
                c2901b2 = c2901b;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
            } else {
                c3978i = this;
                c2901b2 = c2901b;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
                c3978i.m18157T(c2903d, f13, c2901b2, canvas2, i12, i11);
                canvas2.translate((((float) c2903d.m11360b()) * f13 * AbstractC6418p.m27375e()) + f12, 0.0f);
            }
            i12++;
            this = c3978i;
            f11 = f13;
            c2901b = c2901b2;
            canvas = canvas2;
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x009d  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX INFO: renamed from: Y */
    private void m18162Y(C2901b c2901b, C2902c c2902c, Canvas canvas, int i10) {
        float fFloatValue;
        float fM27375e;
        List listM18166c0;
        int size;
        int i11;
        int i12;
        int length;
        PointF pointF;
        float f10;
        float f11;
        List listM18173j0;
        int i13;
        d dVar;
        float fMeasureText;
        float f12;
        int i14;
        String strM18172i0;
        C3978i c3978i = this;
        C2901b c2901b2 = c2901b;
        C2902c c2902c2 = c2902c;
        Typeface typefaceM18167d0 = c3978i.m18167d0(c2902c2);
        if (typefaceM18167d0 == null) {
            return;
        }
        String strM8844c = c2901b2.f10390a;
        C2269c0 c2269c0M8775a0 = c3978i.f16446Q.m8775a0();
        if (c2269c0M8775a0 != null) {
            strM8844c = c2269c0M8775a0.m8844c(c3978i.getName(), strM8844c);
        }
        c3978i.f16439J.setTypeface(typefaceM18167d0);
        AbstractC2617a abstractC2617a = c3978i.f16458c0;
        float fFloatValue2 = abstractC2617a != null ? ((Float) abstractC2617a.mo10153h()).floatValue() : c2901b2.f10392c;
        c3978i.f16439J.setTextSize(AbstractC6418p.m27375e() * fFloatValue2);
        c3978i.f16440K.setTypeface(c3978i.f16439J.getTypeface());
        c3978i.f16440K.setTextSize(c3978i.f16439J.getTextSize());
        float f13 = c2901b2.f10394e / 10.0f;
        AbstractC2617a abstractC2617a2 = c3978i.f16456a0;
        if (abstractC2617a2 == null) {
            AbstractC2617a abstractC2617a3 = c3978i.f16455Z;
            if (abstractC2617a3 != null) {
                fFloatValue = ((Float) abstractC2617a3.mo10153h()).floatValue();
            }
            fM27375e = ((f13 * AbstractC6418p.m27375e()) * fFloatValue2) / 100.0f;
            listM18166c0 = c3978i.m18166c0(strM8844c);
            size = listM18166c0.size();
            i11 = -1;
            i12 = 0;
            length = 0;
            while (i12 < size) {
                String str = (String) listM18166c0.get(i12);
                pointF = c2901b2.f10402m;
                if (pointF == null) {
                    f10 = 0.0f;
                } else {
                    f10 = pointF.x;
                }
                f11 = fM27375e;
                listM18173j0 = c3978i.m18173j0(str, f10, c2902c2, 0.0f, f11, false);
                i13 = 0;
                while (i13 < listM18173j0.size()) {
                    dVar = (d) listM18173j0.get(i13);
                    i11++;
                    canvas.save();
                    if (c3978i.f16445P != null && c3978i.f16458c0 == null && c3978i.f16456a0 == null) {
                        fMeasureText = dVar.f16467b;
                    } else {
                        fMeasureText = c3978i.f16439J.measureText(dVar.f16466a);
                    }
                    if (c3978i.m18171h0(canvas, c2901b2, i11, fMeasureText)) {
                        strM18172i0 = dVar.f16466a;
                        if (Bidi.requiresBidi(strM18172i0.toCharArray(), 0, strM18172i0.length())) {
                            strM18172i0 = c3978i.m18172i0(strM18172i0);
                        }
                        f12 = f11;
                        i14 = length;
                        c3978i.m18159V(strM18172i0, c2901b2, canvas, f12, i14, i10);
                    } else {
                        f12 = f11;
                        i14 = length;
                    }
                    length = i14 + dVar.f16466a.length();
                    canvas.restore();
                    i13++;
                    c3978i = this;
                    c2901b2 = c2901b;
                    f11 = f12;
                }
                fM27375e = f11;
                i12++;
                c3978i = this;
                c2901b2 = c2901b;
                c2902c2 = c2902c;
            }
        }
        fFloatValue = ((Float) abstractC2617a2.mo10153h()).floatValue();
        f13 += fFloatValue;
        fM27375e = ((f13 * AbstractC6418p.m27375e()) * fFloatValue2) / 100.0f;
        listM18166c0 = c3978i.m18166c0(strM8844c);
        size = listM18166c0.size();
        i11 = -1;
        i12 = 0;
        length = 0;
        while (i12 < size) {
            String str2 = (String) listM18166c0.get(i12);
            pointF = c2901b2.f10402m;
            if (pointF == null) {
                f10 = 0.0f;
            } else {
                f10 = pointF.x;
            }
            f11 = fM27375e;
            listM18173j0 = c3978i.m18173j0(str2, f10, c2902c2, 0.0f, f11, false);
            i13 = 0;
            while (i13 < listM18173j0.size()) {
                dVar = (d) listM18173j0.get(i13);
                i11++;
                canvas.save();
                if (c3978i.f16445P != null) {
                    fMeasureText = c3978i.f16439J.measureText(dVar.f16466a);
                } else {
                    fMeasureText = c3978i.f16439J.measureText(dVar.f16466a);
                }
                if (c3978i.m18171h0(canvas, c2901b2, i11, fMeasureText)) {
                    strM18172i0 = dVar.f16466a;
                    if (Bidi.requiresBidi(strM18172i0.toCharArray(), 0, strM18172i0.length())) {
                        strM18172i0 = c3978i.m18172i0(strM18172i0);
                    }
                    f12 = f11;
                    i14 = length;
                    c3978i.m18159V(strM18172i0, c2901b2, canvas, f12, i14, i10);
                } else {
                    f12 = f11;
                    i14 = length;
                }
                length = i14 + dVar.f16466a.length();
                canvas.restore();
                i13++;
                c3978i = this;
                c2901b2 = c2901b;
                f11 = f12;
            }
            fM27375e = f11;
            i12++;
            c3978i = this;
            c2901b2 = c2901b;
            c2902c2 = c2902c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX INFO: renamed from: Z */
    private void m18163Z(C2901b c2901b, Matrix matrix, C2902c c2902c, Canvas canvas, int i10) {
        float fFloatValue;
        float f10;
        int i11;
        int i12;
        PointF pointF;
        float f11;
        List listM18173j0;
        int i13;
        d dVar;
        float f12;
        float f13;
        C3978i c3978i = this;
        C2901b c2901b2 = c2901b;
        AbstractC2617a abstractC2617a = c3978i.f16458c0;
        float fFloatValue2 = (abstractC2617a != null ? ((Float) abstractC2617a.mo10153h()).floatValue() : c2901b2.f10392c) / 100.0f;
        float fM27377g = AbstractC6418p.m27377g(matrix);
        List listM18166c0 = c3978i.m18166c0(c2901b2.f10390a);
        int size = listM18166c0.size();
        float f14 = c2901b2.f10394e / 10.0f;
        AbstractC2617a abstractC2617a2 = c3978i.f16456a0;
        if (abstractC2617a2 == null) {
            AbstractC2617a abstractC2617a3 = c3978i.f16455Z;
            if (abstractC2617a3 != null) {
                fFloatValue = ((Float) abstractC2617a3.mo10153h()).floatValue();
            }
            f10 = f14;
            i11 = -1;
            i12 = 0;
            while (i12 < size) {
                String str = (String) listM18166c0.get(i12);
                pointF = c2901b2.f10402m;
                if (pointF == null) {
                    f11 = 0.0f;
                } else {
                    f11 = pointF.x;
                }
                listM18173j0 = c3978i.m18173j0(str, f11, c2902c, fFloatValue2, f10, true);
                i13 = 0;
                while (i13 < listM18173j0.size()) {
                    dVar = (d) listM18173j0.get(i13);
                    i11++;
                    canvas.save();
                    if (c3978i.m18171h0(canvas, c2901b2, i11, dVar.f16467b)) {
                        float f15 = fFloatValue2;
                        C2901b c2901b3 = c2901b2;
                        f12 = f10;
                        f13 = fM27377g;
                        c3978i.m18161X(dVar.f16466a, c2901b3, c2902c, canvas, f13, f15, f12, i10);
                        fFloatValue2 = f15;
                    } else {
                        f12 = f10;
                        f13 = fM27377g;
                    }
                    canvas.restore();
                    i13++;
                    c3978i = this;
                    fM27377g = f13;
                    f10 = f12;
                    c2901b2 = c2901b;
                }
                i12++;
                c3978i = this;
                f10 = f10;
                c2901b2 = c2901b;
            }
        }
        fFloatValue = ((Float) abstractC2617a2.mo10153h()).floatValue();
        f14 += fFloatValue;
        f10 = f14;
        i11 = -1;
        i12 = 0;
        while (i12 < size) {
            String str2 = (String) listM18166c0.get(i12);
            pointF = c2901b2.f10402m;
            if (pointF == null) {
                f11 = 0.0f;
            } else {
                f11 = pointF.x;
            }
            listM18173j0 = c3978i.m18173j0(str2, f11, c2902c, fFloatValue2, f10, true);
            i13 = 0;
            while (i13 < listM18173j0.size()) {
                dVar = (d) listM18173j0.get(i13);
                i11++;
                canvas.save();
                if (c3978i.m18171h0(canvas, c2901b2, i11, dVar.f16467b)) {
                    float f16 = fFloatValue2;
                    C2901b c2901b4 = c2901b2;
                    f12 = f10;
                    f13 = fM27377g;
                    c3978i.m18161X(dVar.f16466a, c2901b4, c2902c, canvas, f13, f16, f12, i10);
                    fFloatValue2 = f16;
                } else {
                    f12 = f10;
                    f13 = fM27377g;
                }
                canvas.restore();
                i13++;
                c3978i = this;
                fM27377g = f13;
                f10 = f12;
                c2901b2 = c2901b;
            }
            i12++;
            c3978i = this;
            f10 = f10;
            c2901b2 = c2901b;
        }
    }

    /* JADX INFO: renamed from: a0 */
    private d m18164a0(int i10) {
        for (int size = this.f16444O.size(); size < i10; size++) {
            this.f16444O.add(new d(null));
        }
        return (d) this.f16444O.get(i10 - 1);
    }

    /* JADX INFO: renamed from: b0 */
    private List m18165b0(C2903d c2903d) {
        if (this.f16441L.containsKey(c2903d)) {
            return (List) this.f16441L.get(c2903d);
        }
        List listM11359a = c2903d.m11359a();
        int size = listM11359a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new C2449d(this.f16446Q, this, (C3195q) listM11359a.get(i10), this.f16447R));
        }
        this.f16441L.put(c2903d, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    private List m18166c0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    /* JADX INFO: renamed from: d0 */
    private Typeface m18167d0(C2902c c2902c) {
        Typeface typeface;
        AbstractC2617a abstractC2617a = this.f16459d0;
        if (abstractC2617a != null && (typeface = (Typeface) abstractC2617a.mo10153h()) != null) {
            return typeface;
        }
        Typeface typefaceM8776b0 = this.f16446Q.m8776b0(c2902c);
        return typefaceM8776b0 != null ? typefaceM8776b0 : c2902c.m11356d();
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m18168e0(int i10) {
        int length = ((C2901b) this.f16445P.mo10153h()).f10390a.length();
        AbstractC2617a abstractC2617a = this.f16460e0;
        if (abstractC2617a == null || this.f16461f0 == null) {
            return true;
        }
        int iMin = Math.min(((Integer) abstractC2617a.mo10153h()).intValue(), ((Integer) this.f16461f0.mo10153h()).intValue());
        int iMax = Math.max(((Integer) this.f16460e0.mo10153h()).intValue(), ((Integer) this.f16461f0.mo10153h()).intValue());
        AbstractC2617a abstractC2617a2 = this.f16462g0;
        if (abstractC2617a2 != null) {
            int iIntValue = ((Integer) abstractC2617a2.mo10153h()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.f16448S == EnumC3199u.INDEX) {
            return i10 >= iMin && i10 < iMax;
        }
        float f10 = (i10 / length) * 100.0f;
        return f10 >= ((float) iMin) && f10 < ((float) iMax);
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m18169f0(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (Character.getDirectionality(str.codePointAt(i10)) == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m18170g0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    /* JADX INFO: renamed from: h0 */
    private boolean m18171h0(Canvas canvas, C2901b c2901b, int i10, float f10) {
        PointF pointF = c2901b.f10401l;
        PointF pointF2 = c2901b.f10402m;
        float fM27375e = AbstractC6418p.m27375e();
        float f11 = (i10 * c2901b.f10395f * fM27375e) + (pointF == null ? 0.0f : (c2901b.f10395f * fM27375e) + pointF.y);
        if (this.f16446Q.m8742H() && pointF2 != null && pointF != null && f11 >= pointF.y + pointF2.y + c2901b.f10392c) {
            return false;
        }
        float f12 = pointF == null ? 0.0f : pointF.x;
        float f13 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = c.f16465a[c2901b.f10393d.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f11);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f11);
        } else if (i11 == 3) {
            canvas.translate((f12 + (f13 / 2.0f)) - (f10 / 2.0f), f11);
        }
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    private String m18172i0(String str) {
        Bidi bidi = new Bidi(str, -2);
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i10 = 0; i10 < runCount; i10++) {
            bArr[i10] = (byte) bidi.getRunLevel(i10);
            numArr[i10] = Integer.valueOf(i10);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        this.f16435F.setLength(0);
        for (int i11 = 0; i11 < runCount; i11++) {
            int iIntValue = numArr[i11].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            int runLevel = bidi.getRunLevel(iIntValue);
            String strSubstring = str.substring(runStart, runLimit);
            if ((runLevel & 1) == 0) {
                this.f16435F.append(strSubstring);
            } else {
                this.f16436G.setLength(0);
                int length = 0;
                while (length < strSubstring.length()) {
                    String strM18154Q = m18154Q(strSubstring, length);
                    this.f16436G.insert(0, strM18154Q);
                    length += strM18154Q.length();
                }
                this.f16435F.append((CharSequence) this.f16436G);
            }
        }
        return this.f16435F.toString();
    }

    /* JADX INFO: renamed from: j0 */
    private List m18173j0(String str, float f10, C2902c c2902c, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                C2903d c2903d = (C2903d) this.f16447R.m8892c().m14205e(C2903d.m11358c(cCharAt, c2902c.m11353a(), c2902c.m11355c()));
                if (c2903d != null) {
                    fMeasureText = ((float) c2903d.m11360b()) * f11 * AbstractC6418p.m27375e();
                }
            } else {
                fMeasureText = this.f16439J.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = fMeasureText + f12;
            if (cCharAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = f16;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > 0.0f && f13 >= f10 && cCharAt != ' ') {
                i10++;
                d dVarM18164a0 = m18164a0(i10);
                if (i12 == i11) {
                    String strSubstring = str.substring(i11, i13);
                    String strTrim = strSubstring.trim();
                    dVarM18164a0.m18176c(strTrim, (f13 - f16) - ((strTrim.length() - strSubstring.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i11, i12 - 1);
                    String strTrim2 = strSubstring2.trim();
                    dVarM18164a0.m18176c(strTrim2, ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            m18164a0(i10).m18176c(str.substring(i11), f13);
        }
        return this.f16444O.subList(0, i10);
    }

    @Override // p328b1.AbstractC3971b, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7674a) {
            AbstractC2617a abstractC2617a = this.f16450U;
            if (abstractC2617a != null) {
                m18112I(abstractC2617a);
            }
            if (c6645c == null) {
                this.f16450U = null;
                return;
            }
            C2636t c2636t = new C2636t(c6645c);
            this.f16450U = c2636t;
            c2636t.m10147a(this);
            m18118j(this.f16450U);
            return;
        }
        if (obj == InterfaceC2257T.f7675b) {
            AbstractC2617a abstractC2617a2 = this.f16452W;
            if (abstractC2617a2 != null) {
                m18112I(abstractC2617a2);
            }
            if (c6645c == null) {
                this.f16452W = null;
                return;
            }
            C2636t c2636t2 = new C2636t(c6645c);
            this.f16452W = c2636t2;
            c2636t2.m10147a(this);
            m18118j(this.f16452W);
            return;
        }
        if (obj == InterfaceC2257T.f7695v) {
            AbstractC2617a abstractC2617a3 = this.f16454Y;
            if (abstractC2617a3 != null) {
                m18112I(abstractC2617a3);
            }
            if (c6645c == null) {
                this.f16454Y = null;
                return;
            }
            C2636t c2636t3 = new C2636t(c6645c);
            this.f16454Y = c2636t3;
            c2636t3.m10147a(this);
            m18118j(this.f16454Y);
            return;
        }
        if (obj == InterfaceC2257T.f7696w) {
            AbstractC2617a abstractC2617a4 = this.f16456a0;
            if (abstractC2617a4 != null) {
                m18112I(abstractC2617a4);
            }
            if (c6645c == null) {
                this.f16456a0 = null;
                return;
            }
            C2636t c2636t4 = new C2636t(c6645c);
            this.f16456a0 = c2636t4;
            c2636t4.m10147a(this);
            m18118j(this.f16456a0);
            return;
        }
        if (obj == InterfaceC2257T.f7663I) {
            AbstractC2617a abstractC2617a5 = this.f16458c0;
            if (abstractC2617a5 != null) {
                m18112I(abstractC2617a5);
            }
            if (c6645c == null) {
                this.f16458c0 = null;
                return;
            }
            C2636t c2636t5 = new C2636t(c6645c);
            this.f16458c0 = c2636t5;
            c2636t5.m10147a(this);
            m18118j(this.f16458c0);
            return;
        }
        if (obj != InterfaceC2257T.f7670P) {
            if (obj == InterfaceC2257T.f7672R) {
                this.f16445P.m10201s(c6645c);
                return;
            }
            return;
        }
        AbstractC2617a abstractC2617a6 = this.f16459d0;
        if (abstractC2617a6 != null) {
            m18112I(abstractC2617a6);
        }
        if (c6645c == null) {
            this.f16459d0 = null;
            return;
        }
        C2636t c2636t6 = new C2636t(c6645c);
        this.f16459d0 = c2636t6;
        c2636t6.m10147a(this);
        m18118j(this.f16459d0);
    }

    @Override // p328b1.AbstractC3971b, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        super.mo9477f(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.f16447R.m8891b().width(), this.f16447R.m8891b().height());
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: v */
    void mo18119v(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        Canvas canvas2;
        C2901b c2901b = (C2901b) this.f16445P.mo10153h();
        C2902c c2902c = (C2902c) this.f16447R.m8896g().get(c2901b.f10391b);
        if (c2902c == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m18155R(c2901b, i10, 0);
        if (this.f16446Q.m8773Y0()) {
            canvas2 = canvas;
            m18163Z(c2901b, matrix, c2902c, canvas2, i10);
        } else {
            canvas2 = canvas;
            m18162Y(c2901b, c2902c, canvas2, i10);
        }
        canvas2.restore();
    }

    /* JADX INFO: renamed from: b1.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d {

        /* JADX INFO: renamed from: a */
        private String f16466a;

        /* JADX INFO: renamed from: b */
        private float f16467b;

        private d() {
            this.f16466a = "";
            this.f16467b = 0.0f;
        }

        /* JADX INFO: renamed from: c */
        void m18176c(String str, float f10) {
            this.f16466a = str;
            this.f16467b = f10;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }
}
