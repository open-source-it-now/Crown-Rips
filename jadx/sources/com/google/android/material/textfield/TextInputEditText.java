package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.C3438l;
import com.google.android.material.internal.AbstractC5219e;
import com.google.android.material.internal.AbstractC5225k;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p376f.AbstractC6390a;
import p432j5.AbstractC7759a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class TextInputEditText extends C3438l {

    /* JADX INFO: renamed from: i */
    private final Rect f21145i;

    /* JADX INFO: renamed from: n */
    private boolean f21146n;

    public TextInputEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24255A);
    }

    /* JADX INFO: renamed from: e */
    private boolean m23376e(TextInputLayout textInputLayout) {
        return textInputLayout != null && this.f21146n;
    }

    private CharSequence getHintFromLayout() {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null) {
            return textInputLayout.getHint();
        }
        return null;
    }

    private TextInputLayout getTextInputLayout() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m23376e(textInputLayout) || rect == null) {
            return;
        }
        textInputLayout.getFocusedRect(this.f21145i);
        rect.bottom = this.f21145i.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m23376e(textInputLayout)) {
            return super.getGlobalVisibleRect(rect, point);
        }
        boolean globalVisibleRect = textInputLayout.getGlobalVisibleRect(rect, point);
        if (globalVisibleRect && point != null) {
            point.offset(-getScrollX(), -getScrollY());
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout = getTextInputLayout();
        return (textInputLayout == null || !textInputLayout.m23447T()) ? super.getHint() : textInputLayout.getHint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && textInputLayout.m23447T() && super.getHint() == null && AbstractC5219e.m23231b()) {
            setHint("");
        }
    }

    @Override // androidx.appcompat.widget.C3438l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            editorInfo.hintText = getHintFromLayout();
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        getTextInputLayout();
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rect) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m23376e(textInputLayout) || rect == null) {
            return super.requestRectangleOnScreen(rect);
        }
        this.f21145i.set(rect.left, rect.top, rect.right, rect.bottom + (textInputLayout.getHeight() - getHeight()));
        return super.requestRectangleOnScreen(this.f21145i);
    }

    public void setTextInputLayoutFocusedRectEnabled(boolean z10) {
        this.f21146n = z10;
    }

    public TextInputEditText(Context context, AttributeSet attributeSet, int i10) {
        super(AbstractC7759a.m33791d(context, attributeSet, i10, 0), attributeSet, i10);
        this.f21145i = new Rect();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context, attributeSet, AbstractC1794j.f6293d4, i10, AbstractC1793i.f6091c, new int[0]);
        setTextInputLayoutFocusedRectEnabled(typedArrayM23263i.getBoolean(AbstractC1794j.f6300e4, false));
        typedArrayM23263i.recycle();
    }
}
