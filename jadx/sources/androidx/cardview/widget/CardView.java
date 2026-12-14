package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p503p.AbstractC8568a;
import p503p.AbstractC8569b;
import p503p.AbstractC8570c;
import p503p.AbstractC8571d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private static final int[] f12970n = {R.attr.colorBackground};

    /* JADX INFO: renamed from: o */
    private static final InterfaceC3484c f12971o;

    /* JADX INFO: renamed from: a */
    private boolean f12972a;

    /* JADX INFO: renamed from: b */
    private boolean f12973b;

    /* JADX INFO: renamed from: c */
    int f12974c;

    /* JADX INFO: renamed from: d */
    int f12975d;

    /* JADX INFO: renamed from: e */
    final Rect f12976e;

    /* JADX INFO: renamed from: f */
    final Rect f12977f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC3483b f12978i;

    /* JADX INFO: renamed from: androidx.cardview.widget.CardView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3481a implements InterfaceC3483b {

        /* JADX INFO: renamed from: a */
        private Drawable f12979a;

        C3481a() {
        }

        @Override // androidx.cardview.widget.InterfaceC3483b
        /* JADX INFO: renamed from: a */
        public void mo14086a(Drawable drawable) {
            this.f12979a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.InterfaceC3483b
        /* JADX INFO: renamed from: b */
        public boolean mo14087b() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.InterfaceC3483b
        /* JADX INFO: renamed from: c */
        public boolean mo14088c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.InterfaceC3483b
        /* JADX INFO: renamed from: d */
        public Drawable mo14089d() {
            return this.f12979a;
        }

        @Override // androidx.cardview.widget.InterfaceC3483b
        /* JADX INFO: renamed from: e */
        public View mo14090e() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.InterfaceC3483b
        /* JADX INFO: renamed from: f */
        public void mo14091f(int i10, int i11, int i12, int i13) {
            CardView.this.f12977f.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.f12976e;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }
    }

    static {
        C3482a c3482a = new C3482a();
        f12971o = c3482a;
        c3482a.mo14101i();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC8568a.f32328a);
    }

    public ColorStateList getCardBackgroundColor() {
        return f12971o.mo14100h(this.f12978i);
    }

    public float getCardElevation() {
        return f12971o.mo14095c(this.f12978i);
    }

    public int getContentPaddingBottom() {
        return this.f12976e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f12976e.left;
    }

    public int getContentPaddingRight() {
        return this.f12976e.right;
    }

    public int getContentPaddingTop() {
        return this.f12976e.top;
    }

    public float getMaxCardElevation() {
        return f12971o.mo14099g(this.f12978i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f12973b;
    }

    public float getRadius() {
        return f12971o.mo14096d(this.f12978i);
    }

    public boolean getUseCompatPadding() {
        return this.f12972a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        InterfaceC3484c interfaceC3484c = f12971o;
        if (interfaceC3484c instanceof C3482a) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC3484c.mo14103k(this.f12978i)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC3484c.mo14102j(this.f12978i)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        f12971o.mo14105m(this.f12978i, ColorStateList.valueOf(i10));
    }

    public void setCardElevation(float f10) {
        f12971o.mo14098f(this.f12978i, f10);
    }

    public void setMaxCardElevation(float f10) {
        f12971o.mo14106n(this.f12978i, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f12975d = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f12974c = i10;
        super.setMinimumWidth(i10);
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f12973b) {
            this.f12973b = z10;
            f12971o.mo14104l(this.f12978i);
        }
    }

    public void setRadius(float f10) {
        f12971o.mo14094b(this.f12978i, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f12972a != z10) {
            this.f12972a = z10;
            f12971o.mo14097e(this.f12978i);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f12976e = rect;
        this.f12977f = new Rect();
        C3481a c3481a = new C3481a();
        this.f12978i = c3481a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8571d.f32332a, i10, AbstractC8570c.f32331a);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC8571d.f32335d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(AbstractC8571d.f32335d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f12970n);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(AbstractC8569b.f32330b) : getResources().getColor(AbstractC8569b.f32329a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC8571d.f32336e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(AbstractC8571d.f32337f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(AbstractC8571d.f32338g, 0.0f);
        this.f12972a = typedArrayObtainStyledAttributes.getBoolean(AbstractC8571d.f32340i, false);
        this.f12973b = typedArrayObtainStyledAttributes.getBoolean(AbstractC8571d.f32339h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32341j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32343l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32345n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32344m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32342k, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f12974c = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32333b, 0);
        this.f12975d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8571d.f32334c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f12971o.mo14093a(c3481a, context, colorStateList, dimension, dimension2, f10);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f12971o.mo14105m(this.f12978i, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }
}
