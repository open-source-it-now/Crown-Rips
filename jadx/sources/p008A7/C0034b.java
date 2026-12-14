package p008A7;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.interfaces.ExtraWindowEventListener;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p156N.AbstractC1618W;
import p156N.AbstractC1641j0;
import p156N.C1604K0;
import p156N.C1669x0;
import p259V6.InterfaceC2691s;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p370e7.EnumC6181m;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: A7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m34231d2 = {"LA7/b;", "Lh7/c;", "Lcom/facebook/react/interfaces/ExtraWindowEventListener;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/view/Window;", "window", "", "onExtraWindowCreate", "(Landroid/view/Window;)V", "onExtraWindowDestroy", "", "d", "Lkotlin/Lazy;", "t", "()Z", "isContrastEnforced", "Landroid/app/Activity;", "r", "()Landroid/app/Activity;", "currentActivity", "Lcom/facebook/react/bridge/ReactApplicationContext;", "s", "()Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "a", "expo-navigation-bar_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0034b extends AbstractC6740c implements ExtraWindowEventListener {

    /* JADX INFO: renamed from: f */
    private static final Set f236f = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy isContrastEnforced = AbstractC8202g.m35228a(new Function0() { // from class: A7.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C0034b.m129u(this.f234a));
        }
    });

    /* JADX INFO: renamed from: A7.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Function0 {

        /* JADX INFO: renamed from: A7.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ View f239a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C0034b f240b;

            /* JADX INFO: renamed from: A7.b$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            static final class ViewOnSystemUiVisibilityChangeListenerC9512a implements View.OnSystemUiVisibilityChangeListener {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ C0034b f241a;

                ViewOnSystemUiVisibilityChangeListenerC9512a(C0034b c0034b) {
                    this.f241a = c0034b;
                }

                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public final void onSystemUiVisibilityChange(int i10) {
                    String str = (i10 & 2) == 0 ? "visible" : "hidden";
                    C0034b c0034b = this.f241a;
                    Bundle bundle = new Bundle();
                    bundle.putString("visibility", str);
                    bundle.putInt("rawVisibility", i10);
                    Unit unit = Unit.f30640a;
                    c0034b.m29575i("ExpoNavigationBar.didChange", bundle);
                }
            }

            a(View view, C0034b c0034b) {
                this.f239a = view;
                this.f240b = c0034b;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f239a.setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC9512a(this.f240b));
            }
        }

        b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m131a() {
            View decorView = C0034b.this.m126r().getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            decorView.post(new a(decorView, C0034b.this));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m131a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c implements Function0 {

        /* JADX INFO: renamed from: A7.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ View f243a;

            a(View view) {
                this.f243a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f243a.setOnSystemUiVisibilityChangeListener(null);
            }
        }

        c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m132a() {
            View decorView = C0034b.this.m126r().getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            decorView.post(new a(decorView));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m132a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function2 {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m133a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            boolean zM34617b = Intrinsics.m34617b((String) promise, "dark");
            Window window = C0034b.this.m126r().getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            AbstractC0035c.m143b(window, zM34617b, C0034b.this.m128t());
            Set<Window> set = C0034b.f236f;
            Intrinsics.checkNotNullExpressionValue(set, "access$getExtraWindows$cp(...)");
            for (Window window2 : set) {
                Intrinsics.m34619d(window2);
                AbstractC0035c.m143b(window2, zM34617b, C0034b.this.m128t());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m133a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f245a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: A7.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            boolean zM34617b = Intrinsics.m34617b((String) objArr[0], "dark");
            Window window = C0034b.this.m126r().getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            AbstractC0035c.m143b(window, zM34617b, C0034b.this.m128t());
            Set<Window> set = C0034b.f236f;
            Intrinsics.checkNotNullExpressionValue(set, "access$getExtraWindows$cp(...)");
            for (Window window2 : set) {
                Intrinsics.m34619d(window2);
                AbstractC0035c.m143b(window2, zM34617b, C0034b.this.m128t());
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function2 {
        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m136a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            boolean zBooleanValue = ((Boolean) promise).booleanValue();
            Window window = C0034b.this.m126r().getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            AbstractC0035c.m142a(window, zBooleanValue);
            Set<Window> set = C0034b.f236f;
            Intrinsics.checkNotNullExpressionValue(set, "access$getExtraWindows$cp(...)");
            for (Window window2 : set) {
                Intrinsics.m34619d(window2);
                AbstractC0035c.m142a(window2, zBooleanValue);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m136a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f248a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Boolean.TYPE);
        }
    }

    /* JADX INFO: renamed from: A7.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function1 {
        public i() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
            Window window = C0034b.this.m126r().getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            AbstractC0035c.m142a(window, zBooleanValue);
            Set<Window> set = C0034b.f236f;
            Intrinsics.checkNotNullExpressionValue(set, "access$getExtraWindows$cp(...)");
            for (Window window2 : set) {
                Intrinsics.m34619d(window2);
                AbstractC0035c.m142a(window2, zBooleanValue);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function1 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            boolean zIsVisible;
            Intrinsics.checkNotNullParameter(it, "it");
            if (Build.VERSION.SDK_INT >= 30) {
                zIsVisible = C0034b.this.m126r().getWindow().getDecorView().getRootWindowInsets().isVisible(WindowInsets.Type.navigationBars());
            } else {
                zIsVisible = (C0034b.this.m126r().getWindow().getDecorView().getSystemUiVisibility() & 2) == 0;
            }
            return zIsVisible ? "visible" : "hidden";
        }
    }

    /* JADX INFO: renamed from: A7.b$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {
        public k() {
        }

        /* JADX INFO: renamed from: a */
        public final void m140a() {
            ReactApplicationContext reactApplicationContextM127s = C0034b.this.m127s();
            if (reactApplicationContextM127s != null) {
                reactApplicationContextM127s.addExtraWindowEventListener(C0034b.this);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m140a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A7.b$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function0 {
        public l() {
        }

        /* JADX INFO: renamed from: a */
        public final void m141a() {
            ReactApplicationContext reactApplicationContextM127s = C0034b.this.m127s();
            if (reactApplicationContextM127s != null) {
                reactApplicationContextM127s.removeExtraWindowEventListener(C0034b.this);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m141a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final Activity m126r() {
        return mo29572a().m10348D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final ReactApplicationContext m127s() {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z instanceof ReactApplicationContext) {
            return (ReactApplicationContext) contextM10378z;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final boolean m128t() {
        return ((Boolean) this.isContrastEnforced.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final boolean m129u(C0034b c0034b) {
        Resources.Theme theme = c0034b.m126r().getTheme();
        TypedValue typedValue = new TypedValue();
        return (theme.resolveAttribute(R.attr.enforceNavigationBarContrast, typedValue, true) && typedValue.data == 0) ? false : true;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Object objM35233b2;
        AbstractC6175g c6182n2;
        AbstractC6175g c6174f2;
        AbstractC6175g c6182n3;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoNavigationBar");
            c6741d.m29944d("ExpoNavigationBar.didChange");
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new k()));
            Map mapM29566v2 = c6741d.m29566v();
            EnumC4082e enumC4082e2 = EnumC4082e.MODULE_DESTROY;
            mapM29566v2.put(enumC4082e2, new C4078a(enumC4082e2, new l()));
            c6741d.m29946f(new b());
            c6741d.m29948h(new c());
            boolean zM34617b = Intrinsics.m34617b(String.class, InterfaceC2691s.class);
            Class cls = Float.TYPE;
            Class cls2 = Double.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("setStyle", new C8770b[0], new d());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), e.f245a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b};
                f fVar = new f();
                if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n = new C6180l("setStyle", c8770bArr, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n = new C6176h("setStyle", c8770bArr, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n = new C6177i("setStyle", c8770bArr, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n = new C6178j("setStyle", c8770bArr, fVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("setStyle", c8770bArr, fVar) : new C6187s("setStyle", c8770bArr, fVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("setStyle", c6174f);
            c6174f.m26485n(EnumC6181m.MAIN);
            if (Intrinsics.m34617b(Boolean.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("setHidden", new C8770b[0], new g());
            } else {
                InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
                C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Boolean.class), Boolean.FALSE));
                if (c8770b2 == null) {
                    try {
                        C8208m.a aVar3 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26775n), h.f248a));
                    } catch (Throwable th2) {
                        C8208m.a aVar4 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                    }
                    C8884d c8884dM38013c2 = (C8884d) (C8208m.m35237f(objM35233b2) ? null : objM35233b2);
                    if (c8884dM38013c2 == null) {
                        c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(cls4));
                    }
                    c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
                }
                C8770b[] c8770bArr2 = {c8770b2};
                i iVar = new i();
                if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n2 = new C6180l("setHidden", c8770bArr2, iVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n2 = new C6176h("setHidden", c8770bArr2, iVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n2 = new C6177i("setHidden", c8770bArr2, iVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n2 = new C6178j("setHidden", c8770bArr2, iVar);
                } else {
                    c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("setHidden", c8770bArr2, iVar) : new C6187s("setHidden", c8770bArr2, iVar);
                }
                c6174f2 = c6182n2;
            }
            c6741d.m29950k().put("setHidden", c6174f2);
            EnumC6181m enumC6181m = EnumC6181m.MAIN;
            c6174f2.m26485n(enumC6181m);
            C8770b[] c8770bArr3 = new C8770b[0];
            j jVar = new j();
            if (Intrinsics.m34617b(String.class, cls3)) {
                c6182n3 = new C6180l("getVisibilityAsync", c8770bArr3, jVar);
            } else if (Intrinsics.m34617b(String.class, cls4)) {
                c6182n3 = new C6176h("getVisibilityAsync", c8770bArr3, jVar);
            } else if (Intrinsics.m34617b(String.class, cls2)) {
                c6182n3 = new C6177i("getVisibilityAsync", c8770bArr3, jVar);
            } else if (Intrinsics.m34617b(String.class, cls)) {
                c6182n3 = new C6178j("getVisibilityAsync", c8770bArr3, jVar);
            } else {
                c6182n3 = Intrinsics.m34617b(String.class, String.class) ? new C6182n("getVisibilityAsync", c8770bArr3, jVar) : new C6187s("getVisibilityAsync", c8770bArr3, jVar);
            }
            c6741d.m29950k().put("getVisibilityAsync", c6182n3);
            c6182n3.m26485n(enumC6181m);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }

    @Override // com.facebook.react.interfaces.ExtraWindowEventListener
    public void onExtraWindowCreate(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        f236f.add(window);
        Window window2 = m126r().getWindow();
        C1604K0 c1604k0M6299a = AbstractC1641j0.m6299a(window2, window2.getDecorView());
        Intrinsics.checkNotNullExpressionValue(c1604k0M6299a, "getInsetsController(...)");
        C1669x0 c1669x0M6064D = AbstractC1618W.m6064D(window2.getDecorView());
        boolean zM6011b = c1604k0M6299a.m6011b();
        boolean zM6409p = c1669x0M6064D != null ? c1669x0M6064D.m6409p(C1669x0.o.m6460f()) : true;
        AbstractC0035c.m143b(window, zM6011b, m128t());
        AbstractC0035c.m142a(window, !zM6409p);
    }

    @Override // com.facebook.react.interfaces.ExtraWindowEventListener
    public void onExtraWindowDestroy(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        f236f.remove(window);
    }
}
