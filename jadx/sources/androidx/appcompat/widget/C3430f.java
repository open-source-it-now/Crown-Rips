package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.widget.AbstractC3576i;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: androidx.appcompat.widget.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3430f extends Button {

    /* JADX INFO: renamed from: a */
    private final C3428e f12712a;

    /* JADX INFO: renamed from: b */
    private final C3384B f12713b;

    /* JADX INFO: renamed from: c */
    private C3440n f12714c;

    public C3430f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24281n);
    }

    private C3440n getEmojiTextViewHelper() {
        if (this.f12714c == null) {
            this.f12714c = new C3440n(this);
        }
        return this.f12714c;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            c3428e.m13726b();
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13326b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC3433g0.f12721a) {
            return super.getAutoSizeMaxTextSize();
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            return c3384b.m13328e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC3433g0.f12721a) {
            return super.getAutoSizeMinTextSize();
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            return c3384b.m13329f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC3433g0.f12721a) {
            return super.getAutoSizeStepGranularity();
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            return c3384b.m13330g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC3433g0.f12721a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C3384B c3384b = this.f12713b;
        return c3384b != null ? c3384b.m13331h() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (AbstractC3433g0.f12721a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            return c3384b.m13332i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3576i.m14785n(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f12713b.m13333j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f12713b.m13334k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13338o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C3384B c3384b = this.f12713b;
        if (c3384b == null || AbstractC3433g0.f12721a || !c3384b.m13335l()) {
            return;
        }
        this.f12713b.m13327c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m13787d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (AbstractC3433g0.f12721a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13343t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (AbstractC3433g0.f12721a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13344u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (AbstractC3433g0.f12721a) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13345v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            c3428e.m13731g(i10);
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

    public void setSupportAllCaps(boolean z10) {
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13342s(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12712a;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f12713b.m13346w(colorStateList);
        this.f12713b.m13326b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f12713b.m13347x(mode);
        this.f12713b.m13326b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13340q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (AbstractC3433g0.f12721a) {
            super.setTextSize(i10, f10);
            return;
        }
        C3384B c3384b = this.f12713b;
        if (c3384b != null) {
            c3384b.m13325A(i10, f10);
        }
    }

    public C3430f(Context context, AttributeSet attributeSet, int i10) {
        super(C3416W.m13657b(context), attributeSet, i10);
        AbstractC3414V.m13649a(this, getContext());
        C3428e c3428e = new C3428e(this);
        this.f12712a = c3428e;
        c3428e.m13729e(attributeSet, i10);
        C3384B c3384b = new C3384B(this);
        this.f12713b = c3384b;
        c3384b.m13336m(attributeSet, i10);
        c3384b.m13326b();
        getEmojiTextViewHelper().m13786c(attributeSet, i10);
    }
}
