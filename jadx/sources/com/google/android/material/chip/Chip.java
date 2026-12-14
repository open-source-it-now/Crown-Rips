package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.C3432g;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.InterfaceC5220f;
import java.util.List;
import p156N.AbstractC1618W;
import p168O.C1759i;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p185P4.C1912c;
import p216S.AbstractC2236a;
import p355d5.AbstractC6010b;
import p355d5.AbstractC6014f;
import p355d5.C6012d;
import p368e5.AbstractC6167a;
import p395g5.AbstractC6672i;
import p395g5.C6675l;
import p395g5.InterfaceC6678o;
import p432j5.AbstractC7759a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class Chip extends C3432g implements C5188a.a, InterfaceC6678o, Checkable {

    /* JADX INFO: renamed from: C */
    private static final int f20696C = AbstractC1793i.f6097i;

    /* JADX INFO: renamed from: D */
    private static final Rect f20697D = new Rect();

    /* JADX INFO: renamed from: E */
    private static final int[] f20698E = {R.attr.state_selected};

    /* JADX INFO: renamed from: F */
    private static final int[] f20699F = {R.attr.state_checkable};

    /* JADX INFO: renamed from: A */
    private final RectF f20700A;

    /* JADX INFO: renamed from: B */
    private final AbstractC6014f f20701B;

    /* JADX INFO: renamed from: e */
    private C5188a f20702e;

    /* JADX INFO: renamed from: f */
    private InsetDrawable f20703f;

    /* JADX INFO: renamed from: i */
    private RippleDrawable f20704i;

    /* JADX INFO: renamed from: n */
    private View.OnClickListener f20705n;

    /* JADX INFO: renamed from: o */
    private CompoundButton.OnCheckedChangeListener f20706o;

    /* JADX INFO: renamed from: p */
    private boolean f20707p;

    /* JADX INFO: renamed from: q */
    private boolean f20708q;

    /* JADX INFO: renamed from: r */
    private boolean f20709r;

    /* JADX INFO: renamed from: s */
    private boolean f20710s;

    /* JADX INFO: renamed from: t */
    private boolean f20711t;

    /* JADX INFO: renamed from: u */
    private int f20712u;

    /* JADX INFO: renamed from: v */
    private int f20713v;

    /* JADX INFO: renamed from: w */
    private CharSequence f20714w;

    /* JADX INFO: renamed from: x */
    private final C5187c f20715x;

    /* JADX INFO: renamed from: y */
    private boolean f20716y;

    /* JADX INFO: renamed from: z */
    private final Rect f20717z;

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5186b extends ViewOutlineProvider {
        C5186b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f20702e != null) {
                Chip.this.f20702e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5187c extends AbstractC2236a {
        C5187c(Chip chip) {
            super(chip);
        }

        @Override // p216S.AbstractC2236a
        /* JADX INFO: renamed from: B */
        protected int mo8602B(float f10, float f11) {
            return (Chip.this.m22821n() && Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }

        @Override // p216S.AbstractC2236a
        /* JADX INFO: renamed from: C */
        protected void mo8603C(List list) {
            list.add(0);
            if (Chip.this.m22821n() && Chip.this.m22833s() && Chip.this.f20705n != null) {
                list.add(1);
            }
        }

        @Override // p216S.AbstractC2236a
        /* JADX INFO: renamed from: J */
        protected boolean mo8606J(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.m22834t();
            }
            return false;
        }

        @Override // p216S.AbstractC2236a
        /* JADX INFO: renamed from: M */
        protected void mo8609M(C1759i c1759i) {
            c1759i.m6920n0(Chip.this.m22832r());
            c1759i.m6925q0(Chip.this.isClickable());
            c1759i.m6923p0(Chip.this.getAccessibilityClassName());
            c1759i.m6884Q0(Chip.this.getText());
        }

        @Override // p216S.AbstractC2236a
        /* JADX INFO: renamed from: N */
        protected void mo8610N(int i10, C1759i c1759i) {
            if (i10 != 1) {
                c1759i.m6930t0("");
                c1759i.m6916l0(Chip.f20697D);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c1759i.m6930t0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                c1759i.m6930t0(Chip.this.getContext().getString(AbstractC1792h.f6074k, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            c1759i.m6916l0(Chip.this.getCloseIconTouchBoundsInt());
            c1759i.m6901b(C1759i.a.f5800i);
            c1759i.m6932u0(Chip.this.isEnabled());
            c1759i.m6923p0(Button.class.getName());
        }

        @Override // p216S.AbstractC2236a
        /* JADX INFO: renamed from: O */
        protected void mo8611O(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.f20710s = z10;
            }
            if (Chip.this.f20702e.m22876D1(Chip.this.f20710s)) {
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5910b);
    }

    /* JADX INFO: renamed from: A */
    private void m22807A() {
        C5188a c5188a;
        if (TextUtils.isEmpty(getText()) || (c5188a = this.f20702e) == null) {
            return;
        }
        int iM22904P0 = (int) (c5188a.m22904P0() + this.f20702e.m22959p1() + this.f20702e.m22972w0());
        int iM22919U0 = (int) (this.f20702e.m22919U0() + this.f20702e.m22961q1() + this.f20702e.m22964s0());
        if (this.f20703f != null) {
            Rect rect = new Rect();
            this.f20703f.getPadding(rect);
            iM22919U0 += rect.left;
            iM22904P0 += rect.right;
        }
        setPaddingRelative(iM22919U0, getPaddingTop(), iM22904P0, getPaddingBottom());
    }

    /* JADX INFO: renamed from: B */
    private void m22808B() {
        TextPaint paint = getPaint();
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            paint.drawableState = c5188a.getState();
        }
        C6012d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m25574p(getContext(), paint, this.f20701B);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m22809C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", AppStateModule.APP_STATE_BACKGROUND) != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m22810b(Chip chip, CompoundButton compoundButton, boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f20706o;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f20700A.setEmpty();
        if (m22821n() && this.f20705n != null) {
            this.f20702e.m22940e1(this.f20700A);
        }
        return this.f20700A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f20717z.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f20717z;
    }

    private C6012d getTextAppearance() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22957o1();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private void m22819k(C5188a c5188a) {
        c5188a.m22974w2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* JADX INFO: renamed from: l */
    private int[] m22820l() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.f20710s) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.f20709r) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.f20708q) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.f20710s) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.f20709r) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.f20708q) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public boolean m22821n() {
        C5188a c5188a = this.f20702e;
        return (c5188a == null || c5188a.m22925X0() == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    private void m22822o(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context, attributeSet, AbstractC1794j.f6159I, i10, f20696C, new int[0]);
        this.f20711t = typedArrayM23263i.getBoolean(AbstractC1794j.f6366o0, false);
        this.f20713v = (int) Math.ceil(typedArrayM23263i.getDimension(AbstractC1794j.f6282c0, AbstractC6010b.m25547e(context)));
        typedArrayM23263i.recycle();
    }

    /* JADX INFO: renamed from: p */
    private void m22823p() {
        setOutlineProvider(new C5186b());
    }

    /* JADX INFO: renamed from: q */
    private void m22824q(int i10, int i11, int i12, int i13) {
        this.f20703f = new InsetDrawable((Drawable) this.f20702e, i10, i11, i12, i13);
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f20709r != z10) {
            this.f20709r = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f20708q != z10) {
            this.f20708q = z10;
            refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: u */
    private void m22825u() {
        if (this.f20703f != null) {
            this.f20703f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m22828y();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m22826w(C5188a c5188a) {
        if (c5188a != null) {
            c5188a.m22974w2(null);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m22827x() {
        if (m22821n() && m22833s() && this.f20705n != null) {
            AbstractC1618W.m6104i0(this, this.f20715x);
            this.f20716y = true;
        } else {
            AbstractC1618W.m6104i0(this, null);
            this.f20716y = false;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m22828y() {
        m22829z();
    }

    /* JADX INFO: renamed from: z */
    private void m22829z() {
        this.f20704i = new RippleDrawable(AbstractC6167a.m26449a(this.f20702e.m22951l1()), getBackgroundDrawable(), null);
        this.f20702e.m22915S2(false);
        setBackground(this.f20704i);
        m22807A();
    }

    @Override // com.google.android.material.chip.C5188a.a
    /* JADX INFO: renamed from: a */
    public void mo22830a() {
        m22831m(this.f20713v);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f20716y) {
            return this.f20715x.m8616v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f20716y) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f20715x.m8617w(keyEvent) || this.f20715x.m8601A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.C3432g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C5188a c5188a = this.f20702e;
        if ((c5188a == null || !c5188a.m22970v1()) ? false : this.f20702e.m22966s2(m22820l())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f20714w)) {
            return this.f20714w;
        }
        if (!m22832r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f20703f;
        return insetDrawable == null ? this.f20702e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22892L0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22895M0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22898N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return Math.max(0.0f, c5188a.m22901O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f20702e;
    }

    public float getChipEndPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22904P0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22907Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22910R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22913S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22916T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22919U0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22921V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22923W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22925X0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22927Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22929Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22932a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22934b1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22938d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22944h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f20716y && (this.f20715x.m8601A() == 1 || this.f20715x.m8618x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C1912c getHideMotionSpec() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22946i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22947j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22949k1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22951l1();
        }
        return null;
    }

    public C6675l getShapeAppearanceModel() {
        return this.f20702e.m29238G();
    }

    public C1912c getShowMotionSpec() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22953m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22959p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            return c5188a.m22961q1();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m22831m(int i10) {
        this.f20713v = i10;
        if (!m22835v()) {
            if (this.f20703f != null) {
                m22825u();
            } else {
                m22828y();
            }
            return false;
        }
        int iMax = Math.max(0, i10 - this.f20702e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.f20702e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f20703f != null) {
                m22825u();
            } else {
                m22828y();
            }
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f20703f != null) {
            Rect rect = new Rect();
            this.f20703f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                m22828y();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        m22824q(i11, i12, i11, i12);
        m22828y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC6672i.m29275f(this, this.f20702e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20698E);
        }
        if (m22832r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20699F);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f20716y) {
            this.f20715x.m8605I(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m22832r());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f20712u != i10) {
            this.f20712u = i10;
            m22807A();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f20708q) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f20708q) {
                    m22834t();
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: r */
    public boolean m22832r() {
        C5188a c5188a = this.f20702e;
        return c5188a != null && c5188a.m22968u1();
    }

    /* JADX INFO: renamed from: s */
    public boolean m22833s() {
        C5188a c5188a = this.f20702e;
        return c5188a != null && c5188a.m22973w1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f20714w = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f20704i) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.C3432g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f20704i) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.C3432g, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22878E1(z10);
        }
    }

    public void setCheckableResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22880F1(i10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        C5188a c5188a = this.f20702e;
        if (c5188a == null) {
            this.f20707p = z10;
        } else if (c5188a.m22968u1()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22882G1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22884H1(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22886I1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22888J1(i10);
        }
    }

    public void setCheckedIconVisible(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22890K1(i10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22896M1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22899N1(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22902O1(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22905P1(i10);
        }
    }

    public void setChipDrawable(C5188a c5188a) {
        C5188a c5188a2 = this.f20702e;
        if (c5188a2 != c5188a) {
            m22826w(c5188a2);
            this.f20702e = c5188a;
            c5188a.m22885H2(false);
            m22819k(this.f20702e);
            m22831m(this.f20713v);
        }
    }

    public void setChipEndPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22908Q1(f10);
        }
    }

    public void setChipEndPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22911R1(i10);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22914S1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22917T1(i10);
        }
    }

    public void setChipIconSize(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22920U1(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22922V1(i10);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22924W1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22926X1(i10);
        }
    }

    public void setChipIconVisible(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22928Y1(i10);
        }
    }

    public void setChipMinHeight(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22933a2(f10);
        }
    }

    public void setChipMinHeightResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22935b2(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22937c2(f10);
        }
    }

    public void setChipStartPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22939d2(i10);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22941e2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22942f2(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22943g2(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22945h2(i10);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22948j2(drawable);
        }
        m22827x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22950k2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22952l2(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22954m2(i10);
        }
    }

    public void setCloseIconResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22956n2(i10);
        }
        m22827x();
    }

    public void setCloseIconSize(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22958o2(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22960p2(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22962q2(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22963r2(i10);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22967t2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22969u2(i10);
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.C3432g, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.C3432g, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m29249Z(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f20702e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22975x2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f20711t = z10;
        m22831m(this.f20713v);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(C1912c c1912c) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22976y2(c1912c);
        }
    }

    public void setHideMotionSpecResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22978z2(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22872A2(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22874B2(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22875C2(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22877D2(i10);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f20702e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22879E2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f20706o = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f20705n = onClickListener;
        m22827x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22881F2(colorStateList);
        }
        if (this.f20702e.m22965s1()) {
            return;
        }
        m22829z();
    }

    public void setRippleColorResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22883G2(i10);
            if (this.f20702e.m22965s1()) {
                return;
            }
            m22829z();
        }
    }

    @Override // p395g5.InterfaceC6678o
    public void setShapeAppearanceModel(C6675l c6675l) {
        this.f20702e.setShapeAppearanceModel(c6675l);
    }

    public void setShowMotionSpec(C1912c c1912c) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22887I2(c1912c);
        }
    }

    public void setShowMotionSpecResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22889J2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C5188a c5188a = this.f20702e;
        if (c5188a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c5188a.m22918T2() ? null : charSequence, bufferType);
        C5188a c5188a2 = this.f20702e;
        if (c5188a2 != null) {
            c5188a2.m22891K2(charSequence);
        }
    }

    public void setTextAppearance(C6012d c6012d) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22894L2(c6012d);
        }
        m22808B();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22900N2(f10);
        }
    }

    public void setTextEndPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22903O2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22906P2(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        m22808B();
    }

    public void setTextStartPadding(float f10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22909Q2(f10);
        }
    }

    public void setTextStartPaddingResource(int i10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22912R2(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m22834t() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f20705n;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.f20716y) {
            this.f20715x.m8614U(1, 1);
        }
        return z10;
    }

    /* JADX INFO: renamed from: v */
    public boolean m22835v() {
        return this.f20711t;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f20696C;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f20717z = new Rect();
        this.f20700A = new RectF();
        this.f20701B = new C5185a();
        Context context2 = getContext();
        m22809C(attributeSet);
        C5188a c5188aM22840B0 = C5188a.m22840B0(context2, attributeSet, i10, i11);
        m22822o(context2, attributeSet, i10);
        setChipDrawable(c5188aM22840B0);
        c5188aM22840B0.m29249Z(getElevation());
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(context2, attributeSet, AbstractC1794j.f6159I, i10, i11, new int[0]);
        boolean zHasValue = typedArrayM23263i.hasValue(AbstractC1794j.f6401t0);
        typedArrayM23263i.recycle();
        this.f20715x = new C5187c(this);
        m22827x();
        if (!zHasValue) {
            m22823p();
        }
        setChecked(this.f20707p);
        setText(c5188aM22840B0.m22955n1());
        setEllipsize(c5188aM22840B0.m22944h1());
        m22808B();
        if (!this.f20702e.m22918T2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m22807A();
        if (m22835v()) {
            setMinHeight(this.f20713v);
        }
        this.f20712u = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: V4.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.m22810b(this.f9384a, compoundButton, z10);
            }
        });
    }

    public void setCloseIconVisible(boolean z10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22971v2(z10);
        }
        m22827x();
    }

    public void setCheckedIconVisible(boolean z10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22893L1(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22930Z1(z10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22897M2(i10);
        }
        m22808B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        C5188a c5188a = this.f20702e;
        if (c5188a != null) {
            c5188a.m22897M2(i10);
        }
        m22808B();
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5185a extends AbstractC6014f {
        C5185a() {
        }

        @Override // p355d5.AbstractC6014f
        /* JADX INFO: renamed from: b */
        public void mo22837b(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            chip.setText(chip.f20702e.m22918T2() ? Chip.this.f20702e.m22955n1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // p355d5.AbstractC6014f
        /* JADX INFO: renamed from: a */
        public void mo22836a(int i10) {
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC5220f interfaceC5220f) {
    }
}
