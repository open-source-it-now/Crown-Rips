package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.AbstractC3267b;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.widget.AbstractC3576i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p024C.AbstractC0234m;
import p132L.AbstractC1278b;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3385C extends TextView {

    /* JADX INFO: renamed from: a */
    private final C3428e f12356a;

    /* JADX INFO: renamed from: b */
    private final C3384B f12357b;

    /* JADX INFO: renamed from: c */
    private final C3370A f12358c;

    /* JADX INFO: renamed from: d */
    private C3440n f12359d;

    /* JADX INFO: renamed from: e */
    private boolean f12360e;

    /* JADX INFO: renamed from: f */
    private a f12361f;

    /* JADX INFO: renamed from: i */
    private Future f12362i;

    /* JADX INFO: renamed from: androidx.appcompat.widget.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface a {
        /* JADX INFO: renamed from: a */
        void mo13371a(int[] iArr, int i10);

        /* JADX INFO: renamed from: b */
        int[] mo13372b();

        /* JADX INFO: renamed from: c */
        TextClassifier mo13373c();

        /* JADX INFO: renamed from: d */
        int mo13374d();

        /* JADX INFO: renamed from: e */
        void mo13375e(TextClassifier textClassifier);

        /* JADX INFO: renamed from: f */
        void mo13376f(int i10);

        /* JADX INFO: renamed from: g */
        void mo13377g(int i10, int i11, int i12, int i13);

        /* JADX INFO: renamed from: h */
        int mo13378h();

        /* JADX INFO: renamed from: i */
        int mo13379i();

        /* JADX INFO: renamed from: j */
        void mo13380j(int i10);

        /* JADX INFO: renamed from: k */
        int mo13381k();

        /* JADX INFO: renamed from: l */
        void mo13382l(int i10);

        /* JADX INFO: renamed from: m */
        void mo13383m(int i10, float f10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.C$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: f */
        public void mo13376f(int i10) {
            C3385C.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: j */
        public void mo13380j(int i10) {
            C3385C.super.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.C$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends c {
        d() {
            super();
        }

        @Override // androidx.appcompat.widget.C3385C.b, androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: m */
        public void mo13383m(int i10, float f10) {
            C3385C.super.setLineHeight(i10, f10);
        }
    }

    public C3385C(Context context) {
        this(context, null);
    }

    private C3440n getEmojiTextViewHelper() {
        if (this.f12359d == null) {
            this.f12359d = new C3440n(this);
        }
        return this.f12359d;
    }

    /* JADX INFO: renamed from: s */
    private void m13370s() {
        Future future = this.f12362i;
        if (future != null) {
            try {
                this.f12362i = null;
                AbstractC3267b.m12643a(future.get());
                AbstractC3576i.m14782k(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            c3428e.m13726b();
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13326b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC3433g0.f12721a) {
            return getSuperCaller().mo13374d();
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            return c3384b.m13328e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC3433g0.f12721a) {
            return getSuperCaller().mo13379i();
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            return c3384b.m13329f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC3433g0.f12721a) {
            return getSuperCaller().mo13381k();
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            return c3384b.m13330g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC3433g0.f12721a) {
            return getSuperCaller().mo13372b();
        }
        C3384B c3384b = this.f12357b;
        return c3384b != null ? c3384b.m13331h() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (AbstractC3433g0.f12721a) {
            return getSuperCaller().mo13378h() == 1 ? 1 : 0;
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            return c3384b.m13332i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3576i.m14785n(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return AbstractC3576i.m14772a(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return AbstractC3576i.m14773b(this);
    }

    a getSuperCaller() {
        if (this.f12361f == null) {
            if (Build.VERSION.SDK_INT >= 34) {
                this.f12361f = new d();
            } else {
                this.f12361f = new c();
            }
        }
        return this.f12361f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f12357b.m13333j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f12357b.m13334k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m13370s();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().mo13373c();
    }

    public AbstractC1278b.a getTextMetricsParamsCompat() {
        return AbstractC3576i.m14775d(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f12357b.m13341r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AbstractC3441o.m13790a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13338o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        m13370s();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C3384B c3384b = this.f12357b;
        if (c3384b == null || AbstractC3433g0.f12721a || !c3384b.m13335l()) {
            return;
        }
        this.f12357b.m13327c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m13787d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (AbstractC3433g0.f12721a) {
            getSuperCaller().mo13377g(i10, i11, i12, i13);
            return;
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13343t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (AbstractC3433g0.f12721a) {
            getSuperCaller().mo13371a(iArr, i10);
            return;
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13344u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (AbstractC3433g0.f12721a) {
            getSuperCaller().mo13382l(i10);
            return;
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13345v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            c3428e.m13731g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3576i.m14786o(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m13788e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m13784a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        getSuperCaller().mo13380j(i10);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        getSuperCaller().mo13376f(i10);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        AbstractC3576i.m14780i(this, i10);
    }

    public void setPrecomputedText(AbstractC1278b abstractC1278b) {
        AbstractC3576i.m14782k(this, abstractC1278b);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12356a;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f12357b.m13346w(colorStateList);
        this.f12357b.m13326b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f12357b.m13347x(mode);
        this.f12357b.m13326b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13340q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().mo13375e(textClassifier);
    }

    public void setTextFuture(Future<AbstractC1278b> future) {
        this.f12362i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(AbstractC1278b.a aVar) {
        AbstractC3576i.m14784m(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (AbstractC3433g0.f12721a) {
            super.setTextSize(i10, f10);
            return;
        }
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13325A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.f12360e) {
            return;
        }
        Typeface typefaceM922a = (typeface == null || i10 <= 0) ? null : AbstractC0234m.m922a(getContext(), typeface, i10);
        this.f12360e = true;
        if (typefaceM922a != null) {
            typeface = typefaceM922a;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f12360e = false;
        }
    }

    public C3385C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo13383m(i10, f10);
        } else {
            AbstractC3576i.m14781j(this, i10, f10);
        }
    }

    public C3385C(Context context, AttributeSet attributeSet, int i10) {
        super(C3416W.m13657b(context), attributeSet, i10);
        this.f12360e = false;
        this.f12361f = null;
        AbstractC3414V.m13649a(this, getContext());
        C3428e c3428e = new C3428e(this);
        this.f12356a = c3428e;
        c3428e.m13729e(attributeSet, i10);
        C3384B c3384b = new C3384B(this);
        this.f12357b = c3384b;
        c3384b.m13336m(attributeSet, i10);
        c3384b.m13326b();
        this.f12358c = new C3370A(this);
        getEmojiTextViewHelper().m13786c(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? AbstractC6628a.m29023b(context, i10) : null, i11 != 0 ? AbstractC6628a.m29023b(context, i11) : null, i12 != 0 ? AbstractC6628a.m29023b(context, i12) : null, i13 != 0 ? AbstractC6628a.m29023b(context, i13) : null);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? AbstractC6628a.m29023b(context, i10) : null, i11 != 0 ? AbstractC6628a.m29023b(context, i11) : null, i12 != 0 ? AbstractC6628a.m29023b(context, i12) : null, i13 != 0 ? AbstractC6628a.m29023b(context, i13) : null);
        C3384B c3384b = this.f12357b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.C$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: a */
        public void mo13371a(int[] iArr, int i10) {
            C3385C.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: b */
        public int[] mo13372b() {
            return C3385C.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: c */
        public TextClassifier mo13373c() {
            return C3385C.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: d */
        public int mo13374d() {
            return C3385C.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: e */
        public void mo13375e(TextClassifier textClassifier) {
            C3385C.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: g */
        public void mo13377g(int i10, int i11, int i12, int i13) {
            C3385C.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: h */
        public int mo13378h() {
            return C3385C.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: i */
        public int mo13379i() {
            return C3385C.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: k */
        public int mo13381k() {
            return C3385C.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: l */
        public void mo13382l(int i10) {
            C3385C.super.setAutoSizeTextTypeWithDefaults(i10);
        }

        @Override // androidx.appcompat.widget.C3385C.a
        /* JADX INFO: renamed from: m */
        public void mo13383m(int i10, float f10) {
        }
    }
}
