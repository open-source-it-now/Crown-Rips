package p296Y7;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.InterfaceC5016x;
import expo.modules.updates.C6360d;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p176O7.C1823c;
import p176O7.C1824d;
import p190P9.AbstractC1951L0;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p248U7.C2517a;
import p248U7.InterfaceC2518b;
import p260V7.C2705h;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p308Z7.C3156d;
import p321a8.C3237h;
import p335b8.AbstractC4005e;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2997f extends AbstractC3001j {

    /* JADX INFO: renamed from: a */
    private final Context f10700a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f10701b;

    /* JADX INFO: renamed from: c */
    private final C6360d f10702c;

    /* JADX INFO: renamed from: d */
    private final C2766g f10703d;

    /* JADX INFO: renamed from: e */
    private final C1823c f10704e;

    /* JADX INFO: renamed from: f */
    private final File f10705f;

    /* JADX INFO: renamed from: g */
    private final C2705h f10706g;

    /* JADX INFO: renamed from: h */
    private final C3237h f10707h;

    /* JADX INFO: renamed from: i */
    private final Function0 f10708i;

    /* JADX INFO: renamed from: j */
    private final Function1 f10709j;

    /* JADX INFO: renamed from: k */
    private final boolean f10710k;

    /* JADX INFO: renamed from: l */
    private final C3156d f10711l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC2518b.a f10712m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1956O f10713n;

    /* JADX INFO: renamed from: o */
    private final String f10714o;

    /* JADX INFO: renamed from: Y7.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f10715a;

        /* JADX INFO: renamed from: b */
        Object f10716b;

        /* JADX INFO: renamed from: c */
        Object f10717c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f10718d;

        /* JADX INFO: renamed from: f */
        int f10720f;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10718d = obj;
            this.f10720f |= Integer.MIN_VALUE;
            return C2997f.this.mo11546b(null, this);
        }
    }

    /* JADX INFO: renamed from: Y7.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f10721a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC5016x f10723c;

        /* JADX INFO: renamed from: Y7.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f10724a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C2997f f10725b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC5016x f10726c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2997f c2997f, InterfaceC5016x interfaceC5016x, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f10725b = c2997f;
                this.f10726c = interfaceC5016x;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f10725b, this.f10726c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f10724a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                C3156d c3156d = this.f10725b.f10711l;
                if (c3156d != null) {
                    WeakReference weakReference = this.f10725b.f10701b;
                    c3156d.m12283i(weakReference != null ? (Activity) weakReference.get() : null);
                }
                InterfaceC5016x interfaceC5016x = this.f10726c;
                WeakReference weakReference2 = this.f10725b.f10701b;
                AbstractC2998g.m11567b(interfaceC5016x, weakReference2 != null ? (Activity) weakReference2.get() : null, "Restart from RelaunchProcedure");
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC5016x interfaceC5016x, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f10723c = interfaceC5016x;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2997f.this.new b(this.f10723c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10721a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC1951L0 abstractC1951L0M7740c = C1995f0.m7740c();
                a aVar = new a(C2997f.this, this.f10723c, null);
                this.f10721a = 1;
                if (AbstractC2003i.m7749g(abstractC1951L0M7740c, aVar, this) == objE) {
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

    /* JADX INFO: renamed from: Y7.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f10727a;

        c(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2997f.this.new c(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f10727a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            try {
                C1824d.m7090a(C2997f.this.f10702c, C2997f.this.f10704e.m7088c(), C2997f.this.f10705f, ((InterfaceC2518b) C2997f.this.f10708i.invoke()).mo9779d(), C2997f.this.f10707h);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                C2997f.this.f10703d.m10733f("Could not run Reaper.", e11, EnumC2761b.Unknown);
            }
            return Unit.f30640a;
        }
    }

    public C2997f(Context context, WeakReference weakReference, C6360d updatesConfiguration, C2766g logger, C1823c databaseHolder, File updatesDirectory, C2705h fileDownloader, C3237h selectionPolicy, Function0 getCurrentLauncher, Function1 setCurrentLauncher, boolean z10, C3156d c3156d, InterfaceC2518b.a callback, InterfaceC1956O procedureScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(getCurrentLauncher, "getCurrentLauncher");
        Intrinsics.checkNotNullParameter(setCurrentLauncher, "setCurrentLauncher");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(procedureScope, "procedureScope");
        this.f10700a = context;
        this.f10701b = weakReference;
        this.f10702c = updatesConfiguration;
        this.f10703d = logger;
        this.f10704e = databaseHolder;
        this.f10705f = updatesDirectory;
        this.f10706g = fileDownloader;
        this.f10707h = selectionPolicy;
        this.f10708i = getCurrentLauncher;
        this.f10709j = setCurrentLauncher;
        this.f10710k = z10;
        this.f10711l = c3156d;
        this.f10712m = callback;
        this.f10713n = procedureScope;
        this.f10714o = "timer-relaunch";
    }

    /* JADX INFO: renamed from: k */
    private final Object m11564k(C2517a c2517a, InterfaceC8486c interfaceC8486c) {
        Object objM9784i = c2517a.m9784i(this.f10704e.m7088c(), interfaceC8486c);
        return objM9784i == AbstractC8638b.m37196e() ? objM9784i : Unit.f30640a;
    }

    /* JADX INFO: renamed from: l */
    private final void m11565l() {
        AbstractC2007k.m7755d(this.f10713n, null, null, new c(null), 3, null);
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: a */
    public String mo11545a() {
        return this.f10714o;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: b */
    public Object mo11546b(AbstractC3001j.a aVar, InterfaceC8486c interfaceC8486c) {
        a aVar2;
        C2517a c2517a;
        InterfaceC5016x interfaceC5016x;
        AbstractC3001j.a aVar3 = aVar;
        if (interfaceC8486c instanceof a) {
            aVar2 = (a) interfaceC8486c;
            int i10 = aVar2.f10720f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f10720f = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(interfaceC8486c);
            }
        } else {
            aVar2 = new a(interfaceC8486c);
        }
        Object obj = aVar2.f10718d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar2.f10720f;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C2517a c2517a2 = (C2517a) aVar2.f10717c;
                interfaceC5016x = (InterfaceC5016x) aVar2.f10716b;
                AbstractC3001j.a aVar4 = (AbstractC3001j.a) aVar2.f10715a;
                try {
                    AbstractC8209n.m35242b(obj);
                    c2517a = c2517a2;
                    aVar3 = aVar4;
                    this.f10709j.invoke(c2517a);
                    this.f10712m.onSuccess();
                    AbstractC2007k.m7755d(this.f10713n, null, null, new b(interfaceC5016x, null), 3, null);
                    if (this.f10710k) {
                        m11565l();
                    }
                    aVar3.mo11607c();
                    aVar3.onComplete();
                    return Unit.f30640a;
                } catch (Exception e10) {
                    e = e10;
                    aVar3 = aVar4;
                    this.f10703d.m10733f("Error launching new launcher", e, EnumC2761b.Unknown);
                    this.f10712m.onFailure(e);
                    aVar3.onComplete();
                    return Unit.f30640a;
                }
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC5016x interfaceC5016xM11566a = AbstractC2998g.m11566a(this.f10700a);
            if (interfaceC5016xM11566a == null) {
                this.f10712m.onFailure(new Exception("Could not reload application. Ensure you have passed the correct instance of ReactApplication into UpdatesController.initialize()."));
                return Unit.f30640a;
            }
            aVar3.mo11606b(new AbstractC4005e.m());
            c2517a = new C2517a(this.f10700a, this.f10702c, this.f10705f, this.f10706g, this.f10707h, this.f10703d, this.f10713n, false, 128, null);
            try {
                aVar2.f10715a = aVar3;
                aVar2.f10716b = interfaceC5016xM11566a;
                aVar2.f10717c = c2517a;
                aVar2.f10720f = 1;
                if (m11564k(c2517a, aVar2) == objE) {
                    return objE;
                }
                interfaceC5016x = interfaceC5016xM11566a;
                this.f10709j.invoke(c2517a);
                this.f10712m.onSuccess();
                AbstractC2007k.m7755d(this.f10713n, null, null, new b(interfaceC5016x, null), 3, null);
                if (this.f10710k) {
                    m11565l();
                }
                aVar3.mo11607c();
                aVar3.onComplete();
                return Unit.f30640a;
            } catch (Exception e11) {
                e = e11;
                this.f10703d.m10733f("Error launching new launcher", e, EnumC2761b.Unknown);
                this.f10712m.onFailure(e);
                aVar3.onComplete();
                return Unit.f30640a;
            }
        } catch (CancellationException e12) {
            throw e12;
        }
    }
}
