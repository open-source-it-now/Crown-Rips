package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.C3385C;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4807F;
import com.facebook.yoga.EnumC5097n;
import com.google.android.gms.common.api.Api;
import p110J1.AbstractC1026a;
import p112J3.C1037c;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p216S.AbstractC2236a;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6731v;
import p493o4.C8455i;
import p493o4.C8460n;

/* JADX INFO: renamed from: com.facebook.react.views.text.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4960f extends C3385C implements InterfaceC4807F {

    /* JADX INFO: renamed from: z */
    private static final ViewGroup.LayoutParams f19778z = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: n */
    private int f19779n;

    /* JADX INFO: renamed from: o */
    private TextUtils.TruncateAt f19780o;

    /* JADX INFO: renamed from: p */
    private boolean f19781p;

    /* JADX INFO: renamed from: q */
    private float f19782q;

    /* JADX INFO: renamed from: r */
    private float f19783r;

    /* JADX INFO: renamed from: s */
    private float f19784s;

    /* JADX INFO: renamed from: t */
    private int f19785t;

    /* JADX INFO: renamed from: u */
    private boolean f19786u;

    /* JADX INFO: renamed from: v */
    private boolean f19787v;

    /* JADX INFO: renamed from: w */
    private EnumC6731v f19788w;

    /* JADX INFO: renamed from: x */
    private Spannable f19789x;

    /* JADX INFO: renamed from: y */
    private PreparedLayout f19790y;

    public C4960f(Context context) {
        super(context);
        this.f19788w = EnumC6731v.VISIBLE;
        m21681u();
    }

    /* JADX INFO: renamed from: t */
    private void m21680t() {
        if (!Float.isNaN(this.f19782q)) {
            setTextSize(0, this.f19782q);
        }
        if (Float.isNaN(this.f19784s)) {
            return;
        }
        super.setLetterSpacing(this.f19784s);
    }

    /* JADX INFO: renamed from: u */
    private void m21681u() {
        this.f19779n = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f19781p = false;
        this.f19785t = 0;
        this.f19786u = false;
        this.f19787v = false;
        this.f19780o = TextUtils.TruncateAt.END;
        this.f19782q = Float.NaN;
        this.f19783r = Float.NaN;
        this.f19784s = 0.0f;
        this.f19788w = EnumC6731v.VISIBLE;
        this.f19789x = null;
        this.f19790y = null;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4807F
    /* JADX INFO: renamed from: b */
    public int mo20993b(float f10, float f11) {
        int i10;
        int i11;
        CharSequence text = getText();
        int id = getId();
        int i12 = (int) f10;
        int i13 = (int) f11;
        Layout layout = getLayout();
        if (layout != null) {
            int lineForVertical = layout.getLineForVertical(i13);
            int lineLeft = (int) layout.getLineLeft(lineForVertical);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if ((text instanceof Spanned) && i12 >= lineLeft && i12 <= lineRight) {
                Spanned spanned = (Spanned) text;
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i12);
                    int i14 = 0;
                    if (this.f19790y != null) {
                        C8455i[] c8455iArr = (C8455i[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, C8455i.class);
                        if (c8455iArr != null) {
                            int length = text.length();
                            while (i14 < c8455iArr.length) {
                                int spanStart = spanned.getSpanStart(c8455iArr[i14]);
                                int spanEnd = spanned.getSpanEnd(c8455iArr[i14]);
                                if (spanEnd >= offsetForHorizontal && (i11 = spanEnd - spanStart) <= length) {
                                    id = this.f19790y.getReactTags()[c8455iArr[i14].m36615a()];
                                    length = i11;
                                }
                                i14++;
                            }
                            return id;
                        }
                    } else {
                        C8460n[] c8460nArr = (C8460n[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, C8460n.class);
                        if (c8460nArr != null) {
                            int length2 = text.length();
                            while (i14 < c8460nArr.length) {
                                int spanStart2 = spanned.getSpanStart(c8460nArr[i14]);
                                int spanEnd2 = spanned.getSpanEnd(c8460nArr[i14]);
                                if (spanEnd2 >= offsetForHorizontal && (i10 = spanEnd2 - spanStart2) <= length2) {
                                    id = c8460nArr[i14].m36616a();
                                    length2 = i10;
                                }
                                i14++;
                            }
                            return id;
                        }
                    }
                } catch (ArrayIndexOutOfBoundsException e10) {
                    AbstractC1026a.m3959j("ReactNative", "Crash in HorizontalMeasurementProvider: " + e10.getMessage());
                }
            }
        }
        return id;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (AbstractC1618W.m6071K(this)) {
            C1622a c1622aM6105j = AbstractC1618W.m6105j(this);
            if (c1622aM6105j instanceof AbstractC2236a) {
                return ((AbstractC2236a) c1622aM6105j).m8616v(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C1622a c1622aM6105j = AbstractC1618W.m6105j(this);
        return (c1622aM6105j != null && getMovementMethod() == null && (c1622aM6105j instanceof C4961g) && ((C4961g) c1622aM6105j).m8617w(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public PreparedLayout getPreparedLayout() {
        return this.f19790y;
    }

    public Spannable getSpanned() {
        return this.f19789x;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f19786u) {
            setTextIsSelectable(false);
        } else {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        C1037c c1037c = new C1037c("ReactTextView.onDraw");
        try {
            Spannable spanned = getSpanned();
            if (this.f19781p && spanned != null && this.f19787v) {
                this.f19787v = false;
                float width = getWidth();
                EnumC5097n enumC5097n = EnumC5097n.EXACTLY;
                C4969o.m21794b(spanned, width, enumC5097n, getHeight(), enumC5097n, this.f19783r, this.f19779n, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, getJustificationMode(), getPaint());
                setText(spanned);
            }
            if (this.f19788w != EnumC6731v.VISIBLE) {
                C4834a.m21080a(this, canvas);
            }
            super.onDraw(canvas);
            c1037c.close();
        } catch (Throwable th) {
            try {
                c1037c.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        C1622a c1622aM6105j = AbstractC1618W.m6105j(this);
        if (c1622aM6105j != null && (c1622aM6105j instanceof C4961g) && getMovementMethod() == null) {
            ((C4961g) c1622aM6105j).m8605I(z10, i10, rect);
        }
    }

    @Override // androidx.appcompat.widget.C3385C, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        C1037c c1037c = new C1037c("ReactTextView.onMeasure");
        try {
            super.onMeasure(i10, i11);
            c1037c.close();
        } catch (Throwable th) {
            try {
                c1037c.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void setAdjustFontSizeToFit(boolean z10) {
        this.f19781p = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        m21683w(f10, EnumC6718i.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C4834a.m21100v(this, str == null ? null : EnumC6720k.m29495b(str));
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i10) {
        super.setBreakStrategy(i10);
        this.f19787v = true;
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt truncateAt) {
        this.f19780o = truncateAt;
    }

    public void setFontSize(float f10) {
        this.f19782q = (float) (this.f19781p ? Math.ceil(C4878z.m21283k(f10)) : Math.ceil(C4878z.m21281i(f10)));
        m21680t();
    }

    void setGravityHorizontal(int i10) {
        if (i10 == 0) {
            i10 = 8388611;
        }
        setGravity(i10 | (getGravity() & (-8388616)));
    }

    void setGravityVertical(int i10) {
        if (i10 == 0) {
            i10 = 48;
        }
        setGravity(i10 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i10) {
        super.setHyphenationFrequency(i10);
        this.f19787v = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z10) {
        super.setIncludeFontPadding(z10);
        this.f19787v = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        this.f19784s = C4878z.m21281i(f10) / this.f19782q;
        m21680t();
    }

    public void setLinkifyMask(int i10) {
        this.f19785t = i10;
    }

    public void setMinimumFontSize(float f10) {
        this.f19783r = f10;
        this.f19787v = true;
    }

    public void setNumberOfLines(int i10) {
        if (i10 == 0) {
            i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        this.f19779n = i10;
        setMaxLines(i10);
        this.f19787v = true;
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f19788w = EnumC6731v.VISIBLE;
        } else {
            EnumC6731v enumC6731vM29539b = EnumC6731v.m29539b(str);
            if (enumC6731vM29539b == null) {
                enumC6731vM29539b = EnumC6731v.VISIBLE;
            }
            this.f19788w = enumC6731vM29539b;
        }
        invalidate();
    }

    void setPreparedLayout(PreparedLayout preparedLayout) {
        this.f19790y = preparedLayout;
    }

    public void setSpanned(Spannable spannable) {
        this.f19789x = spannable;
        this.f19787v = true;
    }

    public void setText(C4959e c4959e) {
        C1037c c1037c = new C1037c("ReactTextView.setText(ReactTextUpdate)");
        try {
            if (getLayoutParams() == null) {
                setLayoutParams(f19778z);
            }
            Spanned spannedM21676c = c4959e.m21676c();
            if (this.f19785t > 0) {
                if (!(spannedM21676c instanceof Spannable)) {
                    spannedM21676c = new SpannableString(spannedM21676c);
                }
                Linkify.addLinks((Spannable) spannedM21676c, this.f19785t);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spannedM21676c);
            int iM21677d = c4959e.m21677d();
            if (iM21677d != getGravityHorizontal()) {
                setGravityHorizontal(iM21677d);
            }
            if (getBreakStrategy() != c4959e.m21678e()) {
                setBreakStrategy(c4959e.m21678e());
            }
            if (getJustificationMode() != c4959e.m21675b()) {
                setJustificationMode(c4959e.m21675b());
            }
            requestLayout();
            c1037c.close();
        } catch (Throwable th) {
            try {
                c1037c.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z10) {
        this.f19786u = z10;
        super.setTextIsSelectable(z10);
    }

    /* JADX INFO: renamed from: v */
    void m21682v() {
        m21681u();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        C4834a.m21092n(this);
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        setJustificationMode(0);
        setLayoutParams(f19778z);
        super.setText((CharSequence) null);
        m21680t();
        setGravity(8388659);
        setNumberOfLines(this.f19779n);
        setAdjustFontSizeToFit(this.f19781p);
        setLinkifyMask(this.f19785t);
        setTextIsSelectable(this.f19786u);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.f19780o);
        setEnabled(true);
        setFocusable(16);
        setHyphenationFrequency(0);
        m21684x();
    }

    /* JADX INFO: renamed from: w */
    public void m21683w(float f10, int i10) {
        C4834a.m21099u(this, EnumC6718i.values()[i10], Float.isNaN(f10) ? null : new C4874v(C4878z.m21279g(f10), EnumC4875w.POINT));
    }

    /* JADX INFO: renamed from: x */
    public void m21684x() {
        setEllipsize((this.f19779n == Integer.MAX_VALUE || this.f19781p) ? null : this.f19780o);
    }

    @Override // androidx.appcompat.widget.C3385C, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
