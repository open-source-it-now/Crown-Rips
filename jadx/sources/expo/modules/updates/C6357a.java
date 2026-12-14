package expo.modules.updates;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import p016B3.InterfaceC0145f;
import p031C6.AbstractC0324a;
import p178O9.EnumC1888b;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1972W0;
import p190P9.AbstractC2005j;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p190P9.C1995f0;
import p190P9.C2017p;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2013n;
import p190P9.InterfaceC2033x;
import p200Q7.C2079d;
import p236T7.C2376c;
import p236T7.InterfaceC2374a;
import p248U7.C2519c;
import p248U7.InterfaceC2518b;
import p272W7.C2766g;
import p296Y7.C2996e;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p308Z7.C3156d;
import p335b8.C4007g;
import p335b8.EnumC4008h;
import p358d8.InterfaceC6046b;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: expo.modules.updates.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6357a implements InterfaceC6359c, InterfaceC6046b {

    /* JADX INFO: renamed from: p */
    public static final a f24069p = new a(null);

    /* JADX INFO: renamed from: q */
    private static final String f24070q = C6357a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final Context f24071a;

    /* JADX INFO: renamed from: b */
    private final Exception f24072b;

    /* JADX INFO: renamed from: c */
    private WeakReference f24073c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1956O f24074d;

    /* JADX INFO: renamed from: e */
    private final C2766g f24075e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2374a f24076f;

    /* JADX INFO: renamed from: g */
    private final C4007g f24077g;

    /* JADX INFO: renamed from: h */
    private boolean f24078h;

    /* JADX INFO: renamed from: i */
    private Long f24079i;

    /* JADX INFO: renamed from: j */
    private Long f24080j;

    /* JADX INFO: renamed from: k */
    private InterfaceC2518b f24081k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC2033x f24082l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC3057a f24083m;

    /* JADX INFO: renamed from: n */
    private WeakReference f24084n;

    /* JADX INFO: renamed from: o */
    private final boolean f24085o;

    /* JADX INFO: renamed from: expo.modules.updates.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends CodedException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String message) {
            super(message, null, 2, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f24086a;

        c(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C6357a.this.new c(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24086a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C6357a.this.f24082l;
                this.f24086a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f24088a;

        /* JADX INFO: renamed from: b */
        Object f24089b;

        /* JADX INFO: renamed from: c */
        int f24090c;

        d(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C6357a.this.new d(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3057a interfaceC3057a;
            C6357a c6357a;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24090c;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC3057a interfaceC3057a2 = C6357a.this.f24083m;
                C6357a c6357a2 = C6357a.this;
                this.f24088a = interfaceC3057a2;
                this.f24089b = c6357a2;
                this.f24090c = 1;
                if (interfaceC3057a2.mo11831a(null, this) == objE) {
                    return objE;
                }
                interfaceC3057a = interfaceC3057a2;
                c6357a = c6357a2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6357a = (C6357a) this.f24089b;
                interfaceC3057a = (InterfaceC3057a) this.f24088a;
                AbstractC8209n.m35242b(obj);
            }
            try {
                if (!c6357a.f24082l.isCompleted()) {
                    if (c6357a.f24081k == null) {
                        throw new AssertionError("UpdatesController.notifyController was called with a null launcher, which is an error. This method should only be called when an update is ready to launch.");
                    }
                    c6357a.f24082l.mo7848A(Unit.f30640a);
                }
                Unit unit = Unit.f30640a;
                interfaceC3057a.mo11833c(null);
                return Unit.f30640a;
            } catch (Throwable th) {
                interfaceC3057a.mo11833c(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements InterfaceC2518b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f24092a;

        e(InterfaceC2013n interfaceC2013n) {
            this.f24092a = interfaceC2013n;
        }

        @Override // p248U7.InterfaceC2518b.a
        public void onFailure(Exception e10) {
            CodedException unexpectedException;
            CodedException codedException;
            Intrinsics.checkNotNullParameter(e10, "e");
            InterfaceC2013n interfaceC2013n = this.f24092a;
            if (e10 instanceof CodedException) {
                codedException = (CodedException) e10;
            } else {
                if (e10 instanceof AbstractC0324a) {
                    AbstractC0324a abstractC0324a = (AbstractC0324a) e10;
                    unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                } else {
                    unexpectedException = new UnexpectedException(e10);
                }
                codedException = unexpectedException;
            }
            C8208m.a aVar = C8208m.f31136b;
            interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(codedException)));
        }

        @Override // p248U7.InterfaceC2518b.a
        public void onSuccess() {
            InterfaceC2013n interfaceC2013n = this.f24092a;
            C8208m.a aVar = C8208m.f31136b;
            interfaceC2013n.resumeWith(C8208m.m35233b(Unit.f30640a));
        }
    }

    public C6357a(Context context, Exception exc) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f24071a = context;
        this.f24072b = exc;
        InterfaceC1956O interfaceC1956OM7654a = AbstractC1958P.m7654a(AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7739b()));
        this.f24074d = interfaceC1956OM7654a;
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        C2766g c2766g = new C2766g(filesDir);
        this.f24075e = c2766g;
        this.f24076f = new C2376c(c2766g);
        this.f24077g = new C4007g(c2766g, mo27087e(), AbstractC7953V.m34369j(EnumC4008h.Idle, EnumC4008h.Restarting), interfaceC1956OM7654a);
        this.f24082l = AbstractC2037z.m7851b(null, 1, null);
        this.f24083m = AbstractC3063g.m11855b(false, 1, null);
        this.f24084n = new WeakReference(null);
    }

    /* JADX INFO: renamed from: A */
    private final C8135a m27074A() {
        Long l10 = this.f24079i;
        if (l10 != null) {
            long jLongValue = l10.longValue();
            Long l11 = this.f24080j;
            if (l11 != null) {
                return C8135a.m35036b(AbstractC8136b.m35070k(l11.longValue() - jLongValue, EnumC1888b.MILLISECONDS));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    private final synchronized void m27075B() {
        AbstractC2007k.m7755d(this.f24074d, null, null, new d(null), 3, null);
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: a */
    public WeakReference mo27083a() {
        return this.f24084n;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: b */
    public String mo27084b() {
        AbstractC2005j.m7751b(null, new c(null), 1, null);
        InterfaceC2518b interfaceC2518b = this.f24081k;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9777b();
        }
        return null;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: c */
    public String mo27085c() {
        InterfaceC2518b interfaceC2518b = this.f24081k;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9778c();
        }
        return null;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: d */
    public void mo27086d(InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: e */
    public InterfaceC2374a mo27087e() {
        return this.f24076f;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: f */
    public boolean mo27088f() {
        return this.f24085o;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: g */
    public void mo27089g(Map map) throws b {
        throw new b("Updates.setUpdateRequestHeadersOverride() is not supported when expo-updates is not enabled.");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: h */
    public void mo27090h() {
        this.f24077g.m18258h();
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: i */
    public Object mo27091i(InterfaceC8486c interfaceC8486c) throws b {
        throw new b("Updates.fetchUpdateAsync() is not supported when expo-updates is not enabled.");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: j */
    public void mo27092j(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: k */
    public Object mo27093k(String str, String str2, InterfaceC8486c interfaceC8486c) throws b {
        throw new b("Updates.setExtraParamAsync() is not supported when expo-updates is not enabled.");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: l */
    public InterfaceC6359c.c mo27094l() {
        C2079d c2079dMo9779d;
        Map mapMo9780e;
        InterfaceC2518b interfaceC2518b = this.f24081k;
        if (interfaceC2518b != null) {
            c2079dMo9779d = interfaceC2518b.mo9779d();
            mapMo9780e = null;
        } else {
            c2079dMo9779d = null;
            mapMo9780e = null;
        }
        C8135a c8135aM27074A = m27074A();
        Exception exc = this.f24072b;
        InterfaceC2518b interfaceC2518b2 = this.f24081k;
        boolean zMo9781f = interfaceC2518b2 != null ? interfaceC2518b2.mo9781f() : false;
        C6360d.a aVar = C6360d.a.f24190a;
        Map mapI = AbstractC7944L.m34333i();
        InterfaceC2518b interfaceC2518b3 = this.f24081k;
        if (interfaceC2518b3 != null) {
            mapMo9780e = interfaceC2518b3.mo9780e();
        }
        return new InterfaceC6359c.c(c2079dMo9779d, c8135aM27074A, null, exc, false, zMo9781f, null, aVar, mapI, mapMo9780e, false, this.f24077g.m18256d(), null);
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: m */
    public C3156d mo27095m() {
        return null;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: n */
    public void mo27096n(WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.f24084n = weakReference;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: o */
    public void mo27097o(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f24073c = new WeakReference(reactContext.getCurrentActivity());
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: p */
    public Object mo27098p(InterfaceC8486c interfaceC8486c) throws b {
        throw new b("Updates.checkForUpdateAsync() is not supported when expo-updates is not enabled.");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: q */
    public void mo27099q(C6372e c6372e) throws b {
        throw new b("Updates.setUpdateURLAndRequestHeadersOverride() is not supported when expo-updates is not enabled.");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: r */
    public Object mo27100r(InterfaceC8486c interfaceC8486c) throws b {
        throw new b("Updates.getExtraParamsAsync() is not supported when expo-updates is not enabled.");
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: s */
    public Object mo27101s(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        this.f24077g.m18257f(new C2996e(this.f24071a, this.f24073c, new e(c2017p), this.f24074d));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    public synchronized void start() {
        if (this.f24078h) {
            return;
        }
        this.f24078h = true;
        this.f24079i = Long.valueOf(System.currentTimeMillis());
        this.f24081k = new C2519c(this.f24071a, this.f24075e, this.f24072b, this.f24074d);
        this.f24080j = Long.valueOf(System.currentTimeMillis());
        m27075B();
    }
}
