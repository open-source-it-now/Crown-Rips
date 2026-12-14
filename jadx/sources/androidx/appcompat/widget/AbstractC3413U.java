package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.widget.AbstractC3576i;
import androidx.emoji2.text.C3650e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p036D.AbstractC0428a;
import p156N.AbstractC1618W;
import p376f.AbstractC6390a;
import p376f.AbstractC6397h;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;
import p426j.C7741a;

/* JADX INFO: renamed from: androidx.appcompat.widget.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3413U extends CompoundButton {

    /* JADX INFO: renamed from: b0 */
    private static final Property f12563b0 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: c0 */
    private static final int[] f12564c0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    private int f12565A;

    /* JADX INFO: renamed from: B */
    private float f12566B;

    /* JADX INFO: renamed from: C */
    private float f12567C;

    /* JADX INFO: renamed from: D */
    private VelocityTracker f12568D;

    /* JADX INFO: renamed from: E */
    private int f12569E;

    /* JADX INFO: renamed from: F */
    float f12570F;

    /* JADX INFO: renamed from: G */
    private int f12571G;

    /* JADX INFO: renamed from: H */
    private int f12572H;

    /* JADX INFO: renamed from: I */
    private int f12573I;

    /* JADX INFO: renamed from: J */
    private int f12574J;

    /* JADX INFO: renamed from: K */
    private int f12575K;

    /* JADX INFO: renamed from: L */
    private int f12576L;

    /* JADX INFO: renamed from: M */
    private int f12577M;

    /* JADX INFO: renamed from: N */
    private boolean f12578N;

    /* JADX INFO: renamed from: O */
    private final TextPaint f12579O;

    /* JADX INFO: renamed from: P */
    private ColorStateList f12580P;

    /* JADX INFO: renamed from: Q */
    private Layout f12581Q;

    /* JADX INFO: renamed from: R */
    private Layout f12582R;

    /* JADX INFO: renamed from: S */
    private TransformationMethod f12583S;

    /* JADX INFO: renamed from: T */
    ObjectAnimator f12584T;

    /* JADX INFO: renamed from: U */
    private final C3384B f12585U;

    /* JADX INFO: renamed from: V */
    private C3440n f12586V;

    /* JADX INFO: renamed from: W */
    private b f12587W;

    /* JADX INFO: renamed from: a */
    private Drawable f12588a;

    /* JADX INFO: renamed from: a0 */
    private final Rect f12589a0;

    /* JADX INFO: renamed from: b */
    private ColorStateList f12590b;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f12591c;

    /* JADX INFO: renamed from: d */
    private boolean f12592d;

    /* JADX INFO: renamed from: e */
    private boolean f12593e;

    /* JADX INFO: renamed from: f */
    private Drawable f12594f;

    /* JADX INFO: renamed from: i */
    private ColorStateList f12595i;

    /* JADX INFO: renamed from: n */
    private PorterDuff.Mode f12596n;

    /* JADX INFO: renamed from: o */
    private boolean f12597o;

    /* JADX INFO: renamed from: p */
    private boolean f12598p;

    /* JADX INFO: renamed from: q */
    private int f12599q;

    /* JADX INFO: renamed from: r */
    private int f12600r;

    /* JADX INFO: renamed from: s */
    private int f12601s;

    /* JADX INFO: renamed from: t */
    private boolean f12602t;

    /* JADX INFO: renamed from: u */
    private CharSequence f12603u;

    /* JADX INFO: renamed from: v */
    private CharSequence f12604v;

    /* JADX INFO: renamed from: w */
    private CharSequence f12605w;

    /* JADX INFO: renamed from: x */
    private CharSequence f12606x;

    /* JADX INFO: renamed from: y */
    private boolean f12607y;

    /* JADX INFO: renamed from: z */
    private int f12608z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC3413U abstractC3413U) {
            return Float.valueOf(abstractC3413U.f12570F);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(AbstractC3413U abstractC3413U, Float f10) {
            abstractC3413U.setThumbPosition(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.U$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends C3650e.f {

        /* JADX INFO: renamed from: a */
        private final Reference f12609a;

        b(AbstractC3413U abstractC3413U) {
            this.f12609a = new WeakReference(abstractC3413U);
        }

        @Override // androidx.emoji2.text.C3650e.f
        /* JADX INFO: renamed from: a */
        public void mo13647a(Throwable th) {
            AbstractC3413U abstractC3413U = (AbstractC3413U) this.f12609a.get();
            if (abstractC3413U != null) {
                abstractC3413U.m13642j();
            }
        }

        @Override // androidx.emoji2.text.C3650e.f
        /* JADX INFO: renamed from: b */
        public void mo13648b() {
            AbstractC3413U abstractC3413U = (AbstractC3413U) this.f12609a.get();
            if (abstractC3413U != null) {
                abstractC3413U.m13642j();
            }
        }
    }

    public AbstractC3413U(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m13628a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<AbstractC3413U, Float>) f12563b0, z10 ? 1.0f : 0.0f);
        this.f12584T = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f12584T.setAutoCancel(true);
        this.f12584T.start();
    }

    /* JADX INFO: renamed from: b */
    private void m13629b() {
        Drawable drawable = this.f12588a;
        if (drawable != null) {
            if (this.f12592d || this.f12593e) {
                Drawable drawableMutate = AbstractC0428a.m1628r(drawable).mutate();
                this.f12588a = drawableMutate;
                if (this.f12592d) {
                    AbstractC0428a.m1625o(drawableMutate, this.f12590b);
                }
                if (this.f12593e) {
                    AbstractC0428a.m1626p(this.f12588a, this.f12591c);
                }
                if (this.f12588a.isStateful()) {
                    this.f12588a.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13630c() {
        Drawable drawable = this.f12594f;
        if (drawable != null) {
            if (this.f12597o || this.f12598p) {
                Drawable drawableMutate = AbstractC0428a.m1628r(drawable).mutate();
                this.f12594f = drawableMutate;
                if (this.f12597o) {
                    AbstractC0428a.m1625o(drawableMutate, this.f12595i);
                }
                if (this.f12598p) {
                    AbstractC0428a.m1626p(this.f12594f, this.f12596n);
                }
                if (this.f12594f.isStateful()) {
                    this.f12594f.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m13631d() {
        ObjectAnimator objectAnimator = this.f12584T;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m13632e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: f */
    private static float m13633f(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    /* JADX INFO: renamed from: g */
    private CharSequence m13634g(CharSequence charSequence) {
        TransformationMethod transformationMethodM13789f = getEmojiTextViewHelper().m13789f(this.f12583S);
        return transformationMethodM13789f != null ? transformationMethodM13789f.getTransformation(charSequence, this) : charSequence;
    }

    private C3440n getEmojiTextViewHelper() {
        if (this.f12586V == null) {
            this.f12586V = new C3440n(this);
        }
        return this.f12586V;
    }

    private boolean getTargetCheckedState() {
        return this.f12570F > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AbstractC3433g0.m13740b(this) ? 1.0f - this.f12570F : this.f12570F) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f12594f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f12589a0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f12588a;
        Rect rectM13437d = drawable2 != null ? AbstractC3391H.m13437d(drawable2) : AbstractC3391H.f12394c;
        return ((((this.f12571G - this.f12573I) - rect.left) - rect.right) - rectM13437d.left) - rectM13437d.right;
    }

    /* JADX INFO: renamed from: h */
    private boolean m13635h(float f10, float f11) {
        if (this.f12588a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f12588a.getPadding(this.f12589a0);
        int i10 = this.f12575K;
        int i11 = this.f12565A;
        int i12 = i10 - i11;
        int i13 = (this.f12574J + thumbOffset) - i11;
        int i14 = this.f12573I + i13;
        Rect rect = this.f12589a0;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.f12577M + i11));
    }

    /* JADX INFO: renamed from: i */
    private Layout m13636i(CharSequence charSequence) {
        TextPaint textPaint = this.f12579O;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* JADX INFO: renamed from: k */
    private void m13637k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f12605w;
            if (string == null) {
                string = getResources().getString(AbstractC6397h.f24402b);
            }
            AbstractC1618W.m6132w0(this, string);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m13638l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f12603u;
            if (string == null) {
                string = getResources().getString(AbstractC6397h.f24403c);
            }
            AbstractC1618W.m6132w0(this, string);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m13639o(int i10, int i11) {
        Typeface typeface;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 != 2) {
            typeface = i10 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        m13644n(typeface, i11);
    }

    /* JADX INFO: renamed from: p */
    private void m13640p() {
        if (this.f12587W == null && this.f12586V.m13785b() && C3650e.m15641i()) {
            C3650e c3650eM15637c = C3650e.m15637c();
            int iM15645e = c3650eM15637c.m15645e();
            if (iM15645e == 3 || iM15645e == 0) {
                b bVar = new b(this);
                this.f12587W = bVar;
                c3650eM15637c.m15654t(bVar);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m13641q(MotionEvent motionEvent) {
        this.f12608z = 0;
        boolean targetCheckedState = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.f12568D.computeCurrentVelocity(1000);
            float xVelocity = this.f12568D.getXVelocity();
            if (Math.abs(xVelocity) <= this.f12569E) {
                targetCheckedState = getTargetCheckedState();
            } else if (!AbstractC3433g0.m13740b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        m13632e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f12605w = charSequence;
        this.f12606x = m13634g(charSequence);
        this.f12582R = null;
        if (this.f12607y) {
            m13640p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f12603u = charSequence;
        this.f12604v = m13634g(charSequence);
        this.f12581Q = null;
        if (this.f12607y) {
            m13640p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f12589a0;
        int i12 = this.f12574J;
        int i13 = this.f12575K;
        int i14 = this.f12576L;
        int i15 = this.f12577M;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f12588a;
        Rect rectM13437d = drawable != null ? AbstractC3391H.m13437d(drawable) : AbstractC3391H.f12394c;
        Drawable drawable2 = this.f12594f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectM13437d != null) {
                int i17 = rectM13437d.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectM13437d.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectM13437d.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectM13437d.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f12594f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f12594f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f12588a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f12573I + rect.right;
            this.f12588a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC0428a.m1622l(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f12588a;
        if (drawable != null) {
            AbstractC0428a.m1621k(drawable, f10, f11);
        }
        Drawable drawable2 = this.f12594f;
        if (drawable2 != null) {
            AbstractC0428a.m1621k(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f12588a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f12594f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AbstractC3433g0.m13740b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f12571G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f12601s : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AbstractC3433g0.m13740b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f12571G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f12601s : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3576i.m14785n(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f12607y;
    }

    public boolean getSplitTrack() {
        return this.f12602t;
    }

    public int getSwitchMinWidth() {
        return this.f12600r;
    }

    public int getSwitchPadding() {
        return this.f12601s;
    }

    public CharSequence getTextOff() {
        return this.f12605w;
    }

    public CharSequence getTextOn() {
        return this.f12603u;
    }

    public Drawable getThumbDrawable() {
        return this.f12588a;
    }

    protected final float getThumbPosition() {
        return this.f12570F;
    }

    public int getThumbTextPadding() {
        return this.f12599q;
    }

    public ColorStateList getThumbTintList() {
        return this.f12590b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f12591c;
    }

    public Drawable getTrackDrawable() {
        return this.f12594f;
    }

    public ColorStateList getTrackTintList() {
        return this.f12595i;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f12596n;
    }

    /* JADX INFO: renamed from: j */
    void m13642j() {
        setTextOnInternal(this.f12603u);
        setTextOffInternal(this.f12605w);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f12588a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f12594f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f12584T;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f12584T.end();
        this.f12584T = null;
    }

    /* JADX INFO: renamed from: m */
    public void m13643m(Context context, int i10) {
        C3419Z c3419zM13659t = C3419Z.m13659t(context, i10, AbstractC6399j.f24427B2);
        ColorStateList colorStateListM13664c = c3419zM13659t.m13664c(AbstractC6399j.f24447F2);
        if (colorStateListM13664c != null) {
            this.f12580P = colorStateListM13664c;
        } else {
            this.f12580P = getTextColors();
        }
        int iM13667f = c3419zM13659t.m13667f(AbstractC6399j.f24432C2, 0);
        if (iM13667f != 0) {
            float f10 = iM13667f;
            if (f10 != this.f12579O.getTextSize()) {
                this.f12579O.setTextSize(f10);
                requestLayout();
            }
        }
        m13639o(c3419zM13659t.m13672k(AbstractC6399j.f24437D2, -1), c3419zM13659t.m13672k(AbstractC6399j.f24442E2, -1));
        if (c3419zM13659t.m13662a(AbstractC6399j.f24493Q2, false)) {
            this.f12583S = new C7741a(getContext());
        } else {
            this.f12583S = null;
        }
        setTextOnInternal(this.f12603u);
        setTextOffInternal(this.f12605w);
        c3419zM13659t.m13682x();
    }

    /* JADX INFO: renamed from: n */
    public void m13644n(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.f12579O.setFakeBoldText(false);
            this.f12579O.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.f12579O.setFakeBoldText((i11 & 1) != 0);
            this.f12579O.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f12564c0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f12589a0;
        Drawable drawable = this.f12594f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f12575K;
        int i11 = this.f12577M;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f12588a;
        if (drawable != null) {
            if (!this.f12602t || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM13437d = AbstractC3391H.m13437d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM13437d.left;
                rect.right -= rectM13437d.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f12581Q : this.f12582R;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f12580P;
            if (colorStateList != null) {
                this.f12579O.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f12579O.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f12603u : this.f12605w;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int i14;
        int paddingTop;
        int height;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f12588a != null) {
            Rect rect = this.f12589a0;
            Drawable drawable = this.f12594f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM13437d = AbstractC3391H.m13437d(this.f12588a);
            iMax = Math.max(0, rectM13437d.left - rect.left);
            iMax2 = Math.max(0, rectM13437d.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AbstractC3433g0.m13740b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f12571G + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f12571G) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i14 = this.f12572H;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f12572H;
            }
            this.f12574J = paddingLeft;
            this.f12575K = paddingTop;
            this.f12577M = height;
            this.f12576L = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i14 = this.f12572H;
        paddingTop = paddingTop2 - (i14 / 2);
        height = i14 + paddingTop;
        this.f12574J = paddingLeft;
        this.f12575K = paddingTop;
        this.f12577M = height;
        this.f12576L = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f12607y) {
            if (this.f12581Q == null) {
                this.f12581Q = m13636i(this.f12604v);
            }
            if (this.f12582R == null) {
                this.f12582R = m13636i(this.f12606x);
            }
        }
        Rect rect = this.f12589a0;
        Drawable drawable = this.f12588a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f12588a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f12588a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f12573I = Math.max(this.f12607y ? Math.max(this.f12581Q.getWidth(), this.f12582R.getWidth()) + (this.f12599q * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f12594f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f12594f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f12588a;
        if (drawable3 != null) {
            Rect rectM13437d = AbstractC3391H.m13437d(drawable3);
            iMax = Math.max(iMax, rectM13437d.left);
            iMax2 = Math.max(iMax2, rectM13437d.right);
        }
        int iMax3 = this.f12578N ? Math.max(this.f12600r, (this.f12573I * 2) + iMax + iMax2) : this.f12600r;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f12571G = iMax3;
        this.f12572H = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f12603u : this.f12605w;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        this.f12568D.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && m13635h(x10, y10)) {
                this.f12608z = 1;
                this.f12566B = x10;
                this.f12567C = y10;
            }
        } else if (actionMasked == 1) {
            if (this.f12608z == 2) {
                m13641q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f12608z = 0;
            this.f12568D.clear();
        } else if (actionMasked == 2) {
            int i10 = this.f12608z;
            if (i10 == 1) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.f12566B) > this.f12565A || Math.abs(y11 - this.f12567C) > this.f12565A) {
                    this.f12608z = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f12566B = x11;
                    this.f12567C = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x12 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f11 = x12 - this.f12566B;
                if (thumbScrollRange != 0) {
                    f10 = f11 / thumbScrollRange;
                } else {
                    f10 = f11 > 0.0f ? 1.0f : -1.0f;
                }
                if (AbstractC3433g0.m13740b(this)) {
                    f10 = -f10;
                }
                float fM13633f = m13633f(this.f12570F + f10, 0.0f, 1.0f);
                if (fM13633f != this.f12570F) {
                    this.f12566B = x12;
                    setThumbPosition(fM13633f);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f12608z == 2) {
                m13641q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f12608z = 0;
            this.f12568D.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m13787d(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            m13638l();
        } else {
            m13637k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            m13628a(zIsChecked);
        } else {
            m13631d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3576i.m14786o(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m13788e(z10);
        setTextOnInternal(this.f12603u);
        setTextOffInternal(this.f12605w);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z10) {
        this.f12578N = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m13784a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f12607y != z10) {
            this.f12607y = z10;
            requestLayout();
            if (z10) {
                m13640p();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f12602t = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f12600r = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f12601s = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f12579O.getTypeface() == null || this.f12579O.getTypeface().equals(typeface)) && (this.f12579O.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f12579O.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m13637k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m13638l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f12588a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f12588a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f10) {
        this.f12570F = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f12599q = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f12590b = colorStateList;
        this.f12592d = true;
        m13629b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f12591c = mode;
        this.f12593e = true;
        m13629b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f12594f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f12594f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f12595i = colorStateList;
        this.f12597o = true;
        m13630c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f12596n = mode;
        this.f12598p = true;
        m13630c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f12588a || drawable == this.f12594f;
    }

    public AbstractC3413U(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24264J);
    }

    public AbstractC3413U(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12590b = null;
        this.f12591c = null;
        this.f12592d = false;
        this.f12593e = false;
        this.f12595i = null;
        this.f12596n = null;
        this.f12597o = false;
        this.f12598p = false;
        this.f12568D = VelocityTracker.obtain();
        this.f12578N = true;
        this.f12589a0 = new Rect();
        AbstractC3414V.m13649a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f12579O = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24593m2, i10, 0);
        AbstractC1618W.m6100g0(this, context, AbstractC6399j.f24593m2, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        Drawable drawableM13668g = c3419zM13661v.m13668g(AbstractC6399j.f24608p2);
        this.f12588a = drawableM13668g;
        if (drawableM13668g != null) {
            drawableM13668g.setCallback(this);
        }
        Drawable drawableM13668g2 = c3419zM13661v.m13668g(AbstractC6399j.f24653y2);
        this.f12594f = drawableM13668g2;
        if (drawableM13668g2 != null) {
            drawableM13668g2.setCallback(this);
        }
        setTextOnInternal(c3419zM13661v.m13677p(AbstractC6399j.f24598n2));
        setTextOffInternal(c3419zM13661v.m13677p(AbstractC6399j.f24603o2));
        this.f12607y = c3419zM13661v.m13662a(AbstractC6399j.f24613q2, true);
        this.f12599q = c3419zM13661v.m13667f(AbstractC6399j.f24638v2, 0);
        this.f12600r = c3419zM13661v.m13667f(AbstractC6399j.f24623s2, 0);
        this.f12601s = c3419zM13661v.m13667f(AbstractC6399j.f24628t2, 0);
        this.f12602t = c3419zM13661v.m13662a(AbstractC6399j.f24618r2, false);
        ColorStateList colorStateListM13664c = c3419zM13661v.m13664c(AbstractC6399j.f24643w2);
        if (colorStateListM13664c != null) {
            this.f12590b = colorStateListM13664c;
            this.f12592d = true;
        }
        PorterDuff.Mode modeM13438e = AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24648x2, -1), null);
        if (this.f12591c != modeM13438e) {
            this.f12591c = modeM13438e;
            this.f12593e = true;
        }
        if (this.f12592d || this.f12593e) {
            m13629b();
        }
        ColorStateList colorStateListM13664c2 = c3419zM13661v.m13664c(AbstractC6399j.f24658z2);
        if (colorStateListM13664c2 != null) {
            this.f12595i = colorStateListM13664c2;
            this.f12597o = true;
        }
        PorterDuff.Mode modeM13438e2 = AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24422A2, -1), null);
        if (this.f12596n != modeM13438e2) {
            this.f12596n = modeM13438e2;
            this.f12598p = true;
        }
        if (this.f12597o || this.f12598p) {
            m13630c();
        }
        int iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24633u2, 0);
        if (iM13675n != 0) {
            m13643m(context, iM13675n);
        }
        C3384B c3384b = new C3384B(this);
        this.f12585U = c3384b;
        c3384b.m13336m(attributeSet, i10);
        c3419zM13661v.m13682x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f12565A = viewConfiguration.getScaledTouchSlop();
        this.f12569E = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m13786c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
