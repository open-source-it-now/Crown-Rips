package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p156N.AbstractC1618W;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3387D {

    /* JADX INFO: renamed from: l */
    private static final RectF f12374l = new RectF();

    /* JADX INFO: renamed from: m */
    private static ConcurrentHashMap f12375m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    private TextPaint f12383h;

    /* JADX INFO: renamed from: i */
    private final TextView f12384i;

    /* JADX INFO: renamed from: j */
    private final Context f12385j;

    /* JADX INFO: renamed from: a */
    private int f12376a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f12377b = false;

    /* JADX INFO: renamed from: c */
    private float f12378c = -1.0f;

    /* JADX INFO: renamed from: d */
    private float f12379d = -1.0f;

    /* JADX INFO: renamed from: e */
    private float f12380e = -1.0f;

    /* JADX INFO: renamed from: f */
    private int[] f12381f = new int[0];

    /* JADX INFO: renamed from: g */
    private boolean f12382g = false;

    /* JADX INFO: renamed from: k */
    private final d f12386k = new c();

    /* JADX INFO: renamed from: androidx.appcompat.widget.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static StaticLayout m13411a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.mo13412a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.D$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends d {
        b() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.D$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.C3387D.d
        /* JADX INFO: renamed from: a */
        void mo13412a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C3387D.d
        /* JADX INFO: renamed from: b */
        boolean mo13413b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.D$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d {
        d() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo13412a(StaticLayout.Builder builder, TextView textView);

        /* JADX INFO: renamed from: b */
        abstract boolean mo13413b(TextView textView);
    }

    C3387D(TextView textView) {
        this.f12384i = textView;
        this.f12385j = textView.getContext();
    }

    /* JADX INFO: renamed from: b */
    private int[] m13385b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private void m13386c() {
        this.f12376a = 0;
        this.f12379d = -1.0f;
        this.f12380e = -1.0f;
        this.f12378c = -1.0f;
        this.f12381f = new int[0];
        this.f12377b = false;
    }

    /* JADX INFO: renamed from: e */
    private int m13387e(RectF rectF) {
        int length = this.f12381f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (m13394x(this.f12381f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f12381f[i12];
    }

    /* JADX INFO: renamed from: k */
    private static Method m13388k(String str) {
        try {
            Method declaredMethod = (Method) f12375m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f12375m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    static Object m13389m(Object obj, String str, Object obj2) {
        try {
            return m13388k(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: s */
    private void m13390s(float f10) {
        if (f10 != this.f12384i.getPaint().getTextSize()) {
            this.f12384i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f12384i.isInLayout();
            if (this.f12384i.getLayout() != null) {
                this.f12377b = false;
                try {
                    Method methodM13388k = m13388k("nullLayouts");
                    if (methodM13388k != null) {
                        methodM13388k.invoke(this.f12384i, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zIsInLayout) {
                    this.f12384i.forceLayout();
                } else {
                    this.f12384i.requestLayout();
                }
                this.f12384i.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m13391u() {
        if (m13395y() && this.f12376a == 1) {
            if (!this.f12382g || this.f12381f.length == 0) {
                int iFloor = ((int) Math.floor((this.f12380e - this.f12379d) / this.f12378c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f12379d + (i10 * this.f12378c));
                }
                this.f12381f = m13385b(iArr);
            }
            this.f12377b = true;
        } else {
            this.f12377b = false;
        }
        return this.f12377b;
    }

    /* JADX INFO: renamed from: v */
    private void m13392v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f12381f = m13385b(iArr);
            m13393w();
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m13393w() {
        int[] iArr = this.f12381f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f12382g = z10;
        if (z10) {
            this.f12376a = 1;
            this.f12379d = iArr[0];
            this.f12380e = iArr[length - 1];
            this.f12378c = -1.0f;
        }
        return z10;
    }

    /* JADX INFO: renamed from: x */
    private boolean m13394x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f12384i.getText();
        TransformationMethod transformationMethod = this.f12384i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f12384i)) != null) {
            text = transformation;
        }
        int maxLines = this.f12384i.getMaxLines();
        m13404l(i10);
        StaticLayout staticLayoutM13398d = m13398d(text, (Layout.Alignment) m13389m(this.f12384i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM13398d.getLineCount() <= maxLines && staticLayoutM13398d.getLineEnd(staticLayoutM13398d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM13398d.getHeight()) <= rectF.bottom;
    }

    /* JADX INFO: renamed from: y */
    private boolean m13395y() {
        return !(this.f12384i instanceof C3438l);
    }

    /* JADX INFO: renamed from: z */
    private void m13396z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f12376a = 1;
        this.f12379d = f10;
        this.f12380e = f11;
        this.f12378c = f12;
        this.f12382g = false;
    }

    /* JADX INFO: renamed from: a */
    void m13397a() {
        if (m13405n()) {
            if (this.f12377b) {
                if (this.f12384i.getMeasuredHeight() <= 0 || this.f12384i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f12386k.mo13413b(this.f12384i) ? 1048576 : (this.f12384i.getMeasuredWidth() - this.f12384i.getTotalPaddingLeft()) - this.f12384i.getTotalPaddingRight();
                int height = (this.f12384i.getHeight() - this.f12384i.getCompoundPaddingBottom()) - this.f12384i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f12374l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM13387e = m13387e(rectF);
                        if (fM13387e != this.f12384i.getTextSize()) {
                            m13410t(0, fM13387e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f12377b = true;
        }
    }

    /* JADX INFO: renamed from: d */
    StaticLayout m13398d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return a.m13411a(charSequence, alignment, i10, i11, this.f12384i, this.f12383h, this.f12386k);
    }

    /* JADX INFO: renamed from: f */
    int m13399f() {
        return Math.round(this.f12380e);
    }

    /* JADX INFO: renamed from: g */
    int m13400g() {
        return Math.round(this.f12379d);
    }

    /* JADX INFO: renamed from: h */
    int m13401h() {
        return Math.round(this.f12378c);
    }

    /* JADX INFO: renamed from: i */
    int[] m13402i() {
        return this.f12381f;
    }

    /* JADX INFO: renamed from: j */
    int m13403j() {
        return this.f12376a;
    }

    /* JADX INFO: renamed from: l */
    void m13404l(int i10) {
        TextPaint textPaint = this.f12383h;
        if (textPaint == null) {
            this.f12383h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f12383h.set(this.f12384i.getPaint());
        this.f12383h.setTextSize(i10);
    }

    /* JADX INFO: renamed from: n */
    boolean m13405n() {
        return m13395y() && this.f12376a != 0;
    }

    /* JADX INFO: renamed from: o */
    void m13406o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f12385j.obtainStyledAttributes(attributeSet, AbstractC6399j.f24561g0, i10, 0);
        TextView textView = this.f12384i;
        AbstractC1618W.m6100g0(textView, textView.getContext(), AbstractC6399j.f24561g0, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24586l0)) {
            this.f12376a = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24586l0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24581k0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC6399j.f24581k0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24571i0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC6399j.f24571i0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24566h0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC6399j.f24566h0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24576j0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24576j0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m13392v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m13395y()) {
            this.f12376a = 0;
            return;
        }
        if (this.f12376a == 1) {
            if (!this.f12382g) {
                DisplayMetrics displayMetrics = this.f12385j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m13396z(dimension2, dimension3, dimension);
            }
            m13391u();
        }
    }

    /* JADX INFO: renamed from: p */
    void m13407p(int i10, int i11, int i12, int i13) {
        if (m13395y()) {
            DisplayMetrics displayMetrics = this.f12385j.getResources().getDisplayMetrics();
            m13396z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (m13391u()) {
                m13397a();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    void m13408q(int[] iArr, int i10) {
        if (m13395y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f12385j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f12381f = m13385b(iArrCopyOf);
                if (!m13393w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f12382g = false;
            }
            if (m13391u()) {
                m13397a();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    void m13409r(int i10) {
        if (m13395y()) {
            if (i10 == 0) {
                m13386c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f12385j.getResources().getDisplayMetrics();
            m13396z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m13391u()) {
                m13397a();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    void m13410t(int i10, float f10) {
        Context context = this.f12385j;
        m13390s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
