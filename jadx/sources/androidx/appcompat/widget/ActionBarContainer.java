package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Api;
import p376f.AbstractC6395f;
import p376f.AbstractC6399j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private boolean f12247a;

    /* JADX INFO: renamed from: b */
    private View f12248b;

    /* JADX INFO: renamed from: c */
    private View f12249c;

    /* JADX INFO: renamed from: d */
    private View f12250d;

    /* JADX INFO: renamed from: e */
    Drawable f12251e;

    /* JADX INFO: renamed from: f */
    Drawable f12252f;

    /* JADX INFO: renamed from: i */
    Drawable f12253i;

    /* JADX INFO: renamed from: n */
    boolean f12254n;

    /* JADX INFO: renamed from: o */
    boolean f12255o;

    /* JADX INFO: renamed from: p */
    private int f12256p;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContainer$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3371a {
        /* JADX INFO: renamed from: a */
        public static void m13266a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C3422b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24530a);
        this.f12251e = typedArrayObtainStyledAttributes.getDrawable(AbstractC6399j.f24535b);
        this.f12252f = typedArrayObtainStyledAttributes.getDrawable(AbstractC6399j.f24545d);
        this.f12256p = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6399j.f24575j, -1);
        boolean z10 = true;
        if (getId() == AbstractC6395f.f24381x) {
            this.f12254n = true;
            this.f12253i = typedArrayObtainStyledAttributes.getDrawable(AbstractC6399j.f24540c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f12254n ? this.f12251e != null || this.f12252f != null : this.f12253i != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    /* JADX INFO: renamed from: a */
    private int m13264a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    private boolean m13265b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f12251e;
        if (drawable != null && drawable.isStateful()) {
            this.f12251e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f12252f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f12252f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f12253i;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f12253i.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f12248b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f12251e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f12252f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f12253i;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f12249c = findViewById(AbstractC6395f.f24358a);
        this.f12250d = findViewById(AbstractC6395f.f24363f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f12247a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f12248b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f12254n) {
            Drawable drawable2 = this.f12253i;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f12251e != null) {
                if (this.f12249c.getVisibility() == 0) {
                    this.f12251e.setBounds(this.f12249c.getLeft(), this.f12249c.getTop(), this.f12249c.getRight(), this.f12249c.getBottom());
                } else {
                    View view2 = this.f12250d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f12251e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f12251e.setBounds(this.f12250d.getLeft(), this.f12250d.getTop(), this.f12250d.getRight(), this.f12250d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f12255o = z13;
            if (!z13 || (drawable = this.f12252f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iM13264a;
        int i12;
        if (this.f12249c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f12256p) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f12249c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f12248b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (m13265b(this.f12249c)) {
            iM13264a = !m13265b(this.f12250d) ? m13264a(this.f12250d) : 0;
        } else {
            iM13264a = m13264a(this.f12249c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iM13264a + m13264a(this.f12248b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Api.BaseClientBuilder.API_PRIORITY_OTHER));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f12251e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f12251e);
        }
        this.f12251e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f12249c;
            if (view != null) {
                this.f12251e.setBounds(view.getLeft(), this.f12249c.getTop(), this.f12249c.getRight(), this.f12249c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f12254n ? !(this.f12251e != null || this.f12252f != null) : this.f12253i == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C3371a.m13266a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f12253i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f12253i);
        }
        this.f12253i = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f12254n && (drawable2 = this.f12253i) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f12254n ? !(this.f12251e != null || this.f12252f != null) : this.f12253i == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C3371a.m13266a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f12252f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f12252f);
        }
        this.f12252f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f12255o && (drawable2 = this.f12252f) != null) {
                drawable2.setBounds(this.f12248b.getLeft(), this.f12248b.getTop(), this.f12248b.getRight(), this.f12248b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f12254n ? !(this.f12251e != null || this.f12252f != null) : this.f12253i == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C3371a.m13266a(this);
    }

    public void setTabContainer(AbstractC3403T abstractC3403T) {
        View view = this.f12248b;
        if (view != null) {
            removeView(view);
        }
        this.f12248b = abstractC3403T;
    }

    public void setTransitioning(boolean z10) {
        this.f12247a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f12251e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f12252f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f12253i;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f12251e && !this.f12254n) {
            return true;
        }
        if (drawable == this.f12252f && this.f12255o) {
            return true;
        }
        return (drawable == this.f12253i && this.f12254n) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
