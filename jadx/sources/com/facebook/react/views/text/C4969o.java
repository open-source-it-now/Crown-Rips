package com.facebook.react.views.text;

import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.C4801B;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.C4878z;
import com.facebook.yoga.C5098o;
import com.facebook.yoga.EnumC5097n;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p353d3.AbstractC6007a;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p493o4.C8447a;
import p493o4.C8448b;
import p493o4.C8449c;
import p493o4.C8451e;
import p493o4.C8452f;
import p493o4.C8453g;
import p493o4.C8454h;
import p493o4.C8455i;
import p493o4.C8456j;
import p493o4.C8457k;
import p493o4.C8459m;
import p493o4.C8460n;
import p493o4.C8461o;
import p493o4.C8462p;
import p493o4.C8463q;
import p493o4.C8464r;
import p493o4.C8465s;

/* JADX INFO: renamed from: com.facebook.react.views.text.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4969o {

    /* JADX INFO: renamed from: a */
    public static final C4969o f19838a = new C4969o();

    /* JADX INFO: renamed from: b */
    private static final String f19839b;

    /* JADX INFO: renamed from: c */
    private static final ThreadLocal f19840c;

    /* JADX INFO: renamed from: d */
    private static final ConcurrentHashMap f19841d;

    /* JADX INFO: renamed from: e */
    private static final Lazy f19842e;

    /* JADX INFO: renamed from: com.facebook.react.views.text.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f19843a;

        /* JADX INFO: renamed from: b */
        private float f19844b;

        /* JADX INFO: renamed from: c */
        private float f19845c;

        /* JADX INFO: renamed from: d */
        private float f19846d;

        /* JADX INFO: renamed from: e */
        private float f19847e;

        /* JADX INFO: renamed from: a */
        public final float m21820a() {
            return this.f19847e;
        }

        /* JADX INFO: renamed from: b */
        public final float m21821b() {
            return this.f19845c;
        }

        /* JADX INFO: renamed from: c */
        public final float m21822c() {
            return this.f19844b;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m21823d() {
            return this.f19843a;
        }

        /* JADX INFO: renamed from: e */
        public final float m21824e() {
            return this.f19846d;
        }

        /* JADX INFO: renamed from: f */
        public final void m21825f(float f10) {
            this.f19847e = f10;
        }

        /* JADX INFO: renamed from: g */
        public final void m21826g(float f10) {
            this.f19845c = f10;
        }

        /* JADX INFO: renamed from: h */
        public final void m21827h(float f10) {
            this.f19844b = f10;
        }

        /* JADX INFO: renamed from: i */
        public final void m21828i(boolean z10) {
            this.f19843a = z10;
        }

        /* JADX INFO: renamed from: j */
        public final void m21829j(float f10) {
            this.f19846d = f10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final Layout f19848a;

        /* JADX INFO: renamed from: b */
        private final int f19849b;

        /* JADX INFO: renamed from: c */
        private final int f19850c;

        public b(Layout layout, int i10, int i11) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            this.f19848a = layout;
            this.f19849b = i10;
            this.f19850c = i11;
        }

        /* JADX INFO: renamed from: a */
        public final int m21830a() {
            return this.f19850c;
        }

        /* JADX INFO: renamed from: b */
        public final Layout m21831b() {
            return this.f19848a;
        }

        /* JADX INFO: renamed from: c */
        public final int m21832c() {
            return this.f19849b;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        private final C4965k f19851a;

        /* JADX INFO: renamed from: b */
        private final int f19852b;

        /* JADX INFO: renamed from: c */
        private final int f19853c;

        /* JADX INFO: renamed from: d */
        private final boolean f19854d;

        /* JADX INFO: renamed from: e */
        private final double f19855e;

        /* JADX INFO: renamed from: f */
        private final double f19856f;

        public c(C4965k props, int i10, int i11, boolean z10, double d10, double d11) {
            Intrinsics.checkNotNullParameter(props, "props");
            this.f19851a = props;
            this.f19852b = i10;
            this.f19853c = i11;
            this.f19854d = z10;
            this.f19855e = d10;
            this.f19856f = d11;
        }

        /* JADX INFO: renamed from: a */
        public final double m21833a() {
            return this.f19856f;
        }

        /* JADX INFO: renamed from: b */
        public final int m21834b() {
            return this.f19852b;
        }

        /* JADX INFO: renamed from: c */
        public final C4965k m21835c() {
            return this.f19851a;
        }

        /* JADX INFO: renamed from: d */
        public final int m21836d() {
            return this.f19853c;
        }

        /* JADX INFO: renamed from: e */
        public final double m21837e() {
            return this.f19855e;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m21838f() {
            return this.f19854d;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.o$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19857a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f19858b;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19857a = iArr;
            int[] iArr2 = new int[EnumC5097n.values().length];
            try {
                iArr2[EnumC5097n.EXACTLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC5097n.AT_MOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f19858b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.o$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends ThreadLocal {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextPaint initialValue() {
            return new TextPaint(1);
        }
    }

    static {
        String simpleName = C4969o.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f19839b = simpleName;
        f19840c = new e();
        f19841d = new ConcurrentHashMap();
        f19842e = AbstractC8202g.m35228a(new Function0() { // from class: com.facebook.react.views.text.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4969o.m21791D();
            }
        });
    }

    private C4969o() {
    }

    /* JADX INFO: renamed from: A */
    private final int m21789A(Layout layout, Spanned spanned, float f10, int i10, int i11, float f11, a aVar) {
        int iNextSpanTransition = spanned.nextSpanTransition(i11, spanned.length(), C8465s.class);
        C8465s[] c8465sArr = (C8465s[]) spanned.getSpans(i11, iNextSpanTransition, C8465s.class);
        if (c8465sArr.length == 0) {
            aVar.m21828i(false);
            return iNextSpanTransition;
        }
        AbstractC6007a.m25535a(c8465sArr.length == 1);
        C8465s c8465s = c8465sArr[0];
        int spanStart = spanned.getSpanStart(c8465s);
        int lineForOffset = layout.getLineForOffset(spanStart);
        boolean z10 = layout.getEllipsisCount(lineForOffset) > 0;
        if (lineForOffset > i10 || (z10 && spanStart >= layout.getLineStart(lineForOffset) + layout.getEllipsisStart(lineForOffset))) {
            aVar.m21827h(Float.NaN);
            aVar.m21826g(Float.NaN);
        } else {
            float fM36620b = c8465s.m36620b();
            float fM36619a = c8465s.m36619a();
            boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
            float primaryHorizontal = (layout.getParagraphDirection(lineForOffset) == -1) == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart);
            if (zIsRtlCharAt) {
                primaryHorizontal -= fM36620b;
            }
            aVar.m21827h(layout.getLineBaseline(lineForOffset) - fM36619a);
            aVar.m21826g(primaryHorizontal);
        }
        aVar.m21827h(aVar.m21822c() + f11);
        aVar.m21828i(true);
        aVar.m21829j(c8465s.m36620b());
        aVar.m21825f(c8465s.m36619a());
        return iNextSpanTransition;
    }

    /* JADX INFO: renamed from: B */
    private final TextPaint m21790B(C4965k c4965k, AssetManager assetManager) {
        Object obj = f19840c.get();
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        TextPaint textPaint = (TextPaint) obj;
        textPaint.setTypeface(null);
        textPaint.setTextSize(12.0f);
        textPaint.setFakeBoldText(false);
        textPaint.setTextSkewX(0.0f);
        m21792E(textPaint, c4965k, assetManager);
        return textPaint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Method m21791D() {
        try {
            return StaticLayout.Builder.class.getMethod("setUseBoundsForWidth", Boolean.TYPE);
        } catch (ReflectiveOperationException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    private final void m21792E(TextPaint textPaint, C4965k c4965k, AssetManager assetManager) {
        if (c4965k.m21750B() != -1) {
            textPaint.setTextSize(c4965k.m21750B());
        }
        if (c4965k.m21751C() == -1 && c4965k.m21752D() == -1 && c4965k.m21769z() == null) {
            return;
        }
        Typeface typefaceM21704a = C4964j.m21704a(null, c4965k.m21751C(), c4965k.m21752D(), c4965k.m21769z(), assetManager);
        textPaint.setTypeface(typefaceM21704a);
        if (c4965k.m21751C() == -1 || c4965k.m21751C() == typefaceM21704a.getStyle()) {
            return;
        }
        int iM21751C = (~typefaceM21704a.getStyle()) & c4965k.m21751C();
        textPaint.setFakeBoldText((iM21751C & 1) != 0);
        textPaint.setTextSkewX((iM21751C & 2) != 0 ? -0.25f : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static final void m21794b(Spannable spannable, float f10, EnumC5097n widthYogaMeasureMode, float f11, EnumC5097n heightYogaMeasureMode, float f12, int i10, boolean z10, int i11, int i12, Layout.Alignment alignment, int i13, TextPaint textPaint) {
        int i14;
        int i15;
        int i16;
        int i17;
        Spannable text = spannable;
        TextPaint paint = textPaint;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        Layout.Alignment alignment2 = alignment;
        Intrinsics.checkNotNullParameter(alignment2, "alignment");
        Intrinsics.checkNotNullParameter(paint, "paint");
        BoringLayout.Metrics metricsM21811u = f19838a.m21811u(text, paint);
        int iM21288c = (int) (Float.isNaN(f12) ? C4878z.f19384a.m21288c(4) : f12);
        int i18 = 0;
        Class<C8451e> cls = C8451e.class;
        Iterator itM34660a = AbstractC8021c.m34660a((C8451e[]) text.getSpans(0, text.length(), cls));
        int iMax = iM21288c;
        while (itM34660a.hasNext()) {
            iMax = Math.max(iMax, ((C8451e) itM34660a.next()).getSize());
        }
        int i19 = iMax;
        int i20 = iM21288c;
        while (true) {
            int i21 = ((i20 + iMax) + 1) / 2;
            float f13 = i21 / i19;
            paint.setTextSize(Math.max((int) (paint.getTextSize() * f13), iM21288c));
            for (Iterator itM34660a2 = AbstractC8021c.m34660a((C8451e[]) text.getSpans(i18, text.length(), cls)); itM34660a2.hasNext(); itM34660a2 = itM34660a2) {
                C8451e c8451e = (C8451e) itM34660a2.next();
                text.setSpan(new C8451e(Math.max((int) (c8451e.getSize() * f13), iM21288c)), text.getSpanStart(c8451e), text.getSpanEnd(c8451e), text.getSpanFlags(c8451e));
                text.removeSpan(c8451e);
                metricsM21811u = metricsM21811u;
            }
            BoringLayout.Metrics metrics = metricsM21811u;
            BoringLayout.Metrics metricsM21811u2 = metrics != null ? f19838a.m21811u(text, paint) : metrics;
            Class<C8451e> cls2 = cls;
            int i22 = iMax;
            int i23 = iM21288c;
            int i24 = i20;
            Layout layoutM21801i = f19838a.m21801i(text, metricsM21811u2, f10, widthYogaMeasureMode, z10, i11, i12, alignment2, i13, null, -1, paint);
            if (i24 == i22) {
                return;
            }
            if (spannable.length() == 1) {
                i14 = 0;
                if (layoutM21801i.getLineWidth(0) > f10) {
                    i15 = 1;
                }
                if (heightYogaMeasureMode != EnumC5097n.UNDEFINED || layoutM21801i.getHeight() <= f11) {
                    i16 = i14;
                } else {
                    i16 = 1;
                }
                if (i10 != -1 || i10 == 0 || layoutM21801i.getLineCount() <= i10) {
                    i17 = i14;
                } else {
                    i17 = 1;
                }
                if (i21 > i23 || (i17 == 0 && i16 == 0 && i15 == 0)) {
                    i24 = i21;
                } else {
                    i22 = i22 - i24 == 1 ? i24 : i21;
                }
                alignment2 = alignment;
                paint = textPaint;
                i18 = i14;
                metricsM21811u = metricsM21811u2;
                i19 = i21;
                i20 = i24;
                cls = cls2;
                text = spannable;
                iM21288c = i23;
                iMax = i22;
            } else {
                i14 = 0;
            }
            i15 = i14;
            if (heightYogaMeasureMode != EnumC5097n.UNDEFINED) {
                i16 = i14;
            } else {
                i16 = i14;
            }
            if (i10 != -1) {
                i17 = i14;
            } else {
                i17 = i14;
            }
            if (i21 > i23) {
                i24 = i21;
            } else {
                i24 = i21;
            }
            alignment2 = alignment;
            paint = textPaint;
            i18 = i14;
            metricsM21811u = metricsM21811u2;
            i19 = i21;
            i20 = i24;
            cls = cls2;
            text = spannable;
            iM21288c = i23;
            iMax = i22;
        }
    }

    /* JADX INFO: renamed from: c */
    private final Layout m21795c(Spannable spannable, int i10, boolean z10, int i11, int i12, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, TextPaint textPaint) {
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, i10).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(i11).setHyphenationFrequency(i12);
        Intrinsics.checkNotNullExpressionValue(hyphenationFrequency, "setHyphenationFrequency(...)");
        if (i14 != -1 && i14 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i14);
        }
        hyphenationFrequency.setJustificationMode(i13);
        hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
        StaticLayout staticLayoutBuild = hyphenationFrequency.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        return staticLayoutBuild;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (p124K3.C1212b.m4561t() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009c, code lost:
    
        r22.add(new p493o4.C8463q(r6, r8, new p493o4.C8456j(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        r22.add(new p493o4.C8463q(r6, r8, new p493o4.C8453g(r11)));
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m21796d(AssetManager assetManager, InterfaceC4545a interfaceC4545a, SpannableStringBuilder spannableStringBuilder, List list, int[] iArr) {
        Integer numM21767x;
        Integer numM21768y;
        int count = interfaceC4545a.getCount();
        int i10 = 0;
        while (i10 < count) {
            InterfaceC4545a interfaceC4545aMo20173f1 = interfaceC4545a.mo20173f1(i10);
            int length = spannableStringBuilder.length();
            C4965k c4965kM21770a = C4965k.f19800C.m21770a(interfaceC4545aMo20173f1.mo20173f1(5));
            spannableStringBuilder.append((CharSequence) EnumC4970p.f19859a.m21841a(interfaceC4545aMo20173f1.getString(0), c4965kM21770a.m21761M()));
            int length2 = spannableStringBuilder.length();
            int i11 = interfaceC4545aMo20173f1.mo20174p(1) ? interfaceC4545aMo20173f1.getInt(1) : -1;
            if (interfaceC4545aMo20173f1.mo20174p(2) && interfaceC4545aMo20173f1.getBoolean(2)) {
                list.add(new C8463q(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new C8465s(i11, (int) C4878z.m21282j(interfaceC4545aMo20173f1.getDouble(3)), (int) C4878z.m21282j(interfaceC4545aMo20173f1.getDouble(4)))));
            } else if (length2 >= length) {
                if (c4965kM21770a.m21756H() != null) {
                }
                if (c4965kM21770a.m21763O() && (numM21768y = c4965kM21770a.m21768y()) != null) {
                    list.add(new C8463q(length, length2, new C8454h(numM21768y.intValue())));
                }
                if (c4965kM21770a.m21762N() && (numM21767x = c4965kM21770a.m21767x()) != null) {
                    list.add(new C8463q(length, length2, new C8452f(numM21767x.intValue())));
                }
                if (!Float.isNaN(c4965kM21770a.m21755G())) {
                    list.add(new C8463q(length, length2, new C8457k(c4965kM21770a.m21755G())));
                }
                if (!Float.isNaN(c4965kM21770a.m21753E())) {
                    list.add(new C8463q(length, length2, new C8447a(c4965kM21770a.m21753E())));
                }
                list.add(new C8463q(length, length2, new C8451e(c4965kM21770a.m21750B())));
                if (c4965kM21770a.m21751C() != -1 || c4965kM21770a.m21752D() != -1 || c4965kM21770a.m21769z() != null) {
                    list.add(new C8463q(length, length2, new C8449c(c4965kM21770a.m21751C(), c4965kM21770a.m21752D(), c4965kM21770a.m21749A(), c4965kM21770a.m21769z(), assetManager)));
                }
                if (c4965kM21770a.m21765Q()) {
                    list.add(new C8463q(length, length2, new C8462p()));
                }
                if (c4965kM21770a.m21764P()) {
                    list.add(new C8463q(length, length2, new C8459m()));
                }
                if ((c4965kM21770a.m21758J() != 0.0f || c4965kM21770a.m21759K() != 0.0f || c4965kM21770a.m21760L() != 0.0f) && Color.alpha(c4965kM21770a.m21757I()) != 0) {
                    list.add(new C8463q(length, length2, new C8464r(c4965kM21770a.m21758J(), c4965kM21770a.m21759K(), c4965kM21770a.m21760L(), c4965kM21770a.m21757I())));
                }
                if (!Float.isNaN(c4965kM21770a.m21754F())) {
                    list.add(new C8463q(length, length2, new C8448b(c4965kM21770a.m21754F())));
                }
                if (C1212b.m4561t()) {
                    list.add(new C8463q(length, length2, new C8455i(i10)));
                    if (iArr != null) {
                        iArr[i10] = i11;
                    }
                } else {
                    list.add(new C8463q(length, length2, new C8460n(i11)));
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: e */
    private final Spannable m21797e(AssetManager assetManager, InterfaceC4545a interfaceC4545a, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<c> arrayList = new ArrayList(interfaceC4545a.getCount());
        int count = interfaceC4545a.getCount();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= count) {
                break;
            }
            InterfaceC4545a interfaceC4545aMo20173f1 = interfaceC4545a.mo20173f1(i11);
            C4965k c4965kM21770a = C4965k.f19800C.m21770a(interfaceC4545aMo20173f1.mo20173f1(5));
            String strM21841a = EnumC4970p.f19859a.m21841a(interfaceC4545aMo20173f1.getString(0), c4965kM21770a.m21761M());
            sb2.append(strM21841a);
            int length = strM21841a.length();
            int i12 = interfaceC4545aMo20173f1.mo20174p(1) ? interfaceC4545aMo20173f1.getInt(1) : -1;
            boolean z10 = interfaceC4545aMo20173f1.mo20174p(2) && interfaceC4545aMo20173f1.getBoolean(2);
            double d10 = Double.NaN;
            double d11 = interfaceC4545aMo20173f1.mo20174p(3) ? interfaceC4545aMo20173f1.getDouble(3) : Double.NaN;
            if (interfaceC4545aMo20173f1.mo20174p(4)) {
                d10 = interfaceC4545aMo20173f1.getDouble(4);
            }
            arrayList.add(new c(c4965kM21770a, length, i12, z10, d11, d10));
            i11++;
        }
        SpannableString spannableString = new SpannableString(sb2);
        int i13 = 0;
        for (c cVar : arrayList) {
            int i14 = i10 + 1;
            int iM21834b = cVar.m21834b() + i13;
            int i15 = i13 == 0 ? 18 : 34;
            if (cVar.m21838f()) {
                spannableString.setSpan(new C8465s(cVar.m21836d(), (int) C4878z.m21282j(cVar.m21837e()), (int) C4878z.m21282j(cVar.m21833a())), i13, iM21834b, i15);
            } else {
                if (cVar.m21835c().m21756H() == null ? cVar.m21835c().m21766w() == C4801B.b.LINK : cVar.m21835c().m21756H() == C4801B.d.LINK) {
                    if (C1212b.m4561t()) {
                        spannableString.setSpan(new C8456j(i10), i13, iM21834b, i15);
                    } else {
                        spannableString.setSpan(new C8453g(cVar.m21836d()), i13, iM21834b, i15);
                    }
                }
                if (cVar.m21835c().m21763O()) {
                    Integer numM21768y = cVar.m21835c().m21768y();
                    spannableString.setSpan(numM21768y != null ? new C8454h(numM21768y.intValue()) : null, i13, iM21834b, i15);
                }
                if (cVar.m21835c().m21762N()) {
                    Integer numM21767x = cVar.m21835c().m21767x();
                    spannableString.setSpan(numM21767x != null ? new C8452f(numM21767x.intValue()) : null, i13, iM21834b, i15);
                }
                if (!Float.isNaN(cVar.m21835c().m21755G())) {
                    spannableString.setSpan(new C8457k(cVar.m21835c().m21755G()), i13, iM21834b, i15);
                }
                if (!Float.isNaN(cVar.m21835c().m21753E())) {
                    spannableString.setSpan(new C8447a(cVar.m21835c().m21753E()), i13, iM21834b, i15);
                }
                spannableString.setSpan(new C8451e(cVar.m21835c().m21750B()), i13, iM21834b, i15);
                if (cVar.m21835c().m21751C() != -1 || cVar.m21835c().m21752D() != -1 || cVar.m21835c().m21769z() != null) {
                    spannableString.setSpan(new C8449c(cVar.m21835c().m21751C(), cVar.m21835c().m21752D(), cVar.m21835c().m21749A(), cVar.m21835c().m21769z(), assetManager), i13, iM21834b, i15);
                }
                if (cVar.m21835c().m21765Q()) {
                    spannableString.setSpan(new C8462p(), i13, iM21834b, i15);
                }
                if (cVar.m21835c().m21764P()) {
                    spannableString.setSpan(new C8459m(), i13, iM21834b, i15);
                }
                if ((cVar.m21835c().m21758J() != 0.0f || cVar.m21835c().m21759K() != 0.0f || cVar.m21835c().m21760L() != 0.0f) && Color.alpha(cVar.m21835c().m21757I()) != 0) {
                    spannableString.setSpan(new C8464r(cVar.m21835c().m21758J(), cVar.m21835c().m21759K(), cVar.m21835c().m21760L(), cVar.m21835c().m21757I()), i13, iM21834b, i15);
                }
                if (!Float.isNaN(cVar.m21835c().m21754F())) {
                    spannableString.setSpan(new C8448b(cVar.m21835c().m21754F()), i13, iM21834b, i15);
                }
                if (C1212b.m4561t()) {
                    spannableString.setSpan(new C8455i(i10), i13, iM21834b, i15);
                    if (iArr != null) {
                        iArr[i10] = cVar.m21836d();
                    }
                } else {
                    spannableString.setSpan(new C8460n(cVar.m21836d()), i13, iM21834b, i15);
                }
            }
            i10 = i14;
            i13 = iM21834b;
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: f */
    private final float m21798f(Layout layout, float f10, EnumC5097n enumC5097n, int i10) {
        if (enumC5097n != EnumC5097n.EXACTLY) {
            float lineBottom = layout.getLineBottom(i10 - 1);
            if (enumC5097n != EnumC5097n.AT_MOST || lineBottom <= f10) {
                return lineBottom;
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: g */
    private final int m21799g(Layout layout, int i10) {
        return (i10 == -1 || i10 == 0) ? layout.getLineCount() : Math.min(i10, layout.getLineCount());
    }

    /* JADX INFO: renamed from: h */
    private final float m21800h(Layout layout, Spanned spanned, float f10, EnumC5097n enumC5097n, int i10) {
        return enumC5097n == EnumC5097n.EXACTLY ? f10 : layout.getWidth();
    }

    /* JADX INFO: renamed from: i */
    private final Layout m21801i(Spannable spannable, BoringLayout.Metrics metrics, float f10, EnumC5097n enumC5097n, boolean z10, int i10, int i11, Layout.Alignment alignment, int i12, TextUtils.TruncateAt truncateAt, int i13, TextPaint textPaint) {
        if (metrics != null && (enumC5097n == EnumC5097n.UNDEFINED || metrics.width <= ((float) Math.floor(f10)))) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, enumC5097n == EnumC5097n.EXACTLY ? (int) Math.ceil(f10) : metrics.width, alignment, 1.0f, 0.0f, metrics, z10);
            Intrinsics.checkNotNullExpressionValue(boringLayoutMake, "make(...)");
            return boringLayoutMake;
        }
        int iCeil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int i14 = d.f19858b[enumC5097n.ordinal()];
        if (i14 == 1) {
            iCeil = (int) Math.ceil(f10);
        } else if (i14 == 2) {
            iCeil = Math.min(iCeil, (int) Math.floor(f10));
        }
        return m21795c(spannable, iCeil, z10, i10, i11, alignment, i12, truncateAt, i13, textPaint);
    }

    /* JADX INFO: renamed from: j */
    private final b m21802j(Spannable spannable, TextPaint textPaint, InterfaceC4545a interfaceC4545a, InterfaceC4545a interfaceC4545a2, float f10, EnumC5097n enumC5097n, float f11, EnumC5097n enumC5097n2) {
        Layout.Alignment alignment;
        BoringLayout.Metrics metricsM21811u = m21811u(spannable, textPaint);
        C4965k.a aVar = C4965k.f19800C;
        int iM21776g = aVar.m21776g(interfaceC4545a2.getString(2));
        boolean z10 = interfaceC4545a2.mo20174p(4) ? interfaceC4545a2.getBoolean(4) : true;
        int iM21772c = aVar.m21772c(interfaceC4545a2.getString(5));
        boolean z11 = interfaceC4545a2.mo20174p(3) ? interfaceC4545a2.getBoolean(3) : false;
        int i10 = interfaceC4545a2.mo20174p(0) ? interfaceC4545a2.getInt(0) : -1;
        TextUtils.TruncateAt truncateAtM21771b = interfaceC4545a2.mo20174p(1) ? aVar.m21771b(interfaceC4545a2.getString(1)) : null;
        String strM21807q = m21807q(interfaceC4545a);
        Layout.Alignment alignmentM21806p = m21806p(interfaceC4545a, spannable, strM21807q);
        int iM21809s = m21809s(strM21807q);
        if (z11) {
            alignment = alignmentM21806p;
            m21794b(spannable, f10, EnumC5097n.EXACTLY, f11, enumC5097n2, interfaceC4545a2.mo20174p(6) ? (float) interfaceC4545a2.getDouble(6) : Float.NaN, i10, z10, iM21776g, iM21772c, alignment, iM21809s, textPaint);
            i10 = i10;
            iM21809s = iM21809s;
        } else {
            alignment = alignmentM21806p;
        }
        return new b(m21801i(spannable, metricsM21811u, f10, enumC5097n, z10, iM21776g, iM21772c, alignment, iM21809s, truncateAtM21771b, i10, textPaint), iM21776g, iM21809s);
    }

    /* JADX INFO: renamed from: k */
    private final Layout m21803k(AssetManager assetManager, InterfaceC4545a interfaceC4545a, InterfaceC4545a interfaceC4545a2, float f10, EnumC5097n enumC5097n, float f11, EnumC5097n enumC5097n2, InterfaceC4963i interfaceC4963i) {
        Spannable spannableM21818o = m21818o(assetManager, interfaceC4545a, interfaceC4963i);
        return m21802j(spannableM21818o, interfaceC4545a.mo20174p(3) ? ((C8461o[]) spannableM21818o.getSpans(0, 0, C8461o.class))[0].m36617a() : m21790B(C4965k.f19800C.m21770a(interfaceC4545a.mo20173f1(4)), assetManager), interfaceC4545a, interfaceC4545a2, f10, enumC5097n, f11, enumC5097n2).m21831b();
    }

    /* JADX INFO: renamed from: l */
    public static final PreparedLayout m21804l(AssetManager assets, ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float f10, EnumC5097n widthYogaMeasureMode, float f11, EnumC5097n heightYogaMeasureMode, InterfaceC4963i interfaceC4963i) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        ReadableMapBuffer readableMapBufferMo20173f1 = attributedString.mo20173f1(2);
        int[] iArr = new int[readableMapBufferMo20173f1.getCount()];
        C4969o c4969o = f19838a;
        b bVarM21802j = c4969o.m21802j(c4969o.m21805m(assets, readableMapBufferMo20173f1, interfaceC4963i, iArr), c4969o.m21815z(C4965k.f19800C.m21770a(attributedString.mo20173f1(4)), assets), attributedString, paragraphAttributes, f10, widthYogaMeasureMode, f11, heightYogaMeasureMode);
        int i10 = paragraphAttributes.mo20174p(0) ? paragraphAttributes.getInt(0) : -1;
        return new PreparedLayout(bVarM21802j.m21831b(), i10, c4969o.m21810t(bVarM21802j.m21831b(), paragraphAttributes, f11, heightYogaMeasureMode, i10), iArr, bVarM21802j.m21832c(), bVarM21802j.m21830a());
    }

    /* JADX INFO: renamed from: m */
    private final Spannable m21805m(AssetManager assetManager, InterfaceC4545a interfaceC4545a, InterfaceC4963i interfaceC4963i, int[] iArr) {
        if (C1212b.m4549h()) {
            Spannable spannableM21797e = m21797e(assetManager, interfaceC4545a, iArr);
            if (interfaceC4963i != null) {
                interfaceC4963i.onPostProcessSpannable(spannableM21797e);
            }
            return spannableM21797e;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        m21796d(assetManager, interfaceC4545a, spannableStringBuilder, arrayList, iArr);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C8463q) arrayList.get((arrayList.size() - i10) - 1)).m36618a(spannableStringBuilder, i10);
        }
        if (interfaceC4963i != null) {
            interfaceC4963i.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: p */
    private final Layout.Alignment m21806p(InterfaceC4545a interfaceC4545a, Spannable spannable, String str) {
        boolean z10 = m21819v(interfaceC4545a) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z10 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (str == null) {
            return alignment;
        }
        if (Intrinsics.m34617b(str, "center")) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (Intrinsics.m34617b(str, "right")) {
            return z10 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return alignment;
    }

    /* JADX INFO: renamed from: q */
    private final String m21807q(InterfaceC4545a interfaceC4545a) {
        if (!interfaceC4545a.mo20174p(2)) {
            return null;
        }
        InterfaceC4545a interfaceC4545aMo20173f1 = interfaceC4545a.mo20173f1(2);
        if (interfaceC4545aMo20173f1.getCount() != 0) {
            InterfaceC4545a interfaceC4545aMo20173f2 = interfaceC4545aMo20173f1.mo20173f1(0).mo20173f1(5);
            if (interfaceC4545aMo20173f2.mo20174p(12)) {
                return interfaceC4545aMo20173f2.getString(12);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static final int m21808r(InterfaceC4545a attributedString, Spannable spanned) {
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(spanned, "spanned");
        C4969o c4969o = f19838a;
        Layout.Alignment alignmentM21806p = c4969o.m21806p(attributedString, spanned, c4969o.m21807q(attributedString));
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spanned, 0, spanned.length());
        int i10 = d.f19857a[alignmentM21806p.ordinal()];
        if (i10 == 1) {
            return zIsRtl ? 5 : 3;
        }
        if (i10 == 2) {
            return zIsRtl ? 3 : 5;
        }
        if (i10 == 3) {
            return 1;
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: s */
    private final int m21809s(String str) {
        return (str == null || !Intrinsics.m34617b(str, "justified")) ? 0 : 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r4.equals("auto") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r4.equals("top") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        return 0.0f;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final float m21810t(Layout layout, ReadableMapBuffer readableMapBuffer, float f10, EnumC5097n enumC5097n, int i10) {
        String string = readableMapBuffer.mo20174p(8) ? readableMapBuffer.getString(8) : null;
        if (string == null) {
            return 0.0f;
        }
        int height = layout.getHeight();
        float fM21798f = m21798f(layout, f10, enumC5097n, m21799g(layout, i10));
        float f11 = height;
        if (f11 > fM21798f) {
            return 0.0f;
        }
        switch (string.hashCode()) {
            case -1383228885:
                if (string.equals("bottom")) {
                    return fM21798f - f11;
                }
                AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + string);
                return 0.0f;
            case -1364013995:
                if (string.equals("center")) {
                    return (fM21798f - f11) / 2.0f;
                }
                AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + string);
                return 0.0f;
            case 115029:
                break;
            case 3005871:
                break;
            default:
                AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + string);
                return 0.0f;
        }
    }

    /* JADX INFO: renamed from: u */
    private final BoringLayout.Metrics m21811u(Spannable spannable, TextPaint textPaint) {
        BoringLayout.Metrics metricsIsBoring = Build.VERSION.SDK_INT < 33 ? BoringLayout.isBoring(spannable, textPaint) : BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
        if (metricsIsBoring == null || metricsIsBoring.width < 0) {
            return null;
        }
        return metricsIsBoring;
    }

    /* JADX INFO: renamed from: w */
    public static final WritableArray m21812w(AssetManager assetManager, InterfaceC4545a attributedString, InterfaceC4545a paragraphAttributes, float f10, float f11, InterfaceC4963i interfaceC4963i) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        C4969o c4969o = f19838a;
        EnumC5097n enumC5097n = EnumC5097n.EXACTLY;
        Layout layoutM21803k = c4969o.m21803k(assetManager, attributedString, paragraphAttributes, f10, enumC5097n, f11, enumC5097n, interfaceC4963i);
        CharSequence text = layoutM21803k.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return C4956b.m21668a(text, layoutM21803k, C4842e.m21123e());
    }

    /* JADX INFO: renamed from: x */
    public static final float[] m21813x(PreparedLayout preparedLayout, float f10, EnumC5097n widthYogaMeasureMode, float f11, EnumC5097n heightYogaMeasureMode) {
        Intrinsics.checkNotNullParameter(preparedLayout, "preparedLayout");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        Layout layout = preparedLayout.getLayout();
        CharSequence text = layout.getText();
        Intrinsics.m34620e(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int maximumNumberOfLines = preparedLayout.getMaximumNumberOfLines();
        C4969o c4969o = f19838a;
        int iM21799g = c4969o.m21799g(layout, maximumNumberOfLines);
        float fM21800h = c4969o.m21800h(layout, spanned, f10, widthYogaMeasureMode, iM21799g);
        float fM21798f = c4969o.m21798f(layout, f11, heightYogaMeasureMode, iM21799g);
        ArrayList arrayList = new ArrayList();
        C4878z c4878z = C4878z.f19384a;
        arrayList.add(Float.valueOf(c4878z.m21289e(fM21800h)));
        arrayList.add(Float.valueOf(c4878z.m21289e(fM21798f)));
        a aVar = new a();
        int iM21789A = 0;
        while (iM21789A < spanned.length()) {
            iM21789A = c4969o.m21789A(layout, spanned, fM21800h, iM21799g, iM21789A, preparedLayout.getVerticalOffset(), aVar);
            if (aVar.m21823d()) {
                C4878z c4878z2 = C4878z.f19384a;
                arrayList.add(Float.valueOf(c4878z2.m21289e(aVar.m21822c())));
                arrayList.add(Float.valueOf(c4878z2.m21289e(aVar.m21821b())));
                arrayList.add(Float.valueOf(c4878z2.m21289e(aVar.m21824e())));
                arrayList.add(Float.valueOf(c4878z2.m21289e(aVar.m21820a())));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            fArr[i10] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    /* JADX INFO: renamed from: y */
    public static final long m21814y(AssetManager assets, InterfaceC4545a attributedString, InterfaceC4545a paragraphAttributes, float f10, EnumC5097n widthYogaMeasureMode, float f11, EnumC5097n heightYogaMeasureMode, InterfaceC4963i interfaceC4963i, float[] fArr) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        C4969o c4969o = f19838a;
        Layout layoutM21803k = c4969o.m21803k(assets, attributedString, paragraphAttributes, f10, widthYogaMeasureMode, f11, heightYogaMeasureMode, interfaceC4963i);
        int iM21789A = 0;
        int i10 = paragraphAttributes.mo20174p(0) ? paragraphAttributes.getInt(0) : -1;
        CharSequence text = layoutM21803k.getText();
        Intrinsics.m34620e(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int iM21799g = c4969o.m21799g(layoutM21803k, i10);
        float fM21800h = c4969o.m21800h(layoutM21803k, spanned, f10, widthYogaMeasureMode, iM21799g);
        float fM21798f = c4969o.m21798f(layoutM21803k, f11, heightYogaMeasureMode, iM21799g);
        if (fArr != null) {
            a aVar = new a();
            int i11 = 0;
            while (iM21789A < spanned.length()) {
                iM21789A = f19838a.m21789A(layoutM21803k, spanned, fM21800h, iM21799g, iM21789A, 0.0f, aVar);
                if (aVar.m21823d()) {
                    C4878z c4878z = C4878z.f19384a;
                    fArr[i11] = c4878z.m21289e(aVar.m21822c());
                    fArr[i11 + 1] = c4878z.m21289e(aVar.m21821b());
                    i11 += 2;
                }
            }
        }
        C4878z c4878z2 = C4878z.f19384a;
        return C5098o.m22296a(c4878z2.m21289e(fM21800h), c4878z2.m21289e(fM21798f));
    }

    /* JADX INFO: renamed from: z */
    private final TextPaint m21815z(C4965k c4965k, AssetManager assetManager) {
        TextPaint textPaint = new TextPaint(1);
        m21792E(textPaint, c4965k, assetManager);
        return textPaint;
    }

    /* JADX INFO: renamed from: C */
    public final void m21816C(int i10, Spannable sp) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        f19841d.put(Integer.valueOf(i10), sp);
    }

    /* JADX INFO: renamed from: n */
    public final void m21817n(int i10) {
        f19841d.remove(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: o */
    public final Spannable m21818o(AssetManager assets, InterfaceC4545a attributedString, InterfaceC4963i interfaceC4963i) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        if (!attributedString.mo20174p(3)) {
            return m21805m(assets, attributedString.mo20173f1(2), interfaceC4963i, null);
        }
        Object obj = f19841d.get(Integer.valueOf(attributedString.getInt(3)));
        if (obj != null) {
            return (Spannable) obj;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: v */
    public final boolean m21819v(InterfaceC4545a attributedString) {
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        if (!attributedString.mo20174p(2)) {
            return false;
        }
        InterfaceC4545a interfaceC4545aMo20173f1 = attributedString.mo20173f1(2);
        if (interfaceC4545aMo20173f1.getCount() == 0) {
            return false;
        }
        InterfaceC4545a interfaceC4545aMo20173f2 = interfaceC4545aMo20173f1.mo20173f1(0).mo20173f1(5);
        return interfaceC4545aMo20173f2.mo20174p(23) && C4965k.f19800C.m21774e(interfaceC4545aMo20173f2.getString(23)) == 1;
    }
}
