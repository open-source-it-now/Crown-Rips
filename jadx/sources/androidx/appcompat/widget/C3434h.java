package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.core.widget.AbstractC3576i;
import p376f.AbstractC6390a;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3434h extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    private final C3435i f12722a;

    /* JADX INFO: renamed from: b */
    private final C3428e f12723b;

    /* JADX INFO: renamed from: c */
    private final C3384B f12724c;

    /* JADX INFO: renamed from: d */
    private C3440n f12725d;

    public C3434h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24283p);
    }

    private C3440n getEmojiTextViewHelper() {
        if (this.f12725d == null) {
            this.f12725d = new C3440n(this);
        }
        return this.f12725d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3384B c3384b = this.f12724c;
        if (c3384b != null) {
            c3384b.m13326b();
        }
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            c3428e.m13726b();
        }
        C3435i c3435i = this.f12722a;
        if (c3435i != null) {
            c3435i.m13743a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3576i.m14785n(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C3435i c3435i = this.f12722a;
        if (c3435i != null) {
            return c3435i.m13744b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C3435i c3435i = this.f12722a;
        if (c3435i != null) {
            return c3435i.m13745c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f12724c.m13333j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f12724c.m13334k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AbstractC3441o.m13790a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m13787d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            c3428e.m13731g(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C3435i c3435i = this.f12722a;
        if (c3435i != null) {
            c3435i.m13747e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12724c;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12724c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12723b;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C3435i c3435i = this.f12722a;
        if (c3435i != null) {
            c3435i.m13748f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C3435i c3435i = this.f12722a;
        if (c3435i != null) {
            c3435i.m13749g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f12724c.m13346w(colorStateList);
        this.f12724c.m13326b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f12724c.m13347x(mode);
        this.f12724c.m13326b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C3384B c3384b = this.f12724c;
        if (c3384b != null) {
            c3384b.m13340q(context, i10);
        }
    }

    public C3434h(Context context, AttributeSet attributeSet, int i10) {
        super(C3416W.m13657b(context), attributeSet, i10);
        AbstractC3414V.m13649a(this, getContext());
        C3384B c3384b = new C3384B(this);
        this.f12724c = c3384b;
        c3384b.m13336m(attributeSet, i10);
        c3384b.m13326b();
        C3428e c3428e = new C3428e(this);
        this.f12723b = c3428e;
        c3428e.m13729e(attributeSet, i10);
        C3435i c3435i = new C3435i(this);
        this.f12722a = c3435i;
        c3435i.m13746d(attributeSet, i10);
        getEmojiTextViewHelper().m13786c(attributeSet, i10);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(AbstractC6628a.m29023b(getContext(), i10));
    }
}
