package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC3391H;
import androidx.appcompat.widget.C3385C;
import androidx.appcompat.widget.C3419Z;
import androidx.appcompat.widget.C3437k;
import androidx.core.widget.AbstractC3576i;
import androidx.transition.AbstractC3901r;
import androidx.transition.C3886c;
import com.google.android.material.internal.AbstractC5216b;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.AbstractC5228n;
import com.google.android.material.internal.C5215a;
import com.google.android.material.internal.C5221g;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.InterfaceC5222h;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p036D.AbstractC0428a;
import p132L.C1277a;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1786b;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p185P4.AbstractC1910a;
import p204R.AbstractC2105a;
import p269W4.AbstractC2753a;
import p332b5.AbstractC3992d;
import p355d5.AbstractC6011c;
import p376f.AbstractC6390a;
import p376f.AbstractC6398i;
import p389g.AbstractC6628a;
import p395g5.C6671h;
import p395g5.C6675l;
import p432j5.AbstractC7759a;
import p627z.AbstractC9471b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: J0 */
    private static final int f21147J0 = AbstractC1793i.f6092d;

    /* JADX INFO: renamed from: K0 */
    private static final int[][] f21148K0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A */
    private TextView f21149A;

    /* JADX INFO: renamed from: A0 */
    int f21150A0;

    /* JADX INFO: renamed from: B */
    private ColorStateList f21151B;

    /* JADX INFO: renamed from: B0 */
    private boolean f21152B0;

    /* JADX INFO: renamed from: C */
    private int f21153C;

    /* JADX INFO: renamed from: C0 */
    final C5215a f21154C0;

    /* JADX INFO: renamed from: D */
    private C3886c f21155D;

    /* JADX INFO: renamed from: D0 */
    private boolean f21156D0;

    /* JADX INFO: renamed from: E */
    private C3886c f21157E;

    /* JADX INFO: renamed from: E0 */
    private boolean f21158E0;

    /* JADX INFO: renamed from: F */
    private ColorStateList f21159F;

    /* JADX INFO: renamed from: F0 */
    private ValueAnimator f21160F0;

    /* JADX INFO: renamed from: G */
    private ColorStateList f21161G;

    /* JADX INFO: renamed from: G0 */
    private boolean f21162G0;

    /* JADX INFO: renamed from: H */
    private ColorStateList f21163H;

    /* JADX INFO: renamed from: H0 */
    private boolean f21164H0;

    /* JADX INFO: renamed from: I */
    private ColorStateList f21165I;

    /* JADX INFO: renamed from: I0 */
    private boolean f21166I0;

    /* JADX INFO: renamed from: J */
    private boolean f21167J;

    /* JADX INFO: renamed from: K */
    private CharSequence f21168K;

    /* JADX INFO: renamed from: L */
    private boolean f21169L;

    /* JADX INFO: renamed from: M */
    private C6671h f21170M;

    /* JADX INFO: renamed from: N */
    private C6671h f21171N;

    /* JADX INFO: renamed from: O */
    private StateListDrawable f21172O;

    /* JADX INFO: renamed from: P */
    private boolean f21173P;

    /* JADX INFO: renamed from: Q */
    private C6671h f21174Q;

    /* JADX INFO: renamed from: R */
    private C6671h f21175R;

    /* JADX INFO: renamed from: S */
    private C6675l f21176S;

    /* JADX INFO: renamed from: T */
    private boolean f21177T;

    /* JADX INFO: renamed from: U */
    private final int f21178U;

    /* JADX INFO: renamed from: V */
    private int f21179V;

    /* JADX INFO: renamed from: W */
    private int f21180W;

    /* JADX INFO: renamed from: a */
    private final FrameLayout f21181a;

    /* JADX INFO: renamed from: a0 */
    private int f21182a0;

    /* JADX INFO: renamed from: b */
    private final C5278z f21183b;

    /* JADX INFO: renamed from: b0 */
    private int f21184b0;

    /* JADX INFO: renamed from: c */
    private final C5270r f21185c;

    /* JADX INFO: renamed from: c0 */
    private int f21186c0;

    /* JADX INFO: renamed from: d */
    private final int f21187d;

    /* JADX INFO: renamed from: d0 */
    private int f21188d0;

    /* JADX INFO: renamed from: e */
    EditText f21189e;

    /* JADX INFO: renamed from: e0 */
    private int f21190e0;

    /* JADX INFO: renamed from: f */
    private CharSequence f21191f;

    /* JADX INFO: renamed from: f0 */
    private final Rect f21192f0;

    /* JADX INFO: renamed from: g0 */
    private final Rect f21193g0;

    /* JADX INFO: renamed from: h0 */
    private final RectF f21194h0;

    /* JADX INFO: renamed from: i */
    private int f21195i;

    /* JADX INFO: renamed from: i0 */
    private Typeface f21196i0;

    /* JADX INFO: renamed from: j0 */
    private Drawable f21197j0;

    /* JADX INFO: renamed from: k0 */
    private int f21198k0;

    /* JADX INFO: renamed from: l0 */
    private final LinkedHashSet f21199l0;

    /* JADX INFO: renamed from: m0 */
    private Drawable f21200m0;

    /* JADX INFO: renamed from: n */
    private int f21201n;

    /* JADX INFO: renamed from: n0 */
    private int f21202n0;

    /* JADX INFO: renamed from: o */
    private int f21203o;

    /* JADX INFO: renamed from: o0 */
    private Drawable f21204o0;

    /* JADX INFO: renamed from: p */
    private int f21205p;

    /* JADX INFO: renamed from: p0 */
    private ColorStateList f21206p0;

    /* JADX INFO: renamed from: q */
    private final C5273u f21207q;

    /* JADX INFO: renamed from: q0 */
    private ColorStateList f21208q0;

    /* JADX INFO: renamed from: r */
    boolean f21209r;

    /* JADX INFO: renamed from: r0 */
    private int f21210r0;

    /* JADX INFO: renamed from: s */
    private int f21211s;

    /* JADX INFO: renamed from: s0 */
    private int f21212s0;

    /* JADX INFO: renamed from: t */
    private boolean f21213t;

    /* JADX INFO: renamed from: t0 */
    private int f21214t0;

    /* JADX INFO: renamed from: u */
    private InterfaceC5250f f21215u;

    /* JADX INFO: renamed from: u0 */
    private ColorStateList f21216u0;

    /* JADX INFO: renamed from: v */
    private TextView f21217v;

    /* JADX INFO: renamed from: v0 */
    private int f21218v0;

    /* JADX INFO: renamed from: w */
    private int f21219w;

    /* JADX INFO: renamed from: w0 */
    private int f21220w0;

    /* JADX INFO: renamed from: x */
    private int f21221x;

    /* JADX INFO: renamed from: x0 */
    private int f21222x0;

    /* JADX INFO: renamed from: y */
    private CharSequence f21223y;

    /* JADX INFO: renamed from: y0 */
    private int f21224y0;

    /* JADX INFO: renamed from: z */
    private boolean f21225z;

    /* JADX INFO: renamed from: z0 */
    private int f21226z0;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5246b extends C1622a {
        C5246b() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6892U0(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC5247c implements Runnable {
        RunnableC5247c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f21185c.m23567h();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5248d implements ValueAnimator.AnimatorUpdateListener {
        C5248d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f21154C0.m23202j0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C5249e extends C1622a {

        /* JADX INFO: renamed from: d */
        private final TextInputLayout f21233d;

        public C5249e(TextInputLayout textInputLayout) {
            this.f21233d = textInputLayout;
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            EditText editText = this.f21233d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f21233d.getHint();
            CharSequence error = this.f21233d.getError();
            CharSequence placeholderText = this.f21233d.getPlaceholderText();
            int counterMaxLength = this.f21233d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f21233d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM23446Q = this.f21233d.m23446Q();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f21233d.f21183b.m23676A(c1759i);
            if (!zIsEmpty) {
                c1759i.m6884Q0(text);
            } else if (!TextUtils.isEmpty(string)) {
                c1759i.m6884Q0(string);
                if (!zM23446Q && placeholderText != null) {
                    c1759i.m6884Q0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c1759i.m6884Q0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                c1759i.m6941z0(string);
                c1759i.m6876M0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c1759i.m6857C0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                c1759i.m6934v0(error);
            }
            View viewM23649t = this.f21233d.f21207q.m23649t();
            if (viewM23649t != null) {
                c1759i.m6853A0(viewM23649t);
            }
            this.f21233d.f21185c.m23574m().mo23513o(view, c1759i);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: h */
        public void mo6224h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo6224h(view, accessibilityEvent);
            this.f21233d.f21185c.m23574m().mo23514p(view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5250f {
        /* JADX INFO: renamed from: a */
        int mo23375a(Editable editable);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5251g {
        /* JADX INFO: renamed from: a */
        void mo23458a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C5252h extends AbstractC2105a {
        public static final Parcelable.Creator<C5252h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        CharSequence f21234c;

        /* JADX INFO: renamed from: d */
        boolean f21235d;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5252h createFromParcel(Parcel parcel) {
                return new C5252h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5252h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5252h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5252h[] newArray(int i10) {
                return new C5252h[i10];
            }
        }

        C5252h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f21234c) + "}";
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f21234c, parcel, i10);
            parcel.writeInt(this.f21235d ? 1 : 0);
        }

        C5252h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21234c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f21235d = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5907K);
    }

    /* JADX INFO: renamed from: A */
    private void m23377A(boolean z10) {
        ValueAnimator valueAnimator = this.f21160F0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f21160F0.cancel();
        }
        if (z10 && this.f21158E0) {
            m23453m(1.0f);
        } else {
            this.f21154C0.m23202j0(1.0f);
        }
        this.f21152B0 = false;
        if (m23381C()) {
            m23396W();
        }
        m23441z0();
        this.f21183b.m23687l(false);
        this.f21185c.m23542H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public void m23378A0(Editable editable) {
        if (this.f21215u.mo23375a(editable) != 0 || this.f21152B0) {
            m23391M();
        } else {
            m23410g0();
        }
    }

    /* JADX INFO: renamed from: B */
    private C3886c m23379B() {
        C3886c c3886c = new C3886c();
        c3886c.mo17611Y(AbstractC3992d.m18204f(getContext(), AbstractC1785a.f5931w, 87));
        c3886c.mo17614a0(AbstractC3992d.m18205g(getContext(), AbstractC1785a.f5898B, AbstractC1910a.f6817a));
        return c3886c;
    }

    /* JADX INFO: renamed from: B0 */
    private void m23380B0(boolean z10, boolean z11) {
        int defaultColor = this.f21216u0.getDefaultColor();
        int colorForState = this.f21216u0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f21216u0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f21188d0 = colorForState2;
        } else if (z11) {
            this.f21188d0 = colorForState;
        } else {
            this.f21188d0 = defaultColor;
        }
    }

    /* JADX INFO: renamed from: C */
    private boolean m23381C() {
        return this.f21167J && !TextUtils.isEmpty(this.f21168K) && (this.f21170M instanceof AbstractC5260h);
    }

    /* JADX INFO: renamed from: D */
    private void m23382D() {
        Iterator it = this.f21199l0.iterator();
        while (it.hasNext()) {
            ((InterfaceC5251g) it.next()).mo23458a(this);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m23383E(Canvas canvas) {
        C6671h c6671h;
        if (this.f21175R == null || (c6671h = this.f21174Q) == null) {
            return;
        }
        c6671h.draw(canvas);
        if (this.f21189e.isFocused()) {
            Rect bounds = this.f21175R.getBounds();
            Rect bounds2 = this.f21174Q.getBounds();
            float fM23182B = this.f21154C0.m23182B();
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC1910a.m7386c(iCenterX, bounds2.left, fM23182B);
            bounds.right = AbstractC1910a.m7386c(iCenterX, bounds2.right, fM23182B);
            this.f21175R.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m23384F(Canvas canvas) {
        if (this.f21167J) {
            this.f21154C0.m23203k(canvas);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m23385G(boolean z10) {
        ValueAnimator valueAnimator = this.f21160F0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f21160F0.cancel();
        }
        if (z10 && this.f21158E0) {
            m23453m(0.0f);
        } else {
            this.f21154C0.m23202j0(0.0f);
        }
        if (m23381C() && ((AbstractC5260h) this.f21170M).m23485t0()) {
            m23440z();
        }
        this.f21152B0 = true;
        m23391M();
        this.f21183b.m23687l(true);
        this.f21185c.m23542H(true);
    }

    /* JADX INFO: renamed from: H */
    private C6671h m23386H(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC1787c.f5962V);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f21189e;
        float popupElevation = editText instanceof C5274v ? ((C5274v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(AbstractC1787c.f5982o);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(AbstractC1787c.f5960T);
        C6675l c6675lM29325m = C6675l.m29278a().m29319C(f10).m29323G(f10).m29332u(dimensionPixelOffset).m29336y(dimensionPixelOffset).m29325m();
        EditText editText2 = this.f21189e;
        C6671h c6671hM29227r = C6671h.m29227r(getContext(), popupElevation, editText2 instanceof C5274v ? ((C5274v) editText2).getDropDownBackgroundTintList() : null);
        c6671hM29227r.setShapeAppearanceModel(c6675lM29325m);
        c6671hM29227r.m29253d0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return c6671hM29227r;
    }

    /* JADX INFO: renamed from: I */
    private static Drawable m23387I(C6671h c6671h, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC2753a.m10692j(i11, i10, 0.1f), i10}), c6671h, c6671h);
    }

    /* JADX INFO: renamed from: J */
    private int m23388J(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f21189e.getCompoundPaddingLeft() : this.f21185c.m23592y();
        } else {
            compoundPaddingLeft = this.f21183b.m23680c();
        }
        return i10 + compoundPaddingLeft;
    }

    /* JADX INFO: renamed from: K */
    private int m23389K(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f21189e.getCompoundPaddingRight() : this.f21183b.m23680c();
        } else {
            compoundPaddingRight = this.f21185c.m23592y();
        }
        return i10 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: L */
    private static Drawable m23390L(Context context, C6671h c6671h, int i10, int[][] iArr) {
        int iM10685c = AbstractC2753a.m10685c(context, AbstractC1785a.f5913e, "TextInputLayout");
        C6671h c6671h2 = new C6671h(c6671h.m29238G());
        int iM10692j = AbstractC2753a.m10692j(i10, iM10685c, 0.1f);
        c6671h2.m29250a0(new ColorStateList(iArr, new int[]{iM10692j, 0}));
        c6671h2.setTint(iM10685c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM10692j, iM10685c});
        C6671h c6671h3 = new C6671h(c6671h.m29238G());
        c6671h3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c6671h2, c6671h3), c6671h});
    }

    /* JADX INFO: renamed from: M */
    private void m23391M() {
        TextView textView = this.f21149A;
        if (textView == null || !this.f21225z) {
            return;
        }
        textView.setText((CharSequence) null);
        AbstractC3901r.m17641a(this.f21181a, this.f21157E);
        this.f21149A.setVisibility(4);
    }

    /* JADX INFO: renamed from: R */
    private boolean m23392R() {
        return getHintMaxLines() == 1;
    }

    /* JADX INFO: renamed from: S */
    private boolean m23393S() {
        if (m23450d0()) {
            return true;
        }
        return this.f21217v != null && this.f21213t;
    }

    /* JADX INFO: renamed from: U */
    private boolean m23394U() {
        return this.f21179V == 1 && this.f21189e.getMinLines() <= 1;
    }

    /* JADX INFO: renamed from: V */
    private void m23395V() {
        m23425q();
        m23456s0();
        m23442C0();
        m23412h0();
        m23418l();
        if (this.f21179V != 0) {
            m23434v0();
        }
        m23402b0();
    }

    /* JADX INFO: renamed from: W */
    private void m23396W() {
        if (m23381C()) {
            RectF rectF = this.f21194h0;
            this.f21154C0.m23209o(rectF, this.f21189e.getWidth(), this.f21189e.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m23424p(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f21182a0);
            rectF.top = 0.0f;
            ((AbstractC5260h) this.f21170M).m23488w0(rectF);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m23397X() {
        if (!m23381C() || this.f21152B0) {
            return;
        }
        m23440z();
        m23396W();
    }

    /* JADX INFO: renamed from: Y */
    private static void m23398Y(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                m23398Y((ViewGroup) childAt, z10);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m23400a0() {
        TextView textView = this.f21149A;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m23402b0() {
        EditText editText = this.f21189e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f21179V;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m23403c(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m23406e0() {
        return (this.f21185c.m23541G() || ((this.f21185c.m23538A() && m23443N()) || this.f21185c.m23589w() != null)) && this.f21185c.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m23408f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f21183b.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: g0 */
    private void m23410g0() {
        if (this.f21149A == null || !this.f21225z || TextUtils.isEmpty(this.f21223y)) {
            return;
        }
        this.f21149A.setText(this.f21223y);
        AbstractC3901r.m17641a(this.f21181a, this.f21155D);
        this.f21149A.setVisibility(0);
        this.f21149A.bringToFront();
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f21189e;
        if (!(editText instanceof AutoCompleteTextView) || AbstractC5269q.m23516a(editText)) {
            return this.f21170M;
        }
        int iM10686d = AbstractC2753a.m10686d(this.f21189e, AbstractC6390a.f24287t);
        int i10 = this.f21179V;
        if (i10 == 2) {
            return m23390L(getContext(), this.f21170M, iM10686d, f21148K0);
        }
        if (i10 == 1) {
            return m23387I(this.f21170M, this.f21190e0, iM10686d, f21148K0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f21172O == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f21172O = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f21172O.addState(new int[0], m23386H(false));
        }
        return this.f21172O;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f21171N == null) {
            this.f21171N = m23386H(true);
        }
        return this.f21171N;
    }

    /* JADX INFO: renamed from: h0 */
    private void m23412h0() {
        if (this.f21179V == 1) {
            if (AbstractC6011c.m25558h(getContext())) {
                this.f21180W = getResources().getDimensionPixelSize(AbstractC1787c.f5941A);
            } else if (AbstractC6011c.m25557g(getContext())) {
                this.f21180W = getResources().getDimensionPixelSize(AbstractC1787c.f5993z);
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m23414i0(Rect rect) {
        C6671h c6671h = this.f21174Q;
        if (c6671h != null) {
            int i10 = rect.bottom;
            c6671h.setBounds(rect.left, i10 - this.f21184b0, rect.right, i10);
        }
        C6671h c6671h2 = this.f21175R;
        if (c6671h2 != null) {
            int i11 = rect.bottom;
            c6671h2.setBounds(rect.left, i11 - this.f21186c0, rect.right, i11);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m23415j0(int i10) {
        this.f21154C0.m23214s0(i10);
        Rect rect = this.f21192f0;
        AbstractC5216b.m23221a(this, this.f21189e, rect);
        this.f21154C0.m23189S(m23428s(rect));
        m23434v0();
        m23418l();
        m23430t0(i10);
    }

    /* JADX INFO: renamed from: k */
    private void m23416k() {
        TextView textView = this.f21149A;
        if (textView != null) {
            this.f21181a.addView(textView);
            this.f21149A.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m23417k0() {
        if (this.f21217v != null) {
            EditText editText = this.f21189e;
            m23452l0(editText == null ? null : editText.getText());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m23418l() {
        if (this.f21189e == null || this.f21179V != 1) {
            return;
        }
        if (!m23392R()) {
            EditText editText = this.f21189e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.f21154C0.m23213q() + this.f21187d), this.f21189e.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC1787c.f5989v));
        } else if (AbstractC6011c.m25558h(getContext())) {
            EditText editText2 = this.f21189e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(AbstractC1787c.f5992y), this.f21189e.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC1787c.f5991x));
        } else if (AbstractC6011c.m25557g(getContext())) {
            EditText editText3 = this.f21189e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(AbstractC1787c.f5990w), this.f21189e.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC1787c.f5989v));
        }
    }

    /* JADX INFO: renamed from: m0 */
    private static void m23419m0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? AbstractC1792h.f6066c : AbstractC1792h.f6065b, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: n */
    private void m23420n() {
        C6671h c6671h = this.f21170M;
        if (c6671h == null) {
            return;
        }
        C6675l c6675lM29238G = c6671h.m29238G();
        C6675l c6675l = this.f21176S;
        if (c6675lM29238G != c6675l) {
            this.f21170M.setShapeAppearanceModel(c6675l);
        }
        if (m23436x()) {
            this.f21170M.m29256g0(this.f21182a0, this.f21188d0);
        }
        int iM23426r = m23426r();
        this.f21190e0 = iM23426r;
        this.f21170M.m29250a0(ColorStateList.valueOf(iM23426r));
        m23422o();
        m23456s0();
    }

    /* JADX INFO: renamed from: n0 */
    private void m23421n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f21217v;
        if (textView != null) {
            m23449c0(textView, this.f21213t ? this.f21219w : this.f21221x);
            if (!this.f21213t && (colorStateList2 = this.f21159F) != null) {
                this.f21217v.setTextColor(colorStateList2);
            }
            if (!this.f21213t || (colorStateList = this.f21161G) == null) {
                return;
            }
            this.f21217v.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m23422o() {
        if (this.f21174Q == null || this.f21175R == null) {
            return;
        }
        if (m23438y()) {
            this.f21174Q.m29250a0(this.f21189e.isFocused() ? ColorStateList.valueOf(this.f21210r0) : ColorStateList.valueOf(this.f21188d0));
            this.f21175R.m29250a0(ColorStateList.valueOf(this.f21188d0));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: o0 */
    private void m23423o0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM10689g = this.f21163H;
        if (colorStateListM10689g == null) {
            colorStateListM10689g = AbstractC2753a.m10689g(getContext(), AbstractC6390a.f24286s);
        }
        EditText editText = this.f21189e;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = AbstractC0428a.m1628r(this.f21189e.getTextCursorDrawable()).mutate();
        if (m23393S() && (colorStateList = this.f21165I) != null) {
            colorStateListM10689g = colorStateList;
        }
        drawableMutate.setTintList(colorStateListM10689g);
    }

    /* JADX INFO: renamed from: p */
    private void m23424p(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f21178U;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    /* JADX INFO: renamed from: q */
    private void m23425q() {
        int i10 = this.f21179V;
        if (i10 == 0) {
            this.f21170M = null;
            this.f21174Q = null;
            this.f21175R = null;
            return;
        }
        if (i10 == 1) {
            this.f21170M = new C6671h(this.f21176S);
            this.f21174Q = new C6671h();
            this.f21175R = new C6671h();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f21179V + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f21167J || (this.f21170M instanceof AbstractC5260h)) {
                this.f21170M = new C6671h(this.f21176S);
            } else {
                this.f21170M = AbstractC5260h.m23484s0(this.f21176S);
            }
            this.f21174Q = null;
            this.f21175R = null;
        }
    }

    /* JADX INFO: renamed from: r */
    private int m23426r() {
        return this.f21179V == 1 ? AbstractC2753a.m10691i(AbstractC2753a.m10687e(this, AbstractC1785a.f5913e, 0), this.f21190e0) : this.f21190e0;
    }

    /* JADX INFO: renamed from: r0 */
    private void m23427r0() {
        this.f21189e.setBackground(getEditTextBoxBackground());
    }

    /* JADX INFO: renamed from: s */
    private Rect m23428s(Rect rect) {
        if (this.f21189e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f21193g0;
        boolean zM23277g = AbstractC5228n.m23277g(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f21179V;
        if (i10 == 1) {
            rect2.left = m23388J(rect.left, zM23277g);
            rect2.top = rect.top + this.f21180W;
            rect2.right = m23389K(rect.right, zM23277g);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = m23388J(rect.left, zM23277g);
            rect2.top = getPaddingTop();
            rect2.right = m23389K(rect.right, zM23277g);
            return rect2;
        }
        rect2.left = rect.left + this.f21189e.getPaddingLeft();
        rect2.top = rect.top - m23435w();
        rect2.right = rect.right - this.f21189e.getPaddingRight();
        return rect2;
    }

    private void setEditText(EditText editText) {
        if (this.f21189e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f21189e = editText;
        int i10 = this.f21195i;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f21203o);
        }
        int i11 = this.f21201n;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f21205p);
        }
        this.f21173P = false;
        m23395V();
        setTextInputAccessibilityDelegate(new C5249e(this));
        this.f21154C0.m23212p0(this.f21189e.getTypeface());
        this.f21154C0.m23201h0(this.f21189e.getTextSize());
        this.f21154C0.m23198d0(this.f21189e.getLetterSpacing());
        int gravity = this.f21189e.getGravity();
        this.f21154C0.m23193X((gravity & (-113)) | 48);
        this.f21154C0.m23200g0(gravity);
        this.f21150A0 = editText.getMinimumHeight();
        this.f21189e.addTextChangedListener(new C5245a(editText));
        if (this.f21206p0 == null) {
            this.f21206p0 = this.f21189e.getHintTextColors();
        }
        if (this.f21167J) {
            if (TextUtils.isEmpty(this.f21168K)) {
                CharSequence hint = this.f21189e.getHint();
                this.f21191f = hint;
                setHint(hint);
                this.f21189e.setHint((CharSequence) null);
            }
            this.f21169L = true;
        }
        m23423o0();
        if (this.f21217v != null) {
            m23452l0(this.f21189e.getText());
        }
        m23455q0();
        this.f21207q.m23640f();
        this.f21183b.bringToFront();
        this.f21185c.bringToFront();
        m23382D();
        this.f21185c.m23591x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m23437x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f21168K)) {
            return;
        }
        this.f21168K = charSequence;
        this.f21154C0.m23208n0(charSequence);
        if (this.f21152B0) {
            return;
        }
        m23396W();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f21225z == z10) {
            return;
        }
        if (z10) {
            m23416k();
        } else {
            m23400a0();
            this.f21149A = null;
        }
        this.f21225z = z10;
    }

    /* JADX INFO: renamed from: t */
    private int m23429t(Rect rect, Rect rect2, float f10) {
        return m23394U() ? (int) (rect2.top + f10) : rect.bottom - this.f21189e.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: t0 */
    private void m23430t0(int i10) {
        if (this.f21189e == null) {
            return;
        }
        float fM23219z = this.f21154C0.m23219z();
        float height = 0.0f;
        if (this.f21223y != null) {
            TextPaint textPaint = new TextPaint(129);
            textPaint.set(this.f21149A.getPaint());
            textPaint.setTextSize(this.f21149A.getTextSize());
            textPaint.setTypeface(this.f21149A.getTypeface());
            textPaint.setLetterSpacing(this.f21149A.getLetterSpacing());
            StaticLayout staticLayoutM23233a = C5221g.m23232b(this.f21223y, textPaint, i10).m23238g(getLayoutDirection() == 1).m23237f(true).m23239h(this.f21149A.getLineSpacingExtra(), this.f21149A.getLineSpacingMultiplier()).m23241j(new InterfaceC5222h() { // from class: com.google.android.material.textfield.C
                @Override // com.google.android.material.internal.InterfaceC5222h
                /* JADX INFO: renamed from: a */
                public final void mo23242a(StaticLayout.Builder builder) {
                    builder.setBreakStrategy(this.f21144a.f21149A.getBreakStrategy());
                }
            }).m23233a();
            if (this.f21179V == 1) {
                height = this.f21187d + this.f21154C0.m23213q() + this.f21180W;
            }
            height += staticLayoutM23233a.getHeight();
        }
        float fMax = Math.max(fM23219z, height);
        if (this.f21189e.getMeasuredHeight() < fMax) {
            this.f21189e.setMinimumHeight(Math.round(fMax));
        }
    }

    /* JADX INFO: renamed from: u */
    private int m23431u(Rect rect, float f10) {
        if (m23394U()) {
            return (int) (rect.centerY() - (f10 / 2.0f));
        }
        return (rect.top + this.f21189e.getCompoundPaddingTop()) - ((this.f21179V != 0 || m23392R()) ? 0 : (int) (this.f21154C0.m23181A() / 2.0f));
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m23432u0() {
        int iMax;
        if (this.f21189e == null || this.f21189e.getMeasuredHeight() >= (iMax = Math.max(this.f21185c.getMeasuredHeight(), this.f21183b.getMeasuredHeight()))) {
            return false;
        }
        this.f21189e.setMinimumHeight(iMax);
        return true;
    }

    /* JADX INFO: renamed from: v */
    private Rect m23433v(Rect rect) {
        if (this.f21189e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f21193g0;
        float fM23181A = m23392R() ? this.f21154C0.m23181A() : this.f21154C0.m23218y() * this.f21154C0.m23216w();
        rect2.left = rect.left + this.f21189e.getCompoundPaddingLeft();
        rect2.top = m23431u(rect, fM23181A);
        rect2.right = rect.right - this.f21189e.getCompoundPaddingRight();
        rect2.bottom = m23429t(rect, rect2, fM23181A);
        return rect2;
    }

    /* JADX INFO: renamed from: v0 */
    private void m23434v0() {
        if (this.f21179V != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f21181a.getLayoutParams();
            int iM23435w = m23435w();
            if (iM23435w != layoutParams.topMargin) {
                layoutParams.topMargin = iM23435w;
                this.f21181a.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private int m23435w() {
        if (!this.f21167J) {
            return 0;
        }
        int i10 = this.f21179V;
        if (i10 == 0) {
            return (int) this.f21154C0.m23213q();
        }
        if (i10 != 2) {
            return 0;
        }
        return m23392R() ? (int) (this.f21154C0.m23213q() / 2.0f) : Math.max(0, (int) (this.f21154C0.m23213q() - (this.f21154C0.m23207n() / 2.0f)));
    }

    /* JADX INFO: renamed from: x */
    private boolean m23436x() {
        return this.f21179V == 2 && m23438y();
    }

    /* JADX INFO: renamed from: x0 */
    private void m23437x0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f21189e;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f21189e;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f21206p0;
        if (colorStateList2 != null) {
            this.f21154C0.m23187Q(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f21206p0;
            this.f21154C0.m23187Q(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f21226z0) : this.f21226z0));
        } else if (m23450d0()) {
            this.f21154C0.m23187Q(this.f21207q.m23647r());
        } else if (this.f21213t && (textView = this.f21217v) != null) {
            this.f21154C0.m23187Q(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f21208q0) != null) {
            this.f21154C0.m23192W(colorStateList);
        }
        if (z13 || !this.f21156D0 || (isEnabled() && z12)) {
            if (z11 || this.f21152B0) {
                m23377A(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f21152B0) {
            m23385G(z10);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m23438y() {
        return this.f21182a0 > -1 && this.f21188d0 != 0;
    }

    /* JADX INFO: renamed from: y0 */
    private void m23439y0() {
        EditText editText;
        if (this.f21149A == null || (editText = this.f21189e) == null) {
            return;
        }
        this.f21149A.setGravity(editText.getGravity());
        this.f21149A.setPadding(this.f21189e.getCompoundPaddingLeft(), this.f21189e.getCompoundPaddingTop(), this.f21189e.getCompoundPaddingRight(), this.f21189e.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: z */
    private void m23440z() {
        if (m23381C()) {
            ((AbstractC5260h) this.f21170M).m23486u0();
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m23441z0() {
        EditText editText = this.f21189e;
        m23378A0(editText == null ? null : editText.getText());
    }

    /* JADX INFO: renamed from: C0 */
    void m23442C0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f21170M == null || this.f21179V == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f21189e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f21189e) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f21188d0 = this.f21226z0;
        } else if (m23450d0()) {
            if (this.f21216u0 != null) {
                m23380B0(z11, z10);
            } else {
                this.f21188d0 = getErrorCurrentTextColors();
            }
        } else if (!this.f21213t || (textView = this.f21217v) == null) {
            if (z11) {
                this.f21188d0 = this.f21214t0;
            } else if (z10) {
                this.f21188d0 = this.f21212s0;
            } else {
                this.f21188d0 = this.f21210r0;
            }
        } else if (this.f21216u0 != null) {
            m23380B0(z11, z10);
        } else {
            this.f21188d0 = textView.getCurrentTextColor();
        }
        m23423o0();
        this.f21185c.m23543I();
        m23448Z();
        if (this.f21179V == 2) {
            int i10 = this.f21182a0;
            if (z11 && isEnabled()) {
                this.f21182a0 = this.f21186c0;
            } else {
                this.f21182a0 = this.f21184b0;
            }
            if (this.f21182a0 != i10) {
                m23397X();
            }
        }
        if (this.f21179V == 1) {
            if (!isEnabled()) {
                this.f21190e0 = this.f21220w0;
            } else if (z10 && !z11) {
                this.f21190e0 = this.f21224y0;
            } else if (z11) {
                this.f21190e0 = this.f21222x0;
            } else {
                this.f21190e0 = this.f21218v0;
            }
        }
        m23420n();
    }

    /* JADX INFO: renamed from: N */
    public boolean m23443N() {
        return this.f21185c.m23540F();
    }

    /* JADX INFO: renamed from: O */
    public boolean m23444O() {
        return this.f21207q.m23625A();
    }

    /* JADX INFO: renamed from: P */
    public boolean m23445P() {
        return this.f21207q.m23626B();
    }

    /* JADX INFO: renamed from: Q */
    final boolean m23446Q() {
        return this.f21152B0;
    }

    /* JADX INFO: renamed from: T */
    public boolean m23447T() {
        return this.f21169L;
    }

    /* JADX INFO: renamed from: Z */
    public void m23448Z() {
        this.f21183b.m23688m();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f21181a.addView(view, layoutParams2);
        this.f21181a.setLayoutParams(layoutParams);
        m23434v0();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: c0 */
    void m23449c0(TextView textView, int i10) {
        try {
            AbstractC3576i.m14783l(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        AbstractC3576i.m14783l(textView, AbstractC6398i.f24414a);
        textView.setTextColor(AbstractC9471b.m40255d(getContext(), AbstractC1786b.f5935a));
    }

    /* JADX INFO: renamed from: d0 */
    boolean m23450d0() {
        return this.f21207q.m23642l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f21189e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f21191f != null) {
            boolean z10 = this.f21169L;
            this.f21169L = false;
            CharSequence hint = editText.getHint();
            this.f21189e.setHint(this.f21191f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f21189e.setHint(hint);
                this.f21169L = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f21181a.getChildCount());
        for (int i11 = 0; i11 < this.f21181a.getChildCount(); i11++) {
            View childAt = this.f21181a.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f21189e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f21164H0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f21164H0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m23384F(canvas);
        m23383E(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f21162G0) {
            return;
        }
        this.f21162G0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C5215a c5215a = this.f21154C0;
        boolean zM23206m0 = c5215a != null ? c5215a.m23206m0(drawableState) : false;
        if (this.f21189e != null) {
            m23457w0(isLaidOut() && isEnabled());
        }
        m23455q0();
        m23442C0();
        if (zM23206m0) {
            invalidate();
        }
        this.f21162G0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f21189e;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m23435w() : super.getBaseline();
    }

    C6671h getBoxBackground() {
        int i10 = this.f21179V;
        if (i10 == 1 || i10 == 2) {
            return this.f21170M;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f21190e0;
    }

    public int getBoxBackgroundMode() {
        return this.f21179V;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f21180W;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return AbstractC5228n.m23277g(this) ? this.f21176S.m29288j().mo29192a(this.f21194h0) : this.f21176S.m29290l().mo29192a(this.f21194h0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return AbstractC5228n.m23277g(this) ? this.f21176S.m29290l().mo29192a(this.f21194h0) : this.f21176S.m29288j().mo29192a(this.f21194h0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return AbstractC5228n.m23277g(this) ? this.f21176S.m29295r().mo29192a(this.f21194h0) : this.f21176S.m29297t().mo29192a(this.f21194h0);
    }

    public float getBoxCornerRadiusTopStart() {
        return AbstractC5228n.m23277g(this) ? this.f21176S.m29297t().mo29192a(this.f21194h0) : this.f21176S.m29295r().mo29192a(this.f21194h0);
    }

    public int getBoxStrokeColor() {
        return this.f21214t0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f21216u0;
    }

    public int getBoxStrokeWidth() {
        return this.f21184b0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f21186c0;
    }

    public int getCounterMaxLength() {
        return this.f21211s;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f21209r && this.f21213t && (textView = this.f21217v) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f21161G;
    }

    public ColorStateList getCounterTextColor() {
        return this.f21159F;
    }

    public ColorStateList getCursorColor() {
        return this.f21163H;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f21165I;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f21206p0;
    }

    public EditText getEditText() {
        return this.f21189e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f21185c.m23572l();
    }

    public Drawable getEndIconDrawable() {
        return this.f21185c.m23576n();
    }

    public int getEndIconMinSize() {
        return this.f21185c.m23578o();
    }

    public int getEndIconMode() {
        return this.f21185c.m23580p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f21185c.m23582q();
    }

    CheckableImageButton getEndIconView() {
        return this.f21185c.m23584r();
    }

    public CharSequence getError() {
        if (this.f21207q.m23625A()) {
            return this.f21207q.m23645p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f21207q.m23643n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f21207q.m23644o();
    }

    public int getErrorCurrentTextColors() {
        return this.f21207q.m23646q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f21185c.m23586s();
    }

    public CharSequence getHelperText() {
        if (this.f21207q.m23626B()) {
            return this.f21207q.m23648s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f21207q.m23650u();
    }

    public CharSequence getHint() {
        if (this.f21167J) {
            return this.f21168K;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f21154C0.m23213q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f21154C0.m23215t();
    }

    public int getHintMaxLines() {
        return this.f21154C0.m23217x();
    }

    public ColorStateList getHintTextColor() {
        return this.f21208q0;
    }

    public InterfaceC5250f getLengthCounter() {
        return this.f21215u;
    }

    public int getMaxEms() {
        return this.f21201n;
    }

    public int getMaxWidth() {
        return this.f21205p;
    }

    public int getMinEms() {
        return this.f21195i;
    }

    public int getMinWidth() {
        return this.f21203o;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f21185c.m23587u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f21185c.m23588v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f21225z) {
            return this.f21223y;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f21153C;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f21151B;
    }

    public CharSequence getPrefixText() {
        return this.f21183b.m23678a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f21183b.m23679b();
    }

    public TextView getPrefixTextView() {
        return this.f21183b.m23681d();
    }

    public C6675l getShapeAppearanceModel() {
        return this.f21176S;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f21183b.m23682e();
    }

    public Drawable getStartIconDrawable() {
        return this.f21183b.m23683f();
    }

    public int getStartIconMinSize() {
        return this.f21183b.m23684g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f21183b.m23685h();
    }

    public CharSequence getSuffixText() {
        return this.f21185c.m23589w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f21185c.m23590x();
    }

    public TextView getSuffixTextView() {
        return this.f21185c.m23593z();
    }

    public Typeface getTypeface() {
        return this.f21196i0;
    }

    /* JADX INFO: renamed from: j */
    public void m23451j(InterfaceC5251g interfaceC5251g) {
        this.f21199l0.add(interfaceC5251g);
        if (this.f21189e != null) {
            interfaceC5251g.mo23458a(this);
        }
    }

    /* JADX INFO: renamed from: l0 */
    void m23452l0(Editable editable) {
        int iMo23375a = this.f21215u.mo23375a(editable);
        boolean z10 = this.f21213t;
        int i10 = this.f21211s;
        if (i10 == -1) {
            this.f21217v.setText(String.valueOf(iMo23375a));
            this.f21217v.setContentDescription(null);
            this.f21213t = false;
        } else {
            this.f21213t = iMo23375a > i10;
            m23419m0(getContext(), this.f21217v, iMo23375a, this.f21211s, this.f21213t);
            if (z10 != this.f21213t) {
                m23421n0();
            }
            this.f21217v.setText(C1277a.m4791c().m4798j(getContext().getString(AbstractC1792h.f6067d, Integer.valueOf(iMo23375a), Integer.valueOf(this.f21211s))));
        }
        if (this.f21189e == null || z10 == this.f21213t) {
            return;
        }
        m23457w0(false);
        m23442C0();
        m23455q0();
    }

    /* JADX INFO: renamed from: m */
    void m23453m(float f10) {
        if (this.f21154C0.m23182B() == f10) {
            return;
        }
        if (this.f21160F0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f21160F0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC3992d.m18205g(getContext(), AbstractC1785a.f5897A, AbstractC1910a.f6818b));
            this.f21160F0.setDuration(AbstractC3992d.m18204f(getContext(), AbstractC1785a.f5930v, 167));
            this.f21160F0.addUpdateListener(new C5248d());
        }
        this.f21160F0.setFloatValues(this.f21154C0.m23182B(), f10);
        this.f21160F0.start();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f21154C0.m23184L(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f21185c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f21166I0 = false;
        boolean zM23432u0 = m23432u0();
        boolean zM23454p0 = m23454p0();
        if (zM23432u0 || zM23454p0) {
            this.f21189e.post(new Runnable() { // from class: com.google.android.material.textfield.A
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21143a.f21189e.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f21189e;
        if (editText != null) {
            Rect rect = this.f21192f0;
            AbstractC5216b.m23221a(this, editText, rect);
            m23414i0(rect);
            if (this.f21167J) {
                this.f21154C0.m23201h0(this.f21189e.getTextSize());
                int gravity = this.f21189e.getGravity();
                this.f21154C0.m23193X((gravity & (-113)) | 48);
                this.f21154C0.m23200g0(gravity);
                this.f21154C0.m23189S(m23428s(rect));
                this.f21154C0.m23197c0(m23433v(rect));
                this.f21154C0.m23185N();
                if (!m23381C() || this.f21152B0) {
                    return;
                }
                m23396W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f21166I0) {
            this.f21185c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f21166I0 = true;
        }
        m23439y0();
        this.f21185c.m23591x0();
        if (m23392R()) {
            return;
        }
        m23415j0((this.f21189e.getMeasuredWidth() - this.f21189e.getCompoundPaddingLeft()) - this.f21189e.getCompoundPaddingRight());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5252h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5252h c5252h = (C5252h) parcelable;
        super.onRestoreInstanceState(c5252h.m8120a());
        setError(c5252h.f21234c);
        if (c5252h.f21235d) {
            post(new RunnableC5247c());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f21177T) {
            float fMo29192a = this.f21176S.m29295r().mo29192a(this.f21194h0);
            float fMo29192a2 = this.f21176S.m29297t().mo29192a(this.f21194h0);
            C6675l c6675lM29325m = C6675l.m29278a().m29318B(this.f21176S.m29296s()).m29322F(this.f21176S.m29294q()).m29331t(this.f21176S.m29289k()).m29335x(this.f21176S.m29287i()).m29319C(fMo29192a2).m29323G(fMo29192a).m29332u(this.f21176S.m29290l().mo29192a(this.f21194h0)).m29336y(this.f21176S.m29288j().mo29192a(this.f21194h0)).m29325m();
            this.f21177T = z10;
            setShapeAppearanceModel(c6675lM29325m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C5252h c5252h = new C5252h(super.onSaveInstanceState());
        if (m23450d0()) {
            c5252h.f21234c = getError();
        }
        c5252h.f21235d = this.f21185c.m23539E();
        return c5252h;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX INFO: renamed from: p0 */
    boolean m23454p0() {
        boolean z10;
        if (this.f21189e == null) {
            return false;
        }
        boolean z11 = true;
        if (m23408f0()) {
            int measuredWidth = this.f21183b.getMeasuredWidth() - this.f21189e.getPaddingLeft();
            if (this.f21197j0 == null || this.f21198k0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f21197j0 = colorDrawable;
                this.f21198k0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f21189e.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f21197j0;
            if (drawable != drawable2) {
                this.f21189e.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f21197j0 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f21189e.getCompoundDrawablesRelative();
            this.f21189e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.f21197j0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (m23406e0()) {
            int measuredWidth2 = this.f21185c.m23593z().getMeasuredWidth() - this.f21189e.getPaddingRight();
            CheckableImageButton checkableImageButtonM23570k = this.f21185c.m23570k();
            if (checkableImageButtonM23570k != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM23570k.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) checkableImageButtonM23570k.getLayoutParams()).getMarginStart();
            }
            Drawable[] compoundDrawablesRelative3 = this.f21189e.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f21200m0;
            if (drawable3 != null && this.f21202n0 != measuredWidth2) {
                this.f21202n0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f21189e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f21200m0, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f21200m0 = colorDrawable2;
                this.f21202n0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.f21200m0;
            if (drawable4 != drawable5) {
                this.f21204o0 = drawable4;
                this.f21189e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.f21200m0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f21189e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f21200m0) {
                this.f21189e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f21204o0, compoundDrawablesRelative4[3]);
            } else {
                z11 = z10;
            }
            this.f21200m0 = null;
            return z11;
        }
        return z10;
    }

    /* JADX INFO: renamed from: q0 */
    void m23455q0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f21189e;
        if (editText == null || this.f21179V != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (AbstractC3391H.m13434a(background)) {
            background = background.mutate();
        }
        if (m23450d0()) {
            background.setColorFilter(C3437k.m13759e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f21213t && (textView = this.f21217v) != null) {
            background.setColorFilter(C3437k.m13759e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            AbstractC0428a.m1613c(background);
            this.f21189e.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: s0 */
    void m23456s0() {
        EditText editText = this.f21189e;
        if (editText == null || this.f21170M == null) {
            return;
        }
        if ((this.f21173P || editText.getBackground() == null) && this.f21179V != 0) {
            m23427r0();
            this.f21173P = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f21190e0 != i10) {
            this.f21190e0 = i10;
            this.f21218v0 = i10;
            this.f21222x0 = i10;
            this.f21224y0 = i10;
            m23420n();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(AbstractC9471b.m40255d(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f21218v0 = defaultColor;
        this.f21190e0 = defaultColor;
        this.f21220w0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f21222x0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f21224y0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m23420n();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f21179V) {
            return;
        }
        this.f21179V = i10;
        if (this.f21189e != null) {
            m23395V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f21180W = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f21176S = this.f21176S.m29300w().m29317A(i10, this.f21176S.m29295r()).m29321E(i10, this.f21176S.m29297t()).m29330s(i10, this.f21176S.m29288j()).m29334w(i10, this.f21176S.m29290l()).m29325m();
        m23420n();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f21214t0 != i10) {
            this.f21214t0 = i10;
            m23442C0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f21210r0 = colorStateList.getDefaultColor();
            this.f21226z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f21212s0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f21214t0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f21214t0 != colorStateList.getDefaultColor()) {
            this.f21214t0 = colorStateList.getDefaultColor();
        }
        m23442C0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f21216u0 != colorStateList) {
            this.f21216u0 = colorStateList;
            m23442C0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f21184b0 = i10;
        m23442C0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f21186c0 = i10;
        m23442C0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f21209r != z10) {
            if (z10) {
                C3385C c3385c = new C3385C(getContext());
                this.f21217v = c3385c;
                c3385c.setId(AbstractC1789e.f6012J);
                Typeface typeface = this.f21196i0;
                if (typeface != null) {
                    this.f21217v.setTypeface(typeface);
                }
                this.f21217v.setMaxLines(1);
                this.f21207q.m23639e(this.f21217v, 2);
                ((ViewGroup.MarginLayoutParams) this.f21217v.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(AbstractC1787c.f5968a0));
                m23421n0();
                m23417k0();
            } else {
                this.f21207q.m23627C(this.f21217v, 2);
                this.f21217v = null;
            }
            this.f21209r = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f21211s != i10) {
            if (i10 > 0) {
                this.f21211s = i10;
            } else {
                this.f21211s = -1;
            }
            if (this.f21209r) {
                m23417k0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f21219w != i10) {
            this.f21219w = i10;
            m23421n0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f21161G != colorStateList) {
            this.f21161G = colorStateList;
            m23421n0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f21221x != i10) {
            this.f21221x = i10;
            m23421n0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f21159F != colorStateList) {
            this.f21159F = colorStateList;
            m23421n0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f21163H != colorStateList) {
            this.f21163H = colorStateList;
            m23423o0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f21165I != colorStateList) {
            this.f21165I = colorStateList;
            if (m23393S()) {
                m23423o0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f21206p0 = colorStateList;
        this.f21208q0 = colorStateList;
        if (this.f21189e != null) {
            m23457w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        m23398Y(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f21185c.m23547N(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f21185c.m23548O(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f21185c.m23549P(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f21185c.m23551R(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f21185c.m23553T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f21185c.m23554U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f21185c.m23555V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f21185c.m23556W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f21185c.m23557X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f21185c.m23558Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f21185c.m23559Z(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f21185c.m23560a0(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f21207q.m23625A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f21207q.m23651w();
        } else {
            this.f21207q.m23637Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f21207q.m23628E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f21207q.m23629F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f21207q.m23630G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f21185c.m23561b0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f21185c.m23563d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f21185c.m23564e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f21185c.m23565f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f21185c.m23566g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f21207q.m23631H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f21207q.m23632I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f21156D0 != z10) {
            this.f21156D0 = z10;
            m23457w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m23445P()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m23445P()) {
                setHelperTextEnabled(true);
            }
            this.f21207q.m23638R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f21207q.m23635L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f21207q.m23634K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f21207q.m23633J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f21167J) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f21158E0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f21167J) {
            this.f21167J = z10;
            if (z10) {
                CharSequence hint = this.f21189e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f21168K)) {
                        setHint(hint);
                    }
                    this.f21189e.setHint((CharSequence) null);
                }
                this.f21169L = true;
            } else {
                this.f21169L = false;
                if (!TextUtils.isEmpty(this.f21168K) && TextUtils.isEmpty(this.f21189e.getHint())) {
                    this.f21189e.setHint(this.f21168K);
                }
                setHintInternal(null);
            }
            if (this.f21189e != null) {
                m23434v0();
            }
        }
    }

    public void setHintMaxLines(int i10) {
        this.f21154C0.m23190T(i10);
        this.f21154C0.m23199e0(i10);
        requestLayout();
    }

    public void setHintTextAppearance(int i10) {
        this.f21154C0.m23191U(i10);
        this.f21208q0 = this.f21154C0.m23211p();
        if (this.f21189e != null) {
            m23457w0(false);
            m23434v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f21208q0 != colorStateList) {
            if (this.f21206p0 == null) {
                this.f21154C0.m23192W(colorStateList);
            }
            this.f21208q0 = colorStateList;
            if (this.f21189e != null) {
                m23457w0(false);
            }
        }
    }

    public void setLengthCounter(InterfaceC5250f interfaceC5250f) {
        this.f21215u = interfaceC5250f;
    }

    public void setMaxEms(int i10) {
        this.f21201n = i10;
        EditText editText = this.f21189e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f21205p = i10;
        EditText editText = this.f21189e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f21195i = i10;
        EditText editText = this.f21189e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f21203o = i10;
        EditText editText = this.f21189e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f21185c.m23568i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f21185c.m23571k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f21185c.m23575m0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f21185c.m23577n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f21185c.m23579o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f21149A == null) {
            C3385C c3385c = new C3385C(getContext());
            this.f21149A = c3385c;
            c3385c.setId(AbstractC1789e.f6015M);
            this.f21149A.setImportantForAccessibility(1);
            this.f21149A.setAccessibilityLiveRegion(1);
            C3886c c3886cM23379B = m23379B();
            this.f21155D = c3886cM23379B;
            c3886cM23379B.mo17618d0(67L);
            this.f21157E = m23379B();
            setPlaceholderTextAppearance(this.f21153C);
            setPlaceholderTextColor(this.f21151B);
            AbstractC1618W.m6104i0(this.f21149A, new C5246b());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f21225z) {
                setPlaceholderTextEnabled(true);
            }
            this.f21223y = charSequence;
        }
        m23441z0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f21153C = i10;
        TextView textView = this.f21149A;
        if (textView != null) {
            AbstractC3576i.m14783l(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f21151B != colorStateList) {
            this.f21151B = colorStateList;
            TextView textView = this.f21149A;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f21183b.m23689n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f21183b.m23690o(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f21183b.m23691p(colorStateList);
    }

    public void setShapeAppearanceModel(C6675l c6675l) {
        C6671h c6671h = this.f21170M;
        if (c6671h == null || c6671h.m29238G() == c6675l) {
            return;
        }
        this.f21176S = c6675l;
        m23420n();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f21183b.m23692q(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f21183b.m23695t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f21183b.m23696u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f21183b.m23697v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f21183b.m23698w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f21183b.m23699x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f21183b.m23700y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f21183b.m23701z(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f21185c.m23581p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f21185c.m23583q0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f21185c.m23585r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C5249e c5249e) {
        EditText editText = this.f21189e;
        if (editText != null) {
            AbstractC1618W.m6104i0(editText, c5249e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f21196i0) {
            this.f21196i0 = typeface;
            this.f21154C0.m23212p0(typeface);
            this.f21207q.m23636N(typeface);
            TextView textView = this.f21217v;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    void m23457w0(boolean z10) {
        m23437x0(z10, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f21147J0;
        super(AbstractC7759a.m33791d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f21195i = -1;
        this.f21201n = -1;
        this.f21203o = -1;
        this.f21205p = -1;
        this.f21207q = new C5273u(this);
        this.f21215u = new InterfaceC5250f() { // from class: com.google.android.material.textfield.B
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC5250f
            /* JADX INFO: renamed from: a */
            public final int mo23375a(Editable editable) {
                return TextInputLayout.m23403c(editable);
            }
        };
        this.f21192f0 = new Rect();
        this.f21193g0 = new Rect();
        this.f21194h0 = new RectF();
        this.f21199l0 = new LinkedHashSet();
        C5215a c5215a = new C5215a(this);
        this.f21154C0 = c5215a;
        this.f21166I0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f21181a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = AbstractC1910a.f6817a;
        c5215a.m23210o0(timeInterpolator);
        c5215a.m23204l0(timeInterpolator);
        c5215a.m23193X(8388659);
        C3419Z c3419zM23264j = AbstractC5225k.m23264j(context2, attributeSet, AbstractC1794j.f6307f4, i10, i11, AbstractC1794j.f6124C4, AbstractC1794j.f6110A4, AbstractC1794j.f6236U4, AbstractC1794j.f6266Z4, AbstractC1794j.f6301e5);
        C5278z c5278z = new C5278z(this, c3419zM23264j);
        this.f21183b = c5278z;
        this.f21167J = c3419zM23264j.m13662a(AbstractC1794j.f6287c5, true);
        setHint(c3419zM23264j.m13677p(AbstractC1794j.f6342k4));
        this.f21158E0 = c3419zM23264j.m13662a(AbstractC1794j.f6280b5, true);
        this.f21156D0 = c3419zM23264j.m13662a(AbstractC1794j.f6248W4, true);
        if (c3419zM23264j.m13680s(AbstractC1794j.f6356m4)) {
            setMinEms(c3419zM23264j.m13672k(AbstractC1794j.f6356m4, -1));
        } else if (c3419zM23264j.m13680s(AbstractC1794j.f6335j4)) {
            setMinWidth(c3419zM23264j.m13667f(AbstractC1794j.f6335j4, -1));
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6349l4)) {
            setMaxEms(c3419zM23264j.m13672k(AbstractC1794j.f6349l4, -1));
        } else if (c3419zM23264j.m13680s(AbstractC1794j.f6328i4)) {
            setMaxWidth(c3419zM23264j.m13667f(AbstractC1794j.f6328i4, -1));
        }
        this.f21176S = C6675l.m29282e(context2, attributeSet, i10, i11).m29325m();
        this.f21178U = context2.getResources().getDimensionPixelOffset(AbstractC1787c.f5964X);
        this.f21180W = c3419zM23264j.m13666e(AbstractC1794j.f6377p4, 0);
        this.f21187d = getResources().getDimensionPixelSize(AbstractC1787c.f5983p);
        this.f21184b0 = c3419zM23264j.m13667f(AbstractC1794j.f6426w4, context2.getResources().getDimensionPixelSize(AbstractC1787c.f5965Y));
        this.f21186c0 = c3419zM23264j.m13667f(AbstractC1794j.f6433x4, context2.getResources().getDimensionPixelSize(AbstractC1787c.f5966Z));
        this.f21182a0 = this.f21184b0;
        float fM13665d = c3419zM23264j.m13665d(AbstractC1794j.f6405t4, -1.0f);
        float fM13665d2 = c3419zM23264j.m13665d(AbstractC1794j.f6398s4, -1.0f);
        float fM13665d3 = c3419zM23264j.m13665d(AbstractC1794j.f6384q4, -1.0f);
        float fM13665d4 = c3419zM23264j.m13665d(AbstractC1794j.f6391r4, -1.0f);
        C6675l.b bVarM29300w = this.f21176S.m29300w();
        if (fM13665d >= 0.0f) {
            bVarM29300w.m29319C(fM13665d);
        }
        if (fM13665d2 >= 0.0f) {
            bVarM29300w.m29323G(fM13665d2);
        }
        if (fM13665d3 >= 0.0f) {
            bVarM29300w.m29336y(fM13665d3);
        }
        if (fM13665d4 >= 0.0f) {
            bVarM29300w.m29332u(fM13665d4);
        }
        this.f21176S = bVarM29300w.m29325m();
        ColorStateList colorStateListM25552b = AbstractC6011c.m25552b(context2, c3419zM23264j, AbstractC1794j.f6363n4);
        if (colorStateListM25552b != null) {
            int defaultColor = colorStateListM25552b.getDefaultColor();
            this.f21218v0 = defaultColor;
            this.f21190e0 = defaultColor;
            if (colorStateListM25552b.isStateful()) {
                this.f21220w0 = colorStateListM25552b.getColorForState(new int[]{-16842910}, -1);
                this.f21222x0 = colorStateListM25552b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f21224y0 = colorStateListM25552b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f21222x0 = this.f21218v0;
                ColorStateList colorStateListM29022a = AbstractC6628a.m29022a(context2, AbstractC1786b.f5937c);
                this.f21220w0 = colorStateListM29022a.getColorForState(new int[]{-16842910}, -1);
                this.f21224y0 = colorStateListM29022a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f21190e0 = 0;
            this.f21218v0 = 0;
            this.f21220w0 = 0;
            this.f21222x0 = 0;
            this.f21224y0 = 0;
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6321h4)) {
            ColorStateList colorStateListM13664c = c3419zM23264j.m13664c(AbstractC1794j.f6321h4);
            this.f21208q0 = colorStateListM13664c;
            this.f21206p0 = colorStateListM13664c;
        }
        ColorStateList colorStateListM25552b2 = AbstractC6011c.m25552b(context2, c3419zM23264j, AbstractC1794j.f6412u4);
        this.f21214t0 = c3419zM23264j.m13663b(AbstractC1794j.f6412u4, 0);
        this.f21210r0 = AbstractC9471b.m40255d(context2, AbstractC1786b.f5938d);
        this.f21226z0 = AbstractC9471b.m40255d(context2, AbstractC1786b.f5939e);
        this.f21212s0 = AbstractC9471b.m40255d(context2, AbstractC1786b.f5940f);
        if (colorStateListM25552b2 != null) {
            setBoxStrokeColorStateList(colorStateListM25552b2);
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6419v4)) {
            setBoxStrokeErrorColor(AbstractC6011c.m25552b(context2, c3419zM23264j, AbstractC1794j.f6419v4));
        }
        if (c3419zM23264j.m13675n(AbstractC1794j.f6301e5, -1) != -1) {
            setHintTextAppearance(c3419zM23264j.m13675n(AbstractC1794j.f6301e5, 0));
        }
        this.f21163H = c3419zM23264j.m13664c(AbstractC1794j.f6138E4);
        this.f21165I = c3419zM23264j.m13664c(AbstractC1794j.f6145F4);
        int iM13675n = c3419zM23264j.m13675n(AbstractC1794j.f6236U4, 0);
        CharSequence charSequenceM13677p = c3419zM23264j.m13677p(AbstractC1794j.f6206P4);
        int iM13672k = c3419zM23264j.m13672k(AbstractC1794j.f6200O4, 1);
        boolean zM13662a = c3419zM23264j.m13662a(AbstractC1794j.f6212Q4, false);
        int iM13675n2 = c3419zM23264j.m13675n(AbstractC1794j.f6266Z4, 0);
        boolean zM13662a2 = c3419zM23264j.m13662a(AbstractC1794j.f6260Y4, false);
        CharSequence charSequenceM13677p2 = c3419zM23264j.m13677p(AbstractC1794j.f6254X4);
        int iM13675n3 = c3419zM23264j.m13675n(AbstractC1794j.f6357m5, 0);
        CharSequence charSequenceM13677p3 = c3419zM23264j.m13677p(AbstractC1794j.f6350l5);
        boolean zM13662a3 = c3419zM23264j.m13662a(AbstractC1794j.f6440y4, false);
        setCounterMaxLength(c3419zM23264j.m13672k(AbstractC1794j.f6447z4, -1));
        this.f21221x = c3419zM23264j.m13675n(AbstractC1794j.f6124C4, 0);
        this.f21219w = c3419zM23264j.m13675n(AbstractC1794j.f6110A4, 0);
        setBoxBackgroundMode(c3419zM23264j.m13672k(AbstractC1794j.f6370o4, 0));
        setErrorContentDescription(charSequenceM13677p);
        setErrorAccessibilityLiveRegion(iM13672k);
        setCounterOverflowTextAppearance(this.f21219w);
        setHelperTextTextAppearance(iM13675n2);
        setErrorTextAppearance(iM13675n);
        setCounterTextAppearance(this.f21221x);
        setPlaceholderText(charSequenceM13677p3);
        setPlaceholderTextAppearance(iM13675n3);
        if (c3419zM23264j.m13680s(AbstractC1794j.f6242V4)) {
            setErrorTextColor(c3419zM23264j.m13664c(AbstractC1794j.f6242V4));
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6273a5)) {
            setHelperTextColor(c3419zM23264j.m13664c(AbstractC1794j.f6273a5));
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6308f5)) {
            setHintTextColor(c3419zM23264j.m13664c(AbstractC1794j.f6308f5));
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6131D4)) {
            setCounterTextColor(c3419zM23264j.m13664c(AbstractC1794j.f6131D4));
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6117B4)) {
            setCounterOverflowTextColor(c3419zM23264j.m13664c(AbstractC1794j.f6117B4));
        }
        if (c3419zM23264j.m13680s(AbstractC1794j.f6364n5)) {
            setPlaceholderTextColor(c3419zM23264j.m13664c(AbstractC1794j.f6364n5));
        }
        C5270r c5270r = new C5270r(this, c3419zM23264j);
        this.f21185c = c5270r;
        boolean zM13662a4 = c3419zM23264j.m13662a(AbstractC1794j.f6314g4, true);
        setHintMaxLines(c3419zM23264j.m13672k(AbstractC1794j.f6294d5, 1));
        c3419zM23264j.m13682x();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
        frameLayout.addView(c5278z);
        frameLayout.addView(c5270r);
        addView(frameLayout);
        setEnabled(zM13662a4);
        setHelperTextEnabled(zM13662a2);
        setErrorEnabled(zM13662a);
        setCounterEnabled(zM13662a3);
        setHelperText(charSequenceM13677p2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f21185c.m23550Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f21185c.m23552S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f21185c.m23562c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f21185c.m23569j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f21185c.m23573l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f21183b.m23693r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f21183b.m23694s(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5245a implements TextWatcher {

        /* JADX INFO: renamed from: a */
        int f21227a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ EditText f21228b;

        C5245a(EditText editText) {
            this.f21228b = editText;
            this.f21227a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m23457w0(!textInputLayout.f21164H0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f21209r) {
                textInputLayout2.m23452l0(editable);
            }
            if (TextInputLayout.this.f21225z) {
                TextInputLayout.this.m23378A0(editable);
            }
            int lineCount = this.f21228b.getLineCount();
            int i10 = this.f21227a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int minimumHeight = this.f21228b.getMinimumHeight();
                    int i11 = TextInputLayout.this.f21150A0;
                    if (minimumHeight != i11) {
                        this.f21228b.setMinimumHeight(i11);
                    }
                }
                this.f21227a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
