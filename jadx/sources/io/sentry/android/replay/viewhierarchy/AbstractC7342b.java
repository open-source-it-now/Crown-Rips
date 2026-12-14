package io.sentry.android.replay.viewhierarchy;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import io.sentry.C7725w3;
import io.sentry.android.replay.AbstractC7284f;
import io.sentry.android.replay.util.AbstractC7336q;
import io.sentry.android.replay.util.C7320a;
import io.sentry.android.replay.util.InterfaceC7335p;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7342b {

    /* JADX INFO: renamed from: m */
    public static final a f28894m = new a(null);

    /* JADX INFO: renamed from: n */
    public static final int f28895n = 8;

    /* JADX INFO: renamed from: a */
    private final float f28896a;

    /* JADX INFO: renamed from: b */
    private final float f28897b;

    /* JADX INFO: renamed from: c */
    private final int f28898c;

    /* JADX INFO: renamed from: d */
    private final int f28899d;

    /* JADX INFO: renamed from: e */
    private final float f28900e;

    /* JADX INFO: renamed from: f */
    private final int f28901f;

    /* JADX INFO: renamed from: g */
    private final AbstractC7342b f28902g;

    /* JADX INFO: renamed from: h */
    private final boolean f28903h;

    /* JADX INFO: renamed from: i */
    private boolean f28904i;

    /* JADX INFO: renamed from: j */
    private final boolean f28905j;

    /* JADX INFO: renamed from: k */
    private final Rect f28906k;

    /* JADX INFO: renamed from: l */
    private List f28907l;

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final boolean m31859b(Class cls, Set set) {
            while (cls != null) {
                if (set.contains(cls.getName())) {
                    return true;
                }
                cls = cls.getSuperclass();
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        private final boolean m31860c(View view, C7725w3 c7725w3) {
            String strM33685f = c7725w3.getSessionReplay().m33685f();
            if (strM33685f == null) {
                return false;
            }
            return Intrinsics.m34617b(view.getClass().getName(), strM33685f);
        }

        /* JADX INFO: renamed from: d */
        private final boolean m31861d(ViewParent viewParent, C7725w3 c7725w3) {
            String strM33698t = c7725w3.getSessionReplay().m33698t();
            if (strM33698t == null) {
                return false;
            }
            return Intrinsics.m34617b(viewParent.getClass().getName(), strM33698t);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        /* JADX WARN: Code duplicated, block: B:16:0x0037  */
        /* JADX WARN: Code duplicated, block: B:18:0x003f  */
        /* JADX WARN: Code duplicated, block: B:19:0x0042  */
        /* JADX WARN: Code duplicated, block: B:21:0x0045  */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0068  */
        /* JADX WARN: Code duplicated, block: B:31:0x006e  */
        /* JADX WARN: Code duplicated, block: B:35:0x0083 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x009b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x009c  */
        /* JADX INFO: renamed from: e */
        private final boolean m31862e(View view, C7725w3 c7725w3) {
            Object tag;
            String str;
            Class<?> cls;
            Set setM33697s;
            ViewParent parent;
            String lowerCase;
            Object tag2 = view.getTag();
            String str2 = tag2 instanceof String ? (String) tag2 : null;
            if (str2 != null) {
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 == null || !StringsKt.m34864Q(lowerCase2, "sentry-unmask", false, 2, null)) {
                    if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "unmask")) {
                        tag = view.getTag();
                        if (tag instanceof String) {
                            str = (String) tag;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (lowerCase != null || !StringsKt.m34864Q(lowerCase, "sentry-mask", false, 2, null)) {
                                if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "mask")) {
                                    if (!m31860c(view, c7725w3) && view.getParent() != null) {
                                        parent = view.getParent();
                                        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                                        if (m31861d(parent, c7725w3)) {
                                            return false;
                                        }
                                    }
                                    cls = view.getClass();
                                    setM33697s = c7725w3.getSessionReplay().m33697s();
                                    Intrinsics.checkNotNullExpressionValue(setM33697s, "getUnmaskViewClasses(...)");
                                    if (m31859b(cls, setM33697s)) {
                                        return false;
                                    }
                                    Class<?> cls2 = view.getClass();
                                    Set setM33684e = c7725w3.getSessionReplay().m33684e();
                                    Intrinsics.checkNotNullExpressionValue(setM33684e, "getMaskViewClasses(...)");
                                    return m31859b(cls2, setM33684e);
                                }
                            }
                        } else if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "mask")) {
                            if (!m31860c(view, c7725w3)) {
                                parent = view.getParent();
                                Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                                if (m31861d(parent, c7725w3)) {
                                    return false;
                                }
                            }
                            cls = view.getClass();
                            setM33697s = c7725w3.getSessionReplay().m33697s();
                            Intrinsics.checkNotNullExpressionValue(setM33697s, "getUnmaskViewClasses(...)");
                            if (m31859b(cls, setM33697s)) {
                                return false;
                            }
                            Class<?> cls3 = view.getClass();
                            Set setM33684e2 = c7725w3.getSessionReplay().m33684e();
                            Intrinsics.checkNotNullExpressionValue(setM33684e2, "getMaskViewClasses(...)");
                            return m31859b(cls3, setM33684e2);
                        }
                        return true;
                    }
                }
            } else if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "unmask")) {
                tag = view.getTag();
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = null;
                }
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "mask")) {
                            if (!m31860c(view, c7725w3)) {
                                parent = view.getParent();
                                Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                                if (m31861d(parent, c7725w3)) {
                                    return false;
                                }
                            }
                            cls = view.getClass();
                            setM33697s = c7725w3.getSessionReplay().m33697s();
                            Intrinsics.checkNotNullExpressionValue(setM33697s, "getUnmaskViewClasses(...)");
                            if (m31859b(cls, setM33697s)) {
                                return false;
                            }
                            Class<?> cls4 = view.getClass();
                            Set setM33684e3 = c7725w3.getSessionReplay().m33684e();
                            Intrinsics.checkNotNullExpressionValue(setM33684e3, "getMaskViewClasses(...)");
                            return m31859b(cls4, setM33684e3);
                        }
                    } else if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "mask")) {
                        if (!m31860c(view, c7725w3)) {
                            parent = view.getParent();
                            Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                            if (m31861d(parent, c7725w3)) {
                                return false;
                            }
                        }
                        cls = view.getClass();
                        setM33697s = c7725w3.getSessionReplay().m33697s();
                        Intrinsics.checkNotNullExpressionValue(setM33697s, "getUnmaskViewClasses(...)");
                        if (m31859b(cls, setM33697s)) {
                            return false;
                        }
                        Class<?> cls5 = view.getClass();
                        Set setM33684e4 = c7725w3.getSessionReplay().m33684e();
                        Intrinsics.checkNotNullExpressionValue(setM33684e4, "getMaskViewClasses(...)");
                        return m31859b(cls5, setM33684e4);
                    }
                } else if (!Intrinsics.m34617b(view.getTag(AbstractC7284f.f28703a), "mask")) {
                    if (!m31860c(view, c7725w3)) {
                        parent = view.getParent();
                        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                        if (m31861d(parent, c7725w3)) {
                            return false;
                        }
                    }
                    cls = view.getClass();
                    setM33697s = c7725w3.getSessionReplay().m33697s();
                    Intrinsics.checkNotNullExpressionValue(setM33697s, "getUnmaskViewClasses(...)");
                    if (m31859b(cls, setM33697s)) {
                        return false;
                    }
                    Class<?> cls6 = view.getClass();
                    Set setM33684e5 = c7725w3.getSessionReplay().m33684e();
                    Intrinsics.checkNotNullExpressionValue(setM33684e5, "getMaskViewClasses(...)");
                    return m31859b(cls6, setM33684e5);
                }
                return true;
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC7342b m31863a(View view, AbstractC7342b abstractC7342b, int i10, C7725w3 options) {
            Drawable drawable;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(options, "options");
            Pair pairM31809g = AbstractC7336q.m31809g(view);
            boolean zBooleanValue = ((Boolean) pairM31809g.getFirst()).booleanValue();
            Rect rect = (Rect) pairM31809g.getSecond();
            boolean z10 = zBooleanValue && m31862e(view, options);
            if (!(view instanceof TextView)) {
                if (!(view instanceof ImageView)) {
                    return new b(view.getX(), view.getY(), view.getWidth(), view.getHeight(), (abstractC7342b != null ? abstractC7342b.m31851a() : 0.0f) + view.getElevation(), i10, abstractC7342b, z10, false, zBooleanValue, rect);
                }
                if (abstractC7342b != null) {
                    abstractC7342b.m31857g(true);
                }
                ImageView imageView = (ImageView) view;
                return new c(imageView.getX(), imageView.getY(), imageView.getWidth(), imageView.getHeight(), (abstractC7342b != null ? abstractC7342b.m31851a() : 0.0f) + imageView.getElevation(), i10, abstractC7342b, z10 && (drawable = imageView.getDrawable()) != null && AbstractC7336q.m31808f(drawable), true, zBooleanValue, rect);
            }
            if (abstractC7342b != null) {
                abstractC7342b.m31857g(true);
            }
            TextView textView = (TextView) view;
            Layout layout = textView.getLayout();
            C7320a c7320a = layout != null ? new C7320a(layout) : null;
            int iM31812j = AbstractC7336q.m31812j(textView.getCurrentTextColor());
            int totalPaddingLeft = textView.getTotalPaddingLeft();
            int iM31805c = AbstractC7336q.m31805c(textView);
            float x10 = textView.getX();
            float y10 = textView.getY();
            int width = textView.getWidth();
            float fM31851a = 0.0f;
            int height = textView.getHeight();
            if (abstractC7342b != null) {
                fM31851a = abstractC7342b.m31851a();
            }
            return new d(c7320a, Integer.valueOf(iM31812j), totalPaddingLeft, iM31805c, x10, y10, width, height, fM31851a + textView.getElevation(), i10, abstractC7342b, z10, true, zBooleanValue, rect);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC7342b {
        public b(float f10, float f11, int i10, int i11, float f12, int i12, AbstractC7342b abstractC7342b, boolean z10, boolean z11, boolean z12, Rect rect) {
            super(f10, f11, i10, i11, f12, i12, abstractC7342b, z10, z11, z12, rect, null);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC7342b {
        public c(float f10, float f11, int i10, int i11, float f12, int i12, AbstractC7342b abstractC7342b, boolean z10, boolean z11, boolean z12, Rect rect) {
            super(f10, f11, i10, i11, f12, i12, abstractC7342b, z10, z11, z12, rect, null);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC7342b {

        /* JADX INFO: renamed from: o */
        private final InterfaceC7335p f28908o;

        /* JADX INFO: renamed from: p */
        private final Integer f28909p;

        /* JADX INFO: renamed from: q */
        private final int f28910q;

        /* JADX INFO: renamed from: r */
        private final int f28911r;

        public /* synthetic */ d(InterfaceC7335p interfaceC7335p, Integer num, int i10, int i11, float f10, float f11, int i12, int i13, float f12, int i14, AbstractC7342b abstractC7342b, boolean z10, boolean z11, boolean z12, Rect rect, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? null : interfaceC7335p, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? 0 : i10, (i15 & 8) != 0 ? 0 : i11, f10, f11, i12, i13, f12, i14, (i15 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : abstractC7342b, (i15 & 2048) != 0 ? false : z10, (i15 & 4096) != 0 ? false : z11, (i15 & 8192) != 0 ? false : z12, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : rect);
        }

        /* JADX INFO: renamed from: i */
        public final Integer m31864i() {
            return this.f28909p;
        }

        /* JADX INFO: renamed from: j */
        public final InterfaceC7335p m31865j() {
            return this.f28908o;
        }

        /* JADX INFO: renamed from: k */
        public final int m31866k() {
            return this.f28910q;
        }

        /* JADX INFO: renamed from: l */
        public final int m31867l() {
            return this.f28911r;
        }

        public d(InterfaceC7335p interfaceC7335p, Integer num, int i10, int i11, float f10, float f11, int i12, int i13, float f12, int i14, AbstractC7342b abstractC7342b, boolean z10, boolean z11, boolean z12, Rect rect) {
            super(f10, f11, i12, i13, f12, i14, abstractC7342b, z10, z11, z12, rect, null);
            this.f28908o = interfaceC7335p;
            this.f28909p = num;
            this.f28910q = i10;
            this.f28911r = i11;
        }
    }

    public /* synthetic */ AbstractC7342b(float f10, float f11, int i10, int i11, float f12, int i12, AbstractC7342b abstractC7342b, boolean z10, boolean z11, boolean z12, Rect rect, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, f12, i12, abstractC7342b, z10, z11, z12, rect);
    }

    /* JADX INFO: renamed from: a */
    public final float m31851a() {
        return this.f28900e;
    }

    /* JADX INFO: renamed from: b */
    public final int m31852b() {
        return this.f28899d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31853c() {
        return this.f28903h;
    }

    /* JADX INFO: renamed from: d */
    public final Rect m31854d() {
        return this.f28906k;
    }

    /* JADX INFO: renamed from: e */
    public final int m31855e() {
        return this.f28898c;
    }

    /* JADX INFO: renamed from: f */
    public final void m31856f(List list) {
        this.f28907l = list;
    }

    /* JADX INFO: renamed from: g */
    public final void m31857g(boolean z10) {
        for (AbstractC7342b abstractC7342b = this.f28902g; abstractC7342b != null; abstractC7342b = abstractC7342b.f28902g) {
            abstractC7342b.f28904i = z10;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m31858h(Function1 callback) {
        List list;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((Boolean) callback.invoke(this)).booleanValue() || (list = this.f28907l) == null) {
            return;
        }
        Intrinsics.m34619d(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC7342b) it.next()).m31858h(callback);
        }
    }

    private AbstractC7342b(float f10, float f11, int i10, int i11, float f12, int i12, AbstractC7342b abstractC7342b, boolean z10, boolean z11, boolean z12, Rect rect) {
        this.f28896a = f10;
        this.f28897b = f11;
        this.f28898c = i10;
        this.f28899d = i11;
        this.f28900e = f12;
        this.f28901f = i12;
        this.f28902g = abstractC7342b;
        this.f28903h = z10;
        this.f28904i = z11;
        this.f28905j = z12;
        this.f28906k = rect;
    }
}
