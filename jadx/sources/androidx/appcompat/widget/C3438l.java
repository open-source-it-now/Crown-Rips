package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.widget.AbstractC3576i;
import androidx.core.widget.C3577j;
import p156N.AbstractC1618W;
import p156N.C1628d;
import p156N.InterfaceC1597H;
import p192Q.AbstractC2047a;
import p192Q.AbstractC2049c;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: androidx.appcompat.widget.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3438l extends EditText implements InterfaceC1597H {

    /* JADX INFO: renamed from: a */
    private final C3428e f12747a;

    /* JADX INFO: renamed from: b */
    private final C3384B f12748b;

    /* JADX INFO: renamed from: c */
    private final C3370A f12749c;

    /* JADX INFO: renamed from: d */
    private final C3577j f12750d;

    /* JADX INFO: renamed from: e */
    private final C3439m f12751e;

    /* JADX INFO: renamed from: f */
    private a f12752f;

    /* JADX INFO: renamed from: androidx.appcompat.widget.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a {
        a() {
        }

        /* JADX INFO: renamed from: a */
        public TextClassifier m13777a() {
            return C3438l.super.getTextClassifier();
        }

        /* JADX INFO: renamed from: b */
        public void m13778b(TextClassifier textClassifier) {
            C3438l.super.setTextClassifier(textClassifier);
        }
    }

    public C3438l(Context context) {
        this(context, null);
    }

    private a getSuperCaller() {
        if (this.f12752f == null) {
            this.f12752f = new a();
        }
        return this.f12752f;
    }

    @Override // p156N.InterfaceC1597H
    /* JADX INFO: renamed from: a */
    public C1628d mo6000a(C1628d c1628d) {
        return this.f12750d.mo5998a(this, c1628d);
    }

    /* JADX INFO: renamed from: d */
    void m13776d(C3439m c3439m) {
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
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            c3428e.m13726b();
        }
        C3384B c3384b = this.f12748b;
        if (c3384b != null) {
            c3384b.m13326b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3576i.m14785n(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f12748b.m13333j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f12748b.m13334k();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().m13777a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrM6137z;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f12748b.m13341r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM13790a = AbstractC3441o.m13790a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM13790a != null && Build.VERSION.SDK_INT <= 30 && (strArrM6137z = AbstractC1618W.m6137z(this)) != null) {
            AbstractC2047a.m7868c(editorInfo, strArrM6137z);
            inputConnectionM13790a = AbstractC2049c.m7877c(this, inputConnectionM13790a, editorInfo);
        }
        return this.f12751e.m13782d(inputConnectionM13790a, editorInfo);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (AbstractC3449w.m13812a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (AbstractC3449w.m13813b(this, i10)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            c3428e.m13731g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12748b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3384B c3384b = this.f12748b;
        if (c3384b != null) {
            c3384b.m13339p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3576i.m14786o(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f12751e.m13783e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f12751e.m13779a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12747a;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f12748b.m13346w(colorStateList);
        this.f12748b.m13326b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f12748b.m13347x(mode);
        this.f12748b.m13326b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C3384B c3384b = this.f12748b;
        if (c3384b != null) {
            c3384b.m13340q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().m13778b(textClassifier);
    }

    public C3438l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24255A);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }

    public C3438l(Context context, AttributeSet attributeSet, int i10) {
        super(C3416W.m13657b(context), attributeSet, i10);
        AbstractC3414V.m13649a(this, getContext());
        C3428e c3428e = new C3428e(this);
        this.f12747a = c3428e;
        c3428e.m13729e(attributeSet, i10);
        C3384B c3384b = new C3384B(this);
        this.f12748b = c3384b;
        c3384b.m13336m(attributeSet, i10);
        c3384b.m13326b();
        this.f12749c = new C3370A(this);
        this.f12750d = new C3577j();
        C3439m c3439m = new C3439m(this);
        this.f12751e = c3439m;
        c3439m.m13781c(attributeSet, i10);
        m13776d(c3439m);
    }
}
