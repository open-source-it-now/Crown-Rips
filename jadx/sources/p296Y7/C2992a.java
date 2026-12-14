package p296Y7;

import android.content.Context;
import expo.modules.updates.C6360d;
import expo.modules.updates.InterfaceC6359c;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p067F6.AbstractC0623f;
import p176O7.C1823c;
import p200Q7.C2079d;
import p260V7.AbstractC2720w;
import p260V7.AbstractC2722y;
import p260V7.C2705h;
import p260V7.C2713p;
import p260V7.C2721x;
import p272W7.C2766g;
import p284X7.C2845a;
import p284X7.C2848d;
import p284X7.C2858n;
import p284X7.InterfaceC2861q;
import p321a8.C3237h;
import p335b8.AbstractC4005e;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2992a extends AbstractC3001j {

    /* JADX INFO: renamed from: a */
    private final Context f10645a;

    /* JADX INFO: renamed from: b */
    private final C6360d f10646b;

    /* JADX INFO: renamed from: c */
    private final C1823c f10647c;

    /* JADX INFO: renamed from: d */
    private final C2766g f10648d;

    /* JADX INFO: renamed from: e */
    private final C2705h f10649e;

    /* JADX INFO: renamed from: f */
    private final C3237h f10650f;

    /* JADX INFO: renamed from: g */
    private final Function0 f10651g;

    /* JADX INFO: renamed from: h */
    private final Function1 f10652h;

    /* JADX INFO: renamed from: i */
    private final String f10653i;

    /* JADX INFO: renamed from: Y7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f10654a;

        /* JADX INFO: renamed from: c */
        int f10656c;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10654a = obj;
            this.f10656c |= Integer.MIN_VALUE;
            return C2992a.this.m11543d(null, this);
        }
    }

    /* JADX INFO: renamed from: Y7.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f10657a;

        /* JADX INFO: renamed from: b */
        Object f10658b;

        /* JADX INFO: renamed from: c */
        Object f10659c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f10660d;

        /* JADX INFO: renamed from: f */
        int f10662f;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10660d = obj;
            this.f10662f |= Integer.MIN_VALUE;
            return C2992a.this.mo11546b(null, this);
        }
    }

    public C2992a(Context context, C6360d updatesConfiguration, C1823c databaseHolder, C2766g updatesLogger, C2705h fileDownloader, C3237h selectionPolicy, Function0 getLaunchedUpdate, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(updatesLogger, "updatesLogger");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(getLaunchedUpdate, "getLaunchedUpdate");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f10645a = context;
        this.f10646b = updatesConfiguration;
        this.f10647c = databaseHolder;
        this.f10648d = updatesLogger;
        this.f10649e = fileDownloader;
        this.f10650f = selectionPolicy;
        this.f10651g = getLaunchedUpdate;
        this.f10652h = callback;
        this.f10653i = "timer-check-for-update";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m11543d(JSONObject jSONObject, InterfaceC8486c interfaceC8486c) throws IOException {
        a aVar;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f10656c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f10656c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f10654a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f10656c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            C2705h c2705h = this.f10649e;
            aVar.f10656c = 1;
            Object objM10496r = c2705h.m10496r(jSONObject, aVar);
            return objM10496r == objE ? objE : objM10496r;
        } catch (CancellationException e10) {
            C2766g.m10726k(this.f10648d, "Download cancelled for remote update check", null, 2, null);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m11544e(C2721x c2721x, AbstractC3001j.a aVar, C2079d c2079d, C2079d c2079d2) {
        boolean z10;
        C2079d c2079dM7467o;
        AbstractC2722y.a aVarM10598a = c2721x.m10598a();
        AbstractC2720w abstractC2720wM10601a = aVarM10598a != null ? aVarM10598a.m10601a() : null;
        AbstractC2722y.b bVarM10599b = c2721x.m10599b();
        InterfaceC2861q interfaceC2861qM10602a = bVarM10599b != null ? bVarM10599b.m10602a() : null;
        if (abstractC2720wM10601a != null) {
            if (abstractC2720wM10601a instanceof AbstractC2720w.b) {
                aVar.mo11606b(new AbstractC4005e.b());
                this.f10652h.invoke(new InterfaceC6359c.a.b(C2713p.d.NO_UPDATE_AVAILABLE_ON_SERVER));
                aVar.onComplete();
                return;
            }
            if (!(abstractC2720wM10601a instanceof AbstractC2720w.c)) {
                throw new C8206k();
            }
            if (!this.f10646b.m27154j()) {
                aVar.mo11606b(new AbstractC4005e.b());
                this.f10652h.invoke(new InterfaceC6359c.a.b(C2713p.d.ROLLBACK_NO_EMBEDDED));
                aVar.onComplete();
                return;
            }
            if (c2079d == null) {
                aVar.mo11606b(new AbstractC4005e.b());
                this.f10652h.invoke(new InterfaceC6359c.a.b(C2713p.d.ROLLBACK_NO_EMBEDDED));
                aVar.onComplete();
                return;
            }
            C3237h c3237h = this.f10650f;
            AbstractC2720w.c cVar = (AbstractC2720w.c) abstractC2720wM10601a;
            C2858n c2858nM10600c = c2721x.m10600c();
            if (c3237h.m12559d(cVar, c2079d, c2079d2, c2858nM10600c != null ? c2858nM10600c.m11168d() : null)) {
                aVar.mo11606b(new AbstractC4005e.c(cVar.m10597b()));
                this.f10652h.invoke(new InterfaceC6359c.a.c(cVar.m10597b()));
                aVar.onComplete();
                return;
            } else {
                aVar.mo11606b(new AbstractC4005e.b());
                this.f10652h.invoke(new InterfaceC6359c.a.b(C2713p.d.ROLLBACK_REJECTED_BY_SELECTION_POLICY));
                aVar.onComplete();
                return;
            }
        }
        if (interfaceC2861qM10602a == null) {
            aVar.mo11606b(new AbstractC4005e.b());
            this.f10652h.invoke(new InterfaceC6359c.a.b(C2713p.d.NO_UPDATE_AVAILABLE_ON_SERVER));
            aVar.onComplete();
            return;
        }
        if (c2079d2 == null) {
            aVar.mo11606b(new AbstractC4005e.d(interfaceC2861qM10602a.mo11135a().m40366f()));
            this.f10652h.invoke(new InterfaceC6359c.a.e(interfaceC2861qM10602a));
            aVar.onComplete();
            return;
        }
        C3237h c3237h2 = this.f10650f;
        C2079d c2079dMo11138d = interfaceC2861qM10602a.mo11138d();
        C2858n c2858nM10600c2 = c2721x.m10600c();
        boolean zM12558c = c3237h2.m12558c(c2079dMo11138d, c2079d2, c2858nM10600c2 != null ? c2858nM10600c2.m11168d() : null);
        boolean z11 = false;
        if (zM12558c) {
            C2079d c2079dMo11138d2 = interfaceC2861qM10602a.mo11138d();
            if (c2079dMo11138d2 == null || (c2079dM7467o = this.f10647c.m7088c().mo27201Q().m7467o(c2079dMo11138d2.m8044d())) == null) {
                z10 = false;
                z11 = true;
            } else {
                z11 = c2079dM7467o.m8043c() == 0;
                C2766g.m10726k(this.f10648d, "Stored update found: ID = " + c2079dMo11138d2.m8044d() + ", failureCount = " + c2079dM7467o.m8043c(), null, 2, null);
                z10 = z11 ^ true;
            }
        } else {
            z10 = false;
        }
        if (z11) {
            aVar.mo11606b(new AbstractC4005e.d(interfaceC2861qM10602a.mo11135a().m40366f()));
            this.f10652h.invoke(new InterfaceC6359c.a.e(interfaceC2861qM10602a));
            aVar.onComplete();
        } else {
            C2713p.d dVar = z10 ? C2713p.d.UPDATE_PREVIOUSLY_FAILED : C2713p.d.UPDATE_REJECTED_BY_SELECTION_POLICY;
            aVar.mo11606b(new AbstractC4005e.b());
            this.f10652h.invoke(new InterfaceC6359c.a.b(dVar));
            aVar.onComplete();
        }
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: a */
    public String mo11545a() {
        return this.f10653i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: b */
    public Object mo11546b(AbstractC3001j.a aVar, InterfaceC8486c interfaceC8486c) throws JSONException {
        b bVar;
        C2079d c2079dMo11138d;
        C2079d c2079d;
        Exception e10;
        AbstractC3001j.a aVar2;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f10662f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f10662f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object obj = bVar.f10660d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f10662f;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                aVar.mo11606b(new AbstractC4005e.a());
                C2079d c2079d2 = (C2079d) this.f10651g.invoke();
                C2848d c2848dM11129b = C2845a.f10201a.m11129b(this.f10645a, this.f10646b);
                c2079dMo11138d = c2848dM11129b != null ? c2848dM11129b.mo11138d() : null;
                JSONObject jSONObjectM10500b = C2705h.f9524h.m10500b(this.f10647c.m7088c(), this.f10646b, c2079d2, c2079dMo11138d);
                try {
                    bVar.f10657a = aVar;
                    bVar.f10658b = c2079d2;
                    bVar.f10659c = c2079dMo11138d;
                    bVar.f10662f = 1;
                    Object objM11543d = m11543d(jSONObjectM10500b, bVar);
                    if (objM11543d == objE) {
                        return objE;
                    }
                    c2079d = c2079d2;
                    obj = objM11543d;
                } catch (Exception e11) {
                    aVar2 = aVar;
                    e10 = e11;
                    aVar2.mo11606b(new AbstractC4005e.e(AbstractC0623f.m2554a(e10)));
                    this.f10652h.invoke(new InterfaceC6359c.a.C9597a(e10));
                    aVar2.onComplete();
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C2079d c2079d3 = (C2079d) bVar.f10659c;
                c2079d = (C2079d) bVar.f10658b;
                aVar2 = (AbstractC3001j.a) bVar.f10657a;
                try {
                    AbstractC8209n.m35242b(obj);
                    c2079dMo11138d = c2079d3;
                    aVar = aVar2;
                } catch (Exception e12) {
                    e10 = e12;
                    aVar2.mo11606b(new AbstractC4005e.e(AbstractC0623f.m2554a(e10)));
                    this.f10652h.invoke(new InterfaceC6359c.a.C9597a(e10));
                    aVar2.onComplete();
                }
            }
            m11544e((C2721x) obj, aVar, c2079dMo11138d, c2079d);
            return Unit.f30640a;
        } catch (CancellationException e13) {
            throw e13;
        }
    }
}
