package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p363e0.C6090a;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3439m {

    /* JADX INFO: renamed from: a */
    private final EditText f12754a;

    /* JADX INFO: renamed from: b */
    private final C6090a f12755b;

    C3439m(EditText editText) {
        this.f12754a = editText;
        this.f12755b = new C6090a(editText, false);
    }

    /* JADX INFO: renamed from: a */
    KeyListener m13779a(KeyListener keyListener) {
        return m13780b(keyListener) ? this.f12755b.m25823a(keyListener) : keyListener;
    }

    /* JADX INFO: renamed from: b */
    boolean m13780b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* JADX INFO: renamed from: c */
    void m13781c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f12754a.getContext().obtainStyledAttributes(attributeSet, AbstractC6399j.f24561g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24631u0) ? typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24631u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m13783e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    InputConnection m13782d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f12755b.m25824b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: e */
    void m13783e(boolean z10) {
        this.f12755b.m25825c(z10);
    }
}
