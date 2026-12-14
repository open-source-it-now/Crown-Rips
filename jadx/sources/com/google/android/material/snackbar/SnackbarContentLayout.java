package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p185P4.AbstractC1910a;
import p332b5.AbstractC3992d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private TextView f21135a;

    /* JADX INFO: renamed from: b */
    private Button f21136b;

    /* JADX INFO: renamed from: c */
    private final TimeInterpolator f21137c;

    /* JADX INFO: renamed from: d */
    private int f21138d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21137c = AbstractC3992d.m18205g(context, AbstractC1785a.f5897A, AbstractC1910a.f6818b);
    }

    /* JADX INFO: renamed from: a */
    private static void m23367a(View view, int i10, int i11) {
        if (view.isPaddingRelative()) {
            view.setPaddingRelative(view.getPaddingStart(), i10, view.getPaddingEnd(), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m23368b(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f21135a.getPaddingTop() == i11 && this.f21135a.getPaddingBottom() == i12) {
            return z10;
        }
        m23367a(this.f21135a, i11, i12);
        return true;
    }

    public Button getActionView() {
        return this.f21136b;
    }

    public TextView getMessageView() {
        return this.f21135a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f21135a = (TextView) findViewById(AbstractC1789e.f6009G);
        this.f21136b = (Button) findViewById(AbstractC1789e.f6008F);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC1787c.f5971d);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC1787c.f5970c);
        Layout layout = this.f21135a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f21138d <= 0 || this.f21136b.getMeasuredWidth() <= this.f21138d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m23368b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m23368b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f21138d = i10;
    }
}
