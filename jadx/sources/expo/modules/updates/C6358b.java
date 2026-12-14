package expo.modules.updates;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.updates.C6358b;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import p016B3.InterfaceC0145f;
import p031C6.AbstractC0324a;
import p115J6.C1093b;
import p176O7.C1821a;
import p176O7.C1823c;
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
import p248U7.InterfaceC2518b;
import p260V7.C2705h;
import p272W7.C2764e;
import p272W7.C2766g;
import p284X7.C2845a;
import p284X7.C2848d;
import p284X7.C2855k;
import p296Y7.C2992a;
import p296Y7.C2995d;
import p296Y7.C2997f;
import p296Y7.C2999h;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p308Z7.C3156d;
import p321a8.C3237h;
import p321a8.C3238i;
import p335b8.C4007g;
import p335b8.EnumC4008h;
import p358d8.InterfaceC6046b;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: expo.modules.updates.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6358b implements InterfaceC6359c, InterfaceC6046b {

    /* JADX INFO: renamed from: v */
    public static final a f24093v = new a(null);

    /* JADX INFO: renamed from: w */
    private static final String f24094w = C6358b.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final Context f24095a;

    /* JADX INFO: renamed from: b */
    private C6360d f24096b;

    /* JADX INFO: renamed from: c */
    private final File f24097c;

    /* JADX INFO: renamed from: d */
    private WeakReference f24098d;

    /* JADX INFO: renamed from: e */
    private final C2766g f24099e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2374a f24100f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1956O f24101g;

    /* JADX INFO: renamed from: h */
    private final C4007g f24102h;

    /* JADX INFO: renamed from: i */
    private final C1823c f24103i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC2033x f24104j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC3057a f24105k;

    /* JADX INFO: renamed from: l */
    private final C3156d f24106l;

    /* JADX INFO: renamed from: m */
    private WeakReference f24107m;

    /* JADX INFO: renamed from: n */
    private final Map f24108n;

    /* JADX INFO: renamed from: o */
    private boolean f24109o;

    /* JADX INFO: renamed from: p */
    private boolean f24110p;

    /* JADX INFO: renamed from: q */
    private Long f24111q;

    /* JADX INFO: renamed from: r */
    private Long f24112r;

    /* JADX INFO: renamed from: s */
    private final C2999h f24113s;

    /* JADX INFO: renamed from: t */
    private final boolean f24114t;

    /* JADX INFO: renamed from: u */
    private final boolean f24115u;

    /* JADX INFO: renamed from: expo.modules.updates.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Function0 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2079d invoke() {
            return C6358b.this.m27114M();
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f24117a;

        c(InterfaceC2013n interfaceC2013n) {
            this.f24117a = interfaceC2013n;
        }

        /* JADX INFO: renamed from: a */
        public final void m27134a(InterfaceC6359c.a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f24117a.resumeWith(C8208m.m35233b(it));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m27134a((InterfaceC6359c.a) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d implements Function0 {
        d() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2079d invoke() {
            return C6358b.this.m27114M();
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f24119a;

        e(InterfaceC2013n interfaceC2013n) {
            this.f24119a = interfaceC2013n;
        }

        /* JADX INFO: renamed from: a */
        public final void m27136a(InterfaceC6359c.b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f24119a.resumeWith(C8208m.m35233b(it));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m27136a((InterfaceC6359c.b) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f24120a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC2013n f24122c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(InterfaceC2013n interfaceC2013n, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f24122c = interfaceC2013n;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C6358b.this.new f(this.f24122c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((f) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            CodedException unexpectedException;
            CodedException codedException;
            Bundle bundle;
            AbstractC8638b.m37196e();
            if (this.f24120a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            try {
                Map mapM11159d = C2855k.f10241a.m11159d(C6358b.this.f24103i.m7088c(), C6358b.this.f24096b);
                if (mapM11159d == null) {
                    bundle = new Bundle();
                } else {
                    Bundle bundle2 = new Bundle();
                    for (Map.Entry entry : mapM11159d.entrySet()) {
                        bundle2.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle = bundle2;
                }
                this.f24122c.resumeWith(C8208m.m35233b(bundle));
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                InterfaceC2013n interfaceC2013n = this.f24122c;
                if (e11 instanceof CodedException) {
                    codedException = (CodedException) e11;
                } else {
                    if (e11 instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) e11;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(e11);
                    }
                    codedException = unexpectedException;
                }
                C8208m.a aVar = C8208m.f31136b;
                interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(codedException)));
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f24123a;

        g(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C6358b.this.new g(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((g) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24123a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C6358b.this.f24104j;
                this.f24123a = 1;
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

    /* JADX INFO: renamed from: expo.modules.updates.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f24125a;

        /* JADX INFO: renamed from: b */
        Object f24126b;

        /* JADX INFO: renamed from: c */
        int f24127c;

        h(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C6358b.this.new h(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((h) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3057a interfaceC3057a;
            C6358b c6358b;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24127c;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC3057a interfaceC3057a2 = C6358b.this.f24105k;
                C6358b c6358b2 = C6358b.this;
                this.f24125a = interfaceC3057a2;
                this.f24126b = c6358b2;
                this.f24127c = 1;
                if (interfaceC3057a2.mo11831a(null, this) == objE) {
                    return objE;
                }
                interfaceC3057a = interfaceC3057a2;
                c6358b = c6358b2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6358b = (C6358b) this.f24126b;
                interfaceC3057a = (InterfaceC3057a) this.f24125a;
                AbstractC8209n.m35242b(obj);
            }
            try {
                if (!c6358b.f24104j.isCompleted()) {
                    c6358b.f24104j.mo7848A(Unit.f30640a);
                }
                Unit unit = Unit.f30640a;
                return Unit.f30640a;
            } finally {
                interfaceC3057a.mo11833c(null);
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i extends CodedException {
        i() {
            super("ERR_UPDATES_RELOAD", "Cannot relaunch without a launched update.", null);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements InterfaceC2518b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f24129a;

        j(InterfaceC2013n interfaceC2013n) {
            this.f24129a = interfaceC2013n;
        }

        @Override // p248U7.InterfaceC2518b.a
        public void onFailure(Exception e10) {
            CodedException unexpectedException;
            CodedException codedException;
            Intrinsics.checkNotNullParameter(e10, "e");
            InterfaceC2013n interfaceC2013n = this.f24129a;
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
            InterfaceC2013n interfaceC2013n = this.f24129a;
            C8208m.a aVar = C8208m.f31136b;
            interfaceC2013n.resumeWith(C8208m.m35233b(Unit.f30640a));
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class k extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f24130a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f24132c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f24133d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC2013n f24134e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, String str2, InterfaceC2013n interfaceC2013n, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f24132c = str;
            this.f24133d = str2;
            this.f24134e = interfaceC2013n;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C6358b.this.new k(this.f24132c, this.f24133d, this.f24134e, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((k) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            CodedException unexpectedException;
            CodedException codedException;
            AbstractC8638b.m37196e();
            if (this.f24130a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            try {
                C2855k.f10241a.m11162i(C6358b.this.f24103i.m7088c(), C6358b.this.f24096b, this.f24132c, this.f24133d);
                InterfaceC2013n interfaceC2013n = this.f24134e;
                C8208m.a aVar = C8208m.f31136b;
                interfaceC2013n.resumeWith(C8208m.m35233b(Unit.f30640a));
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                InterfaceC2013n interfaceC2013n2 = this.f24134e;
                if (e11 instanceof CodedException) {
                    codedException = (CodedException) e11;
                } else {
                    if (e11 instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) e11;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(e11);
                    }
                    codedException = unexpectedException;
                }
                C8208m.a aVar2 = C8208m.f31136b;
                interfaceC2013n2.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(codedException)));
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.b$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements C2999h.a {
        l() {
        }

        @Override // p296Y7.C2999h.a
        /* JADX INFO: renamed from: a */
        public void mo11599a(boolean z10, InterfaceC2518b.a callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            C6358b.this.m27121V(z10, callback);
        }

        @Override // p296Y7.C2999h.a
        /* JADX INFO: renamed from: b */
        public void mo11600b() {
            C6358b.this.m27118S();
        }
    }

    public C6358b(Context context, C6360d updatesConfiguration, File updatesDirectory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        this.f24095a = context;
        this.f24096b = updatesConfiguration;
        this.f24097c = updatesDirectory;
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        C2766g c2766g = new C2766g(filesDir);
        this.f24099e = c2766g;
        this.f24100f = new C2376c(c2766g);
        InterfaceC1956O interfaceC1956OM7654a = AbstractC1958P.m7654a(AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7739b()));
        this.f24101g = interfaceC1956OM7654a;
        this.f24102h = new C4007g(c2766g, mo27087e(), CollectionsKt.m34272Y0(EnumC4008h.m18262b()), interfaceC1956OM7654a);
        C1823c c1823c = new C1823c(UpdatesDatabase.INSTANCE.m27224c(context, C1995f0.m7739b()));
        this.f24103i = c1823c;
        this.f24104j = AbstractC2037z.m7851b(null, 1, null);
        this.f24105k = AbstractC3063g.m11855b(false, 1, null);
        this.f24106l = new C3156d();
        this.f24107m = new WeakReference(null);
        this.f24108n = new LinkedHashMap();
        this.f24113s = new C2999h(context, this.f24096b, c1823c, m27132Q(), m27112K(), m27116O(), c2766g, new l(), interfaceC1956OM7654a);
        this.f24114t = true;
        this.f24115u = true;
    }

    /* JADX INFO: renamed from: J */
    private final C2079d m27111J() {
        C2848d c2848dM11129b = C2845a.f10201a.m11129b(this.f24095a, this.f24096b);
        if (c2848dM11129b != null) {
            return c2848dM11129b.mo11138d();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final C2705h m27112K() {
        File filesDir = this.f24095a.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        String string = new C1093b(this.f24095a).m4157b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C2705h(filesDir, string, this.f24096b, this.f24099e, this.f24103i.m7088c());
    }

    /* JADX INFO: renamed from: L */
    private final C8135a m27113L() {
        Long l10 = this.f24111q;
        if (l10 != null) {
            long jLongValue = l10.longValue();
            Long l11 = this.f24112r;
            if (l11 != null) {
                return C8135a.m35036b(AbstractC8136b.m35070k(l11.longValue() - jLongValue, EnumC1888b.MILLISECONDS));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final C2079d m27114M() {
        return this.f24113s.m11596x();
    }

    /* JADX INFO: renamed from: N */
    private final Map m27115N() {
        return this.f24113s.m11598z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final C3237h m27116O() {
        return C3238i.m12560a(this.f24096b.m27161q(), this.f24096b);
    }

    /* JADX INFO: renamed from: R */
    private final boolean m27117R() {
        return this.f24113s.m11589B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final synchronized void m27118S() {
        AbstractC2007k.m7755d(this.f24101g, null, null, new h(null), 3, null);
        this.f24110p = true;
        this.f24112r = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: T */
    private final void m27119T() {
        File filesDir = this.f24095a.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        C2764e.m10719f(new C2764e(filesDir), null, new Function1() { // from class: M7.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6358b.m27120U((Exception) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m27120U(Exception exc) {
        if (exc != null) {
            Log.e("expo-updates", "UpdatesLogReader: error in purgeLogEntries", exc);
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final void m27121V(boolean z10, InterfaceC2518b.a aVar) {
        this.f24102h.m18257f(new C2997f(this.f24095a, this.f24098d, this.f24096b, this.f24099e, this.f24103i, m27132Q(), m27112K(), m27116O(), new Function0() { // from class: M7.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6358b.m27122W(this.f5115a);
            }
        }, new Function1() { // from class: M7.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6358b.m27123X(this.f5116a, (InterfaceC2518b) obj);
            }
        }, z10, mo27095m(), aVar, this.f24101g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final InterfaceC2518b m27122W(C6358b c6358b) {
        InterfaceC2518b interfaceC2518bM11597y = c6358b.f24113s.m11597y();
        Intrinsics.m34619d(interfaceC2518bM11597y);
        return interfaceC2518bM11597y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m27123X(C6358b c6358b, InterfaceC2518b currentLauncher) {
        Intrinsics.checkNotNullParameter(currentLauncher, "currentLauncher");
        c6358b.f24113s.m11592F(currentLauncher);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: P */
    public final Map m27131P() {
        return this.f24108n;
    }

    /* JADX INFO: renamed from: Q */
    public File m27132Q() {
        return this.f24097c;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: a */
    public WeakReference mo27083a() {
        return this.f24107m;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: b */
    public String mo27084b() {
        AbstractC2005j.m7751b(null, new g(null), 1, null);
        return this.f24113s.m11595w();
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: c */
    public String mo27085c() {
        return this.f24113s.m11593u();
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: d */
    public void mo27086d(InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        this.f24113s.m11590D(devSupportManager);
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: e */
    public InterfaceC2374a mo27087e() {
        return this.f24100f;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: f */
    public boolean mo27088f() {
        return this.f24114t;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: g */
    public void mo27089g(Map map) throws CodedException {
        C6360d.b bVar = C6360d.f24168u;
        if (bVar.m27187u(this.f24096b.m27157m(), map)) {
            this.f24096b = bVar.m27185i(this.f24095a, this.f24096b, C6372e.f24211c.m27254d(this.f24095a, map));
        } else {
            throw new CodedException("ERR_UPDATES_RUNTIME_OVERRIDE", "Invalid update requestHeaders override: " + map + ". Override keys must be declared in `updates.requestHeaders` in your app config at build time. Add the key to `updates.requestHeaders` and rebuild the app.", null);
        }
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: h */
    public void mo27090h() {
        this.f24102h.m18258h();
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: i */
    public Object mo27091i(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        this.f24102h.m18257f(new C2995d(this.f24095a, this.f24096b, this.f24099e, this.f24103i, m27132Q(), m27112K(), m27116O(), new d(), this.f24101g, new e(c2017p)));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: j */
    public void mo27092j(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f24113s.m11591E(exception);
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: k */
    public Object mo27093k(String str, String str2, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        AbstractC2007k.m7755d(this.f24101g, null, null, new k(str, str2, c2017p, null), 3, null);
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: l */
    public InterfaceC6359c.c mo27094l() {
        return new InterfaceC6359c.c(m27114M(), m27113L(), m27111J(), this.f24113s.m11594v(), true, m27117R(), this.f24096b.m27162r(), this.f24096b.m27149e(), this.f24096b.m27160p(), m27115N(), false, this.f24102h.m18256d(), null);
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: m */
    public C3156d mo27095m() {
        return this.f24106l;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: n */
    public void mo27096n(WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.f24107m = weakReference;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: o */
    public void mo27097o(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f24098d = new WeakReference(reactContext.getCurrentActivity());
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: p */
    public Object mo27098p(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        this.f24102h.m18257f(new C2992a(this.f24095a, this.f24096b, this.f24103i, this.f24099e, m27112K(), m27116O(), new b(), new c(c2017p)));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: q */
    public void mo27099q(C6372e c6372e) throws CodedException {
        if (!this.f24096b.m27151g()) {
            throw new CodedException("ERR_UPDATES_RUNTIME_OVERRIDE", "Must set disableAntiBrickingMeasures configuration to use updates overriding", null);
        }
        C6372e.f24211c.m27253c(this.f24095a, c6372e);
        this.f24096b = C6360d.f24168u.m27185i(this.f24095a, this.f24096b, c6372e);
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: r */
    public Object mo27100r(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        AbstractC2007k.m7755d(this.f24101g, null, null, new f(c2017p, null), 3, null);
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    /* JADX INFO: renamed from: s */
    public Object mo27101s(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        if (m27114M() != null) {
            m27121V(true, new j(c2017p));
        } else {
            C8208m.a aVar = C8208m.f31136b;
            c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(new i())));
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    @Override // expo.modules.updates.InterfaceC6359c
    public synchronized void start() {
        try {
            if (this.f24109o) {
                return;
            }
            this.f24109o = true;
            this.f24111q = Long.valueOf(System.currentTimeMillis());
            m27119T();
            if (!this.f24096b.m27155k()) {
                C1821a.f6506a.m7068c(this.f24096b, this.f24103i.m7088c());
            }
            this.f24102h.m18257f(this.f24113s);
        } catch (Throwable th) {
            throw th;
        }
    }
}
