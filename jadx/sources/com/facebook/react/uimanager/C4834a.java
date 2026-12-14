package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p367e4.C6157a;
import p367e4.C6158b;
import p367e4.C6159c;
import p367e4.C6162f;
import p367e4.C6163g;
import p367e4.C6165i;
import p367e4.C6166j;
import p405h4.C6717h;
import p405h4.C6719j;
import p405h4.C6721l;
import p405h4.C6725p;
import p405h4.C6726q;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;
import p405h4.EnumC6730u;

/* JADX INFO: renamed from: com.facebook.react.uimanager.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4834a {

    /* JADX INFO: renamed from: a */
    public static final C4834a f19292a = new C4834a();

    private C4834a() {
    }

    /* JADX INFO: renamed from: A */
    public static final void m21076A(View view, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        C6165i c6165iM21087h = f19292a.m21087h(view);
        if (num != null) {
            c6165iM21087h.m26442f(num.intValue());
        }
    }

    /* JADX INFO: renamed from: B */
    public static final void m21077B(View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21087h(view).m26443g(C4878z.f19384a.m21287b(f10));
    }

    /* JADX INFO: renamed from: C */
    public static final void m21078C(View view, EnumC6730u enumC6730u) {
        Intrinsics.checkNotNullParameter(view, "view");
        C6165i c6165iM21087h = f19292a.m21087h(view);
        if (enumC6730u != null) {
            c6165iM21087h.m26444h(enumC6730u);
        }
    }

    /* JADX INFO: renamed from: D */
    public static final void m21079D(View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21087h(view).m26445i(C4878z.f19384a.m21287b(f10));
    }

    /* JADX INFO: renamed from: a */
    public static final void m21080a(View view, Canvas canvas) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        m21081b(view, canvas, null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m21081b(View view, Canvas canvas, Function0 function0) {
        RectF rectFM29486a;
        float fM21287b;
        float fM21287b2;
        float fM21287b3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        C4834a c4834a = f19292a;
        C6162f c6162fM21090k = c4834a.m21090k(view);
        if (c6162fM21090k == null) {
            canvas.clipRect(rect);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        RectF rectF = new RectF();
        C6717h c6717hM26414d = c6162fM21090k.m26414d();
        if (c6717hM26414d != null) {
            int layoutDirection = c6162fM21090k.getLayoutDirection();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            rectFM29486a = c6717hM26414d.m29486a(layoutDirection, context);
        } else {
            rectFM29486a = null;
        }
        float f10 = c6162fM21090k.getBounds().left;
        float fM21287b4 = 0.0f;
        if (rectFM29486a != null) {
            fM21287b = C4878z.f19384a.m21287b(rectFM29486a.left);
        } else {
            fM21287b = 0.0f;
        }
        rectF.left = f10 + fM21287b;
        float f11 = c6162fM21090k.getBounds().top;
        if (rectFM29486a != null) {
            fM21287b2 = C4878z.f19384a.m21287b(rectFM29486a.top);
        } else {
            fM21287b2 = 0.0f;
        }
        rectF.top = f11 + fM21287b2;
        float f12 = c6162fM21090k.getBounds().right;
        if (rectFM29486a != null) {
            fM21287b3 = C4878z.f19384a.m21287b(rectFM29486a.right);
        } else {
            fM21287b3 = 0.0f;
        }
        rectF.right = f12 - fM21287b3;
        float f13 = c6162fM21090k.getBounds().bottom;
        if (rectFM29486a != null) {
            fM21287b4 = C4878z.f19384a.m21287b(rectFM29486a.bottom);
        }
        rectF.bottom = f13 - fM21287b4;
        C6719j c6719jM26415e = c6162fM21090k.m26415e();
        if (c6719jM26415e == null || !c6719jM26415e.m29491b()) {
            rectF.offset(rect.left, rect.top);
            canvas.clipRect(rectF);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Path pathM21082c = c4834a.m21082c(view, c6162fM21090k, rectF, rectFM29486a);
        pathM21082c.offset(rect.left, rect.top);
        canvas.clipPath(pathM21082c);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: c */
    private final Path m21082c(View view, C6162f c6162f, RectF rectF, RectF rectF2) {
        C6725p c6725pM29492c;
        C6726q c6726qM29513a;
        C6726q c6726qM29513a2;
        C6726q c6726qM29514b;
        C6726q c6726qM29514b2;
        C6726q c6726qM29516d;
        C6726q c6726qM29516d2;
        C6726q c6726qM29515c;
        C6726q c6726qM29515c2;
        C6719j c6719jM26415e = c6162f.m26415e();
        if (c6719jM26415e != null) {
            int layoutDirection = c6162f.getLayoutDirection();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c6725pM29492c = c6719jM26415e.m29492c(layoutDirection, context, C4878z.m21279g(c6162f.getBounds().width()), C4878z.m21279g(c6162f.getBounds().height()));
        } else {
            c6725pM29492c = null;
        }
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{m21091l((c6725pM29492c == null || (c6726qM29515c2 = c6725pM29492c.m29515c()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29515c2.m29519a())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.left)) : null), m21091l((c6725pM29492c == null || (c6726qM29515c = c6725pM29492c.m29515c()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29515c.m29520b())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.top)) : null), m21091l((c6725pM29492c == null || (c6726qM29516d2 = c6725pM29492c.m29516d()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29516d2.m29519a())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.right)) : null), m21091l((c6725pM29492c == null || (c6726qM29516d = c6725pM29492c.m29516d()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29516d.m29520b())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.top)) : null), m21091l((c6725pM29492c == null || (c6726qM29514b2 = c6725pM29492c.m29514b()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29514b2.m29519a())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.right)) : null), m21091l((c6725pM29492c == null || (c6726qM29514b = c6725pM29492c.m29514b()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29514b.m29520b())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.bottom)) : null), m21091l((c6725pM29492c == null || (c6726qM29513a2 = c6725pM29492c.m29513a()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29513a2.m29519a())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.left)) : null), m21091l((c6725pM29492c == null || (c6726qM29513a = c6725pM29492c.m29513a()) == null) ? null : Float.valueOf(C4878z.f19384a.m21287b(c6726qM29513a.m29520b())), rectF2 != null ? Float.valueOf(C4878z.f19384a.m21287b(rectF2.bottom)) : null)}, Path.Direction.CW);
        return path;
    }

    /* JADX INFO: renamed from: d */
    private final C6157a m21083d(View view) {
        C6162f c6162fM21086g = m21086g(view);
        C6157a c6157aM26411a = c6162fM21086g.m26411a();
        if (c6157aM26411a != null) {
            return c6157aM26411a;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C6157a c6157a = new C6157a(context, c6162fM21086g.m26415e(), c6162fM21086g.m26414d());
        view.setBackground(c6162fM21086g.m26422l(c6157a));
        return c6157a;
    }

    /* JADX INFO: renamed from: e */
    private final C6158b m21084e(View view) {
        C6162f c6162fM21086g = m21086g(view);
        C6158b c6158bM26412b = c6162fM21086g.m26412b();
        if (c6158bM26412b != null) {
            return c6158bM26412b;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C6158b c6158b = new C6158b(context, c6162fM21086g.m26415e(), c6162fM21086g.m26414d());
        view.setBackground(c6162fM21086g.m26423m(c6158b));
        return c6158b;
    }

    /* JADX INFO: renamed from: f */
    private final C6159c m21085f(View view) {
        C6162f c6162fM21086g = m21086g(view);
        C6159c c6159cM26413c = c6162fM21086g.m26413c();
        if (c6159cM26413c != null) {
            return c6159cM26413c;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C6719j c6719jM26415e = c6162fM21086g.m26415e();
        C6159c c6159c = new C6159c(context, new C4828V(0.0f), c6719jM26415e, c6162fM21086g.m26414d(), EnumC6720k.SOLID);
        view.setBackground(c6162fM21086g.m26424n(c6159c));
        return c6159c;
    }

    /* JADX INFO: renamed from: g */
    private final C6162f m21086g(View view) {
        if (view.getBackground() instanceof C6162f) {
            Drawable background = view.getBackground();
            Intrinsics.m34620e(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            return (C6162f) background;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C6162f c6162f = new C6162f(context, view.getBackground(), null, null, null, null, null, null, null, null, null, 2044, null);
        view.setBackground(c6162f);
        return c6162f;
    }

    /* JADX INFO: renamed from: h */
    private final C6165i m21087h(View view) {
        C6162f c6162fM21086g = m21086g(view);
        C6165i c6165iM26419i = c6162fM21086g.m26419i();
        if (c6165iM26419i != null) {
            return c6165iM26419i;
        }
        C6719j c6719jM26415e = c6162fM21086g.m26415e();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C6165i c6165i = new C6165i(context, c6719jM26415e, -16777216, 0.0f, EnumC6730u.SOLID, 0.0f);
        view.setBackground(c6162fM21086g.m26426p(c6165i));
        return c6165i;
    }

    /* JADX INFO: renamed from: i */
    private final C6157a m21088i(View view) {
        C6162f c6162fM21090k = m21090k(view);
        if (c6162fM21090k != null) {
            return c6162fM21090k.m26411a();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final Integer m21089j(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C6157a c6157aM21088i = f19292a.m21088i(view);
        if (c6157aM21088i != null) {
            return Integer.valueOf(c6157aM21088i.m26371b());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private final C6162f m21090k(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C6162f) {
            return (C6162f) background;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private final float m21091l(Float f10, Float f11) {
        return AbstractC8056f.m34707b((f10 != null ? f10.floatValue() : 0.0f) - (f11 != null ? f11.floatValue() : 0.0f), 0.0f);
    }

    /* JADX INFO: renamed from: n */
    public static final void m21092n(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getBackground() instanceof C6162f) {
            Drawable background = view.getBackground();
            Intrinsics.m34620e(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            view.setBackground(((C6162f) background).m26417g());
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m21093o(View view, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((num == null || num.intValue() == 0) && !(view.getBackground() instanceof C6162f)) {
            return;
        }
        f19292a.m21083d(view).m26372c(num != null ? num.intValue() : 0);
    }

    /* JADX INFO: renamed from: p */
    public static final void m21094p(View view, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21084e(view).m26381f(list);
    }

    /* JADX INFO: renamed from: q */
    public static final void m21095q(View view, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21084e(view).m26382g(list);
    }

    /* JADX INFO: renamed from: r */
    public static final void m21096r(View view, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21084e(view).m26383h(list);
    }

    /* JADX INFO: renamed from: s */
    public static final void m21097s(View view, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21084e(view).m26384i(list);
    }

    /* JADX INFO: renamed from: t */
    public static final void m21098t(View view, EnumC6729t edge, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(edge, "edge");
        f19292a.m21085f(view).m26404o(edge, num);
    }

    /* JADX INFO: renamed from: u */
    public static final void m21099u(View view, EnumC6718i corner, C4874v c4874v) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(corner, "corner");
        C4834a c4834a = f19292a;
        C6162f c6162fM21086g = c4834a.m21086g(view);
        C6719j c6719jM26415e = c6162fM21086g.m26415e();
        if (c6719jM26415e == null) {
            c6719jM26415e = new C6719j(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }
        c6162fM21086g.m26421k(c6719jM26415e);
        C6719j c6719jM26415e2 = c6162fM21086g.m26415e();
        if (c6719jM26415e2 != null) {
            c6719jM26415e2.m29493d(corner, c4874v);
        }
        if (view instanceof ImageView) {
            c4834a.m21083d(view);
        }
        C6157a c6157aM26411a = c6162fM21086g.m26411a();
        if (c6157aM26411a != null) {
            c6157aM26411a.m26374e(c6162fM21086g.m26415e());
        }
        C6158b c6158bM26412b = c6162fM21086g.m26412b();
        if (c6158bM26412b != null) {
            c6158bM26412b.m26386k(c6162fM21086g.m26415e());
        }
        C6159c c6159cM26413c = c6162fM21086g.m26413c();
        if (c6159cM26413c != null) {
            c6159cM26413c.m26406q(c6162fM21086g.m26415e());
        }
        C6157a c6157aM26411a2 = c6162fM21086g.m26411a();
        if (c6157aM26411a2 != null) {
            c6157aM26411a2.invalidateSelf();
        }
        C6158b c6158bM26412b2 = c6162fM21086g.m26412b();
        if (c6158bM26412b2 != null) {
            c6158bM26412b2.invalidateSelf();
        }
        C6159c c6159cM26413c2 = c6162fM21086g.m26413c();
        if (c6159cM26413c2 != null) {
            c6159cM26413c2.invalidateSelf();
        }
        List listM26418h = c6162fM21086g.m26418h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM26418h) {
            if (obj instanceof C6166j) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C6166j) it.next()).m26448c(c6162fM21086g.m26415e());
        }
        List listM26416f = c6162fM21086g.m26416f();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM26416f) {
            if (obj2 instanceof C6163g) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((C6163g) it2.next()).m26434e(c6162fM21086g.m26415e());
        }
        C6165i c6165iM26419i = c6162fM21086g.m26419i();
        if (c6165iM26419i != null) {
            c6165iM26419i.m26441e(c6162fM21086g.m26415e());
        }
        c6162fM21086g.invalidateSelf();
    }

    /* JADX INFO: renamed from: v */
    public static final void m21100v(View view, EnumC6720k enumC6720k) {
        Intrinsics.checkNotNullParameter(view, "view");
        f19292a.m21085f(view).m26407r(enumC6720k);
    }

    /* JADX INFO: renamed from: w */
    public static final void m21101w(View view, EnumC6729t edge, Float f10) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(edge, "edge");
        C4834a c4834a = f19292a;
        C6162f c6162fM21086g = c4834a.m21086g(view);
        C6717h c6717hM26414d = c6162fM21086g.m26414d();
        if (c6717hM26414d == null) {
            c6717hM26414d = new C6717h();
        }
        c6162fM21086g.m26420j(c6717hM26414d);
        C6717h c6717hM26414d2 = c6162fM21086g.m26414d();
        if (c6717hM26414d2 != null) {
            c6717hM26414d2.m29487b(edge, f10);
        }
        c4834a.m21085f(view).m26408s(edge.mo29533c(), f10 != null ? C4878z.f19384a.m21287b(f10.floatValue()) : Float.NaN);
        C6157a c6157aM26411a = c6162fM21086g.m26411a();
        if (c6157aM26411a != null) {
            c6157aM26411a.m26373d(c6162fM21086g.m26414d());
        }
        C6158b c6158bM26412b = c6162fM21086g.m26412b();
        if (c6158bM26412b != null) {
            c6158bM26412b.m26385j(c6162fM21086g.m26414d());
        }
        C6159c c6159cM26413c = c6162fM21086g.m26413c();
        if (c6159cM26413c != null) {
            c6159cM26413c.m26405p(c6162fM21086g.m26414d());
        }
        C6157a c6157aM26411a2 = c6162fM21086g.m26411a();
        if (c6157aM26411a2 != null) {
            c6157aM26411a2.invalidateSelf();
        }
        C6158b c6158bM26412b2 = c6162fM21086g.m26412b();
        if (c6158bM26412b2 != null) {
            c6158bM26412b2.invalidateSelf();
        }
        C6159c c6159cM26413c2 = c6162fM21086g.m26413c();
        if (c6159cM26413c2 != null) {
            c6159cM26413c2.invalidateSelf();
        }
        C6717h c6717hM26414d3 = c6162fM21086g.m26414d();
        if (c6717hM26414d3 == null) {
            c6717hM26414d3 = new C6717h();
        }
        c6162fM21086g.m26420j(c6717hM26414d3);
        C6717h c6717hM26414d4 = c6162fM21086g.m26414d();
        if (c6717hM26414d4 != null) {
            c6717hM26414d4.m29487b(edge, f10);
        }
        List listM26416f = c6162fM21086g.m26416f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM26416f) {
            if (obj instanceof C6163g) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C6163g) it.next()).m26433d(c6162fM21086g.m26414d());
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m21102x(View view, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (readableArray == null) {
            m21103y(view, CollectionsKt.m34527m());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            C6721l.a aVar = C6721l.f26605g;
            ReadableMap map = readableArray.getMap(i10);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C6721l c6721lM29503a = aVar.m29503a(map, context);
            if (c6721lM29503a == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(c6721lM29503a);
        }
        m21103y(view, arrayList);
    }

    /* JADX INFO: renamed from: y */
    public static final void m21103y(View view, List shadows) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(shadows, "shadows");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C6162f c6162fM21086g = f19292a.m21086g(view);
        C6717h c6717hM26414d = c6162fM21086g.m26414d();
        C6719j c6719jM26415e = c6162fM21086g.m26415e();
        Iterator it = shadows.iterator();
        while (it.hasNext()) {
            C6721l c6721l = (C6721l) it.next();
            float fM29500d = c6721l.m29500d();
            float fM29501e = c6721l.m29501e();
            Integer numM29498b = c6721l.m29498b();
            int iIntValue = numM29498b != null ? numM29498b.intValue() : -16777216;
            Float fM29497a = c6721l.m29497a();
            float fFloatValue = fM29497a != null ? fM29497a.floatValue() : 0.0f;
            Float fM29502f = c6721l.m29502f();
            float fFloatValue2 = fM29502f != null ? fM29502f.floatValue() : 0.0f;
            Boolean boolM29499c = c6721l.m29499c();
            boolean zBooleanValue = boolM29499c != null ? boolM29499c.booleanValue() : false;
            if (zBooleanValue) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                arrayList.add(new C6163g(context, iIntValue, fM29500d, fM29501e, fFloatValue, fFloatValue2, c6717hM26414d, c6719jM26415e));
            } else if (!zBooleanValue) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                arrayList2.add(new C6166j(context2, iIntValue, fM29500d, fM29501e, fFloatValue, fFloatValue2, c6719jM26415e));
            }
        }
        view.setBackground(f19292a.m21086g(view).m26427q(arrayList2, arrayList));
    }

    /* JADX INFO: renamed from: z */
    public static final void m21104z(View view, Drawable drawable) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackground(f19292a.m21086g(view).m26425o(drawable));
    }

    /* JADX INFO: renamed from: m */
    public final void m21105m(View view, Rect outRect) {
        RectF rectFM29486a;
        C6717h c6717hM26414d;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        C6162f c6162fM21090k = m21090k(view);
        if (c6162fM21090k == null || (c6717hM26414d = c6162fM21090k.m26414d()) == null) {
            rectFM29486a = null;
        } else {
            int layoutDirection = c6162fM21090k.getLayoutDirection();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            rectFM29486a = c6717hM26414d.m29486a(layoutDirection, context);
        }
        if (rectFM29486a == null) {
            outRect.set(0, 0, view.getWidth(), view.getHeight());
        } else {
            C4878z c4878z = C4878z.f19384a;
            outRect.set((int) c4878z.m21287b(rectFM29486a.left), (int) c4878z.m21287b(rectFM29486a.top), (int) (view.getWidth() - c4878z.m21287b(rectFM29486a.right)), (int) (view.getHeight() - c4878z.m21287b(rectFM29486a.bottom)));
        }
    }
}
