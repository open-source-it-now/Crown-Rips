package p283X6;

import android.content.Intent;
import androidx.appcompat.app.AbstractActivityC3325c;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2007k;
import p190P9.C2017p;
import p190P9.C2030v0;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2013n;
import p271W6.C2758d;
import p271W6.InterfaceC2755a;
import p271W6.InterfaceC2759e;
import p434j7.InterfaceC7777b;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: X6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2829a implements InterfaceC2831c, InterfaceC2755a {

    /* JADX INFO: renamed from: a */
    private final C2839k f10151a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f10152b;

    /* JADX INFO: renamed from: c */
    private final C2758d f10153c;

    /* JADX INFO: renamed from: X6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f10154a;

        /* JADX INFO: renamed from: b */
        Object f10155b;

        /* JADX INFO: renamed from: c */
        int f10156c;

        /* JADX INFO: renamed from: X6.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9545a implements InterfaceC2759e {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC2013n f10158a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC2755a f10159b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C2829a f10160c;

            public C9545a(InterfaceC2013n interfaceC2013n, InterfaceC2755a interfaceC2755a, C2829a c2829a) {
                this.f10158a = interfaceC2013n;
                this.f10159b = interfaceC2755a;
                this.f10160c = c2829a;
            }

            @Override // p271W6.InterfaceC2759e
            /* JADX INFO: renamed from: a */
            public void mo10702a(AbstractActivityC3325c activity) {
                Object objM35233b;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.f10158a.isActive()) {
                    this.f10159b.mo10696b(this);
                    InterfaceC2013n interfaceC2013n = this.f10158a;
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        this.f10160c.f10151a.m11099p(activity);
                        objM35233b = C8208m.m35233b(Unit.f30640a);
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    interfaceC2013n.resumeWith(objM35233b);
                }
            }
        }

        /* JADX INFO: renamed from: X6.a$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC2755a f10161a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C9545a f10162b;

            public b(InterfaceC2755a interfaceC2755a, C9545a c9545a) {
                this.f10161a = interfaceC2755a;
                this.f10162b = c9545a;
            }

            /* JADX INFO: renamed from: a */
            public final void m11073a(Throwable th) {
                this.f10161a.mo10696b(this.f10162b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11073a((Throwable) obj);
                return Unit.f30640a;
            }
        }

        a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2829a.this.new a(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10156c;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C2829a c2829a = C2829a.this;
                this.f10154a = c2829a;
                this.f10155b = c2829a;
                this.f10156c = 1;
                C2017p c2017p = new C2017p(AbstractC8638b.m37194c(this), 1);
                c2017p.m7819E();
                C9545a c9545a = new C9545a(c2017p, c2829a, c2829a);
                c2829a.mo10695a(c9545a);
                c2017p.mo7792f(new b(c2829a, c9545a));
                Object objM7829y = c2017p.m7829y();
                if (objM7829y == AbstractC8638b.m37196e()) {
                    AbstractC7999h.m34593c(this);
                }
                if (objM7829y == objE) {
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

    /* JADX INFO: renamed from: X6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC2759e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f10163a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2755a f10164b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2829a f10165c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC2832d f10166d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC2833e f10167e;

        public b(InterfaceC2013n interfaceC2013n, InterfaceC2755a interfaceC2755a, C2829a c2829a, InterfaceC2832d interfaceC2832d, InterfaceC2833e interfaceC2833e) {
            this.f10163a = interfaceC2013n;
            this.f10164b = interfaceC2755a;
            this.f10165c = c2829a;
            this.f10166d = interfaceC2832d;
            this.f10167e = interfaceC2833e;
        }

        @Override // p271W6.InterfaceC2759e
        /* JADX INFO: renamed from: a */
        public void mo10702a(AbstractActivityC3325c activity) {
            Object objM35233b;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.f10163a.isActive()) {
                this.f10164b.mo10696b(this);
                InterfaceC2013n interfaceC2013n = this.f10163a;
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(this.f10165c.f10151a.m11098n("AppContext_rq#" + this.f10165c.f10152b.getAndIncrement(), activity, this.f10166d, this.f10167e));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                interfaceC2013n.resumeWith(objM35233b);
            }
        }
    }

    /* JADX INFO: renamed from: X6.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2755a f10168a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ b f10169b;

        public c(InterfaceC2755a interfaceC2755a, b bVar) {
            this.f10168a = interfaceC2755a;
            this.f10169b = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m11074a(Throwable th) {
            this.f10168a.mo10696b(this.f10169b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11074a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    public C2829a(InterfaceC7777b currentActivityProvider) {
        Intrinsics.checkNotNullParameter(currentActivityProvider, "currentActivityProvider");
        this.f10151a = new C2839k(currentActivityProvider);
        this.f10152b = new AtomicInteger();
        this.f10153c = new C2758d();
        AbstractC2007k.m7755d(C2030v0.f7023a, null, null, new a(null), 3, null);
    }

    @Override // p271W6.InterfaceC2755a
    /* JADX INFO: renamed from: a */
    public void mo10695a(InterfaceC2759e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f10153c.mo10695a(listener);
    }

    @Override // p271W6.InterfaceC2755a
    /* JADX INFO: renamed from: b */
    public void mo10696b(InterfaceC2759e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f10153c.mo10696b(listener);
    }

    @Override // p283X6.InterfaceC2831c
    /* JADX INFO: renamed from: c */
    public Object mo11069c(InterfaceC2832d interfaceC2832d, InterfaceC2833e interfaceC2833e, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        b bVar = new b(c2017p, this, this, interfaceC2832d, interfaceC2833e);
        mo10695a(bVar);
        c2017p.mo7792f(new c(this, bVar));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: f */
    public final void m11070f(int i10, int i11, Intent intent) {
        this.f10151a.m11095g(i10, i11, intent);
    }

    /* JADX INFO: renamed from: g */
    public final void m11071g(AbstractActivityC3325c activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10151a.m11097m(activity);
    }

    /* JADX INFO: renamed from: h */
    public final void m11072h(AbstractActivityC3325c activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10153c.m10701f(activity);
    }
}
