package p534r6;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8034p;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
import p345c7.C4081d;
import p345c7.C4087j;
import p345c7.EnumC4082e;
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
import p409h8.AbstractC6765w;
import p409h8.InterfaceC6758p;
import p445k5.AbstractC7875c;
import p445k5.AbstractC7876d;
import p445k5.C7873a;
import p445k5.InterfaceC7874b;
import p462l8.AbstractC8202g;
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

/* JADX INFO: renamed from: r6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34231d2 = {"Lr6/b;", "Lh7/c;", "<init>", "()V", "Lk5/a;", "updateInfo", "Landroid/app/Activity;", "activity", "", "v", "(Lk5/a;Landroid/app/Activity;)Ljava/lang/String;", "status", "", "availableVersionCode", "", "", "t", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;", "Landroid/content/Context;", "context", "u", "(Landroid/content/Context;)Ljava/lang/String;", "Lh7/e;", "e", "()Lh7/e;", "Lk5/b;", "d", "Lkotlin/Lazy;", "s", "()Lk5/b;", "appUpdateManager", "store-update_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C8879b extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy appUpdateManager = AbstractC8202g.m35228a(new Function0() { // from class: r6.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C8879b.m37989r(this.f33232a);
        }
    });

    /* JADX INFO: renamed from: r6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f33234a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8879b f33235b;

        a(InterfaceC2691s interfaceC2691s, C8879b c8879b) {
            this.f33234a = interfaceC2691s;
            this.f33235b = c8879b;
        }

        /* JADX INFO: renamed from: a */
        public final void m37994a(C7873a c7873a) {
            int iM34071d = c7873a.m34071d();
            if (iM34071d == 2) {
                this.f33234a.mo10392h(this.f33235b.m37991t("available", Integer.valueOf(c7873a.m34068a())));
            } else if (iM34071d != 3) {
                this.f33234a.mo10392h(this.f33235b.m37991t(DevicePublicKeyStringDef.NONE, null));
            } else {
                this.f33234a.mo10392h(this.f33235b.m37991t("in-progress", null));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m37994a((C7873a) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: r6.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements OnFailureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f33236a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8879b f33237b;

        b(InterfaceC2691s interfaceC2691s, C8879b c8879b) {
            this.f33236a = interfaceC2691s;
            this.f33237b = c8879b;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public final void onFailure(Exception it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f33236a.mo10392h(this.f33237b.m37991t(DevicePublicKeyStringDef.NONE, null));
        }
    }

    /* JADX INFO: renamed from: r6.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ double f33238a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2691s f33239b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8879b f33240c;

        c(double d10, InterfaceC2691s interfaceC2691s, C8879b c8879b) {
            this.f33238a = d10;
            this.f33239b = interfaceC2691s;
            this.f33240c = c8879b;
        }

        /* JADX INFO: renamed from: a */
        public final void m37995a(C7873a c7873a) {
            String strM37993v = "unavailable";
            if (System.currentTimeMillis() > this.f33238a) {
                this.f33239b.resolve("unavailable");
                return;
            }
            Activity activityMo10360a = this.f33240c.mo29572a().mo10360a();
            InterfaceC2691s interfaceC2691s = this.f33239b;
            if (activityMo10360a != null && !activityMo10360a.isFinishing()) {
                C8879b c8879b = this.f33240c;
                Intrinsics.m34619d(c7873a);
                strM37993v = c8879b.m37993v(c7873a, activityMo10360a);
            }
            interfaceC2691s.resolve(strM37993v);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m37995a((C7873a) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: r6.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d implements OnFailureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f33241a;

        d(InterfaceC2691s interfaceC2691s) {
            this.f33241a = interfaceC2691s;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public final void onFailure(Exception it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f33241a.resolve("unavailable");
        }
    }

    /* JADX INFO: renamed from: r6.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function2 {
        public e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m37996a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Context contextM10378z = C8879b.this.mo29572a().m10378z();
            if (contextM10378z == null || !Intrinsics.m34617b(C8879b.this.m37992u(contextM10378z), "com.android.vending")) {
                promise.mo10392h(C8879b.this.m37991t("not-play", null));
            } else {
                C8879b.this.m37990s().mo34075a().addOnSuccessListener(new C8880c(new a(promise, C8879b.this))).addOnFailureListener(new b(promise, C8879b.this));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m37996a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: r6.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f f33243a = new f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: r6.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function1 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            InterfaceC2691s interfaceC2691s = (InterfaceC2691s) objArr[0];
            Context contextM10378z = C8879b.this.mo29572a().m10378z();
            if (contextM10378z == null || !Intrinsics.m34617b(C8879b.this.m37992u(contextM10378z), "com.android.vending")) {
                interfaceC2691s.mo10392h(C8879b.this.m37991t("not-play", null));
            } else {
                C8879b.this.m37990s().mo34075a().addOnSuccessListener(new C8880c(new a(interfaceC2691s, C8879b.this))).addOnFailureListener(new b(interfaceC2691s, C8879b.this));
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: r6.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f33245a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Double.TYPE);
        }
    }

    /* JADX INFO: renamed from: r6.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function2 {
        public i() {
        }

        /* JADX INFO: renamed from: a */
        public final void m38000a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            double dDoubleValue = ((Number) objArr[0]).doubleValue();
            if (C8879b.this.mo29572a().mo10360a() == null) {
                promise.resolve("unavailable");
            } else {
                C8879b.this.m37990s().mo34075a().addOnSuccessListener(new C8880c(new c(dDoubleValue, promise, C8879b.this))).addOnFailureListener(new d(promise));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m38000a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: r6.b$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function2 {
        public j() {
        }

        /* JADX INFO: renamed from: a */
        public final void m38001a(Activity sender, C4087j payload) {
            String str;
            Intrinsics.checkNotNullParameter(sender, "sender");
            Intrinsics.checkNotNullParameter(payload, "payload");
            if (payload.m18484d() != 22279) {
                return;
            }
            int iM18485e = payload.m18485e();
            if (iM18485e != -1) {
                str = iM18485e != 0 ? "failed" : "cancelled";
            } else {
                str = "ok";
            }
            C8879b.this.m29576j("onImmediateResult", AbstractC7944L.m34330f(AbstractC8213r.m35247a("result", str)));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m38001a((Activity) obj, (C4087j) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final InterfaceC7874b m37989r(C8879b c8879b) {
        Context contextM10378z = c8879b.mo29572a().m10378z();
        if (contextM10378z == null) {
            throw new IllegalArgumentException("React context lost");
        }
        InterfaceC7874b interfaceC7874bM34077a = AbstractC7875c.m34077a(contextM10378z);
        Intrinsics.checkNotNullExpressionValue(interfaceC7874bM34077a, "create(...)");
        return interfaceC7874bM34077a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final InterfaceC7874b m37990s() {
        return (InterfaceC7874b) this.appUpdateManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final Map m37991t(String status, Integer availableVersionCode) {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("status", status), AbstractC8213r.m35247a("availableVersionCode", availableVersionCode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final String m37992u(Context context) {
        try {
            return Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final String m37993v(C7873a updateInfo, Activity activity) {
        boolean zM34069b;
        int iM34071d = updateInfo.m34071d();
        if (iM34071d != 2) {
            zM34069b = iM34071d == 3;
        } else {
            zM34069b = updateInfo.m34069b(1);
        }
        if (!zM34069b) {
            return "unavailable";
        }
        try {
            return m37990s().mo34076b(updateInfo, activity, AbstractC7876d.m34078c(1), 22279) ? "started" : "unavailable";
        } catch (Exception unused) {
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Object objM35233b2;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("StoreUpdate");
            c6741d.m29944d("onImmediateResult");
            boolean zM34617b = Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class);
            Class cls = Double.TYPE;
            Object obj = null;
            if (zM34617b) {
                c6174f = new C6174f("getUpdateInfo", new C8770b[0], new e());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        Intrinsics.m34625j(6, "P0");
                        InterfaceC6758p interfaceC6758pM29616a = AbstractC6765w.m29616a();
                        AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a), f.f33243a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b};
                g gVar = new g();
                if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                    c6182n = new C6180l("getUpdateInfo", c8770bArr, gVar);
                } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                    c6182n = new C6176h("getUpdateInfo", c8770bArr, gVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n = new C6177i("getUpdateInfo", c8770bArr, gVar);
                } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                    c6182n = new C6178j("getUpdateInfo", c8770bArr, gVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("getUpdateInfo", c8770bArr, gVar) : new C6187s("getUpdateInfo", c8770bArr, gVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("getUpdateInfo", c6174f);
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Double.class), Boolean.FALSE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P0");
                    InterfaceC6758p interfaceC6758pM29616a2 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a2), h.f33245a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (!C8208m.m35237f(objM35233b2)) {
                    obj = objM35233b2;
                }
                C8884d c8884dM38013c2 = (C8884d) obj;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
            }
            c6741d.m29950k().put("startImmediateUpdate", new C6174f("startImmediateUpdate", new C8770b[]{c8770b2}, new i()));
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.ON_ACTIVITY_RESULT;
            mapM29566v.put(enumC4082e, new C4081d(enumC4082e, new j()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }
}
