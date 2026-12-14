package p296Y7;

import android.content.Context;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import expo.modules.updates.C6360d;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p176O7.C1823c;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p224S7.C2314c;
import p224S7.InterfaceC2315d;
import p248U7.C2519c;
import p248U7.InterfaceC2518b;
import p260V7.AbstractC2707j;
import p260V7.AbstractC2720w;
import p260V7.AbstractC2722y;
import p260V7.C2705h;
import p260V7.C2713p;
import p260V7.C2718u;
import p260V7.C2721x;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p284X7.C2858n;
import p284X7.InterfaceC2861q;
import p321a8.C3237h;
import p335b8.AbstractC4005e;
import p335b8.EnumC4008h;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2999h extends AbstractC3001j {

    /* JADX INFO: renamed from: a */
    private final Context f10729a;

    /* JADX INFO: renamed from: b */
    private final C6360d f10730b;

    /* JADX INFO: renamed from: c */
    private final C1823c f10731c;

    /* JADX INFO: renamed from: d */
    private final File f10732d;

    /* JADX INFO: renamed from: e */
    private final C2705h f10733e;

    /* JADX INFO: renamed from: f */
    private final C3237h f10734f;

    /* JADX INFO: renamed from: g */
    private final C2766g f10735g;

    /* JADX INFO: renamed from: h */
    private final a f10736h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1956O f10737i;

    /* JADX INFO: renamed from: j */
    private final String f10738j;

    /* JADX INFO: renamed from: k */
    private AbstractC3001j.a f10739k;

    /* JADX INFO: renamed from: l */
    private InterfaceC2518b f10740l;

    /* JADX INFO: renamed from: m */
    private Exception f10741m;

    /* JADX INFO: renamed from: n */
    private final C2314c f10742n;

    /* JADX INFO: renamed from: o */
    private InterfaceC2315d.a f10743o;

    /* JADX INFO: renamed from: p */
    private final C2713p f10744p;

    /* JADX INFO: renamed from: Y7.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo11599a(boolean z10, InterfaceC2518b.a aVar);

        /* JADX INFO: renamed from: b */
        void mo11600b();
    }

    /* JADX INFO: renamed from: Y7.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC2315d {

        /* JADX INFO: renamed from: Y7.h$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f10746a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C2718u f10747b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C2999h f10748c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2718u c2718u, C2999h c2999h, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f10747b = c2718u;
                this.f10748c = c2999h;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: j */
            public static final AbstractC2707j.e m11602j(C2999h c2999h, C2721x c2721x) {
                InterfaceC2861q interfaceC2861qM10602a;
                AbstractC2722y.a aVarM10598a = c2721x.m10598a();
                AbstractC2720w abstractC2720wM10601a = aVarM10598a != null ? aVarM10598a.m10601a() : null;
                if (abstractC2720wM10601a != null) {
                    if ((abstractC2720wM10601a instanceof AbstractC2720w.c) || (abstractC2720wM10601a instanceof AbstractC2720w.b)) {
                        return new AbstractC2707j.e(false);
                    }
                    throw new C8206k();
                }
                AbstractC2722y.b bVarM10599b = c2721x.m10599b();
                if (bVarM10599b == null || (interfaceC2861qM10602a = bVarM10599b.m10602a()) == null) {
                    return new AbstractC2707j.e(false);
                }
                C3237h c3237h = c2999h.f10734f;
                C2079d c2079dMo11138d = interfaceC2861qM10602a.mo11138d();
                C2079d c2079dM11596x = c2999h.m11596x();
                C2858n c2858nM10600c = c2721x.m10600c();
                return new AbstractC2707j.e(c3237h.m12558c(c2079dMo11138d, c2079dM11596x, c2858nM10600c != null ? c2858nM10600c.m11168d() : null));
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f10747b, this.f10748c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f10746a;
                try {
                    if (i10 == 0) {
                        AbstractC8209n.m35242b(obj);
                        C2718u c2718u = this.f10747b;
                        final C2999h c2999h = this.f10748c;
                        Function1 function1 = new Function1() { // from class: Y7.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C2999h.b.a.m11602j(c2999h, (C2721x) obj2);
                            }
                        };
                        this.f10746a = 1;
                        obj = c2718u.m10526o(function1, this);
                        if (obj == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC8209n.m35242b(obj);
                    }
                    AbstractC2707j.d dVar = (AbstractC2707j.d) obj;
                    this.f10748c.m11570G((dVar.m10534b() != null || (dVar.m10533a() instanceof AbstractC2720w.c)) ? InterfaceC2315d.a.NEW_UPDATE_LOADED : InterfaceC2315d.a.IDLE);
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    C2766g c2766g = this.f10748c.f10735g;
                    EnumC2761b enumC2761b = EnumC2761b.UpdateFailedToLoad;
                    C2079d c2079dM11596x = this.f10748c.m11596x();
                    c2766g.m10734g("UpdatesController loadRemoteUpdate onFailure", e11, enumC2761b, c2079dM11596x != null ? c2079dM11596x.m8048h() : null, null);
                    this.f10748c.m11570G(InterfaceC2315d.a.IDLE);
                }
                return Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: Y7.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9547b extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f10749a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C2999h f10750b;

            /* JADX INFO: renamed from: Y7.h$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            static final class a extends AbstractC8004m implements Function2 {

                /* JADX INFO: renamed from: a */
                int f10751a;

                /* JADX INFO: renamed from: b */
                /* synthetic */ Object f10752b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C2079d f10753c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(C2079d c2079d, InterfaceC8486c interfaceC8486c) {
                    super(2, interfaceC8486c);
                    this.f10753c = c2079d;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(UpdatesDatabase updatesDatabase, InterfaceC8486c interfaceC8486c) {
                    return ((a) create(updatesDatabase, interfaceC8486c)).invokeSuspend(Unit.f30640a);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                    a aVar = new a(this.f10753c, interfaceC8486c);
                    aVar.f10752b = obj;
                    return aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                public final Object invokeSuspend(Object obj) {
                    AbstractC8638b.m37196e();
                    if (this.f10751a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                    ((UpdatesDatabase) this.f10752b).mo27201Q().m7455c(this.f10753c);
                    return Unit.f30640a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9547b(C2999h c2999h, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f10750b = c2999h;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new C9547b(this.f10750b, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9547b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f10749a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    C2079d c2079dM11596x = this.f10750b.m11596x();
                    if (c2079dM11596x == null) {
                        return Unit.f30640a;
                    }
                    C1823c c1823c = this.f10750b.f10731c;
                    a aVar = new a(c2079dM11596x, null);
                    this.f10749a = 1;
                    if (c1823c.m7089d(aVar, this) == objE) {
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

        /* JADX INFO: renamed from: Y7.h$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f10754a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C2999h f10755b;

            /* JADX INFO: renamed from: Y7.h$b$c$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            static final class a extends AbstractC8004m implements Function2 {

                /* JADX INFO: renamed from: a */
                int f10756a;

                /* JADX INFO: renamed from: b */
                /* synthetic */ Object f10757b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C2079d f10758c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(C2079d c2079d, InterfaceC8486c interfaceC8486c) {
                    super(2, interfaceC8486c);
                    this.f10758c = c2079d;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(UpdatesDatabase updatesDatabase, InterfaceC8486c interfaceC8486c) {
                    return ((a) create(updatesDatabase, interfaceC8486c)).invokeSuspend(Unit.f30640a);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                    a aVar = new a(this.f10758c, interfaceC8486c);
                    aVar.f10757b = obj;
                    return aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                public final Object invokeSuspend(Object obj) {
                    AbstractC8638b.m37196e();
                    if (this.f10756a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                    ((UpdatesDatabase) this.f10757b).mo27201Q().m7457e(this.f10758c);
                    return Unit.f30640a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C2999h c2999h, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f10755b = c2999h;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new c(this.f10755b, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f10754a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    C2079d c2079dM11596x = this.f10755b.m11596x();
                    if (c2079dM11596x == null) {
                        return Unit.f30640a;
                    }
                    C1823c c1823c = this.f10755b.f10731c;
                    a aVar = new a(c2079dM11596x, null);
                    this.f10754a = 1;
                    if (c1823c.m7089d(aVar, this) == objE) {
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

        b() {
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: a */
        public void mo9073a(Exception exception) throws Exception {
            Intrinsics.checkNotNullParameter(exception, "exception");
            throw exception;
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: b */
        public void mo9074b(InterfaceC2518b.a callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            C2999h.this.f10736h.mo11599a(false, callback);
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: c */
        public void mo9075c() {
            if (C2999h.this.f10744p.m10562j()) {
                return;
            }
            C2999h.this.f10743o = InterfaceC2315d.a.NEW_UPDATE_LOADING;
            AbstractC2007k.m7755d(C2999h.this.f10737i, null, null, new a(new C2718u(C2999h.this.f10729a, C2999h.this.f10730b, C2999h.this.f10735g, C2999h.this.f10731c.m7088c(), C2999h.this.f10733e, C2999h.this.f10732d, C2999h.this.m11596x(), C2999h.this.f10737i), C2999h.this, null), 3, null);
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: d */
        public void mo9076d() {
            if (C2999h.this.m11594v() != null) {
                return;
            }
            AbstractC2007k.m7755d(C2999h.this.f10737i, null, null, new c(C2999h.this, null), 3, null);
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: e */
        public int mo9077e() {
            C2079d c2079dM11596x = C2999h.this.m11596x();
            if (c2079dM11596x != null) {
                return c2079dM11596x.m8054n();
            }
            return 0;
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: f */
        public void mo9078f() {
            if (C2999h.this.m11594v() != null) {
                return;
            }
            AbstractC2007k.m7755d(C2999h.this.f10737i, null, null, new C9547b(C2999h.this, null), 3, null);
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: g */
        public InterfaceC2315d.a mo9079g() {
            return C2999h.this.f10743o;
        }

        @Override // p224S7.InterfaceC2315d
        /* JADX INFO: renamed from: h */
        public C6360d.a mo9080h() {
            return C2999h.this.f10730b.m27149e();
        }
    }

    /* JADX INFO: renamed from: Y7.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements C2713p.b {

        /* JADX INFO: renamed from: Y7.h$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10760a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f10761b;

            static {
                int[] iArr = new int[EnumC4008h.values().length];
                try {
                    iArr[EnumC4008h.Idle.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4008h.Checking.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f10760a = iArr;
                int[] iArr2 = new int[C2713p.e.values().length];
                try {
                    iArr2[C2713p.e.ERROR.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[C2713p.e.UPDATE_AVAILABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[C2713p.e.NO_UPDATE_AVAILABLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                f10761b = iArr2;
            }
        }

        c() {
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: a */
        public void mo10564a(C2076a asset, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Map mapF = AbstractC7944L.m34330f(AbstractC8213r.m35247a("assetInfo", AbstractC7944L.m34336l(AbstractC8213r.m35247a(AppMeasurementSdk.ConditionalUserProperty.NAME, asset.m8008b()), AbstractC8213r.m35247a("successfulAssetCount", Integer.valueOf(i10)), AbstractC8213r.m35247a("failedAssetCount", Integer.valueOf(i11)), AbstractC8213r.m35247a("totalAssetCount", Integer.valueOf(i12)))));
            C2999h.this.f10735g.m10736j("AppController appLoaderTask didLoadAsset: " + mapF, EnumC2761b.None, null, asset.m8009c());
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: b */
        public void mo10565b(C2713p.e status, C2079d c2079d, Exception exc) {
            Intrinsics.checkNotNullParameter(status, "status");
            int i10 = a.f10761b[status.ordinal()];
            AbstractC3001j.a aVar = null;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new C8206k();
                    }
                    C2999h.this.f10743o = InterfaceC2315d.a.IDLE;
                    C2999h.this.f10735g.m10735i("UpdatesController onBackgroundUpdateFinished: No update available", EnumC2761b.NoUpdatesAvailable);
                    AbstractC3001j.a aVar2 = C2999h.this.f10739k;
                    if (aVar2 == null) {
                        Intrinsics.m34635t("procedureContext");
                        aVar2 = null;
                    }
                    if (aVar2.mo11605a() == EnumC4008h.Downloading) {
                        AbstractC3001j.a aVar3 = C2999h.this.f10739k;
                        if (aVar3 == null) {
                            Intrinsics.m34635t("procedureContext");
                        } else {
                            aVar = aVar3;
                        }
                        aVar.mo11606b(new AbstractC4005e.g());
                    }
                } else {
                    if (c2079d == null) {
                        throw new AssertionError("Background update with error status must have a nonnull update object");
                    }
                    C2999h.this.f10743o = InterfaceC2315d.a.NEW_UPDATE_LOADED;
                    C2999h.this.f10735g.m10735i("UpdatesController onBackgroundUpdateFinished: Update available", EnumC2761b.None);
                    AbstractC3001j.a aVar4 = C2999h.this.f10739k;
                    if (aVar4 == null) {
                        Intrinsics.m34635t("procedureContext");
                    } else {
                        aVar = aVar4;
                    }
                    aVar.mo11606b(new AbstractC4005e.i(c2079d.m8049i()));
                }
            } else {
                if (exc == null) {
                    throw new AssertionError("Background update with error status must have a nonnull exception object");
                }
                C2999h.this.f10735g.m10733f("UpdatesController onBackgroundUpdateFinished", exc, EnumC2761b.Unknown);
                C2999h.this.f10743o = InterfaceC2315d.a.IDLE;
                AbstractC3001j.a aVar5 = C2999h.this.f10739k;
                if (aVar5 == null) {
                    Intrinsics.m34635t("procedureContext");
                    aVar5 = null;
                }
                int i11 = a.f10760a[aVar5.mo11605a().ordinal()];
                if (i11 == 1) {
                    AbstractC3001j.a aVar6 = C2999h.this.f10739k;
                    if (aVar6 == null) {
                        Intrinsics.m34635t("procedureContext");
                        aVar6 = null;
                    }
                    aVar6.mo11606b(new AbstractC4005e.f());
                    AbstractC3001j.a aVar7 = C2999h.this.f10739k;
                    if (aVar7 == null) {
                        Intrinsics.m34635t("procedureContext");
                    } else {
                        aVar = aVar7;
                    }
                    String message = exc.getMessage();
                    aVar.mo11606b(new AbstractC4005e.j(message != null ? message : ""));
                } else if (i11 != 2) {
                    AbstractC3001j.a aVar8 = C2999h.this.f10739k;
                    if (aVar8 == null) {
                        Intrinsics.m34635t("procedureContext");
                    } else {
                        aVar = aVar8;
                    }
                    String message2 = exc.getMessage();
                    aVar.mo11606b(new AbstractC4005e.j(message2 != null ? message2 : ""));
                } else {
                    AbstractC3001j.a aVar9 = C2999h.this.f10739k;
                    if (aVar9 == null) {
                        Intrinsics.m34635t("procedureContext");
                    } else {
                        aVar = aVar9;
                    }
                    String message3 = exc.getMessage();
                    aVar.mo11606b(new AbstractC4005e.e(message3 != null ? message3 : ""));
                }
            }
            C2999h.this.f10742n.m9069i(C2999h.this.f10743o);
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: c */
        public void mo10566c() {
            AbstractC3001j.a aVar = C2999h.this.f10739k;
            if (aVar == null) {
                Intrinsics.m34635t("procedureContext");
                aVar = null;
            }
            aVar.mo11606b(new AbstractC4005e.f());
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: d */
        public void mo10567d(InterfaceC2518b launcher, boolean z10) {
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            if (C2999h.this.f10743o == InterfaceC2315d.a.NEW_UPDATE_LOADING && z10) {
                C2999h.this.f10743o = InterfaceC2315d.a.IDLE;
            }
            C2999h.this.f10740l = launcher;
            C2999h.this.m11569C();
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: e */
        public void mo10568e(InterfaceC2861q update) {
            Intrinsics.checkNotNullParameter(update, "update");
            C2999h.this.f10743o = InterfaceC2315d.a.NEW_UPDATE_LOADING;
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: f */
        public void mo10569f(C2713p.c result) {
            AbstractC4005e cVar;
            AbstractC4005e bVar;
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof C2713p.c.a) {
                bVar = new AbstractC4005e.b();
            } else {
                if (result instanceof C2713p.c.d) {
                    cVar = new AbstractC4005e.d(((C2713p.c.d) result).m10576a());
                } else {
                    if (!(result instanceof C2713p.c.b)) {
                        throw new C8206k();
                    }
                    cVar = new AbstractC4005e.c(((C2713p.c.b) result).m10574a());
                }
                bVar = cVar;
            }
            AbstractC3001j.a aVar = C2999h.this.f10739k;
            if (aVar == null) {
                Intrinsics.m34635t("procedureContext");
                aVar = null;
            }
            aVar.mo11606b(bVar);
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: g */
        public void mo10570g() {
            AbstractC3001j.a aVar = C2999h.this.f10739k;
            AbstractC3001j.a aVar2 = null;
            if (aVar == null) {
                Intrinsics.m34635t("procedureContext");
                aVar = null;
            }
            aVar.mo11606b(new AbstractC4005e.l());
            AbstractC3001j.a aVar3 = C2999h.this.f10739k;
            if (aVar3 == null) {
                Intrinsics.m34635t("procedureContext");
            } else {
                aVar2 = aVar3;
            }
            aVar2.onComplete();
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: h */
        public void mo10571h() {
            AbstractC3001j.a aVar = C2999h.this.f10739k;
            if (aVar == null) {
                Intrinsics.m34635t("procedureContext");
                aVar = null;
            }
            aVar.mo11606b(new AbstractC4005e.a());
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: i */
        public boolean mo10572i(C2079d update) {
            Intrinsics.checkNotNullParameter(update, "update");
            return true;
        }

        @Override // p260V7.C2713p.b
        /* JADX INFO: renamed from: j */
        public void mo10573j(double d10) {
            AbstractC3001j.a aVar = C2999h.this.f10739k;
            if (aVar == null) {
                Intrinsics.m34635t("procedureContext");
                aVar = null;
            }
            aVar.mo11606b(new AbstractC4005e.k(d10));
        }

        @Override // p260V7.C2713p.b
        public void onFailure(Exception e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            C2999h.this.f10735g.m10733f("UpdatesController loaderTask onFailure", e10, EnumC2761b.None);
            C2999h.this.f10740l = new C2519c(C2999h.this.f10729a, C2999h.this.f10735g, e10, C2999h.this.f10737i);
            C2999h.this.f10741m = e10;
            C2999h.this.m11569C();
        }
    }

    public C2999h(Context context, C6360d updatesConfiguration, C1823c databaseHolder, File updatesDirectory, C2705h fileDownloader, C3237h selectionPolicy, C2766g logger, a callback, InterfaceC1956O procedureScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(procedureScope, "procedureScope");
        this.f10729a = context;
        this.f10730b = updatesConfiguration;
        this.f10731c = databaseHolder;
        this.f10732d = updatesDirectory;
        this.f10733e = fileDownloader;
        this.f10734f = selectionPolicy;
        this.f10735g = logger;
        this.f10736h = callback;
        this.f10737i = procedureScope;
        this.f10738j = "timer-startup";
        this.f10742n = new C2314c(logger);
        this.f10743o = InterfaceC2315d.a.IDLE;
        this.f10744p = new C2713p(context, updatesConfiguration, databaseHolder, updatesDirectory, fileDownloader, selectionPolicy, logger, new c(), procedureScope);
    }

    /* JADX INFO: renamed from: A */
    private final void m11568A() {
        this.f10742n.m9068h(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final synchronized void m11569C() {
        if (this.f10740l == null) {
            throw new AssertionError("UpdatesController.notifyController was called with a null launcher, which is an error. This method should only be called when an update is ready to launch.");
        }
        this.f10736h.mo11600b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m11570G(InterfaceC2315d.a aVar) {
        this.f10743o = aVar;
        this.f10742n.m9069i(aVar);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m11589B() {
        InterfaceC2518b interfaceC2518b = this.f10740l;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9781f();
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final void m11590D(InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        if (this.f10741m != null) {
            return;
        }
        this.f10742n.m9072n(devSupportManager);
    }

    /* JADX INFO: renamed from: E */
    public final void m11591E(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f10742n.m9070j(exception);
    }

    /* JADX INFO: renamed from: F */
    public final void m11592F(InterfaceC2518b launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.f10740l = launcher;
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: a */
    public String mo11545a() {
        return this.f10738j;
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: b */
    public Object mo11546b(AbstractC3001j.a aVar, InterfaceC8486c interfaceC8486c) {
        this.f10739k = aVar;
        aVar.mo11606b(new AbstractC4005e.n());
        m11568A();
        Object objM10563s = this.f10744p.m10563s(interfaceC8486c);
        return objM10563s == AbstractC8638b.m37196e() ? objM10563s : Unit.f30640a;
    }

    /* JADX INFO: renamed from: u */
    public final String m11593u() {
        InterfaceC2518b interfaceC2518b = this.f10740l;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9778c();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final Exception m11594v() {
        return this.f10741m;
    }

    /* JADX INFO: renamed from: w */
    public final String m11595w() {
        InterfaceC2518b interfaceC2518b = this.f10740l;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9777b();
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final C2079d m11596x() {
        InterfaceC2518b interfaceC2518b = this.f10740l;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9779d();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC2518b m11597y() {
        return this.f10740l;
    }

    /* JADX INFO: renamed from: z */
    public final Map m11598z() {
        InterfaceC2518b interfaceC2518b = this.f10740l;
        if (interfaceC2518b != null) {
            return interfaceC2518b.mo9780e();
        }
        return null;
    }
}
