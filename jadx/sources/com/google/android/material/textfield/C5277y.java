package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import p173O4.AbstractC1788d;
import p173O4.AbstractC1792h;

/* JADX INFO: renamed from: com.google.android.material.textfield.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5277y extends AbstractC5271s {

    /* JADX INFO: renamed from: e */
    private int f21357e;

    /* JADX INFO: renamed from: f */
    private EditText f21358f;

    /* JADX INFO: renamed from: g */
    private final View.OnClickListener f21359g;

    C5277y(C5270r c5270r, int i10) {
        super(c5270r);
        this.f21357e = AbstractC1788d.f5994a;
        this.f21359g = new View.OnClickListener() { // from class: com.google.android.material.textfield.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5277y.m23670v(this.f21356a, view);
            }
        };
        if (i10 != 0) {
            this.f21357e = i10;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m23670v(C5277y c5277y, View view) {
        EditText editText = c5277y.f21358f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (c5277y.m23671w()) {
            c5277y.f21358f.setTransformationMethod(null);
        } else {
            c5277y.f21358f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c5277y.f21358f.setSelection(selectionEnd);
        }
        c5277y.m23598r();
    }

    /* JADX INFO: renamed from: w */
    private boolean m23671w() {
        EditText editText = this.f21358f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m23672x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: b */
    void mo23597b(CharSequence charSequence, int i10, int i11, int i12) {
        m23598r();
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: c */
    int mo23473c() {
        return AbstractC1792h.f6087x;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: d */
    int mo23474d() {
        return this.f21357e;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo23476f() {
        return this.f21359g;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: l */
    boolean mo23511l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: m */
    boolean mo23512m() {
        return !m23671w();
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: n */
    void mo23478n(EditText editText) {
        this.f21358f = editText;
        m23598r();
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: s */
    void mo23480s() {
        if (m23672x(this.f21358f)) {
            this.f21358f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: u */
    void mo23481u() {
        EditText editText = this.f21358f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
