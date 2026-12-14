package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.AbstractC5228n;
import p036D.AbstractC0428a;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1794j;
import p185P4.AbstractC1910a;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6011c;
import p395g5.C6671h;
import p395g5.C6675l;
import p432j5.AbstractC7759a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a */
    private static final TimeInterpolator f21117a = AbstractC1910a.f6818b;

    /* JADX INFO: renamed from: b */
    private static final TimeInterpolator f21118b = AbstractC1910a.f6817a;

    /* JADX INFO: renamed from: c */
    private static final TimeInterpolator f21119c = AbstractC1910a.f6820d;

    /* JADX INFO: renamed from: e */
    private static final int[] f21121e = {AbstractC1785a.f5903G};

    /* JADX INFO: renamed from: f */
    private static final String f21122f = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    static final Handler f21120d = new Handler(Looper.getMainLooper(), new C5238a());

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k */
        private final C5239b f21123k = new C5239b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: F */
        public boolean mo22456F(View view) {
            return this.f21123k.m23363a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: k */
        public boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f21123k.m23364b(coordinatorLayout, view, motionEvent);
            return super.mo14385k(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5238a implements Handler.Callback {
        C5238a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                AbstractC3267b.m12643a(message.obj);
                throw null;
            }
            if (i10 != 1) {
                return false;
            }
            AbstractC3267b.m12643a(message.obj);
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C5239b {
        public C5239b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.m22458L(0.1f);
            swipeDismissBehavior.m22457K(0.6f);
            swipeDismissBehavior.m22459M(0);
        }

        /* JADX INFO: renamed from: a */
        public boolean m23363a(View view) {
            return view instanceof C5240c;
        }

        /* JADX INFO: renamed from: b */
        public void m23364b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m14370z(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C5241a.m23370b().m23373e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C5241a.m23370b().m23374f(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static GradientDrawable m23361c(int i10, Resources resources) {
        float dimension = resources.getDimension(AbstractC1787c.f5963W);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static C6671h m23362d(int i10, C6675l c6675l) {
        C6671h c6671h = new C6671h(c6675l);
        c6671h.m29250a0(ColorStateList.valueOf(i10));
        return c6671h;
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class C5240c extends FrameLayout {

        /* JADX INFO: renamed from: q */
        private static final View.OnTouchListener f21124q = new a();

        /* JADX INFO: renamed from: a */
        C6675l f21125a;

        /* JADX INFO: renamed from: b */
        private int f21126b;

        /* JADX INFO: renamed from: c */
        private final float f21127c;

        /* JADX INFO: renamed from: d */
        private final float f21128d;

        /* JADX INFO: renamed from: e */
        private final int f21129e;

        /* JADX INFO: renamed from: f */
        private final int f21130f;

        /* JADX INFO: renamed from: i */
        private ColorStateList f21131i;

        /* JADX INFO: renamed from: n */
        private PorterDuff.Mode f21132n;

        /* JADX INFO: renamed from: o */
        private Rect f21133o;

        /* JADX INFO: renamed from: p */
        private boolean f21134p;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected C5240c(Context context, AttributeSet attributeSet) {
            super(AbstractC7759a.m33791d(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC1794j.f6193N3);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6235U3)) {
                setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6235U3, 0));
            }
            this.f21126b = typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6211Q3, 0);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6247W3) || typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6253X3)) {
                this.f21125a = C6675l.m29282e(context2, attributeSet, 0, 0).m29325m();
            }
            this.f21127c = typedArrayObtainStyledAttributes.getFloat(AbstractC1794j.f6217R3, 1.0f);
            setBackgroundTintList(AbstractC6011c.m25551a(context2, typedArrayObtainStyledAttributes, AbstractC1794j.f6223S3));
            setBackgroundTintMode(AbstractC5228n.m23278h(typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6229T3, -1), PorterDuff.Mode.SRC_IN));
            this.f21128d = typedArrayObtainStyledAttributes.getFloat(AbstractC1794j.f6205P3, 1.0f);
            this.f21129e = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6199O3, -1);
            this.f21130f = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6241V3, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f21124q);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(m23365a());
            }
        }

        /* JADX INFO: renamed from: a */
        private Drawable m23365a() {
            int iM10693k = AbstractC2753a.m10693k(this, AbstractC1785a.f5913e, AbstractC1785a.f5911c, getBackgroundOverlayColorAlpha());
            C6675l c6675l = this.f21125a;
            Drawable drawableM23362d = c6675l != null ? BaseTransientBottomBar.m23362d(iM10693k, c6675l) : BaseTransientBottomBar.m23361c(iM10693k, getResources());
            if (this.f21131i == null) {
                return AbstractC0428a.m1628r(drawableM23362d);
            }
            Drawable drawableM1628r = AbstractC0428a.m1628r(drawableM23362d);
            drawableM1628r.setTintList(this.f21131i);
            return drawableM1628r;
        }

        /* JADX INFO: renamed from: b */
        private void m23366b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f21133o = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        float getActionTextColorAlpha() {
            return this.f21128d;
        }

        int getAnimationMode() {
            return this.f21126b;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f21127c;
        }

        int getMaxInlineActionWidth() {
            return this.f21130f;
        }

        int getMaxWidth() {
            return this.f21129e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f21129e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f21129e;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f21126b = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f21131i != null) {
                drawable = AbstractC0428a.m1628r(drawable.mutate());
                drawable.setTintList(this.f21131i);
                drawable.setTintMode(this.f21132n);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f21131i = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM1628r = AbstractC0428a.m1628r(getBackground().mutate());
                drawableM1628r.setTintList(colorStateList);
                drawableM1628r.setTintMode(this.f21132n);
                if (drawableM1628r != getBackground()) {
                    super.setBackgroundDrawable(drawableM1628r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f21132n = mode;
            if (getBackground() != null) {
                Drawable drawableM1628r = AbstractC0428a.m1628r(getBackground().mutate());
                drawableM1628r.setTintMode(mode);
                if (drawableM1628r != getBackground()) {
                    super.setBackgroundDrawable(drawableM1628r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f21134p || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m23366b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f21124q);
            super.setOnClickListener(onClickListener);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }
    }
}
