package p371e8;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.C3475a;
import androidx.browser.customtabs.C3478d;
import expo.modules.webbrowser.OpenBrowserOptions;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p096I.AbstractC0898c;
import p259V6.InterfaceC2691s;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: e8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m34231d2 = {"Le8/l;", "Lh7/c;", "<init>", "()V", "Lexpo/modules/webbrowser/OpenBrowserOptions;", "options", "Landroidx/browser/customtabs/d;", "p", "(Lexpo/modules/webbrowser/OpenBrowserOptions;)Landroidx/browser/customtabs/d;", "", "packageName", "t", "(Ljava/lang/String;)Ljava/lang/String;", "Lh7/e;", "e", "()Lh7/e;", "Le8/a;", "d", "Le8/a;", "s", "()Le8/a;", "v", "(Le8/a;)V", "customTabsResolver", "Le8/f;", "Le8/f;", "q", "()Le8/f;", "u", "(Le8/f;)V", "connectionHelper", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "context", "expo-web-browser_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C6199l extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public C6188a customTabsResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public C6193f connectionHelper;

    /* JADX INFO: renamed from: e8.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList<String> arrayListM26500c = C6199l.this.m26536s().m26500c();
            ArrayList<String> arrayListM26501d = C6199l.this.m26536s().m26501d();
            String strM26503g = C6199l.this.m26536s().m26503g(arrayListM26500c);
            String strM26502e = C6199l.this.m26536s().m26502e();
            if (!CollectionsKt.m34271Y(arrayListM26500c, strM26502e)) {
                strM26502e = null;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("browserPackages", arrayListM26500c);
            bundle.putStringArrayList("servicePackages", arrayListM26501d);
            bundle.putString("preferredBrowserPackage", strM26503g);
            bundle.putString("defaultBrowserPackage", strM26502e);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: e8.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f23595a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: e8.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f23596a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(OpenBrowserOptions.class);
        }
    }

    /* JADX INFO: renamed from: e8.l$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6197j, C6195h {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            OpenBrowserOptions openBrowserOptions = (OpenBrowserOptions) objArr[1];
            C3478d c3478dM26532p = C6199l.this.m26532p(openBrowserOptions);
            c3478dM26532p.f12952a.setData(Uri.parse((String) obj));
            if (!C6199l.this.m26536s().m26499a(c3478dM26532p)) {
                throw new C6195h();
            }
            C6199l.this.m26536s().m26504i(c3478dM26532p, openBrowserOptions);
            return AbstractC0898c.m3439a(AbstractC8213r.m35247a("type", "opened"));
        }
    }

    /* JADX INFO: renamed from: e8.l$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function2 {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m26543a(Object[] objArr, InterfaceC2691s promise) throws C6196i {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            String strM26534t = C6199l.this.m26534t((String) promise);
            C6199l.this.m26535q().m26522o(strM26534t);
            AbstractC0898c.m3439a(AbstractC8213r.m35247a("servicePackage", strM26534t));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C6196i {
            m26543a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: e8.l$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f f23599a = new f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: e8.l$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function1 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6196i {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            String strM26534t = C6199l.this.m26534t((String) objArr[0]);
            C6199l.this.m26535q().m26522o(strM26534t);
            return AbstractC0898c.m3439a(AbstractC8213r.m35247a("servicePackage", strM26534t));
        }
    }

    /* JADX INFO: renamed from: e8.l$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function2 {
        public h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m26546a(Object[] objArr, InterfaceC2691s promise) throws C6196i {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            String strM26534t = C6199l.this.m26534t((String) promise);
            if (C6199l.this.m26535q().m26519g(strM26534t)) {
                AbstractC0898c.m3439a(AbstractC8213r.m35247a("servicePackage", strM26534t));
            } else {
                new Bundle();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C6196i {
            m26546a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: e8.l$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final i f23602a = new i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: e8.l$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function1 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6196i {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            String strM26534t = C6199l.this.m26534t((String) objArr[0]);
            return C6199l.this.m26535q().m26519g(strM26534t) ? AbstractC0898c.m3439a(AbstractC8213r.m35247a("servicePackage", strM26534t)) : new Bundle();
        }
    }

    /* JADX INFO: renamed from: e8.l$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final k f23604a = new k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: e8.l$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final l f23605a = new l();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: e8.l$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m implements Function1 {
        public m() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6196i {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            String strM26534t = C6199l.this.m26534t((String) objArr[1]);
            C6199l.this.m26535q().m26521m(strM26534t, Uri.parse((String) obj));
            return AbstractC0898c.m3439a(AbstractC8213r.m35247a("servicePackage", strM26534t));
        }
    }

    /* JADX INFO: renamed from: e8.l$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function0 {
        public n() {
        }

        /* JADX INFO: renamed from: a */
        public final void m26552a() {
            C6199l.this.m26535q().m26520h();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m26552a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: e8.l$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o implements Function0 {
        public o() {
        }

        /* JADX INFO: renamed from: a */
        public final void m26553a() {
            C6199l c6199l = C6199l.this;
            c6199l.m26538v(new C6188a(c6199l.mo29572a()));
            C6199l c6199l2 = C6199l.this;
            c6199l2.m26537u(new C6193f(c6199l2.m26533r()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m26553a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final C3478d m26532p(OpenBrowserOptions options) {
        C3478d.b bVar = new C3478d.b();
        Integer toolbarColor = options.getToolbarColor();
        if (toolbarColor != null) {
            C3475a c3475aM14050a = new C3475a.a().m14051b(toolbarColor.intValue()).m14050a();
            Intrinsics.checkNotNullExpressionValue(c3475aM14050a, "build(...)");
            bVar.m14073c(c3475aM14050a);
        }
        Integer secondaryToolbarColor = options.getSecondaryToolbarColor();
        if (secondaryToolbarColor != null) {
            C3475a c3475aM14050a2 = new C3475a.a().m14051b(secondaryToolbarColor.intValue()).m14050a();
            Intrinsics.checkNotNullExpressionValue(c3475aM14050a2, "build(...)");
            bVar.m14073c(c3475aM14050a2);
        }
        bVar.m14076g(options.getShowTitle());
        if (options.getEnableDefaultShareMenuItem()) {
            bVar.m14075f(1);
        }
        bVar.m14077h(options.getEnableBarCollapsing());
        C3478d c3478dM14072a = bVar.m14072a();
        Intrinsics.checkNotNullExpressionValue(c3478dM14072a, "build(...)");
        String browserPackage = options.getBrowserPackage();
        if (!TextUtils.isEmpty(browserPackage)) {
            c3478dM14072a.f12952a.setPackage(browserPackage);
        }
        return c3478dM14072a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final Context m26533r() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x000a  */
    /* JADX INFO: renamed from: t */
    public final String m26534t(String packageName) throws C6196i {
        if (packageName != null) {
            try {
                if (packageName.length() <= 0) {
                    packageName = null;
                }
            } catch (C6198k unused) {
                throw new C6196i();
            }
        } else {
            packageName = null;
        }
        if (packageName == null) {
            packageName = m26536s().m26503g(null);
        }
        if (packageName != null) {
            String str = packageName.length() > 0 ? packageName : null;
            if (str != null) {
                return str;
            }
        }
        throw new C6196i();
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
        Object objM35233b3;
        C8770b c8770b;
        Object objM35233b4;
        AbstractC6175g c6182n3;
        AbstractC6175g c6182n4;
        Object objM35233b5;
        C8770b c8770b2;
        Object objM35233b6;
        AbstractC6175g c6182n5;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoWebBrowser");
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new o()));
            Map mapM29566v2 = c6741d.m29566v();
            EnumC4082e enumC4082e2 = EnumC4082e.ACTIVITY_DESTROYS;
            mapM29566v2.put(enumC4082e2, new C4078a(enumC4082e2, new n()));
            boolean zM34617b = Intrinsics.m34617b(String.class, InterfaceC2691s.class);
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("warmUpAsync", new C8770b[0], new e());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
                if (c8770b3 == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), f.f23599a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                    }
                    c8770b3 = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b3};
                g gVar = new g();
                if (Intrinsics.m34617b(Bundle.class, cls)) {
                    c6182n = new C6180l("warmUpAsync", c8770bArr, gVar);
                } else if (Intrinsics.m34617b(Bundle.class, cls4)) {
                    c6182n = new C6176h("warmUpAsync", c8770bArr, gVar);
                } else if (Intrinsics.m34617b(Bundle.class, cls3)) {
                    c6182n = new C6177i("warmUpAsync", c8770bArr, gVar);
                } else if (Intrinsics.m34617b(Bundle.class, cls2)) {
                    c6182n = new C6178j("warmUpAsync", c8770bArr, gVar);
                } else {
                    c6182n = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("warmUpAsync", c8770bArr, gVar) : new C6187s("warmUpAsync", c8770bArr, gVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("warmUpAsync", c6174f);
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("coolDownAsync", new C8770b[0], new h());
            } else {
                InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
                C8770b c8770b4 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
                if (c8770b4 == null) {
                    try {
                        C8208m.a aVar3 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), i.f23602a));
                    } catch (Throwable th2) {
                        C8208m.a aVar4 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                    }
                    if (C8208m.m35237f(objM35233b2)) {
                        objM35233b2 = null;
                    }
                    C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                    if (c8884dM38013c2 == null) {
                        c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                    }
                    c8770b4 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
                }
                C8770b[] c8770bArr2 = {c8770b4};
                j jVar = new j();
                if (Intrinsics.m34617b(Bundle.class, cls)) {
                    c6182n2 = new C6180l("coolDownAsync", c8770bArr2, jVar);
                } else if (Intrinsics.m34617b(Bundle.class, cls4)) {
                    c6182n2 = new C6176h("coolDownAsync", c8770bArr2, jVar);
                } else if (Intrinsics.m34617b(Bundle.class, cls3)) {
                    c6182n2 = new C6177i("coolDownAsync", c8770bArr2, jVar);
                } else if (Intrinsics.m34617b(Bundle.class, cls2)) {
                    c6182n2 = new C6178j("coolDownAsync", c8770bArr2, jVar);
                } else {
                    c6182n2 = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("coolDownAsync", c8770bArr2, jVar) : new C6187s("coolDownAsync", c8770bArr2, jVar);
                }
                c6174f2 = c6182n2;
            }
            c6741d.m29950k().put("coolDownAsync", c6174f2);
            InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
            C8770b c8770b5 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b5 != null) {
                c8770b = c8770b5;
            } else {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), k.f23604a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b = new C8770b(c8884dM38013c3, interfaceC8764WM29952m3);
            }
            C8770b c8770b6 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b6 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), l.f23605a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b6 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr3 = {c8770b, c8770b6};
            m mVar = new m();
            if (Intrinsics.m34617b(Bundle.class, cls)) {
                c6182n3 = new C6180l("mayInitWithUrlAsync", c8770bArr3, mVar);
            } else if (Intrinsics.m34617b(Bundle.class, cls4)) {
                c6182n3 = new C6176h("mayInitWithUrlAsync", c8770bArr3, mVar);
            } else if (Intrinsics.m34617b(Bundle.class, cls3)) {
                c6182n3 = new C6177i("mayInitWithUrlAsync", c8770bArr3, mVar);
            } else if (Intrinsics.m34617b(Bundle.class, cls2)) {
                c6182n3 = new C6178j("mayInitWithUrlAsync", c8770bArr3, mVar);
            } else {
                c6182n3 = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("mayInitWithUrlAsync", c8770bArr3, mVar) : new C6187s("mayInitWithUrlAsync", c8770bArr3, mVar);
            }
            c6741d.m29950k().put("mayInitWithUrlAsync", c6182n3);
            C8770b[] c8770bArr4 = new C8770b[0];
            a aVar9 = new a();
            if (Intrinsics.m34617b(Bundle.class, cls)) {
                c6182n4 = new C6180l("getCustomTabsSupportingBrowsersAsync", c8770bArr4, aVar9);
            } else if (Intrinsics.m34617b(Bundle.class, cls4)) {
                c6182n4 = new C6176h("getCustomTabsSupportingBrowsersAsync", c8770bArr4, aVar9);
            } else if (Intrinsics.m34617b(Bundle.class, cls3)) {
                c6182n4 = new C6177i("getCustomTabsSupportingBrowsersAsync", c8770bArr4, aVar9);
            } else if (Intrinsics.m34617b(Bundle.class, cls2)) {
                c6182n4 = new C6178j("getCustomTabsSupportingBrowsersAsync", c8770bArr4, aVar9);
            } else {
                c6182n4 = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("getCustomTabsSupportingBrowsersAsync", c8770bArr4, aVar9) : new C6187s("getCustomTabsSupportingBrowsersAsync", c8770bArr4, aVar9);
            }
            c6741d.m29950k().put("getCustomTabsSupportingBrowsersAsync", c6182n4);
            InterfaceC8764W interfaceC8764WM29952m4 = c6741d.m29952m();
            C8770b c8770b7 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b7 != null) {
                c8770b2 = c8770b7;
            } else {
                try {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), b.f23595a));
                } catch (Throwable th5) {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m4);
            }
            C8770b c8770b8 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(OpenBrowserOptions.class), Boolean.FALSE));
            if (c8770b8 == null) {
                try {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(OpenBrowserOptions.class, false, OpenBrowserOptions.C6380a.f24235b)), c.f23596a));
                } catch (Throwable th6) {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                C8884d c8884dM38013c6 = (C8884d) (C8208m.m35237f(objM35233b6) ? null : objM35233b6);
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34609l(OpenBrowserOptions.class));
                }
                c8770b8 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m4);
            }
            C8770b[] c8770bArr5 = {c8770b2, c8770b8};
            d dVar = new d();
            if (Intrinsics.m34617b(Bundle.class, cls)) {
                c6182n5 = new C6180l("openBrowserAsync", c8770bArr5, dVar);
            } else if (Intrinsics.m34617b(Bundle.class, cls4)) {
                c6182n5 = new C6176h("openBrowserAsync", c8770bArr5, dVar);
            } else if (Intrinsics.m34617b(Bundle.class, cls3)) {
                c6182n5 = new C6177i("openBrowserAsync", c8770bArr5, dVar);
            } else if (Intrinsics.m34617b(Bundle.class, cls2)) {
                c6182n5 = new C6178j("openBrowserAsync", c8770bArr5, dVar);
            } else {
                c6182n5 = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("openBrowserAsync", c8770bArr5, dVar) : new C6187s("openBrowserAsync", c8770bArr5, dVar);
            }
            c6741d.m29950k().put("openBrowserAsync", c6182n5);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th7) {
            AbstractC9476a.m40300d();
            throw th7;
        }
    }

    /* JADX INFO: renamed from: q */
    public final C6193f m26535q() {
        C6193f c6193f = this.connectionHelper;
        if (c6193f != null) {
            return c6193f;
        }
        Intrinsics.m34635t("connectionHelper");
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final C6188a m26536s() {
        C6188a c6188a = this.customTabsResolver;
        if (c6188a != null) {
            return c6188a;
        }
        Intrinsics.m34635t("customTabsResolver");
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final void m26537u(C6193f c6193f) {
        Intrinsics.checkNotNullParameter(c6193f, "<set-?>");
        this.connectionHelper = c6193f;
    }

    /* JADX INFO: renamed from: v */
    public final void m26538v(C6188a c6188a) {
        Intrinsics.checkNotNullParameter(c6188a, "<set-?>");
        this.customTabsResolver = c6188a;
    }
}
