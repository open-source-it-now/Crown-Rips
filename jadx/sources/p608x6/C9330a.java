package p608x6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.provider.Settings;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8006B;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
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
import p421i7.C6845c;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: x6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\n \f*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34231d2 = {"Lx6/a;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "p", "()Landroid/content/Context;", "context", "", "kotlin.jvm.PlatformType", "r", "()Ljava/lang/String;", "packageName", "Landroid/content/pm/PackageManager;", "q", "()Landroid/content/pm/PackageManager;", "packageManager", "expo-application_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C9330a extends AbstractC6740c {

    /* JADX INFO: renamed from: x6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InstallReferrerStateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C8006B f34967a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InstallReferrerClient f34968b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ StringBuilder f34969c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC2691s f34970d;

        a(C8006B c8006b, InstallReferrerClient installReferrerClient, StringBuilder sb2, InterfaceC2691s interfaceC2691s) {
            this.f34967a = c8006b;
            this.f34968b = installReferrerClient;
            this.f34969c = sb2;
            this.f34970d = interfaceC2691s;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            C8006B c8006b = this.f34967a;
            if (c8006b.f30722a) {
                return;
            }
            c8006b.f30722a = true;
            this.f34970d.reject("ERR_APPLICATION_INSTALL_REFERRER_SERVICE_DISCONNECTED", "Connection to install referrer service was lost.", null);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            C8006B c8006b = this.f34967a;
            if (c8006b.f30722a) {
                return;
            }
            try {
                if (i10 == 0) {
                    try {
                        this.f34969c.append(this.f34968b.getInstallReferrer().getInstallReferrer());
                        this.f34967a.f30722a = true;
                        InterfaceC2691s interfaceC2691s = this.f34970d;
                        String string = this.f34969c.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        interfaceC2691s.resolve(string);
                    } catch (RemoteException e10) {
                        this.f34970d.reject("ERR_APPLICATION_INSTALL_REFERRER_REMOTE_EXCEPTION", "RemoteException getting install referrer information. This may happen if the process hosting the remote object is no longer available.", e10);
                        this.f34967a.f30722a = true;
                        return;
                    }
                } else if (i10 == 1) {
                    c8006b.f30722a = true;
                    this.f34970d.reject("ERR_APPLICATION_INSTALL_REFERRER", "General error retrieving the install referrer: response code " + i10, null);
                } else if (i10 != 2) {
                    c8006b.f30722a = true;
                    this.f34970d.reject("ERR_APPLICATION_INSTALL_REFERRER", "General error retrieving the install referrer: response code " + i10, null);
                } else {
                    c8006b.f30722a = true;
                    this.f34970d.reject("ERR_APPLICATION_INSTALL_REFERRER_UNAVAILABLE", "The current Play Store app doesn't provide the installation referrer API, or the Play Store may not be installed.", null);
                }
                this.f34968b.endConnection();
            } catch (Throwable th) {
                this.f34967a.f30722a = true;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function1 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PackageManager packageManager = C9330a.this.m39871p().getPackageManager();
            String packageName = C9330a.this.m39871p().getPackageName();
            Intrinsics.m34619d(packageManager);
            Intrinsics.m34619d(packageName);
            return Double.valueOf(AbstractC9331b.m39882d(packageManager, packageName, 0).firstInstallTime);
        }
    }

    /* JADX INFO: renamed from: x6.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PackageManager packageManager = C9330a.this.m39871p().getPackageManager();
            String packageName = C9330a.this.m39871p().getPackageName();
            Intrinsics.m34619d(packageManager);
            Intrinsics.m34619d(packageName);
            return Double.valueOf(AbstractC9331b.m39882d(packageManager, packageName, 0).lastUpdateTime);
        }
    }

    /* JADX INFO: renamed from: x6.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function2 {
        public d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m39876a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            StringBuilder sb2 = new StringBuilder();
            C8006B c8006b = new C8006B();
            InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(C9330a.this.m39871p()).build();
            installReferrerClientBuild.startConnection(new a(c8006b, installReferrerClientBuild, sb2, promise));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m39876a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: x6.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f34974a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: x6.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            InterfaceC2691s interfaceC2691s = (InterfaceC2691s) objArr[0];
            StringBuilder sb2 = new StringBuilder();
            C8006B c8006b = new C8006B();
            InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(C9330a.this.m39871p()).build();
            installReferrerClientBuild.startConnection(new a(c8006b, installReferrerClientBuild, sb2, interfaceC2691s));
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: x6.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function0 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C9330a.this.m39871p().getApplicationInfo().loadLabel(C9330a.this.m39871p().getPackageManager()).toString();
        }
    }

    /* JADX INFO: renamed from: x6.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C9330a.this.m39873r();
        }
    }

    /* JADX INFO: renamed from: x6.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {
        public i() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PackageManager packageManagerM39872q = C9330a.this.m39872q();
            Intrinsics.checkNotNullExpressionValue(packageManagerM39872q, "access$getPackageManager(...)");
            String strM39873r = C9330a.this.m39873r();
            Intrinsics.checkNotNullExpressionValue(strM39873r, "access$getPackageName(...)");
            return AbstractC9331b.m39882d(packageManagerM39872q, strM39873r, 0).versionName;
        }
    }

    /* JADX INFO: renamed from: x6.a$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function0 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PackageManager packageManagerM39872q = C9330a.this.m39872q();
            Intrinsics.checkNotNullExpressionValue(packageManagerM39872q, "access$getPackageManager(...)");
            String strM39873r = C9330a.this.m39873r();
            Intrinsics.checkNotNullExpressionValue(strM39873r, "access$getPackageName(...)");
            return String.valueOf((int) AbstractC9331b.m39881c(AbstractC9331b.m39882d(packageManagerM39872q, strM39873r, 0)));
        }
    }

    /* JADX INFO: renamed from: x6.a$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {
        public k() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Settings.Secure.getString(C9330a.this.m39871p().getContentResolver(), "android_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final Context m39871p() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final PackageManager m39872q() {
        return m39871p().getPackageManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final String m39873r() {
        return m39871p().getPackageName();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC6175g c6182n;
        AbstractC6175g c6182n2;
        AbstractC6175g c6182n3;
        AbstractC6175g c6174f;
        Object objM35233b;
        Class cls = Integer.TYPE;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoApplication");
            C6845c c6845c = new C6845c("applicationName");
            c6845c.m29932b(new g());
            c6741d.m29951l().put("applicationName", c6845c);
            C6845c c6845c2 = new C6845c("applicationId");
            c6845c2.m29932b(new h());
            c6741d.m29951l().put("applicationId", c6845c2);
            C6845c c6845c3 = new C6845c("nativeApplicationVersion");
            c6845c3.m29932b(new i());
            c6741d.m29951l().put("nativeApplicationVersion", c6845c3);
            C6845c c6845c4 = new C6845c("nativeBuildVersion");
            c6845c4.m29932b(new j());
            c6741d.m29951l().put("nativeBuildVersion", c6845c4);
            C6845c c6845c5 = new C6845c("androidId");
            c6845c5.m29932b(new k());
            c6741d.m29951l().put("androidId", c6845c5);
            C8770b[] c8770bArr = new C8770b[0];
            b bVar = new b();
            boolean zM34617b = Intrinsics.m34617b(Double.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zM34617b) {
                c6182n = new C6180l("getInstallationTimeAsync", c8770bArr, bVar);
            } else if (Intrinsics.m34617b(Double.class, cls4)) {
                c6182n = new C6176h("getInstallationTimeAsync", c8770bArr, bVar);
            } else if (Intrinsics.m34617b(Double.class, cls3)) {
                c6182n = new C6177i("getInstallationTimeAsync", c8770bArr, bVar);
            } else if (Intrinsics.m34617b(Double.class, cls2)) {
                c6182n = new C6178j("getInstallationTimeAsync", c8770bArr, bVar);
            } else {
                c6182n = Intrinsics.m34617b(Double.class, String.class) ? new C6182n("getInstallationTimeAsync", c8770bArr, bVar) : new C6187s("getInstallationTimeAsync", c8770bArr, bVar);
            }
            c6741d.m29950k().put("getInstallationTimeAsync", c6182n);
            C8770b[] c8770bArr2 = new C8770b[0];
            c cVar = new c();
            if (Intrinsics.m34617b(Double.class, cls)) {
                c6182n2 = new C6180l("getLastUpdateTimeAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Double.class, cls4)) {
                c6182n2 = new C6176h("getLastUpdateTimeAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Double.class, cls3)) {
                c6182n2 = new C6177i("getLastUpdateTimeAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Double.class, cls2)) {
                c6182n2 = new C6178j("getLastUpdateTimeAsync", c8770bArr2, cVar);
            } else {
                c6182n2 = Intrinsics.m34617b(Double.class, String.class) ? new C6182n("getLastUpdateTimeAsync", c8770bArr2, cVar) : new C6187s("getLastUpdateTimeAsync", c8770bArr2, cVar);
            }
            c6741d.m29950k().put("getLastUpdateTimeAsync", c6182n2);
            if (Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("getInstallReferrerAsync", new C8770b[0], new d());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b == null) {
                    Object obj = null;
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC2691s.class, false, null)), e.f34974a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (!C8208m.m35237f(objM35233b)) {
                        obj = objM35233b;
                    }
                    C8884d c8884dM38013c = (C8884d) obj;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr3 = {c8770b};
                f fVar = new f();
                if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n3 = new C6180l("getInstallReferrerAsync", c8770bArr3, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n3 = new C6176h("getInstallReferrerAsync", c8770bArr3, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n3 = new C6177i("getInstallReferrerAsync", c8770bArr3, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n3 = new C6178j("getInstallReferrerAsync", c8770bArr3, fVar);
                } else {
                    c6182n3 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("getInstallReferrerAsync", c8770bArr3, fVar) : new C6187s("getInstallReferrerAsync", c8770bArr3, fVar);
                }
                c6174f = c6182n3;
            }
            c6741d.m29950k().put("getInstallReferrerAsync", c6174f);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th2) {
            AbstractC9476a.m40300d();
            throw th2;
        }
    }
}
