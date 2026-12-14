package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.collection.C3495i;
import androidx.collection.C3497k;
import androidx.collection.C3503q;
import androidx.collection.C3504r;
import androidx.vectordrawable.graphics.drawable.C3915f;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p036D.AbstractC0428a;
import p413i.AbstractC6780a;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.appcompat.widget.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3399P {

    /* JADX INFO: renamed from: i */
    private static C3399P f12486i;

    /* JADX INFO: renamed from: a */
    private WeakHashMap f12488a;

    /* JADX INFO: renamed from: b */
    private C3503q f12489b;

    /* JADX INFO: renamed from: c */
    private C3504r f12490c;

    /* JADX INFO: renamed from: d */
    private final WeakHashMap f12491d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e */
    private TypedValue f12492e;

    /* JADX INFO: renamed from: f */
    private boolean f12493f;

    /* JADX INFO: renamed from: g */
    private c f12494g;

    /* JADX INFO: renamed from: h */
    private static final PorterDuff.Mode f12485h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j */
    private static final a f12487j = new a(6);

    /* JADX INFO: renamed from: androidx.appcompat.widget.P$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends C3497k {
        public a(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: b */
        private static int m13559b(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: c */
        PorterDuffColorFilter m13560c(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) get(Integer.valueOf(m13559b(i10, mode)));
        }

        /* JADX INFO: renamed from: d */
        PorterDuffColorFilter m13561d(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) put(Integer.valueOf(m13559b(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.P$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface b {
        /* JADX INFO: renamed from: a */
        Drawable m13562a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.P$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo13563a(Context context, int i10, Drawable drawable);

        /* JADX INFO: renamed from: b */
        PorterDuff.Mode mo13564b(int i10);

        /* JADX INFO: renamed from: c */
        Drawable mo13565c(C3399P c3399p, Context context, int i10);

        /* JADX INFO: renamed from: d */
        ColorStateList mo13566d(Context context, int i10);

        /* JADX INFO: renamed from: e */
        boolean mo13567e(Context context, int i10, Drawable drawable);
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m13536a(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C3495i c3495i = (C3495i) this.f12491d.get(context);
            if (c3495i == null) {
                c3495i = new C3495i();
                this.f12491d.put(context, c3495i);
            }
            c3495i.m14157h(j10, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13537b(Context context, int i10, ColorStateList colorStateList) {
        if (this.f12488a == null) {
            this.f12488a = new WeakHashMap();
        }
        C3504r c3504r = (C3504r) this.f12488a.get(context);
        if (c3504r == null) {
            c3504r = new C3504r();
            this.f12488a.put(context, c3504r);
        }
        c3504r.m14201a(i10, colorStateList);
    }

    /* JADX INFO: renamed from: c */
    private void m13538c(Context context) {
        if (this.f12493f) {
            return;
        }
        this.f12493f = true;
        Drawable drawableM13551i = m13551i(context, AbstractC6780a.f26963a);
        if (drawableM13551i == null || !m13547p(drawableM13551i)) {
            this.f12493f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: d */
    private static long m13539d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: e */
    private Drawable m13540e(Context context, int i10) {
        if (this.f12492e == null) {
            this.f12492e = new TypedValue();
        }
        TypedValue typedValue = this.f12492e;
        context.getResources().getValue(i10, typedValue, true);
        long jM13539d = m13539d(typedValue);
        Drawable drawableM13543h = m13543h(context, jM13539d);
        if (drawableM13543h != null) {
            return drawableM13543h;
        }
        c cVar = this.f12494g;
        Drawable drawableMo13565c = cVar == null ? null : cVar.mo13565c(this, context, i10);
        if (drawableMo13565c != null) {
            drawableMo13565c.setChangingConfigurations(typedValue.changingConfigurations);
            m13536a(context, jM13539d, drawableMo13565c);
        }
        return drawableMo13565c;
    }

    /* JADX INFO: renamed from: f */
    private static PorterDuffColorFilter m13541f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m13544k(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized C3399P m13542g() {
        try {
            if (f12486i == null) {
                C3399P c3399p = new C3399P();
                f12486i = c3399p;
                m13546o(c3399p);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12486i;
    }

    /* JADX INFO: renamed from: h */
    private synchronized Drawable m13543h(Context context, long j10) {
        C3495i c3495i = (C3495i) this.f12491d.get(context);
        if (c3495i == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c3495i.m14154d(j10);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c3495i.m14158j(j10);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized PorterDuffColorFilter m13544k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM13560c;
        a aVar = f12487j;
        porterDuffColorFilterM13560c = aVar.m13560c(i10, mode);
        if (porterDuffColorFilterM13560c == null) {
            porterDuffColorFilterM13560c = new PorterDuffColorFilter(i10, mode);
            aVar.m13561d(i10, mode, porterDuffColorFilterM13560c);
        }
        return porterDuffColorFilterM13560c;
    }

    /* JADX INFO: renamed from: m */
    private ColorStateList m13545m(Context context, int i10) {
        C3504r c3504r;
        WeakHashMap weakHashMap = this.f12488a;
        if (weakHashMap == null || (c3504r = (C3504r) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) c3504r.m14205e(i10);
    }

    /* JADX INFO: renamed from: p */
    private static boolean m13547p(Drawable drawable) {
        return (drawable instanceof C3915f) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: q */
    private Drawable m13548q(Context context, int i10) {
        int next;
        C3503q c3503q = this.f12489b;
        if (c3503q == null || c3503q.isEmpty()) {
            return null;
        }
        C3504r c3504r = this.f12490c;
        if (c3504r != null) {
            String str = (String) c3504r.m14205e(i10);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f12489b.get(str) == null)) {
                return null;
            }
        } else {
            this.f12490c = new C3504r();
        }
        if (this.f12492e == null) {
            this.f12492e = new TypedValue();
        }
        TypedValue typedValue = this.f12492e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jM13539d = m13539d(typedValue);
        Drawable drawableM13543h = m13543h(context, jM13539d);
        if (drawableM13543h != null) {
            return drawableM13543h;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f12490c.m14201a(i10, name);
                b bVar = (b) this.f12489b.get(name);
                if (bVar != null) {
                    drawableM13543h = bVar.m13562a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM13543h != null) {
                    drawableM13543h.setChangingConfigurations(typedValue.changingConfigurations);
                    m13536a(context, jM13539d, drawableM13543h);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableM13543h == null) {
            this.f12490c.m14201a(i10, "appcompat_skip_skip");
        }
        return drawableM13543h;
    }

    /* JADX INFO: renamed from: u */
    private Drawable m13549u(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListM13553l = m13553l(context, i10);
        if (colorStateListM13553l != null) {
            Drawable drawableM1628r = AbstractC0428a.m1628r(drawable.mutate());
            AbstractC0428a.m1625o(drawableM1628r, colorStateListM13553l);
            PorterDuff.Mode modeM13554n = m13554n(i10);
            if (modeM13554n != null) {
                AbstractC0428a.m1626p(drawableM1628r, modeM13554n);
            }
            return drawableM1628r;
        }
        c cVar = this.f12494g;
        if ((cVar == null || !cVar.mo13567e(context, i10, drawable)) && !m13558w(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: v */
    static void m13550v(Drawable drawable, C3417X c3417x, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = c3417x.f12631d;
        if (z10 || c3417x.f12630c) {
            drawable.setColorFilter(m13541f(z10 ? c3417x.f12628a : null, c3417x.f12630c ? c3417x.f12629b : f12485h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized Drawable m13551i(Context context, int i10) {
        return m13552j(context, i10, false);
    }

    /* JADX INFO: renamed from: j */
    synchronized Drawable m13552j(Context context, int i10, boolean z10) {
        Drawable drawableM13548q;
        try {
            m13538c(context);
            drawableM13548q = m13548q(context, i10);
            if (drawableM13548q == null) {
                drawableM13548q = m13540e(context, i10);
            }
            if (drawableM13548q == null) {
                drawableM13548q = AbstractC9471b.m40257f(context, i10);
            }
            if (drawableM13548q != null) {
                drawableM13548q = m13549u(context, i10, z10, drawableM13548q);
            }
            if (drawableM13548q != null) {
                AbstractC3391H.m13435b(drawableM13548q);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM13548q;
    }

    /* JADX INFO: renamed from: l */
    synchronized ColorStateList m13553l(Context context, int i10) {
        ColorStateList colorStateListM13545m;
        colorStateListM13545m = m13545m(context, i10);
        if (colorStateListM13545m == null) {
            c cVar = this.f12494g;
            colorStateListM13545m = cVar == null ? null : cVar.mo13566d(context, i10);
            if (colorStateListM13545m != null) {
                m13537b(context, i10, colorStateListM13545m);
            }
        }
        return colorStateListM13545m;
    }

    /* JADX INFO: renamed from: n */
    PorterDuff.Mode m13554n(int i10) {
        c cVar = this.f12494g;
        if (cVar == null) {
            return null;
        }
        return cVar.mo13564b(i10);
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m13555r(Context context) {
        C3495i c3495i = (C3495i) this.f12491d.get(context);
        if (c3495i != null) {
            c3495i.m14151a();
        }
    }

    /* JADX INFO: renamed from: s */
    synchronized Drawable m13556s(Context context, C3431f0 c3431f0, int i10) {
        try {
            Drawable drawableM13548q = m13548q(context, i10);
            if (drawableM13548q == null) {
                drawableM13548q = c3431f0.m13568a(i10);
            }
            if (drawableM13548q == null) {
                return null;
            }
            return m13549u(context, i10, false, drawableM13548q);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m13557t(c cVar) {
        this.f12494g = cVar;
    }

    /* JADX INFO: renamed from: w */
    boolean m13558w(Context context, int i10, Drawable drawable) {
        c cVar = this.f12494g;
        return cVar != null && cVar.mo13563a(context, i10, drawable);
    }

    /* JADX INFO: renamed from: o */
    private static void m13546o(C3399P c3399p) {
    }
}
