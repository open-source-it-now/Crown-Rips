package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.AbstractC3395L;
import p173O4.AbstractC1794j;

/* JADX INFO: renamed from: com.google.android.material.internal.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5218d extends AbstractC3395L {

    /* JADX INFO: renamed from: A */
    boolean f21040A;

    /* JADX INFO: renamed from: v */
    private Drawable f21041v;

    /* JADX INFO: renamed from: w */
    private final Rect f21042w;

    /* JADX INFO: renamed from: x */
    private final Rect f21043x;

    /* JADX INFO: renamed from: y */
    private int f21044y;

    /* JADX INFO: renamed from: z */
    protected boolean f21045z;

    public AbstractC5218d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21042w = new Rect();
        this.f21043x = new Rect();
        this.f21044y = 119;
        this.f21045z = true;
        this.f21040A = false;
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context, attributeSet, AbstractC1794j.f6220S0, i10, 0, new int[0]);
        this.f21044y = typedArrayM23263i.getInt(AbstractC1794j.f6232U0, this.f21044y);
        Drawable drawable = typedArrayM23263i.getDrawable(AbstractC1794j.f6226T0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f21045z = typedArrayM23263i.getBoolean(AbstractC1794j.f6238V0, true);
        typedArrayM23263i.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f21041v;
        if (drawable != null) {
            if (this.f21040A) {
                this.f21040A = false;
                Rect rect = this.f21042w;
                Rect rect2 = this.f21043x;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f21045z) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f21044y, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f21041v;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f21041v;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f21041v.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f21041v;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f21044y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f21041v;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3395L, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f21040A = z10 | this.f21040A;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f21040A = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f21041v;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f21041v);
            }
            this.f21041v = drawable;
            this.f21040A = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f21044y == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f21044y != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f21044y = i10;
            if (i10 == 119 && this.f21041v != null) {
                this.f21041v.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21041v;
    }
}
