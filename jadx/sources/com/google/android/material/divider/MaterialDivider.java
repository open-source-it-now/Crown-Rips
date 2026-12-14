package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.AbstractC5225k;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6011c;
import p395g5.C6671h;
import p432j5.AbstractC7759a;
import p627z.AbstractC9471b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: f */
    private static final int f20929f = AbstractC1793i.f6102n;

    /* JADX INFO: renamed from: a */
    private final C6671h f20930a;

    /* JADX INFO: renamed from: b */
    private int f20931b;

    /* JADX INFO: renamed from: c */
    private int f20932c;

    /* JADX INFO: renamed from: d */
    private int f20933d;

    /* JADX INFO: renamed from: e */
    private int f20934e;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5924p);
    }

    public int getDividerColor() {
        return this.f20932c;
    }

    public int getDividerInsetEnd() {
        return this.f20934e;
    }

    public int getDividerInsetStart() {
        return this.f20933d;
    }

    public int getDividerThickness() {
        return this.f20931b;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i10;
        super.onDraw(canvas);
        boolean z10 = getLayoutDirection() == 1;
        int i11 = z10 ? this.f20934e : this.f20933d;
        if (z10) {
            width = getWidth();
            i10 = this.f20933d;
        } else {
            width = getWidth();
            i10 = this.f20934e;
        }
        this.f20930a.setBounds(i11, 0, width - i10, getBottom() - getTop());
        this.f20930a.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.f20931b;
            if (i12 > 0 && measuredHeight != i12) {
                measuredHeight = i12;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i10) {
        if (this.f20932c != i10) {
            this.f20932c = i10;
            this.f20930a.m29250a0(ColorStateList.valueOf(i10));
            invalidate();
        }
    }

    public void setDividerColorResource(int i10) {
        setDividerColor(AbstractC9471b.m40255d(getContext(), i10));
    }

    public void setDividerInsetEnd(int i10) {
        this.f20934e = i10;
    }

    public void setDividerInsetEndResource(int i10) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerInsetStart(int i10) {
        this.f20933d = i10;
    }

    public void setDividerInsetStartResource(int i10) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerThickness(int i10) {
        if (this.f20931b != i10) {
            this.f20931b = i10;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i10) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i10));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f20929f;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.f20930a = new C6671h();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6115B2, i10, i11, new int[0]);
        this.f20931b = typedArrayM23263i.getDimensionPixelSize(AbstractC1794j.f6143F2, getResources().getDimensionPixelSize(AbstractC1787c.f5988u));
        this.f20933d = typedArrayM23263i.getDimensionPixelOffset(AbstractC1794j.f6136E2, 0);
        this.f20934e = typedArrayM23263i.getDimensionPixelOffset(AbstractC1794j.f6129D2, 0);
        setDividerColor(AbstractC6011c.m25551a(context2, typedArrayM23263i, AbstractC1794j.f6122C2).getDefaultColor());
        typedArrayM23263i.recycle();
    }
}
