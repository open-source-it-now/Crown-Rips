package p392g2;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p291Y2.C2918b;
import p379f2.C6431g;
import p379f2.C6434j;
import p379f2.C6435k;
import p379f2.C6436l;
import p379f2.C6438n;
import p379f2.C6439o;
import p379f2.InterfaceC6427c;
import p379f2.InterfaceC6433i;
import p379f2.InterfaceC6441q;

/* JADX INFO: renamed from: g2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6651e {

    /* JADX INFO: renamed from: a */
    private static final Drawable f25975a = new ColorDrawable(0);

    /* JADX INFO: renamed from: a */
    private static Drawable m29132a(Drawable drawable, C6650d c6650d, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            C6434j c6434j = new C6434j(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), c6650d.m29124i());
            m29133b(c6434j, c6650d);
            return c6434j;
        }
        if (drawable instanceof NinePatchDrawable) {
            C6438n c6438n = new C6438n((NinePatchDrawable) drawable);
            m29133b(c6438n, c6650d);
            return c6438n;
        }
        if (!(drawable instanceof ColorDrawable)) {
            AbstractC1026a.m3946H("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        C6435k c6435kM27442c = C6435k.m27442c((ColorDrawable) drawable);
        m29133b(c6435kM27442c, c6650d);
        return c6435kM27442c;
    }

    /* JADX INFO: renamed from: b */
    static void m29133b(InterfaceC6433i interfaceC6433i, C6650d c6650d) {
        interfaceC6433i.mo27432e(c6650d.m29125j());
        interfaceC6433i.mo27437t(c6650d.m29120d());
        interfaceC6433i.mo27430a(c6650d.m29118b(), c6650d.m29119c());
        interfaceC6433i.mo27435o(c6650d.m29122g());
        interfaceC6433i.mo27434j(c6650d.m29127l());
        interfaceC6433i.mo27433h(c6650d.m29123h());
        interfaceC6433i.mo27431b(c6650d.m29124i());
    }

    /* JADX INFO: renamed from: c */
    static InterfaceC6427c m29134c(InterfaceC6427c interfaceC6427c) {
        while (true) {
            Object objMo27400s = interfaceC6427c.mo27400s();
            if (objMo27400s == interfaceC6427c || !(objMo27400s instanceof InterfaceC6427c)) {
                break;
            }
            interfaceC6427c = (InterfaceC6427c) objMo27400s;
        }
        return interfaceC6427c;
    }

    /* JADX INFO: renamed from: d */
    static Drawable m29135d(Drawable drawable, C6650d c6650d, Resources resources) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && c6650d != null && c6650d.m29126k() == C6650d.a.BITMAP_ONLY) {
                if (!(drawable instanceof C6431g)) {
                    return m29132a(drawable, c6650d, resources);
                }
                InterfaceC6427c interfaceC6427cM29134c = m29134c((C6431g) drawable);
                interfaceC6427cM29134c.mo27399l(m29132a(interfaceC6427cM29134c.mo27399l(f25975a), c6650d, resources));
                return drawable;
            }
            return drawable;
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static Drawable m29136e(Drawable drawable, C6650d c6650d) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && c6650d != null && c6650d.m29126k() == C6650d.a.OVERLAY_COLOR) {
                C6436l c6436l = new C6436l(drawable);
                m29133b(c6436l, c6650d);
                c6436l.m27448y(c6650d.m29121f());
                return c6436l;
            }
            return drawable;
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    static Drawable m29137f(Drawable drawable, InterfaceC6441q interfaceC6441q) {
        return m29138g(drawable, interfaceC6441q, null);
    }

    /* JADX INFO: renamed from: g */
    static Drawable m29138g(Drawable drawable, InterfaceC6441q interfaceC6441q, PointF pointF) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || interfaceC6441q == null) {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            return drawable;
        }
        C6439o c6439o = new C6439o(drawable, interfaceC6441q);
        if (pointF != null) {
            c6439o.m27455B(pointF);
        }
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
        return c6439o;
    }

    /* JADX INFO: renamed from: h */
    static void m29139h(InterfaceC6433i interfaceC6433i) {
        interfaceC6433i.mo27432e(false);
        interfaceC6433i.mo27436r(0.0f);
        interfaceC6433i.mo27430a(0, 0.0f);
        interfaceC6433i.mo27435o(0.0f);
        interfaceC6433i.mo27434j(false);
        interfaceC6433i.mo27433h(false);
        interfaceC6433i.mo27431b(C6434j.m27438m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    static void m29140i(InterfaceC6427c interfaceC6427c, C6650d c6650d, Resources resources) {
        InterfaceC6427c interfaceC6427cM29134c = m29134c(interfaceC6427c);
        Drawable drawableMo27400s = interfaceC6427cM29134c.mo27400s();
        if (c6650d == null || c6650d.m29126k() != C6650d.a.BITMAP_ONLY) {
            if (drawableMo27400s instanceof InterfaceC6433i) {
                m29139h((InterfaceC6433i) drawableMo27400s);
            }
        } else if (drawableMo27400s instanceof InterfaceC6433i) {
            m29133b((InterfaceC6433i) drawableMo27400s, c6650d);
        } else if (drawableMo27400s != 0) {
            interfaceC6427cM29134c.mo27399l(f25975a);
            interfaceC6427cM29134c.mo27399l(m29132a(drawableMo27400s, c6650d, resources));
        }
    }

    /* JADX INFO: renamed from: j */
    static void m29141j(InterfaceC6427c interfaceC6427c, C6650d c6650d) {
        Drawable drawableMo27400s = interfaceC6427c.mo27400s();
        if (c6650d == null || c6650d.m29126k() != C6650d.a.OVERLAY_COLOR) {
            if (drawableMo27400s instanceof C6436l) {
                Drawable drawable = f25975a;
                interfaceC6427c.mo27399l(((C6436l) drawableMo27400s).mo27428v(drawable));
                drawable.setCallback(null);
                return;
            }
            return;
        }
        if (!(drawableMo27400s instanceof C6436l)) {
            interfaceC6427c.mo27399l(m29136e(interfaceC6427c.mo27399l(f25975a), c6650d));
            return;
        }
        C6436l c6436l = (C6436l) drawableMo27400s;
        m29133b(c6436l, c6650d);
        c6436l.m27448y(c6650d.m29121f());
    }

    /* JADX INFO: renamed from: k */
    static C6439o m29142k(InterfaceC6427c interfaceC6427c, InterfaceC6441q interfaceC6441q) {
        Drawable drawableM29137f = m29137f(interfaceC6427c.mo27399l(f25975a), interfaceC6441q);
        interfaceC6427c.mo27399l(drawableM29137f);
        AbstractC0924k.m3503h(drawableM29137f, "Parent has no child drawable!");
        return (C6439o) drawableM29137f;
    }
}
