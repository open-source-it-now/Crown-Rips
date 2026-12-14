package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.AbstractC5224j;
import com.google.android.material.internal.AbstractC5228n;
import com.google.android.material.textfield.TextInputLayout;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a */
    private final Chip f21370a;

    /* JADX INFO: renamed from: b */
    private final TextInputLayout f21371b;

    /* JADX INFO: renamed from: c */
    private final EditText f21372c;

    /* JADX INFO: renamed from: d */
    private TextWatcher f21373d;

    /* JADX INFO: renamed from: e */
    private TextView f21374e;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5280b extends AbstractC5224j {
        private C5280b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f21370a.setText(ChipTextInputComboView.this.m23704c("00"));
                return;
            }
            String strM23704c = ChipTextInputComboView.this.m23704c(editable);
            Chip chip = ChipTextInputComboView.this.f21370a;
            if (TextUtils.isEmpty(strM23704c)) {
                strM23704c = ChipTextInputComboView.this.m23704c("00");
            }
            chip.setText(strM23704c);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public String m23704c(CharSequence charSequence) {
        return C5294e.m23747a(getResources(), charSequence);
    }

    /* JADX INFO: renamed from: d */
    private void m23705d() {
        this.f21372c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f21370a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m23705d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f21370a.setChecked(z10);
        this.f21372c.setVisibility(z10 ? 0 : 4);
        this.f21370a.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            AbstractC5228n.m23280j(this.f21372c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f21370a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f21370a.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f21370a.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(AbstractC1791g.f6052g, (ViewGroup) this, false);
        this.f21370a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(AbstractC1791g.f6053h, (ViewGroup) this, false);
        this.f21371b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f21372c = editText;
        editText.setVisibility(4);
        C5280b c5280b = new C5280b();
        this.f21373d = c5280b;
        editText.addTextChangedListener(c5280b);
        m23705d();
        addView(chip);
        addView(textInputLayout);
        this.f21374e = (TextView) findViewById(AbstractC1789e.f6032n);
        editText.setId(View.generateViewId());
        this.f21374e.setLabelFor(editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
