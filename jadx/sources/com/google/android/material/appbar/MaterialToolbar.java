package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.drawable.AbstractC5211a;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.AbstractC5226l;
import p036D.AbstractC0428a;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p376f.AbstractC6390a;
import p395g5.AbstractC6672i;
import p395g5.C6671h;
import p432j5.AbstractC7759a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: h0 */
    private static final int f20362h0 = AbstractC1793i.f6104p;

    /* JADX INFO: renamed from: i0 */
    private static final ImageView.ScaleType[] f20363i0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: c0 */
    private Integer f20364c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f20365d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f20366e0;

    /* JADX INFO: renamed from: f0 */
    private ImageView.ScaleType f20367f0;

    /* JADX INFO: renamed from: g0 */
    private Boolean f20368g0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24267M);
    }

    /* JADX INFO: renamed from: R */
    private Pair m22397R(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: S */
    private void m22398S(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : AbstractC5211a.m23121f(background);
        if (colorStateListValueOf != null) {
            C6671h c6671h = new C6671h();
            c6671h.m29250a0(colorStateListValueOf);
            c6671h.m29243P(context);
            c6671h.m29249Z(getElevation());
            setBackground(c6671h);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m22399T(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    /* JADX INFO: renamed from: U */
    private void m22400U() {
        if (this.f20365d0 || this.f20366e0) {
            TextView textViewM23269e = AbstractC5226l.m23269e(this);
            TextView textViewM23267c = AbstractC5226l.m23267c(this);
            if (textViewM23269e == null && textViewM23267c == null) {
                return;
            }
            Pair pairM22397R = m22397R(textViewM23269e, textViewM23267c);
            if (this.f20365d0 && textViewM23269e != null) {
                m22399T(textViewM23269e, pairM22397R);
            }
            if (!this.f20366e0 || textViewM23267c == null) {
                return;
            }
            m22399T(textViewM23267c, pairM22397R);
        }
    }

    /* JADX INFO: renamed from: V */
    private Drawable m22401V(Drawable drawable) {
        if (drawable == null || this.f20364c0 == null) {
            return drawable;
        }
        Drawable drawableM1628r = AbstractC0428a.m1628r(drawable.mutate());
        drawableM1628r.setTint(this.f20364c0.intValue());
        return drawableM1628r;
    }

    /* JADX INFO: renamed from: W */
    private void m22402W() {
        ImageView imageViewM23266b = AbstractC5226l.m23266b(this);
        if (imageViewM23266b != null) {
            Boolean bool = this.f20368g0;
            if (bool != null) {
                imageViewM23266b.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f20367f0;
            if (scaleType != null) {
                imageViewM23266b.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f20367f0;
    }

    public Integer getNavigationIconTint() {
        return this.f20364c0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC6672i.m29274e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m22400U();
        m22402W();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        AbstractC6672i.m29273d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f20368g0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f20368g0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f20367f0 != scaleType) {
            this.f20367f0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m22401V(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f20364c0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f20366e0 != z10) {
            this.f20366e0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f20365d0 != z10) {
            this.f20365d0 = z10;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f20362h0;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6278b3, i10, i11, new int[0]);
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6299e3)) {
            setNavigationIconTint(typedArrayM23263i.getColor(AbstractC1794j.f6299e3, -1));
        }
        this.f20365d0 = typedArrayM23263i.getBoolean(AbstractC1794j.f6313g3, false);
        this.f20366e0 = typedArrayM23263i.getBoolean(AbstractC1794j.f6306f3, false);
        int i12 = typedArrayM23263i.getInt(AbstractC1794j.f6292d3, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f20363i0;
            if (i12 < scaleTypeArr.length) {
                this.f20367f0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6285c3)) {
            this.f20368g0 = Boolean.valueOf(typedArrayM23263i.getBoolean(AbstractC1794j.f6285c3, false));
        }
        typedArrayM23263i.recycle();
        m22398S(context2);
    }
}
