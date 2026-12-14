package p245U4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3267b;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C3419Z;
import androidx.appcompat.widget.C3432g;
import androidx.core.widget.AbstractC3570c;
import androidx.vectordrawable.graphics.drawable.AbstractC3911b;
import androidx.vectordrawable.graphics.drawable.C3912c;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.material.drawable.AbstractC5211a;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.AbstractC5228n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1788d;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6011c;
import p376f.AbstractC6390a;
import p389g.AbstractC6628a;
import p432j5.AbstractC7759a;

/* JADX INFO: renamed from: U4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2501a extends C3432g {

    /* JADX INFO: renamed from: E */
    private static final int f8791E = AbstractC1793i.f6098j;

    /* JADX INFO: renamed from: F */
    private static final int[] f8792F = {AbstractC1785a.f5905I};

    /* JADX INFO: renamed from: G */
    private static final int[] f8793G;

    /* JADX INFO: renamed from: H */
    private static final int[][] f8794H;

    /* JADX INFO: renamed from: I */
    private static final int f8795I;

    /* JADX INFO: renamed from: A */
    private CharSequence f8796A;

    /* JADX INFO: renamed from: B */
    private CompoundButton.OnCheckedChangeListener f8797B;

    /* JADX INFO: renamed from: C */
    private final C3912c f8798C;

    /* JADX INFO: renamed from: D */
    private final AbstractC3911b f8799D;

    /* JADX INFO: renamed from: e */
    private final LinkedHashSet f8800e;

    /* JADX INFO: renamed from: f */
    private final LinkedHashSet f8801f;

    /* JADX INFO: renamed from: i */
    private ColorStateList f8802i;

    /* JADX INFO: renamed from: n */
    private boolean f8803n;

    /* JADX INFO: renamed from: o */
    private boolean f8804o;

    /* JADX INFO: renamed from: p */
    private boolean f8805p;

    /* JADX INFO: renamed from: q */
    private CharSequence f8806q;

    /* JADX INFO: renamed from: r */
    private Drawable f8807r;

    /* JADX INFO: renamed from: s */
    private Drawable f8808s;

    /* JADX INFO: renamed from: t */
    private boolean f8809t;

    /* JADX INFO: renamed from: u */
    ColorStateList f8810u;

    /* JADX INFO: renamed from: v */
    ColorStateList f8811v;

    /* JADX INFO: renamed from: w */
    private PorterDuff.Mode f8812w;

    /* JADX INFO: renamed from: x */
    private int f8813x;

    /* JADX INFO: renamed from: y */
    private int[] f8814y;

    /* JADX INFO: renamed from: z */
    private boolean f8815z;

    /* JADX INFO: renamed from: U4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3911b {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC3911b
        /* JADX INFO: renamed from: b */
        public void mo9639b(Drawable drawable) {
            super.mo9639b(drawable);
            ColorStateList colorStateList = C2501a.this.f8810u;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC3911b
        /* JADX INFO: renamed from: c */
        public void mo9640c(Drawable drawable) {
            super.mo9640c(drawable);
            C2501a c2501a = C2501a.this;
            ColorStateList colorStateList = c2501a.f8810u;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(c2501a.f8814y, C2501a.this.f8810u.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: U4.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends View.BaseSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        int f8817a;

        /* JADX INFO: renamed from: U4.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        /* synthetic */ b(Parcel parcel, a aVar) {
            this(parcel);
        }

        /* JADX INFO: renamed from: a */
        private String m9641a() {
            int i10 = this.f8817a;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE;
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m9641a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f8817a));
        }

        b(Parcelable parcelable) {
            super(parcelable);
        }

        private b(Parcel parcel) {
            super(parcel);
            this.f8817a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = AbstractC1785a.f5904H;
        f8793G = new int[]{i10};
        f8794H = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f8795I = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public C2501a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24282o);
    }

    /* JADX INFO: renamed from: c */
    private boolean m9633c(C3419Z c3419z) {
        return c3419z.m13675n(AbstractC1794j.f6382q2, 0) == f8795I && c3419z.m13675n(AbstractC1794j.f6389r2, 0) == 0;
    }

    /* JADX INFO: renamed from: e */
    private void m9634e() {
        this.f8807r = AbstractC5211a.m23118c(this.f8807r, this.f8810u, AbstractC3570c.m14742c(this));
        this.f8808s = AbstractC5211a.m23118c(this.f8808s, this.f8811v, this.f8812w);
        m9636g();
        m9637h();
        super.setButtonDrawable(AbstractC5211a.m23116a(this.f8807r, this.f8808s));
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: f */
    private void m9635f() {
        if (Build.VERSION.SDK_INT < 30 || this.f8796A != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* JADX INFO: renamed from: g */
    private void m9636g() {
        C3912c c3912c;
        if (this.f8809t) {
            C3912c c3912c2 = this.f8798C;
            if (c3912c2 != null) {
                c3912c2.m17687f(this.f8799D);
                this.f8798C.m17686b(this.f8799D);
            }
            Drawable drawable = this.f8807r;
            if (!(drawable instanceof AnimatedStateListDrawable) || (c3912c = this.f8798C) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(AbstractC1789e.f6020b, AbstractC1789e.f6018P, c3912c, false);
            ((AnimatedStateListDrawable) this.f8807r).addTransition(AbstractC1789e.f6026h, AbstractC1789e.f6018P, this.f8798C, false);
        }
    }

    private String getButtonStateDescription() {
        int i10 = this.f8813x;
        if (i10 == 1) {
            return getResources().getString(AbstractC1792h.f6071h);
        }
        return i10 == 0 ? getResources().getString(AbstractC1792h.f6073j) : getResources().getString(AbstractC1792h.f6072i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f8802i == null) {
            int[][] iArr = f8794H;
            int[] iArr2 = new int[iArr.length];
            int iM10686d = AbstractC2753a.m10686d(this, AbstractC6390a.f24286s);
            int iM10686d2 = AbstractC2753a.m10686d(this, AbstractC6390a.f24289v);
            int iM10686d3 = AbstractC2753a.m10686d(this, AbstractC1785a.f5913e);
            int iM10686d4 = AbstractC2753a.m10686d(this, AbstractC1785a.f5911c);
            iArr2[0] = AbstractC2753a.m10692j(iM10686d3, iM10686d2, 1.0f);
            iArr2[1] = AbstractC2753a.m10692j(iM10686d3, iM10686d, 1.0f);
            iArr2[2] = AbstractC2753a.m10692j(iM10686d3, iM10686d4, 0.54f);
            iArr2[3] = AbstractC2753a.m10692j(iM10686d3, iM10686d4, 0.38f);
            iArr2[4] = AbstractC2753a.m10692j(iM10686d3, iM10686d4, 0.38f);
            this.f8802i = new ColorStateList(iArr, iArr2);
        }
        return this.f8802i;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f8810u;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: h */
    private void m9637h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f8807r;
        if (drawable != null && (colorStateList2 = this.f8810u) != null) {
            drawable.setTintList(colorStateList2);
        }
        Drawable drawable2 = this.f8808s;
        if (drawable2 == null || (colorStateList = this.f8811v) == null) {
            return;
        }
        drawable2.setTintList(colorStateList);
    }

    /* JADX INFO: renamed from: d */
    public boolean m9638d() {
        return this.f8805p;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f8807r;
    }

    public Drawable getButtonIconDrawable() {
        return this.f8808s;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f8811v;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f8812w;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f8810u;
    }

    public int getCheckedState() {
        return this.f8813x;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f8806q;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f8813x == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8803n && this.f8810u == null && this.f8811v == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f8792F);
        }
        if (m9638d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f8793G);
        }
        this.f8814y = AbstractC5211a.m23120e(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableM14740a;
        if (!this.f8804o || !TextUtils.isEmpty(getText()) || (drawableM14740a = AbstractC3570c.m14740a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM14740a.getIntrinsicWidth()) / 2) * (AbstractC5228n.m23277g(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM14740a.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m9638d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f8806q));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        setCheckedState(bVar.f8817a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f8817a = getCheckedState();
        return bVar;
    }

    @Override // androidx.appcompat.widget.C3432g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f8808s = drawable;
        m9634e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f8811v == colorStateList) {
            return;
        }
        this.f8811v = colorStateList;
        m9634e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f8812w == mode) {
            return;
        }
        this.f8812w = mode;
        m9634e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f8810u == colorStateList) {
            return;
        }
        this.f8810u = colorStateList;
        m9634e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m9634e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f8804o = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f8813x != i10) {
            this.f8813x = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            m9635f();
            if (this.f8815z) {
                return;
            }
            this.f8815z = true;
            LinkedHashSet linkedHashSet = this.f8801f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    AbstractC3267b.m12643a(it.next());
                    throw null;
                }
            }
            if (this.f8813x != 2 && (onCheckedChangeListener = this.f8797B) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f8815z = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f8806q = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f8805p == z10) {
            return;
        }
        this.f8805p = z10;
        refreshDrawableState();
        Iterator it = this.f8800e.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f8797B = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f8796A = charSequence;
        if (charSequence == null) {
            m9635f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f8803n = z10;
        if (z10) {
            AbstractC3570c.m14743d(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC3570c.m14743d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2501a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f8791E;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f8800e = new LinkedHashSet();
        this.f8801f = new LinkedHashSet();
        this.f8798C = C3912c.m17681a(getContext(), AbstractC1788d.f5998e);
        this.f8799D = new a();
        Context context2 = getContext();
        this.f8807r = AbstractC3570c.m14740a(this);
        this.f8810u = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C3419Z c3419zM23264j = AbstractC5225k.m23264j(context2, attributeSet, AbstractC1794j.f6375p2, i10, i11, new int[0]);
        this.f8808s = c3419zM23264j.m13668g(AbstractC1794j.f6396s2);
        if (this.f8807r != null && AbstractC5225k.m23261g(context2) && m9633c(c3419zM23264j)) {
            super.setButtonDrawable((Drawable) null);
            this.f8807r = AbstractC6628a.m29023b(context2, AbstractC1788d.f5997d);
            this.f8809t = true;
            if (this.f8808s == null) {
                this.f8808s = AbstractC6628a.m29023b(context2, AbstractC1788d.f5999f);
            }
        }
        this.f8811v = AbstractC6011c.m25552b(context2, c3419zM23264j, AbstractC1794j.f6403t2);
        this.f8812w = AbstractC5228n.m23278h(c3419zM23264j.m13672k(AbstractC1794j.f6410u2, -1), PorterDuff.Mode.SRC_IN);
        this.f8803n = c3419zM23264j.m13662a(AbstractC1794j.f6445z2, false);
        this.f8804o = c3419zM23264j.m13662a(AbstractC1794j.f6417v2, true);
        this.f8805p = c3419zM23264j.m13662a(AbstractC1794j.f6438y2, false);
        this.f8806q = c3419zM23264j.m13677p(AbstractC1794j.f6431x2);
        if (c3419zM23264j.m13680s(AbstractC1794j.f6424w2)) {
            setCheckedState(c3419zM23264j.m13672k(AbstractC1794j.f6424w2, 0));
        }
        c3419zM23264j.m13682x();
        m9634e();
    }

    @Override // androidx.appcompat.widget.C3432g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f8807r = drawable;
        this.f8809t = false;
        m9634e();
    }
}
