package p367e4;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.facebook.react.uimanager.C4878z;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p405h4.C6717h;
import p405h4.C6719j;
import p405h4.C6725p;

/* JADX INFO: renamed from: e4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6162f extends LayerDrawable {

    /* JADX INFO: renamed from: r */
    public static final a f23473r = new a(null);

    /* JADX INFO: renamed from: a */
    private final Context f23474a;

    /* JADX INFO: renamed from: b */
    private final Drawable f23475b;

    /* JADX INFO: renamed from: c */
    private final List f23476c;

    /* JADX INFO: renamed from: d */
    private final C6157a f23477d;

    /* JADX INFO: renamed from: e */
    private final C6158b f23478e;

    /* JADX INFO: renamed from: f */
    private final C6159c f23479f;

    /* JADX INFO: renamed from: i */
    private final Drawable f23480i;

    /* JADX INFO: renamed from: n */
    private final List f23481n;

    /* JADX INFO: renamed from: o */
    private final C6165i f23482o;

    /* JADX INFO: renamed from: p */
    private C6717h f23483p;

    /* JADX INFO: renamed from: q */
    private C6719j f23484q;

    /* JADX INFO: renamed from: e4.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Drawable[] m26429b(Drawable drawable, List list, C6157a c6157a, C6158b c6158b, C6159c c6159c, Drawable drawable2, List list2, C6165i c6165i) {
            ArrayList arrayList = new ArrayList();
            if (drawable != null) {
                arrayList.add(drawable);
            }
            arrayList.addAll(CollectionsKt.m34555O(list));
            if (c6157a != null) {
                arrayList.add(c6157a);
            }
            if (c6158b != null) {
                arrayList.add(c6158b);
            }
            if (c6159c != null) {
                arrayList.add(c6159c);
            }
            if (drawable2 != null) {
                arrayList.add(drawable2);
            }
            arrayList.addAll(CollectionsKt.m34555O(list2));
            if (c6165i != null) {
                arrayList.add(c6165i);
            }
            return (Drawable[]) arrayList.toArray(new Drawable[0]);
        }

        private a() {
        }
    }

    public /* synthetic */ C6162f(Context context, Drawable drawable, List list, C6157a c6157a, C6158b c6158b, C6159c c6159c, Drawable drawable2, List list2, C6165i c6165i, C6717h c6717h, C6719j c6719j, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : drawable, (i10 & 4) != 0 ? CollectionsKt.m34527m() : list, (i10 & 8) != 0 ? null : c6157a, (i10 & 16) != 0 ? null : c6158b, (i10 & 32) != 0 ? null : c6159c, (i10 & 64) != 0 ? null : drawable2, (i10 & 128) != 0 ? CollectionsKt.m34527m() : list2, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : c6165i, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : c6717h, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : c6719j);
    }

    /* JADX INFO: renamed from: a */
    public final C6157a m26411a() {
        return this.f23477d;
    }

    /* JADX INFO: renamed from: b */
    public final C6158b m26412b() {
        return this.f23478e;
    }

    /* JADX INFO: renamed from: c */
    public final C6159c m26413c() {
        return this.f23479f;
    }

    /* JADX INFO: renamed from: d */
    public final C6717h m26414d() {
        return this.f23483p;
    }

    /* JADX INFO: renamed from: e */
    public final C6719j m26415e() {
        return this.f23484q;
    }

    /* JADX INFO: renamed from: f */
    public final List m26416f() {
        return this.f23481n;
    }

    /* JADX INFO: renamed from: g */
    public final Drawable m26417g() {
        return this.f23475b;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        C6719j c6719j = this.f23484q;
        if (c6719j == null || !c6719j.m29491b()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        C6719j c6719j2 = this.f23484q;
        C6725p c6725pM29492c = c6719j2 != null ? c6719j2.m29492c(getLayoutDirection(), this.f23474a, getBounds().width(), getBounds().height()) : null;
        C6717h c6717h = this.f23483p;
        RectF rectFM29486a = c6717h != null ? c6717h.m29486a(getLayoutDirection(), this.f23474a) : null;
        if (c6725pM29492c != null) {
            RectF rectF = new RectF(getBounds());
            C4878z c4878z = C4878z.f19384a;
            path.addRoundRect(rectF, new float[]{c4878z.m21287b(c6725pM29492c.m29515c().m29519a() + (rectFM29486a != null ? rectFM29486a.left : 0.0f)), c4878z.m21287b(c6725pM29492c.m29515c().m29520b() + (rectFM29486a != null ? rectFM29486a.top : 0.0f)), c4878z.m21287b(c6725pM29492c.m29516d().m29519a() + (rectFM29486a != null ? rectFM29486a.right : 0.0f)), c4878z.m21287b(c6725pM29492c.m29516d().m29520b() + (rectFM29486a != null ? rectFM29486a.top : 0.0f)), c4878z.m21287b(c6725pM29492c.m29514b().m29519a() + (rectFM29486a != null ? rectFM29486a.right : 0.0f)), c4878z.m21287b(c6725pM29492c.m29514b().m29520b() + (rectFM29486a != null ? rectFM29486a.bottom : 0.0f)), c4878z.m21287b(c6725pM29492c.m29513a().m29519a() + (rectFM29486a != null ? rectFM29486a.left : 0.0f)), c4878z.m21287b(c6725pM29492c.m29513a().m29520b() + (rectFM29486a != null ? rectFM29486a.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }

    /* JADX INFO: renamed from: h */
    public final List m26418h() {
        return this.f23476c;
    }

    /* JADX INFO: renamed from: i */
    public final C6165i m26419i() {
        return this.f23482o;
    }

    /* JADX INFO: renamed from: j */
    public final void m26420j(C6717h c6717h) {
        this.f23483p = c6717h;
    }

    /* JADX INFO: renamed from: k */
    public final void m26421k(C6719j c6719j) {
        this.f23484q = c6719j;
    }

    /* JADX INFO: renamed from: l */
    public final C6162f m26422l(C6157a c6157a) {
        return new C6162f(this.f23474a, this.f23475b, this.f23476c, c6157a, this.f23478e, this.f23479f, this.f23480i, this.f23481n, this.f23482o, this.f23483p, this.f23484q);
    }

    /* JADX INFO: renamed from: m */
    public final C6162f m26423m(C6158b c6158b) {
        return new C6162f(this.f23474a, this.f23475b, this.f23476c, this.f23477d, c6158b, this.f23479f, this.f23480i, this.f23481n, this.f23482o, this.f23483p, this.f23484q);
    }

    /* JADX INFO: renamed from: n */
    public final C6162f m26424n(C6159c border) {
        Intrinsics.checkNotNullParameter(border, "border");
        return new C6162f(this.f23474a, this.f23475b, this.f23476c, this.f23477d, this.f23478e, border, this.f23480i, this.f23481n, this.f23482o, this.f23483p, this.f23484q);
    }

    /* JADX INFO: renamed from: o */
    public final C6162f m26425o(Drawable drawable) {
        return new C6162f(this.f23474a, this.f23475b, this.f23476c, this.f23477d, this.f23478e, this.f23479f, drawable, this.f23481n, this.f23482o, this.f23483p, this.f23484q);
    }

    /* JADX INFO: renamed from: p */
    public final C6162f m26426p(C6165i outline) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        return new C6162f(this.f23474a, this.f23475b, this.f23476c, this.f23477d, this.f23478e, this.f23479f, this.f23480i, this.f23481n, outline, this.f23483p, this.f23484q);
    }

    /* JADX INFO: renamed from: q */
    public final C6162f m26427q(List outerShadows, List innerShadows) {
        Intrinsics.checkNotNullParameter(outerShadows, "outerShadows");
        Intrinsics.checkNotNullParameter(innerShadows, "innerShadows");
        return new C6162f(this.f23474a, this.f23475b, outerShadows, this.f23477d, this.f23478e, this.f23479f, this.f23480i, innerShadows, this.f23482o, this.f23483p, this.f23484q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6162f(Context context, Drawable drawable, List outerShadows, C6157a c6157a, C6158b c6158b, C6159c c6159c, Drawable drawable2, List innerShadows, C6165i c6165i, C6717h c6717h, C6719j c6719j) {
        super(f23473r.m26429b(drawable, outerShadows, c6157a, c6158b, c6159c, drawable2, innerShadows, c6165i));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outerShadows, "outerShadows");
        Intrinsics.checkNotNullParameter(innerShadows, "innerShadows");
        this.f23474a = context;
        this.f23475b = drawable;
        this.f23476c = outerShadows;
        this.f23477d = c6157a;
        this.f23478e = c6158b;
        this.f23479f = c6159c;
        this.f23480i = drawable2;
        this.f23481n = innerShadows;
        this.f23482o = c6165i;
        this.f23483p = c6717h;
        this.f23484q = c6719j;
        setPaddingMode(1);
    }
}
