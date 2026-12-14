package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.widget.AbstractC3576i;
import java.lang.ref.WeakReference;
import p012B.AbstractC0100k;
import p144M.AbstractC1458i;
import p156N.AbstractC1618W;
import p192Q.AbstractC2047a;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3384B {

    /* JADX INFO: renamed from: a */
    private final TextView f12332a;

    /* JADX INFO: renamed from: b */
    private C3417X f12333b;

    /* JADX INFO: renamed from: c */
    private C3417X f12334c;

    /* JADX INFO: renamed from: d */
    private C3417X f12335d;

    /* JADX INFO: renamed from: e */
    private C3417X f12336e;

    /* JADX INFO: renamed from: f */
    private C3417X f12337f;

    /* JADX INFO: renamed from: g */
    private C3417X f12338g;

    /* JADX INFO: renamed from: h */
    private C3417X f12339h;

    /* JADX INFO: renamed from: i */
    private final C3387D f12340i;

    /* JADX INFO: renamed from: j */
    private int f12341j = 0;

    /* JADX INFO: renamed from: k */
    private int f12342k = -1;

    /* JADX INFO: renamed from: l */
    private Typeface f12343l;

    /* JADX INFO: renamed from: m */
    private boolean f12344m;

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f12349a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Typeface f12350b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f12351c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f12349a = textView;
            this.f12350b = typeface;
            this.f12351c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12349a.setTypeface(this.f12350b, this.f12351c);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        static LocaleList m13348a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* JADX INFO: renamed from: b */
        static void m13349b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d {
        /* JADX INFO: renamed from: a */
        static int m13350a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* JADX INFO: renamed from: b */
        static void m13351b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: c */
        static void m13352c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        /* JADX INFO: renamed from: d */
        static boolean m13353d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e {
        /* JADX INFO: renamed from: a */
        static Typeface m13354a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    C3384B(TextView textView) {
        this.f12332a = textView;
        this.f12340i = new C3387D(textView);
    }

    /* JADX INFO: renamed from: B */
    private void m13319B(int i10, float f10) {
        this.f12340i.m13410t(i10, f10);
    }

    /* JADX INFO: renamed from: C */
    private void m13320C(Context context, C3419Z c3419z) {
        String strM13676o;
        this.f12341j = c3419z.m13672k(AbstractC6399j.f24442E2, this.f12341j);
        int iM13672k = c3419z.m13672k(AbstractC6399j.f24481N2, -1);
        this.f12342k = iM13672k;
        if (iM13672k != -1) {
            this.f12341j &= 2;
        }
        if (!c3419z.m13680s(AbstractC6399j.f24477M2) && !c3419z.m13680s(AbstractC6399j.f24485O2)) {
            if (c3419z.m13680s(AbstractC6399j.f24437D2)) {
                this.f12344m = false;
                int iM13672k2 = c3419z.m13672k(AbstractC6399j.f24437D2, 1);
                if (iM13672k2 == 1) {
                    this.f12343l = Typeface.SANS_SERIF;
                    return;
                } else if (iM13672k2 == 2) {
                    this.f12343l = Typeface.SERIF;
                    return;
                } else {
                    if (iM13672k2 != 3) {
                        return;
                    }
                    this.f12343l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f12343l = null;
        int i10 = c3419z.m13680s(AbstractC6399j.f24485O2) ? AbstractC6399j.f24485O2 : AbstractC6399j.f24477M2;
        int i11 = this.f12342k;
        int i12 = this.f12341j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM13671j = c3419z.m13671j(i10, this.f12341j, new a(i11, i12, new WeakReference(this.f12332a)));
                if (typefaceM13671j != null) {
                    if (this.f12342k != -1) {
                        this.f12343l = e.m13354a(Typeface.create(typefaceM13671j, 0), this.f12342k, (this.f12341j & 2) != 0);
                    } else {
                        this.f12343l = typefaceM13671j;
                    }
                }
                this.f12344m = this.f12343l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f12343l != null || (strM13676o = c3419z.m13676o(i10)) == null) {
            return;
        }
        if (this.f12342k != -1) {
            this.f12343l = e.m13354a(Typeface.create(strM13676o, 0), this.f12342k, (this.f12341j & 2) != 0);
        } else {
            this.f12343l = Typeface.create(strM13676o, this.f12341j);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13321a(Drawable drawable, C3417X c3417x) {
        if (drawable == null || c3417x == null) {
            return;
        }
        C3437k.m13761i(drawable, c3417x, this.f12332a.getDrawableState());
    }

    /* JADX INFO: renamed from: d */
    private static C3417X m13322d(Context context, C3437k c3437k, int i10) {
        ColorStateList colorStateListM13764f = c3437k.m13764f(context, i10);
        if (colorStateListM13764f == null) {
            return null;
        }
        C3417X c3417x = new C3417X();
        c3417x.f12631d = true;
        c3417x.f12628a = colorStateListM13764f;
        return c3417x;
    }

    /* JADX INFO: renamed from: y */
    private void m13323y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f12332a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f12332a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f12332a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f12332a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f12332a.getCompoundDrawables();
        TextView textView2 = this.f12332a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: z */
    private void m13324z() {
        C3417X c3417x = this.f12339h;
        this.f12333b = c3417x;
        this.f12334c = c3417x;
        this.f12335d = c3417x;
        this.f12336e = c3417x;
        this.f12337f = c3417x;
        this.f12338g = c3417x;
    }

    /* JADX INFO: renamed from: A */
    void m13325A(int i10, float f10) {
        if (AbstractC3433g0.f12721a || m13335l()) {
            return;
        }
        m13319B(i10, f10);
    }

    /* JADX INFO: renamed from: b */
    void m13326b() {
        if (this.f12333b != null || this.f12334c != null || this.f12335d != null || this.f12336e != null) {
            Drawable[] compoundDrawables = this.f12332a.getCompoundDrawables();
            m13321a(compoundDrawables[0], this.f12333b);
            m13321a(compoundDrawables[1], this.f12334c);
            m13321a(compoundDrawables[2], this.f12335d);
            m13321a(compoundDrawables[3], this.f12336e);
        }
        if (this.f12337f == null && this.f12338g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f12332a.getCompoundDrawablesRelative();
        m13321a(compoundDrawablesRelative[0], this.f12337f);
        m13321a(compoundDrawablesRelative[2], this.f12338g);
    }

    /* JADX INFO: renamed from: c */
    void m13327c() {
        this.f12340i.m13397a();
    }

    /* JADX INFO: renamed from: e */
    int m13328e() {
        return this.f12340i.m13399f();
    }

    /* JADX INFO: renamed from: f */
    int m13329f() {
        return this.f12340i.m13400g();
    }

    /* JADX INFO: renamed from: g */
    int m13330g() {
        return this.f12340i.m13401h();
    }

    /* JADX INFO: renamed from: h */
    int[] m13331h() {
        return this.f12340i.m13402i();
    }

    /* JADX INFO: renamed from: i */
    int m13332i() {
        return this.f12340i.m13403j();
    }

    /* JADX INFO: renamed from: j */
    ColorStateList m13333j() {
        C3417X c3417x = this.f12339h;
        if (c3417x != null) {
            return c3417x.f12628a;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    PorterDuff.Mode m13334k() {
        C3417X c3417x = this.f12339h;
        if (c3417x != null) {
            return c3417x.f12629b;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    boolean m13335l() {
        return this.f12340i.m13405n();
    }

    /* JADX INFO: renamed from: m */
    void m13336m(AttributeSet attributeSet, int i10) {
        boolean zM13662a;
        boolean z10;
        String strM13676o;
        String strM13676o2;
        int iM5380a;
        float fM13667f;
        Context context = this.f12332a.getContext();
        C3437k c3437kM13758b = C3437k.m13758b();
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24522Y, i10, 0);
        TextView textView = this.f12332a;
        AbstractC1618W.m6100g0(textView, textView.getContext(), AbstractC6399j.f24522Y, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        int iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24526Z, -1);
        if (c3419zM13661v.m13680s(AbstractC6399j.f24541c0)) {
            this.f12333b = m13322d(context, c3437kM13758b, c3419zM13661v.m13675n(AbstractC6399j.f24541c0, 0));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24531a0)) {
            this.f12334c = m13322d(context, c3437kM13758b, c3419zM13661v.m13675n(AbstractC6399j.f24531a0, 0));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24546d0)) {
            this.f12335d = m13322d(context, c3437kM13758b, c3419zM13661v.m13675n(AbstractC6399j.f24546d0, 0));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24536b0)) {
            this.f12336e = m13322d(context, c3437kM13758b, c3419zM13661v.m13675n(AbstractC6399j.f24536b0, 0));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24551e0)) {
            this.f12337f = m13322d(context, c3437kM13758b, c3419zM13661v.m13675n(AbstractC6399j.f24551e0, 0));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24556f0)) {
            this.f12338g = m13322d(context, c3437kM13758b, c3419zM13661v.m13675n(AbstractC6399j.f24556f0, 0));
        }
        c3419zM13661v.m13682x();
        boolean z11 = this.f12332a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iM13675n != -1) {
            C3419Z c3419zM13659t = C3419Z.m13659t(context, iM13675n, AbstractC6399j.f24427B2);
            if (z11 || !c3419zM13659t.m13680s(AbstractC6399j.f24493Q2)) {
                zM13662a = false;
                z10 = false;
            } else {
                zM13662a = c3419zM13659t.m13662a(AbstractC6399j.f24493Q2, false);
                z10 = true;
            }
            m13320C(context, c3419zM13659t);
            strM13676o = c3419zM13659t.m13680s(AbstractC6399j.f24497R2) ? c3419zM13659t.m13676o(AbstractC6399j.f24497R2) : null;
            strM13676o2 = c3419zM13659t.m13680s(AbstractC6399j.f24489P2) ? c3419zM13659t.m13676o(AbstractC6399j.f24489P2) : null;
            c3419zM13659t.m13682x();
        } else {
            zM13662a = false;
            z10 = false;
            strM13676o = null;
            strM13676o2 = null;
        }
        C3419Z c3419zM13661v2 = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24427B2, i10, 0);
        if (z11 || !c3419zM13661v2.m13680s(AbstractC6399j.f24493Q2)) {
            z12 = z10;
        } else {
            zM13662a = c3419zM13661v2.m13662a(AbstractC6399j.f24493Q2, false);
        }
        if (c3419zM13661v2.m13680s(AbstractC6399j.f24497R2)) {
            strM13676o = c3419zM13661v2.m13676o(AbstractC6399j.f24497R2);
        }
        if (c3419zM13661v2.m13680s(AbstractC6399j.f24489P2)) {
            strM13676o2 = c3419zM13661v2.m13676o(AbstractC6399j.f24489P2);
        }
        if (c3419zM13661v2.m13680s(AbstractC6399j.f24432C2) && c3419zM13661v2.m13667f(AbstractC6399j.f24432C2, -1) == 0) {
            this.f12332a.setTextSize(0, 0.0f);
        }
        m13320C(context, c3419zM13661v2);
        c3419zM13661v2.m13682x();
        if (!z11 && z12) {
            m13342s(zM13662a);
        }
        Typeface typeface = this.f12343l;
        if (typeface != null) {
            if (this.f12342k == -1) {
                this.f12332a.setTypeface(typeface, this.f12341j);
            } else {
                this.f12332a.setTypeface(typeface);
            }
        }
        if (strM13676o2 != null) {
            d.m13353d(this.f12332a, strM13676o2);
        }
        if (strM13676o != null) {
            c.m13349b(this.f12332a, c.m13348a(strM13676o));
        }
        this.f12340i.m13406o(attributeSet, i10);
        if (AbstractC3433g0.f12721a && this.f12340i.m13403j() != 0) {
            int[] iArrM13402i = this.f12340i.m13402i();
            if (iArrM13402i.length > 0) {
                if (d.m13350a(this.f12332a) != -1.0f) {
                    d.m13351b(this.f12332a, this.f12340i.m13400g(), this.f12340i.m13399f(), this.f12340i.m13401h(), 0);
                } else {
                    d.m13352c(this.f12332a, iArrM13402i, 0);
                }
            }
        }
        C3419Z c3419zM13660u = C3419Z.m13660u(context, attributeSet, AbstractC6399j.f24561g0);
        int iM13675n2 = c3419zM13660u.m13675n(AbstractC6399j.f24601o0, -1);
        Drawable drawableM13762c = iM13675n2 != -1 ? c3437kM13758b.m13762c(context, iM13675n2) : null;
        int iM13675n3 = c3419zM13660u.m13675n(AbstractC6399j.f24626t0, -1);
        Drawable drawableM13762c2 = iM13675n3 != -1 ? c3437kM13758b.m13762c(context, iM13675n3) : null;
        int iM13675n4 = c3419zM13660u.m13675n(AbstractC6399j.f24606p0, -1);
        Drawable drawableM13762c3 = iM13675n4 != -1 ? c3437kM13758b.m13762c(context, iM13675n4) : null;
        int iM13675n5 = c3419zM13660u.m13675n(AbstractC6399j.f24591m0, -1);
        Drawable drawableM13762c4 = iM13675n5 != -1 ? c3437kM13758b.m13762c(context, iM13675n5) : null;
        int iM13675n6 = c3419zM13660u.m13675n(AbstractC6399j.f24611q0, -1);
        Drawable drawableM13762c5 = iM13675n6 != -1 ? c3437kM13758b.m13762c(context, iM13675n6) : null;
        int iM13675n7 = c3419zM13660u.m13675n(AbstractC6399j.f24596n0, -1);
        m13323y(drawableM13762c, drawableM13762c2, drawableM13762c3, drawableM13762c4, drawableM13762c5, iM13675n7 != -1 ? c3437kM13758b.m13762c(context, iM13675n7) : null);
        if (c3419zM13660u.m13680s(AbstractC6399j.f24616r0)) {
            AbstractC3576i.m14776e(this.f12332a, c3419zM13660u.m13664c(AbstractC6399j.f24616r0));
        }
        if (c3419zM13660u.m13680s(AbstractC6399j.f24621s0)) {
            AbstractC3576i.m14777f(this.f12332a, AbstractC3391H.m13438e(c3419zM13660u.m13672k(AbstractC6399j.f24621s0, -1), null));
        }
        int iM13667f = c3419zM13660u.m13667f(AbstractC6399j.f24636v0, -1);
        int iM13667f2 = c3419zM13660u.m13667f(AbstractC6399j.f24641w0, -1);
        if (c3419zM13660u.m13680s(AbstractC6399j.f24646x0)) {
            TypedValue typedValueM13681w = c3419zM13660u.m13681w(AbstractC6399j.f24646x0);
            if (typedValueM13681w == null || typedValueM13681w.type != 5) {
                fM13667f = c3419zM13660u.m13667f(AbstractC6399j.f24646x0, -1);
                iM5380a = -1;
            } else {
                iM5380a = AbstractC1458i.m5380a(typedValueM13681w.data);
                fM13667f = TypedValue.complexToFloat(typedValueM13681w.data);
            }
        } else {
            iM5380a = -1;
            fM13667f = -1.0f;
        }
        c3419zM13660u.m13682x();
        if (iM13667f != -1) {
            AbstractC3576i.m14778g(this.f12332a, iM13667f);
        }
        if (iM13667f2 != -1) {
            AbstractC3576i.m14779h(this.f12332a, iM13667f2);
        }
        if (fM13667f != -1.0f) {
            if (iM5380a == -1) {
                AbstractC3576i.m14780i(this.f12332a, (int) fM13667f);
            } else {
                AbstractC3576i.m14781j(this.f12332a, iM5380a, fM13667f);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    void m13337n(WeakReference weakReference, Typeface typeface) {
        if (this.f12344m) {
            this.f12343l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f12341j));
                } else {
                    textView.setTypeface(typeface, this.f12341j);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    void m13338o(boolean z10, int i10, int i11, int i12, int i13) {
        if (AbstractC3433g0.f12721a) {
            return;
        }
        m13327c();
    }

    /* JADX INFO: renamed from: p */
    void m13339p() {
        m13326b();
    }

    /* JADX INFO: renamed from: q */
    void m13340q(Context context, int i10) {
        String strM13676o;
        C3419Z c3419zM13659t = C3419Z.m13659t(context, i10, AbstractC6399j.f24427B2);
        if (c3419zM13659t.m13680s(AbstractC6399j.f24493Q2)) {
            m13342s(c3419zM13659t.m13662a(AbstractC6399j.f24493Q2, false));
        }
        if (c3419zM13659t.m13680s(AbstractC6399j.f24432C2) && c3419zM13659t.m13667f(AbstractC6399j.f24432C2, -1) == 0) {
            this.f12332a.setTextSize(0, 0.0f);
        }
        m13320C(context, c3419zM13659t);
        if (c3419zM13659t.m13680s(AbstractC6399j.f24489P2) && (strM13676o = c3419zM13659t.m13676o(AbstractC6399j.f24489P2)) != null) {
            d.m13353d(this.f12332a, strM13676o);
        }
        c3419zM13659t.m13682x();
        Typeface typeface = this.f12343l;
        if (typeface != null) {
            this.f12332a.setTypeface(typeface, this.f12341j);
        }
    }

    /* JADX INFO: renamed from: r */
    void m13341r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        AbstractC2047a.m7870e(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: s */
    void m13342s(boolean z10) {
        this.f12332a.setAllCaps(z10);
    }

    /* JADX INFO: renamed from: t */
    void m13343t(int i10, int i11, int i12, int i13) {
        this.f12340i.m13407p(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: u */
    void m13344u(int[] iArr, int i10) {
        this.f12340i.m13408q(iArr, i10);
    }

    /* JADX INFO: renamed from: v */
    void m13345v(int i10) {
        this.f12340i.m13409r(i10);
    }

    /* JADX INFO: renamed from: w */
    void m13346w(ColorStateList colorStateList) {
        if (this.f12339h == null) {
            this.f12339h = new C3417X();
        }
        C3417X c3417x = this.f12339h;
        c3417x.f12628a = colorStateList;
        c3417x.f12631d = colorStateList != null;
        m13324z();
    }

    /* JADX INFO: renamed from: x */
    void m13347x(PorterDuff.Mode mode) {
        if (this.f12339h == null) {
            this.f12339h = new C3417X();
        }
        C3417X c3417x = this.f12339h;
        c3417x.f12629b = mode;
        c3417x.f12630c = mode != null;
        m13324z();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC0100k.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f12345a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f12346b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WeakReference f12347c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f12345a = i10;
            this.f12346b = i11;
            this.f12347c = weakReference;
        }

        @Override // p012B.AbstractC0100k.e
        /* JADX INFO: renamed from: g */
        public void mo456g(Typeface typeface) {
            int i10 = this.f12345a;
            if (i10 != -1) {
                typeface = e.m13354a(typeface, i10, (this.f12346b & 2) != 0);
            }
            C3384B.this.m13337n(this.f12347c, typeface);
        }

        @Override // p012B.AbstractC0100k.e
        /* JADX INFO: renamed from: f */
        public void mo455f(int i10) {
        }
    }
}
