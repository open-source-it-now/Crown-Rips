package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.core.widget.AbstractC3576i;
import p376f.AbstractC6390a;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3426d extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d */
    private static final int[] f12680d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a */
    private final C3428e f12681a;

    /* JADX INFO: renamed from: b */
    private final C3384B f12682b;

    /* JADX INFO: renamed from: c */
    private final C3439m f12683c;

    public C3426d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24280m);
    }

    /* JADX INFO: renamed from: a */
    void m13710a(C3439m c3439m) {
        KeyListener keyListener = getKeyListener();
        if (c3439m.m13780b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM13779a = c3439m.m13779a(keyListener);
            if (keyListenerM13779a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM13779a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            c3428e.m13726b();
        }
        C3384B c3384b = this.f12682b;
        if (c3384b != null) {
            c3384b.m13326b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3576i.m14785n(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f12682b.m13333j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f12682b.m13334k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f12683c.m13782d(AbstractC3441o.m13790a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            c3428e.m13731g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12682b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12682b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3576i.m14786o(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f12683c.m13783e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f12683c.m13779a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12681a;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f12682b.m13346w(colorStateList);
        this.f12682b.m13326b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f12682b.m13347x(mode);
        this.f12682b.m13326b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C3384B c3384b = this.f12682b;
        if (c3384b != null) {
            c3384b.m13340q(context, i10);
        }
    }

    public C3426d(Context context, AttributeSet attributeSet, int i10) {
        super(C3416W.m13657b(context), attributeSet, i10);
        AbstractC3414V.m13649a(this, getContext());
        C3419Z c3419zM13661v = C3419Z.m13661v(getContext(), attributeSet, f12680d, i10, 0);
        if (c3419zM13661v.m13680s(0)) {
            setDropDownBackgroundDrawable(c3419zM13661v.m13668g(0));
        }
        c3419zM13661v.m13682x();
        C3428e c3428e = new C3428e(this);
        this.f12681a = c3428e;
        c3428e.m13729e(attributeSet, i10);
        C3384B c3384b = new C3384B(this);
        this.f12682b = c3384b;
        c3384b.m13336m(attributeSet, i10);
        c3384b.m13326b();
        C3439m c3439m = new C3439m(this);
        this.f12683c = c3439m;
        c3439m.m13781c(attributeSet, i10);
        m13710a(c3439m);
    }
}
