package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3267b;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.C3430f;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.AbstractC5228n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p036D.AbstractC0428a;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p204R.AbstractC2105a;
import p332b5.AbstractC3992d;
import p338c0.AbstractC4053i;
import p338c0.C4055k;
import p338c0.C4056l;
import p355d5.AbstractC6011c;
import p389g.AbstractC6628a;
import p395g5.AbstractC6672i;
import p395g5.C6671h;
import p395g5.C6675l;
import p395g5.C6680q;
import p395g5.C6681r;
import p395g5.InterfaceC6678o;
import p432j5.AbstractC7759a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialButton extends C3430f implements Checkable, InterfaceC6678o {

    /* JADX INFO: renamed from: L */
    private static final int[] f20542L = {R.attr.state_checkable};

    /* JADX INFO: renamed from: M */
    private static final int[] f20543M = {R.attr.state_checked};

    /* JADX INFO: renamed from: N */
    private static final int f20544N = AbstractC1793i.f6096h;

    /* JADX INFO: renamed from: O */
    private static final int f20545O = AbstractC1785a.f5925q;

    /* JADX INFO: renamed from: P */
    private static final AbstractC4053i f20546P = new C5164a("widthIncrease");

    /* JADX INFO: renamed from: A */
    private int f20547A;

    /* JADX INFO: renamed from: B */
    private LinearLayout.LayoutParams f20548B;

    /* JADX INFO: renamed from: C */
    private boolean f20549C;

    /* JADX INFO: renamed from: D */
    private int f20550D;

    /* JADX INFO: renamed from: E */
    private boolean f20551E;

    /* JADX INFO: renamed from: F */
    int f20552F;

    /* JADX INFO: renamed from: G */
    C6681r f20553G;

    /* JADX INFO: renamed from: H */
    int f20554H;

    /* JADX INFO: renamed from: I */
    private float f20555I;

    /* JADX INFO: renamed from: J */
    private float f20556J;

    /* JADX INFO: renamed from: K */
    private C4055k f20557K;

    /* JADX INFO: renamed from: d */
    private final C5173e f20558d;

    /* JADX INFO: renamed from: e */
    private final LinkedHashSet f20559e;

    /* JADX INFO: renamed from: f */
    private InterfaceC5165b f20560f;

    /* JADX INFO: renamed from: i */
    private PorterDuff.Mode f20561i;

    /* JADX INFO: renamed from: n */
    private ColorStateList f20562n;

    /* JADX INFO: renamed from: o */
    private Drawable f20563o;

    /* JADX INFO: renamed from: p */
    private String f20564p;

    /* JADX INFO: renamed from: q */
    private int f20565q;

    /* JADX INFO: renamed from: r */
    private int f20566r;

    /* JADX INFO: renamed from: s */
    private int f20567s;

    /* JADX INFO: renamed from: t */
    private int f20568t;

    /* JADX INFO: renamed from: u */
    private boolean f20569u;

    /* JADX INFO: renamed from: v */
    private boolean f20570v;

    /* JADX INFO: renamed from: w */
    private int f20571w;

    /* JADX INFO: renamed from: x */
    private int f20572x;

    /* JADX INFO: renamed from: y */
    private float f20573y;

    /* JADX INFO: renamed from: z */
    private int f20574z;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5164a extends AbstractC4053i {
        C5164a(String str) {
            super(str);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(MaterialButton materialButton) {
            return materialButton.getDisplayedWidthIncrease();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(MaterialButton materialButton, float f10) {
            materialButton.setDisplayedWidthIncrease(f10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface InterfaceC5165b {
        /* JADX INFO: renamed from: a */
        void mo22580a(MaterialButton materialButton, boolean z10);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C5166c extends AbstractC2105a {
        public static final Parcelable.Creator<C5166c> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        boolean f20575c;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5166c createFromParcel(Parcel parcel) {
                return new C5166c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5166c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5166c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5166c[] newArray(int i10) {
                return new C5166c[i10];
            }
        }

        public C5166c(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: b */
        private void m22581b(Parcel parcel) {
            this.f20575c = parcel.readInt() == 1;
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f20575c ? 1 : 0);
        }

        public C5166c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m22581b(parcel);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5920l);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m22559a(MaterialButton materialButton) {
        materialButton.f20550D = materialButton.getOpticalCenterShift();
        materialButton.m22575s();
        materialButton.invalidate();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m22560b(MaterialButton materialButton, float f10) {
        int i10 = (int) (f10 * 0.11f);
        if (materialButton.f20550D != i10) {
            materialButton.f20550D = i10;
            materialButton.m22575s();
            materialButton.invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    private C4056l m22563e() {
        return AbstractC3992d.m18206h(getContext(), AbstractC1785a.f5899C, AbstractC1793i.f6089a);
    }

    /* JADX INFO: renamed from: f */
    private void m22564f() {
        C4055k c4055k = new C4055k(this, f20546P);
        this.f20557K = c4055k;
        c4055k.m18341p(m22563e());
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.f20555I;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        C6671h c6671hM22638g;
        if (this.f20549C && this.f20551E && (c6671hM22638g = this.f20558d.m22638g()) != null) {
            return (int) (c6671hM22638g.m29264z() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX INFO: renamed from: h */
    private boolean m22565h() {
        int i10 = this.f20571w;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: i */
    private boolean m22566i() {
        int i10 = this.f20571w;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: j */
    private boolean m22567j() {
        int i10 = this.f20571w;
        return i10 == 16 || i10 == 32;
    }

    /* JADX INFO: renamed from: k */
    private boolean m22568k() {
        return (getParent() instanceof AbstractC5172d) && ((AbstractC5172d) getParent()).getOrientation() == 0;
    }

    /* JADX INFO: renamed from: l */
    private boolean m22569l() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: m */
    private boolean m22570m() {
        C5173e c5173e = this.f20558d;
        return (c5173e == null || c5173e.m22646q()) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    private void m22571n(boolean z10) {
        if (this.f20553G == null) {
            return;
        }
        if (this.f20557K == null) {
            m22564f();
        }
        if (this.f20551E) {
            this.f20557K.m18338l(Math.min(this.f20554H, this.f20553G.m29439e(getDrawableState()).f26163a.m29440a(getWidth())));
            if (z10) {
                this.f20557K.m18342q();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m22572p() {
        if (m22566i()) {
            setCompoundDrawablesRelative(this.f20563o, null, null, null);
        } else if (m22565h()) {
            setCompoundDrawablesRelative(null, null, this.f20563o, null);
        } else if (m22567j()) {
            setCompoundDrawablesRelative(null, this.f20563o, null, null);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m22573q(boolean z10) {
        Drawable drawable = this.f20563o;
        if (drawable != null) {
            Drawable drawableMutate = AbstractC0428a.m1628r(drawable).mutate();
            this.f20563o = drawableMutate;
            drawableMutate.setTintList(this.f20562n);
            PorterDuff.Mode mode = this.f20561i;
            if (mode != null) {
                this.f20563o.setTintMode(mode);
            }
            int intrinsicWidth = this.f20565q;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f20563o.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f20565q;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f20563o.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f20563o;
            int i10 = this.f20566r;
            int i11 = this.f20567s;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f20563o.setVisible(true, z10);
        }
        if (z10) {
            m22572p();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!m22566i() || drawable3 == this.f20563o) && ((!m22565h() || drawable5 == this.f20563o) && (!m22567j() || drawable4 == this.f20563o))) {
            return;
        }
        m22572p();
    }

    /* JADX INFO: renamed from: r */
    private void m22574r(int i10, int i11) {
        if (this.f20563o == null || getLayout() == null) {
            return;
        }
        if (!m22566i() && !m22565h()) {
            if (m22567j()) {
                this.f20566r = 0;
                if (this.f20571w == 16) {
                    this.f20567s = 0;
                    m22573q(false);
                    return;
                }
                int intrinsicHeight = this.f20565q;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f20563o.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f20568t) - getPaddingBottom()) / 2);
                if (this.f20567s != iMax) {
                    this.f20567s = iMax;
                    m22573q(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f20567s = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f20571w;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f20566r = 0;
            m22573q(false);
            return;
        }
        int intrinsicWidth = this.f20565q;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f20563o.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.f20568t) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m22569l() != (this.f20571w == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f20566r != textLayoutWidth) {
            this.f20566r = textLayoutWidth;
            m22573q(false);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m22575s() {
        int i10 = (int) (this.f20555I - this.f20556J);
        int i11 = (i10 / 2) + this.f20550D;
        getLayoutParams().width = (int) (this.f20573y + i10);
        setPaddingRelative(this.f20574z + i11, getPaddingTop(), (this.f20547A + i10) - i11, getPaddingBottom());
    }

    private void setCheckedInternal(boolean z10) {
        if (!m22576g() || this.f20569u == z10) {
            return;
        }
        this.f20569u = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).m22596w(this, this.f20569u);
        }
        if (this.f20570v) {
            return;
        }
        this.f20570v = true;
        Iterator it = this.f20559e.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
        this.f20570v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f10) {
        if (this.f20555I != f10) {
            this.f20555I = f10;
            m22575s();
            invalidate();
            if (getParent() instanceof AbstractC5172d) {
                ((AbstractC5172d) getParent()).m22612k(this, (int) this.f20555I);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m22576g() {
        C5173e c5173e = this.f20558d;
        return c5173e != null && c5173e.m22647r();
    }

    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f20564p)) {
            return (m22576g() ? CompoundButton.class : Button.class).getName();
        }
        return this.f20564p;
    }

    int getAllowedWidthDecrease() {
        return this.f20552F;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m22570m()) {
            return this.f20558d.m22633b();
        }
        return 0;
    }

    public C4056l getCornerSpringForce() {
        return this.f20558d.m22634c();
    }

    public Drawable getIcon() {
        return this.f20563o;
    }

    public int getIconGravity() {
        return this.f20571w;
    }

    public int getIconPadding() {
        return this.f20568t;
    }

    public int getIconSize() {
        return this.f20565q;
    }

    public ColorStateList getIconTint() {
        return this.f20562n;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f20561i;
    }

    public int getInsetBottom() {
        return this.f20558d.m22635d();
    }

    public int getInsetTop() {
        return this.f20558d.m22636e();
    }

    public ColorStateList getRippleColor() {
        if (m22570m()) {
            return this.f20558d.m22639i();
        }
        return null;
    }

    public C6675l getShapeAppearanceModel() {
        if (m22570m()) {
            return this.f20558d.m22640j();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public C6680q getStateListShapeAppearanceModel() {
        if (m22570m()) {
            return this.f20558d.m22641k();
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m22570m()) {
            return this.f20558d.m22642l();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m22570m()) {
            return this.f20558d.m22643m();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.C3430f
    public ColorStateList getSupportBackgroundTintList() {
        return m22570m() ? this.f20558d.m22644n() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.C3430f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m22570m() ? this.f20558d.m22645o() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f20569u;
    }

    /* JADX INFO: renamed from: o */
    void m22577o() {
        LinearLayout.LayoutParams layoutParams = this.f20548B;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.f20548B = null;
            this.f20573y = -1.0f;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m22570m()) {
            AbstractC6672i.m29275f(this, this.f20558d.m22638g());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (m22576g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20542L);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20543M);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.C3430f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.C3430f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m22576g());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.C3430f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        super.onLayout(z10, i10, i11, i12, i13);
        m22574r(getMeasuredWidth(), getMeasuredHeight());
        int i15 = getResources().getConfiguration().orientation;
        if (this.f20572x != i15) {
            this.f20572x = i15;
            this.f20573y = -1.0f;
        }
        if (this.f20573y == -1.0f) {
            this.f20573y = getMeasuredWidth();
            if (this.f20548B == null && (getParent() instanceof AbstractC5172d) && ((AbstractC5172d) getParent()).getButtonSizeChange() != null) {
                this.f20548B = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f20548B);
                layoutParams.width = (int) this.f20573y;
                setLayoutParams(layoutParams);
            }
        }
        if (this.f20552F == -1) {
            if (this.f20563o == null) {
                i14 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.f20565q;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f20563o.getIntrinsicWidth();
                }
                i14 = iconPadding + intrinsicWidth;
            }
            this.f20552F = (getMeasuredWidth() - getTextLayoutWidth()) - i14;
        }
        if (this.f20574z == -1) {
            this.f20574z = getPaddingStart();
        }
        if (this.f20547A == -1) {
            this.f20547A = getPaddingEnd();
        }
        this.f20551E = m22568k();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5166c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5166c c5166c = (C5166c) parcelable;
        super.onRestoreInstanceState(c5166c.m8120a());
        setChecked(c5166c.f20575c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C5166c c5166c = new C5166c(super.onSaveInstanceState());
        c5166c.f20575c = this.f20569u;
        return c5166c;
    }

    @Override // androidx.appcompat.widget.C3430f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        m22574r(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (isEnabled() && this.f20558d.m22648s()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f20563o != null) {
            if (this.f20563o.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f20564p = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (m22570m()) {
            this.f20558d.m22650u(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.C3430f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m22570m()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f20558d.m22651v();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.C3430f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (m22570m()) {
            this.f20558d.m22652w(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedInternal(z10);
    }

    public void setCornerRadius(int i10) {
        if (m22570m()) {
            this.f20558d.m22653x(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (m22570m()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCornerSpringForce(C4056l c4056l) {
        this.f20558d.m22655z(c4056l);
    }

    void setDisplayedWidthDecrease(int i10) {
        this.f20556J = Math.min(i10, this.f20552F);
        m22575s();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (m22570m()) {
            this.f20558d.m22638g().m29249Z(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f20563o != drawable) {
            this.f20563o = drawable;
            m22573q(true);
            m22574r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f20571w != i10) {
            this.f20571w = i10;
            m22574r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f20568t != i10) {
            this.f20568t = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f20565q != i10) {
            this.f20565q = i10;
            m22573q(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f20562n != colorStateList) {
            this.f20562n = colorStateList;
            m22573q(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f20561i != mode) {
            this.f20561i = mode;
            m22573q(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(AbstractC6628a.m29022a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f20558d.m22622A(i10);
    }

    public void setInsetTop(int i10) {
        this.f20558d.m22623B(i10);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(InterfaceC5165b interfaceC5165b) {
        this.f20560f = interfaceC5165b;
    }

    public void setOpticalCenterEnabled(boolean z10) {
        if (this.f20549C != z10) {
            this.f20549C = z10;
            if (z10) {
                this.f20558d.m22654y(new C6671h.d() { // from class: com.google.android.material.button.a
                    @Override // p395g5.C6671h.d
                    /* JADX INFO: renamed from: a */
                    public final void mo22598a(float f10) {
                        MaterialButton.m22560b(this.f20584a, f10);
                    }
                });
            } else {
                this.f20558d.m22654y(null);
            }
            post(new Runnable() { // from class: com.google.android.material.button.b
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.m22559a(this.f20585a);
                }
            });
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        InterfaceC5165b interfaceC5165b = this.f20560f;
        if (interfaceC5165b != null) {
            interfaceC5165b.mo22580a(this, z10);
        }
        super.setPressed(z10);
        m22571n(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m22570m()) {
            this.f20558d.m22624C(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (m22570m()) {
            setRippleColor(AbstractC6628a.m29022a(getContext(), i10));
        }
    }

    @Override // p395g5.InterfaceC6678o
    public void setShapeAppearanceModel(C6675l c6675l) {
        if (!m22570m()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f20558d.m22625D(c6675l);
    }

    void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (m22570m()) {
            this.f20558d.m22626E(z10);
        }
    }

    void setSizeChange(C6681r c6681r) {
        if (this.f20553G != c6681r) {
            this.f20553G = c6681r;
            m22571n(true);
        }
    }

    public void setStateListShapeAppearanceModel(C6680q c6680q) {
        if (!m22570m()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        if (this.f20558d.m22634c() == null && c6680q.m29416f()) {
            this.f20558d.m22655z(m22563e());
        }
        this.f20558d.m22627F(c6680q);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m22570m()) {
            this.f20558d.m22628G(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (m22570m()) {
            setStrokeColor(AbstractC6628a.m29022a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (m22570m()) {
            this.f20558d.m22629H(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (m22570m()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.C3430f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m22570m()) {
            this.f20558d.m22630I(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.C3430f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m22570m()) {
            this.f20558d.m22631J(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        m22574r(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f20558d.m22632K(z10);
    }

    @Override // android.widget.TextView
    public void setWidth(int i10) {
        this.f20573y = -1.0f;
        super.setWidth(i10);
    }

    void setWidthChangeMax(int i10) {
        if (this.f20554H != i10) {
            this.f20554H = i10;
            m22571n(true);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f20569u);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f20544N;
        super(AbstractC7759a.m33792e(context, attributeSet, i10, i11, new int[]{f20545O}), attributeSet, i10);
        this.f20559e = new LinkedHashSet();
        this.f20569u = false;
        this.f20570v = false;
        this.f20572x = -1;
        this.f20573y = -1.0f;
        this.f20574z = -1;
        this.f20547A = -1;
        this.f20552F = -1;
        Context context2 = getContext();
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6332j1, i10, i11, new int[0]);
        this.f20568t = typedArrayM23263i.getDimensionPixelSize(AbstractC1794j.f6430x1, 0);
        this.f20561i = AbstractC5228n.m23278h(typedArrayM23263i.getInt(AbstractC1794j.f6107A1, -1), PorterDuff.Mode.SRC_IN);
        this.f20562n = AbstractC6011c.m25551a(getContext(), typedArrayM23263i, AbstractC1794j.f6444z1);
        this.f20563o = AbstractC6011c.m25554d(getContext(), typedArrayM23263i, AbstractC1794j.f6416v1);
        this.f20571w = typedArrayM23263i.getInteger(AbstractC1794j.f6423w1, 1);
        this.f20565q = typedArrayM23263i.getDimensionPixelSize(AbstractC1794j.f6437y1, 0);
        C6680q c6680qM29410b = C6680q.m29410b(context2, typedArrayM23263i, AbstractC1794j.f6128D1);
        C6675l c6675lM29414c = c6680qM29410b != null ? c6680qM29410b.m29414c(true) : C6675l.m29282e(context2, attributeSet, i10, i11).m29325m();
        boolean z10 = typedArrayM23263i.getBoolean(AbstractC1794j.f6114B1, false);
        C5173e c5173e = new C5173e(this, c6675lM29414c);
        this.f20558d = c5173e;
        c5173e.m22649t(typedArrayM23263i);
        setCheckedInternal(typedArrayM23263i.getBoolean(AbstractC1794j.f6346l1, false));
        if (c6680qM29410b != null) {
            c5173e.m22655z(m22563e());
            c5173e.m22627F(c6680qM29410b);
        }
        setOpticalCenterEnabled(z10);
        typedArrayM23263i.recycle();
        setCompoundDrawablePadding(this.f20568t);
        m22573q(this.f20563o != null);
    }
}
