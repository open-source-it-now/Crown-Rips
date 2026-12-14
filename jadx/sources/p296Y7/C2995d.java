package p296Y7;

import android.content.Context;
import expo.modules.updates.C6360d;
import expo.modules.updates.InterfaceC6359c;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p176O7.C1823c;
import p190P9.InterfaceC1956O;
import p200Q7.C2079d;
import p260V7.AbstractC2707j;
import p260V7.AbstractC2720w;
import p260V7.AbstractC2722y;
import p260V7.C2705h;
import p260V7.C2714q;
import p260V7.C2718u;
import p260V7.C2721x;
import p272W7.C2766g;
import p284X7.C2858n;
import p284X7.InterfaceC2861q;
import p321a8.C3237h;
import p335b8.AbstractC4005e;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2995d extends AbstractC3001j {

    /* JADX INFO: renamed from: a */
    private final Context f10666a;

    /* JADX INFO: renamed from: b */
    private final C6360d f10667b;

    /* JADX INFO: renamed from: c */
    private final C2766g f10668c;

    /* JADX INFO: renamed from: d */
    private final C1823c f10669d;

    /* JADX INFO: renamed from: e */
    private final File f10670e;

    /* JADX INFO: renamed from: f */
    private final C2705h f10671f;

    /* JADX INFO: renamed from: g */
    private final C3237h f10672g;

    /* JADX INFO: renamed from: h */
    private final Function0 f10673h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1956O f10674i;

    /* JADX INFO: renamed from: j */
    private final Function1 f10675j;

    /* JADX INFO: renamed from: k */
    private final String f10676k;

    /* JADX INFO: renamed from: Y7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f10677a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f10678b;

        /* JADX INFO: renamed from: d */
        int f10680d;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10678b = obj;
            this.f10680d |= Integer.MIN_VALUE;
            return C2995d.this.m11551g(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: Y7.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f10681a;

        /* JADX INFO: renamed from: b */
        Object f10682b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f10683c;

        /* JADX INFO: renamed from: e */
        int f10685e;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10683c = obj;
            this.f10685e |= Integer.MIN_VALUE;
            return C2995d.this.mo11546b(null, this);
        }
    }

    /* JADX INFO: renamed from: Y7.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f10686a;

        /* JADX INFO: renamed from: c */
        int f10688c;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10686a = obj;
            this.f10688c |= Integer.MIN_VALUE;
            return C2995d.this.m11552h(null, null, null, this);
        }
    }

    public C2995d(Context context, C6360d updatesConfiguration, C2766g logger, C1823c databaseHolder, File updatesDirectory, C2705h fileDownloader, C3237h selectionPolicy, Function0 getLaunchedUpdate, InterfaceC1956O scope, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(getLaunchedUpdate, "getLaunchedUpdate");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f10666a = context;
        this.f10667b = updatesConfiguration;
        this.f10668c = logger;
        this.f10669d = databaseHolder;
        this.f10670e = updatesDirectory;
        this.f10671f = fileDownloader;
        this.f10672g = selectionPolicy;
        this.f10673h = getLaunchedUpdate;
        this.f10674i = scope;
        this.f10675j = callback;
        this.f10676k = "timer-fetch-update";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: g */
    public final Object m11551g(AbstractC2707j.d dVar, AbstractC3001j.a aVar, C2079d c2079d, InterfaceC8486c interfaceC8486c) {
        a aVar2;
        if (interfaceC8486c instanceof a) {
            aVar2 = (a) interfaceC8486c;
            int i10 = aVar2.f10680d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f10680d = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(interfaceC8486c);
            }
        } else {
            aVar2 = new a(interfaceC8486c);
        }
        a aVar3 = aVar2;
        Object objM10592e = aVar3.f10678b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar3.f10680d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM10592e);
            C2718u.a aVar4 = C2718u.f9703w;
            Context context = this.f10666a;
            C6360d c6360d = this.f10667b;
            C2766g c2766g = this.f10668c;
            UpdatesDatabase updatesDatabaseM7088c = this.f10669d.m7088c();
            C3237h c3237h = this.f10672g;
            File file = this.f10670e;
            aVar3.f10677a = aVar;
            aVar3.f10680d = 1;
            objM10592e = aVar4.m10592e(context, c6360d, c2766g, updatesDatabaseM7088c, c3237h, file, c2079d, dVar, aVar3);
            if (objM10592e == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (AbstractC3001j.a) aVar3.f10677a;
            AbstractC8209n.m35242b(objM10592e);
        }
        C2714q c2714q = (C2714q) objM10592e;
        C2079d c2079dM10581a = c2714q.m10581a();
        if (c2714q.m10582b()) {
            aVar.mo11606b(new AbstractC4005e.h());
            this.f10675j.invoke(new InterfaceC6359c.b.c());
        } else if (c2079dM10581a == null) {
            aVar.mo11606b(new AbstractC4005e.g());
            this.f10675j.invoke(new InterfaceC6359c.b.C9598b());
        } else {
            aVar.mo11606b(new AbstractC4005e.i(c2079dM10581a.m8049i()));
            this.f10675j.invoke(new InterfaceC6359c.b.e(c2079dM10581a));
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: h */
    public final Object m11552h(UpdatesDatabase updatesDatabase, final AbstractC3001j.a aVar, final C2079d c2079d, InterfaceC8486c interfaceC8486c) {
        c cVar;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f10688c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f10688c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC8486c);
            }
        } else {
            cVar = new c(interfaceC8486c);
        }
        Object objM10526o = cVar.f10686a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar.f10688c;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM10526o);
                C2718u c2718u = new C2718u(this.f10666a, this.f10667b, this.f10668c, updatesDatabase, this.f10671f, this.f10670e, c2079d, this.f10674i);
                c2718u.m10527u(new Function1() { // from class: Y7.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C2995d.m11553i(aVar, ((Double) obj).doubleValue());
                    }
                });
                Function1 function1 = new Function1() { // from class: Y7.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C2995d.m11554j(this.f10664a, c2079d, (C2721x) obj);
                    }
                };
                cVar.f10688c = 1;
                objM10526o = c2718u.m10526o(function1, cVar);
                if (objM10526o == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objM10526o);
            }
            return (AbstractC2707j.d) objM10526o;
        } catch (CancellationException e10) {
            C2766g.m10726k(this.f10668c, "Remote loader cancelled during fetch update procedure", null, 2, null);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m11553i(AbstractC3001j.a aVar, double d10) {
        aVar.mo11606b(new AbstractC4005e.k(d10));
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final AbstractC2707j.e m11554j(C2995d c2995d, C2079d c2079d, C2721x updateResponse) {
        InterfaceC2861q interfaceC2861qM10602a;
        Intrinsics.checkNotNullParameter(updateResponse, "updateResponse");
        AbstractC2722y.a aVarM10598a = updateResponse.m10598a();
        AbstractC2720w abstractC2720wM10601a = aVarM10598a != null ? aVarM10598a.m10601a() : null;
        if (abstractC2720wM10601a != null) {
            if ((abstractC2720wM10601a instanceof AbstractC2720w.c) || (abstractC2720wM10601a instanceof AbstractC2720w.b)) {
                return new AbstractC2707j.e(false);
            }
            throw new C8206k();
        }
        AbstractC2722y.b bVarM10599b = updateResponse.m10599b();
        if (bVarM10599b == null || (interfaceC2861qM10602a = bVarM10599b.m10602a()) == null) {
            return new AbstractC2707j.e(false);
        }
        C3237h c3237h = c2995d.f10672g;
        C2079d c2079dMo11138d = interfaceC2861qM10602a.mo11138d();
        C2858n c2858nM10600c = updateResponse.m10600c();
        return new AbstractC2707j.e(c3237h.m12558c(c2079dMo11138d, c2079d, c2858nM10600c != null ? c2858nM10600c.m11168d() : null));
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: a */
    public String mo11545a() {
        return this.f10676k;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
    
        if (m11551g((p260V7.AbstractC2707j.d) r2, r8, r9, r0) == r1) goto L39;
     */
    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo11546b(AbstractC3001j.a aVar, InterfaceC8486c interfaceC8486c) throws Throwable {
        b bVar;
        Exception exc;
        Throwable th;
        C2079d c2079d;
        Object objM11552h;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f10685e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f10685e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object obj = bVar.f10683c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f10685e;
        try {
            try {
                if (i11 == 0) {
                    AbstractC8209n.m35242b(obj);
                    aVar.mo11606b(new AbstractC4005e.f());
                    c2079d = (C2079d) this.f10673h.invoke();
                    UpdatesDatabase updatesDatabaseM7088c = this.f10669d.m7088c();
                    bVar.f10681a = aVar;
                    bVar.f10682b = c2079d;
                    bVar.f10685e = 1;
                    objM11552h = m11552h(updatesDatabaseM7088c, aVar, c2079d, bVar);
                    if (objM11552h == objE) {
                    }
                    return objE;
                }
                if (i11 == 1) {
                    C2079d c2079d2 = (C2079d) bVar.f10682b;
                    AbstractC3001j.a aVar2 = (AbstractC3001j.a) bVar.f10681a;
                    try {
                        AbstractC8209n.m35242b(obj);
                        c2079d = c2079d2;
                        aVar = aVar2;
                        objM11552h = obj;
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception e11) {
                        exc = e11;
                        aVar = aVar2;
                        Exception exc2 = exc;
                        C2766g.m10725h(this.f10668c, "Failed to download new update", exc2, null, 4, null);
                        aVar.mo11606b(new AbstractC4005e.j("Failed to download new update: " + exc2.getMessage()));
                        this.f10675j.invoke(new InterfaceC6359c.b.a(exc2));
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar2;
                        aVar.onComplete();
                        throw th;
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (AbstractC3001j.a) bVar.f10681a;
                    AbstractC8209n.m35242b(obj);
                }
                aVar.onComplete();
                return Unit.f30640a;
                bVar.f10681a = aVar;
                bVar.f10682b = null;
                bVar.f10685e = 2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (CancellationException e12) {
            throw e12;
        } catch (Exception e13) {
            exc = e13;
        }
    }
}
