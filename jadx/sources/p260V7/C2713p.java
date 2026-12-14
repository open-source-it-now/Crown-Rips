package p260V7;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.util.Date;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p176O7.C1823c;
import p176O7.C1824d;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2323c;
import p248U7.C2517a;
import p248U7.InterfaceC2518b;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p284X7.C2845a;
import p284X7.C2848d;
import p284X7.C2855k;
import p284X7.C2858n;
import p284X7.InterfaceC2861q;
import p321a8.C3237h;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: V7.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2713p {

    /* JADX INFO: renamed from: r */
    public static final a f9632r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final String f9633s = C2713p.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final Context f9634a;

    /* JADX INFO: renamed from: b */
    private final C6360d f9635b;

    /* JADX INFO: renamed from: c */
    private final C1823c f9636c;

    /* JADX INFO: renamed from: d */
    private final File f9637d;

    /* JADX INFO: renamed from: e */
    private final C2705h f9638e;

    /* JADX INFO: renamed from: f */
    private final C3237h f9639f;

    /* JADX INFO: renamed from: g */
    private final C2766g f9640g;

    /* JADX INFO: renamed from: h */
    private final b f9641h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1956O f9642i;

    /* JADX INFO: renamed from: j */
    private boolean f9643j;

    /* JADX INFO: renamed from: k */
    private boolean f9644k;

    /* JADX INFO: renamed from: l */
    private boolean f9645l;

    /* JADX INFO: renamed from: m */
    private boolean f9646m;

    /* JADX INFO: renamed from: n */
    private boolean f9647n;

    /* JADX INFO: renamed from: o */
    private final HandlerThread f9648o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2518b f9649p;

    /* JADX INFO: renamed from: q */
    private InterfaceC2518b f9650q;

    /* JADX INFO: renamed from: V7.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V7.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10564a(C2076a c2076a, int i10, int i11, int i12);

        /* JADX INFO: renamed from: b */
        void mo10565b(e eVar, C2079d c2079d, Exception exc);

        /* JADX INFO: renamed from: c */
        void mo10566c();

        /* JADX INFO: renamed from: d */
        void mo10567d(InterfaceC2518b interfaceC2518b, boolean z10);

        /* JADX INFO: renamed from: e */
        void mo10568e(InterfaceC2861q interfaceC2861q);

        /* JADX INFO: renamed from: f */
        void mo10569f(c cVar);

        /* JADX INFO: renamed from: g */
        void mo10570g();

        /* JADX INFO: renamed from: h */
        void mo10571h();

        /* JADX INFO: renamed from: i */
        boolean mo10572i(C2079d c2079d);

        /* JADX INFO: renamed from: j */
        void mo10573j(double d10);

        void onFailure(Exception exc);
    }

    /* JADX INFO: renamed from: V7.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        private final EnumC9542c f9651a;

        /* JADX INFO: renamed from: V7.p$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends c {

            /* JADX INFO: renamed from: b */
            private final d f9652b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d reason) {
                super(EnumC9542c.NO_UPDATE_AVAILABLE, null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f9652b = reason;
            }
        }

        /* JADX INFO: renamed from: V7.p$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends c {

            /* JADX INFO: renamed from: b */
            private final Date f9653b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Date commitTime) {
                super(EnumC9542c.ROLL_BACK_TO_EMBEDDED, null);
                Intrinsics.checkNotNullParameter(commitTime, "commitTime");
                this.f9653b = commitTime;
            }

            /* JADX INFO: renamed from: a */
            public final Date m10574a() {
                return this.f9653b;
            }
        }

        /* JADX INFO: renamed from: V7.p$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private enum EnumC9542c {
            NO_UPDATE_AVAILABLE,
            UPDATE_AVAILABLE,
            ROLL_BACK_TO_EMBEDDED;


            /* JADX INFO: renamed from: e */
            private static final /* synthetic */ EnumEntries f9658e = AbstractC8800a.m37687a(m10575a());
        }

        /* JADX INFO: renamed from: V7.p$c$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class d extends c {

            /* JADX INFO: renamed from: b */
            private final JSONObject f9659b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(JSONObject manifest) {
                super(EnumC9542c.UPDATE_AVAILABLE, null);
                Intrinsics.checkNotNullParameter(manifest, "manifest");
                this.f9659b = manifest;
            }

            /* JADX INFO: renamed from: a */
            public final JSONObject m10576a() {
                return this.f9659b;
            }
        }

        public /* synthetic */ c(EnumC9542c enumC9542c, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC9542c);
        }

        private c(EnumC9542c enumC9542c) {
            this.f9651a = enumC9542c;
        }
    }

    /* JADX INFO: renamed from: V7.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        NO_UPDATE_AVAILABLE_ON_SERVER("noUpdateAvailableOnServer"),
        UPDATE_REJECTED_BY_SELECTION_POLICY("updateRejectedBySelectionPolicy"),
        UPDATE_PREVIOUSLY_FAILED("updatePreviouslyFailed"),
        ROLLBACK_REJECTED_BY_SELECTION_POLICY("rollbackRejectedBySelectionPolicy"),
        ROLLBACK_NO_EMBEDDED("rollbackNoEmbeddedConfiguration");


        /* JADX INFO: renamed from: n */
        private static final /* synthetic */ EnumEntries f9666n = AbstractC8800a.m37687a(m10577a());

        /* JADX INFO: renamed from: a */
        private final String f9667a;

        d(String str) {
            this.f9667a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m10578b() {
            return this.f9667a;
        }
    }

    /* JADX INFO: renamed from: V7.p$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum e {
        ERROR,
        NO_UPDATE_AVAILABLE,
        UPDATE_AVAILABLE;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f9672e = AbstractC8800a.m37687a(m10579a());
    }

    /* JADX INFO: renamed from: V7.p$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9673a;

        /* JADX INFO: renamed from: b */
        Object f9674b;

        /* JADX INFO: renamed from: c */
        Object f9675c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f9676d;

        /* JADX INFO: renamed from: f */
        int f9678f;

        f(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9676d = obj;
            this.f9678f |= Integer.MIN_VALUE;
            return C2713p.this.m10551k(this);
        }
    }

    /* JADX INFO: renamed from: V7.p$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f9679a;

        /* JADX INFO: renamed from: c */
        int f9681c;

        g(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9679a = obj;
            this.f9681c |= Integer.MIN_VALUE;
            return C2713p.this.m10553m(this);
        }
    }

    /* JADX INFO: renamed from: V7.p$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9682a;

        /* JADX INFO: renamed from: b */
        Object f9683b;

        /* JADX INFO: renamed from: c */
        Object f9684c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f9685d;

        /* JADX INFO: renamed from: f */
        int f9687f;

        h(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9685d = obj;
            this.f9687f |= Integer.MIN_VALUE;
            return C2713p.this.m10554n(this);
        }
    }

    /* JADX INFO: renamed from: V7.p$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f9688a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2718u f9689b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2713p f9690c;

        /* JADX INFO: renamed from: V7.p$i$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a implements InterfaceC2323c {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C2713p f9691a;

            a(C2713p c2713p) {
                this.f9691a = c2713p;
            }

            @Override // p226S9.InterfaceC2323c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo9105b(AbstractC2707j.a aVar, InterfaceC8486c interfaceC8486c) {
                this.f9691a.f9641h.mo10564a(aVar.m10528a(), aVar.m10530c(), aVar.m10529b(), aVar.m10531d());
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C2718u c2718u, C2713p c2713p, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f9689b = c2718u;
            this.f9690c = c2713p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new i(this.f9689b, this.f9690c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((i) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f9688a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2322b interfaceC2322bM10525m = this.f9689b.m10525m();
                a aVar = new a(this.f9690c);
                this.f9688a = 1;
                if (interfaceC2322bM10525m.mo9103a(aVar, this) == objE) {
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

    /* JADX INFO: renamed from: V7.p$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class j extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        boolean f9692a;

        /* JADX INFO: renamed from: b */
        Object f9693b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f9694c;

        /* JADX INFO: renamed from: e */
        int f9696e;

        j(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9694c = obj;
            this.f9696e |= Integer.MIN_VALUE;
            return C2713p.this.m10563s(this);
        }
    }

    public C2713p(Context context, C6360d configuration, C1823c databaseHolder, File directory, C2705h fileDownloader, C3237h selectionPolicy, C2766g logger, b callback, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f9634a = context;
        this.f9635b = configuration;
        this.f9636c = databaseHolder;
        this.f9637d = directory;
        this.f9638e = fileDownloader;
        this.f9639f = selectionPolicy;
        this.f9640g = logger;
        this.f9641h = callback;
        this.f9642i = scope;
        this.f9648o = new HandlerThread("expo-updates-timer");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0001, B:8:0x0008, B:11:0x0014, B:14:0x001e, B:22:0x003d, B:24:0x0041, B:26:0x0046, B:17:0x002d, B:19:0x0031, B:21:0x003a), top: B:31:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX INFO: renamed from: i */
    private final synchronized void m10550i(Exception exc) {
        Exception exc2;
        try {
            if (this.f9646m) {
                return;
            }
            this.f9646m = true;
            InterfaceC2518b interfaceC2518b = this.f9649p;
            this.f9650q = interfaceC2518b;
            if (!this.f9644k || interfaceC2518b == null) {
                b bVar = this.f9641h;
                if (exc == null) {
                    exc2 = new Exception("LoaderTask encountered an unexpected error and could not launch an update.");
                } else {
                    exc2 = exc;
                }
                bVar.onFailure(exc2);
            } else {
                Intrinsics.m34619d(interfaceC2518b);
                if (interfaceC2518b.mo9779d() == null) {
                    b bVar2 = this.f9641h;
                    if (exc == null) {
                        exc2 = new Exception("LoaderTask encountered an unexpected error and could not launch an update.");
                    } else {
                        exc2 = exc;
                    }
                    bVar2.onFailure(exc2);
                } else {
                    b bVar3 = this.f9641h;
                    InterfaceC2518b interfaceC2518b2 = this.f9650q;
                    Intrinsics.m34619d(interfaceC2518b2);
                    bVar3.mo10567d(interfaceC2518b2, this.f9647n);
                }
            }
            if (!this.f9645l) {
                m10560u();
            }
            if (exc != null) {
                this.f9640g.m10733f("Unexpected error encountered while loading this app", exc, EnumC2761b.Unknown);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        if (r4.m9784i(r5, r2) == r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012d, code lost:
    
        if (r5.m9784i(r15, r2) == r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013a, code lost:
    
        if (r11.m9784i(r0, r2) == r3) goto L55;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10551k(InterfaceC8486c interfaceC8486c) {
        f fVar;
        C2079d c2079dMo11138d;
        UpdatesDatabase updatesDatabase;
        C2517a c2517a;
        JSONObject jSONObjectM11160f;
        C2517a c2517a2;
        UpdatesDatabase updatesDatabase2;
        C2699b c2699b;
        Function1 function1;
        if (interfaceC8486c instanceof f) {
            fVar = (f) interfaceC8486c;
            int i10 = fVar.f9678f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9678f = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC8486c);
            }
        } else {
            fVar = new f(interfaceC8486c);
        }
        Object obj = fVar.f9676d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = fVar.f9678f;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                UpdatesDatabase updatesDatabaseM7088c = this.f9636c.m7088c();
                C2517a c2517a3 = new C2517a(this.f9634a, this.f9635b, this.f9637d, this.f9638e, this.f9639f, this.f9640g, this.f9642i, false, 128, null);
                this.f9649p = c2517a3;
                if (this.f9635b.m27154j()) {
                    C2848d c2848dM11129b = C2845a.f10201a.m11129b(this.f9634a, this.f9635b);
                    Intrinsics.m34619d(c2848dM11129b);
                    c2079dMo11138d = c2848dM11129b.mo11138d();
                    fVar.f9673a = updatesDatabaseM7088c;
                    fVar.f9674b = c2517a3;
                    fVar.f9675c = c2079dMo11138d;
                    fVar.f9678f = 1;
                    Object objM9783h = c2517a3.m9783h(updatesDatabaseM7088c, fVar);
                    if (objM9783h != objE) {
                        updatesDatabase = updatesDatabaseM7088c;
                        obj = objM9783h;
                        c2517a = c2517a3;
                        jSONObjectM11160f = C2855k.f10241a.m11160f(updatesDatabase, this.f9635b);
                        if (this.f9639f.m12558c(c2079dMo11138d, (C2079d) obj, jSONObjectM11160f)) {
                            c2699b = new C2699b(this.f9634a, this.f9635b, this.f9640g, updatesDatabase, this.f9637d, this.f9642i);
                            function1 = new Function1() { // from class: V7.o
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C2713p.m10552l((C2721x) obj2);
                                }
                            };
                            fVar.f9673a = updatesDatabase;
                            fVar.f9674b = c2517a;
                            fVar.f9675c = null;
                            fVar.f9678f = 2;
                            if (c2699b.m10526o(function1, fVar) != objE) {
                                c2517a2 = c2517a;
                                updatesDatabase2 = updatesDatabase;
                            }
                        } else {
                            fVar.f9673a = null;
                            fVar.f9674b = null;
                            fVar.f9675c = null;
                            fVar.f9678f = 4;
                        }
                    }
                } else {
                    fVar.f9678f = 5;
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    c2517a2 = (C2517a) fVar.f9674b;
                    updatesDatabase2 = (UpdatesDatabase) fVar.f9673a;
                    try {
                        AbstractC8209n.m35242b(obj);
                    } catch (Exception e10) {
                        e = e10;
                        this.f9640g.m10733f("Unexpected error copying embedded update", e, EnumC2761b.Unknown);
                    }
                } else {
                    if (i11 != 3) {
                        if (i11 == 4) {
                            AbstractC8209n.m35242b(obj);
                            return Unit.f30640a;
                        }
                        if (i11 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC8209n.m35242b(obj);
                        return Unit.f30640a;
                    }
                    AbstractC8209n.m35242b(obj);
                }
                return Unit.f30640a;
            }
            c2079dMo11138d = (C2079d) fVar.f9675c;
            c2517a = (C2517a) fVar.f9674b;
            UpdatesDatabase updatesDatabase3 = (UpdatesDatabase) fVar.f9673a;
            AbstractC8209n.m35242b(obj);
            updatesDatabase = updatesDatabase3;
            jSONObjectM11160f = C2855k.f10241a.m11160f(updatesDatabase, this.f9635b);
            if (this.f9639f.m12558c(c2079dMo11138d, (C2079d) obj, jSONObjectM11160f)) {
                try {
                    c2699b = new C2699b(this.f9634a, this.f9635b, this.f9640g, updatesDatabase, this.f9637d, this.f9642i);
                    function1 = new Function1() { // from class: V7.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C2713p.m10552l((C2721x) obj2);
                        }
                    };
                    fVar.f9673a = updatesDatabase;
                    fVar.f9674b = c2517a;
                    fVar.f9675c = null;
                    fVar.f9678f = 2;
                    if (c2699b.m10526o(function1, fVar) != objE) {
                        c2517a2 = c2517a;
                        updatesDatabase2 = updatesDatabase;
                    }
                } catch (Exception e11) {
                    e = e11;
                    c2517a2 = c2517a;
                    updatesDatabase2 = updatesDatabase;
                    this.f9640g.m10733f("Unexpected error copying embedded update", e, EnumC2761b.Unknown);
                }
            } else {
                fVar.f9673a = null;
                fVar.f9674b = null;
                fVar.f9675c = null;
                fVar.f9678f = 4;
            }
            return objE;
            fVar.f9673a = null;
            fVar.f9674b = null;
            fVar.f9675c = null;
            fVar.f9678f = 3;
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final AbstractC2707j.e m10552l(C2721x c2721x) {
        Intrinsics.checkNotNullParameter(c2721x, "<unused var>");
        return new AbstractC2707j.e(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m10553m(InterfaceC8486c interfaceC8486c) {
        g gVar;
        if (interfaceC8486c instanceof g) {
            gVar = (g) interfaceC8486c;
            int i10 = gVar.f9681c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f9681c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC8486c);
            }
        } else {
            gVar = new g(interfaceC8486c);
        }
        Object obj = gVar.f9679a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = gVar.f9681c;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                gVar.f9681c = 1;
                if (m10554n(gVar) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            synchronized (this) {
                this.f9644k = true;
                Unit unit = Unit.f30640a;
            }
            m10550i(null);
            this.f9643j = false;
            m10558r();
            this.f9641h.mo10570g();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            m10550i(e11);
            this.f9643j = false;
            m10558r();
            this.f9641h.mo10570g();
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:128:0x01ef A[Catch: all -> 0x0171, TryCatch #5 {all -> 0x0171, blocks: (B:71:0x0158, B:78:0x0166, B:80:0x0169, B:85:0x0176, B:88:0x0183, B:89:0x0184, B:90:0x0185, B:91:0x0195, B:65:0x0118, B:67:0x0147, B:126:0x01e9, B:128:0x01ef, B:132:0x020a, B:131:0x01fa), top: B:138:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01fa A[Catch: all -> 0x0171, TryCatch #5 {all -> 0x0171, blocks: (B:71:0x0158, B:78:0x0166, B:80:0x0169, B:85:0x0176, B:88:0x0183, B:89:0x0184, B:90:0x0185, B:91:0x0195, B:65:0x0118, B:67:0x0147, B:126:0x01e9, B:128:0x01ef, B:132:0x020a, B:131:0x01fa), top: B:138:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:72:0x0159, B:74:0x015d, B:77:0x0164), top: B:135:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0169 A[Catch: all -> 0x0171, Exception -> 0x0174, TryCatch #2 {Exception -> 0x0174, blocks: (B:71:0x0158, B:78:0x0166, B:80:0x0169, B:85:0x0176, B:88:0x0183, B:89:0x0184, B:67:0x0147), top: B:137:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0176 A[Catch: all -> 0x0171, Exception -> 0x0174, TRY_LEAVE, TryCatch #2 {Exception -> 0x0174, blocks: (B:71:0x0158, B:78:0x0166, B:80:0x0169, B:85:0x0176, B:88:0x0183, B:89:0x0184, B:67:0x0147), top: B:137:0x0147 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [V7.p$b] */
    /* JADX WARN: Type inference failed for: r0v46, types: [V7.p$b] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v27, types: [Q7.d, java.lang.Exception, java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [P9.B0] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: n */
    public final Object m10554n(InterfaceC8486c interfaceC8486c) throws Throwable {
        h hVar;
        C2079d c2079d;
        ?? r10;
        String message;
        UpdatesDatabase updatesDatabase;
        InterfaceC1931B0 interfaceC1931B0M7755d;
        UpdatesDatabase updatesDatabase2;
        InterfaceC1931B0 interfaceC1931B0;
        InterfaceC1931B0 interfaceC1931B1;
        Object obj;
        AbstractC2707j.d dVar;
        C2718u.a aVar;
        Context context;
        C6360d c6360d;
        C2766g c2766g;
        C3237h c3237h;
        File file;
        C2079d c2079dMo9779d;
        UpdatesDatabase updatesDatabase3;
        InterfaceC1931B0 interfaceC1931B2;
        C2079d c2079dM10583c;
        C2517a c2517a;
        C2079d c2079d2;
        C2517a c2517a2;
        ?? r14;
        int i10;
        int i11;
        if (!(interfaceC8486c instanceof h) || (i11 = (i10 = (hVar = (h) interfaceC8486c).f9687f) & Integer.MIN_VALUE) == 0) {
            hVar = new h(interfaceC8486c);
        } else {
            hVar.f9687f = i10 - Integer.MIN_VALUE;
        }
        h hVar2 = hVar;
        Object objM10526o = hVar2.f9685d;
        Object objE = AbstractC8638b.m37196e();
        int i12 = hVar2.f9687f;
        ?? r15 = 2;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (i12 == 0) {
                                                        AbstractC8209n.m35242b(objM10526o);
                                                        UpdatesDatabase updatesDatabaseM7088c = this.f9636c.m7088c();
                                                        this.f9641h.mo10571h();
                                                        Context context2 = this.f9634a;
                                                        C6360d c6360d2 = this.f9635b;
                                                        C2766g c2766g2 = this.f9640g;
                                                        C2705h c2705h = this.f9638e;
                                                        File file2 = this.f9637d;
                                                        InterfaceC2518b interfaceC2518b = this.f9649p;
                                                        C2718u c2718u = new C2718u(context2, c6360d2, c2766g2, updatesDatabaseM7088c, c2705h, file2, interfaceC2518b != null ? interfaceC2518b.mo9779d() : null, this.f9642i);
                                                        updatesDatabase = updatesDatabaseM7088c;
                                                        c2718u.m10527u(new Function1() { // from class: V7.m
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj2) {
                                                                return C2713p.m10555o(this.f9630a, ((Double) obj2).doubleValue());
                                                            }
                                                        });
                                                        interfaceC1931B0M7755d = AbstractC2007k.m7755d(this.f9642i, null, null, new i(c2718u, this, null), 3, null);
                                                        Function1 function1 = new Function1() { // from class: V7.n
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj2) {
                                                                return C2713p.m10556p(this.f9631a, (C2721x) obj2);
                                                            }
                                                        };
                                                        hVar2.f9682a = updatesDatabase;
                                                        hVar2.f9683b = interfaceC1931B0M7755d;
                                                        hVar2.f9687f = 1;
                                                        objM10526o = c2718u.m10526o(function1, hVar2);
                                                        if (objM10526o != objE) {
                                                        }
                                                        return objE;
                                                    }
                                                    if (i12 != 1) {
                                                        if (i12 != 2) {
                                                            if (i12 != 3) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            c2517a2 = (C2517a) hVar2.f9684c;
                                                            c2079d2 = (C2079d) hVar2.f9683b;
                                                            interfaceC1931B2 = (InterfaceC1931B0) hVar2.f9682a;
                                                            try {
                                                                AbstractC8209n.m35242b(objM10526o);
                                                                r14 = 0;
                                                                synchronized (this) {
                                                                    try {
                                                                        if (!this.f9646m) {
                                                                            this.f9649p = c2517a2;
                                                                            this.f9647n = true;
                                                                        }
                                                                        Unit unit = Unit.f30640a;
                                                                    } catch (Throwable th) {
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (c2079d2 == null) {
                                                                    this.f9641h.mo10565b(e.NO_UPDATE_AVAILABLE, r14, r14);
                                                                } else {
                                                                    this.f9641h.mo10565b(e.UPDATE_AVAILABLE, c2079d2, r14);
                                                                }
                                                                InterfaceC1931B0.a.m7488b(interfaceC1931B2, r14, 1, r14);
                                                                return Unit.f30640a;
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                                c2079d = null;
                                                                this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                                this.f9640g.m10733f("Loaded new update but it failed to launch", e, EnumC2761b.UpdateFailedToLoad);
                                                                throw e;
                                                            }
                                                        }
                                                        interfaceC1931B2 = (InterfaceC1931B0) hVar2.f9683b;
                                                        updatesDatabase3 = (UpdatesDatabase) hVar2.f9682a;
                                                        AbstractC8209n.m35242b(objM10526o);
                                                        c2079d = null;
                                                        try {
                                                            c2079dM10583c = ((C2714q) objM10526o).m10583c();
                                                            c2517a = new C2517a(this.f9634a, this.f9635b, this.f9637d, this.f9638e, this.f9639f, this.f9640g, this.f9642i, false, 128, null);
                                                            try {
                                                                hVar2.f9682a = interfaceC1931B2;
                                                                hVar2.f9683b = c2079dM10583c;
                                                                hVar2.f9684c = c2517a;
                                                                hVar2.f9687f = 3;
                                                                if (c2517a.m9784i(updatesDatabase3, hVar2) != objE) {
                                                                    c2079d2 = c2079dM10583c;
                                                                    c2517a2 = c2517a;
                                                                    r14 = c2079d;
                                                                    synchronized (this) {
                                                                        if (!this.f9646m) {
                                                                            this.f9649p = c2517a2;
                                                                            this.f9647n = true;
                                                                        }
                                                                        Unit unit2 = Unit.f30640a;
                                                                        if (c2079d2 == null) {
                                                                            this.f9641h.mo10565b(e.NO_UPDATE_AVAILABLE, r14, r14);
                                                                        } else {
                                                                            this.f9641h.mo10565b(e.UPDATE_AVAILABLE, c2079d2, r14);
                                                                        }
                                                                        InterfaceC1931B0.a.m7488b(interfaceC1931B2, r14, 1, r14);
                                                                        return Unit.f30640a;
                                                                    }
                                                                }
                                                                return objE;
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                c2079d = c2079d;
                                                                this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                                this.f9640g.m10733f("Loaded new update but it failed to launch", e, EnumC2761b.UpdateFailedToLoad);
                                                                throw e;
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            message = e.getMessage();
                                                            if (message != null || !StringsKt.m34864Q(message, "Loaded new update but it failed to launch", false, 2, c2079d)) {
                                                                this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                                this.f9640g.m10733f("Failed to download remote update", e, EnumC2761b.UpdateFailedToLoad);
                                                            }
                                                            throw e;
                                                        }
                                                    }
                                                    interfaceC1931B0M7755d = (InterfaceC1931B0) hVar2.f9683b;
                                                    updatesDatabase = (UpdatesDatabase) hVar2.f9682a;
                                                    AbstractC8209n.m35242b(objM10526o);
                                                    objM10526o = aVar.m10592e(context, c6360d, c2766g, updatesDatabase2, c3237h, file, c2079dMo9779d, dVar, hVar2);
                                                    if (objM10526o != objE) {
                                                        updatesDatabase3 = updatesDatabase2;
                                                        interfaceC1931B2 = interfaceC1931B1;
                                                        c2079dM10583c = ((C2714q) objM10526o).m10583c();
                                                        c2517a = new C2517a(this.f9634a, this.f9635b, this.f9637d, this.f9638e, this.f9639f, this.f9640g, this.f9642i, false, 128, null);
                                                        hVar2.f9682a = interfaceC1931B2;
                                                        hVar2.f9683b = c2079dM10583c;
                                                        hVar2.f9684c = c2517a;
                                                        hVar2.f9687f = 3;
                                                        if (c2517a.m9784i(updatesDatabase3, hVar2) != objE) {
                                                            c2079d2 = c2079dM10583c;
                                                            c2517a2 = c2517a;
                                                            r14 = c2079d;
                                                            synchronized (this) {
                                                                if (!this.f9646m) {
                                                                    this.f9649p = c2517a2;
                                                                    this.f9647n = true;
                                                                }
                                                                Unit unit3 = Unit.f30640a;
                                                                if (c2079d2 == null) {
                                                                    this.f9641h.mo10565b(e.NO_UPDATE_AVAILABLE, r14, r14);
                                                                } else {
                                                                    this.f9641h.mo10565b(e.UPDATE_AVAILABLE, c2079d2, r14);
                                                                }
                                                                InterfaceC1931B0.a.m7488b(interfaceC1931B2, r14, 1, r14);
                                                                return Unit.f30640a;
                                                            }
                                                        }
                                                    }
                                                    return objE;
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    message = e.getMessage();
                                                    if (message != null) {
                                                        this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                        this.f9640g.m10733f("Failed to download remote update", e, EnumC2761b.UpdateFailedToLoad);
                                                    } else {
                                                        this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                        this.f9640g.m10733f("Failed to download remote update", e, EnumC2761b.UpdateFailedToLoad);
                                                    }
                                                    throw e;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r10 = interfaceC1931B1;
                                                    r15 = obj;
                                                    InterfaceC1931B0.a.m7488b(r10, r15, 1, r15);
                                                    throw th;
                                                }
                                                InterfaceC2518b interfaceC2518b2 = this.f9649p;
                                                if (interfaceC2518b2 != null) {
                                                    try {
                                                        c2079dMo9779d = interfaceC2518b2.mo9779d();
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        c2079d = null;
                                                        message = e.getMessage();
                                                        if (message != null) {
                                                            this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                            this.f9640g.m10733f("Failed to download remote update", e, EnumC2761b.UpdateFailedToLoad);
                                                        } else {
                                                            this.f9641h.mo10565b(e.ERROR, c2079d, e);
                                                            this.f9640g.m10733f("Failed to download remote update", e, EnumC2761b.UpdateFailedToLoad);
                                                        }
                                                        throw e;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        r10 = interfaceC1931B0;
                                                        r15 = 0;
                                                        InterfaceC1931B0.a.m7488b(r10, r15, 1, r15);
                                                        throw th;
                                                    }
                                                } else {
                                                    c2079dMo9779d = null;
                                                }
                                                hVar2.f9682a = updatesDatabase2;
                                                hVar2.f9683b = interfaceC1931B0;
                                                hVar2.f9687f = 2;
                                                interfaceC1931B1 = interfaceC1931B0;
                                                obj = null;
                                                c2079d = null;
                                                c2079d = null;
                                            } catch (Exception e15) {
                                                e = e15;
                                                interfaceC1931B1 = interfaceC1931B0;
                                                c2079d = null;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                interfaceC1931B1 = interfaceC1931B0;
                                                obj = null;
                                            }
                                            file = this.f9637d;
                                        } catch (Exception e16) {
                                            e = e16;
                                            interfaceC1931B1 = interfaceC1931B0;
                                            c2079d = null;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            interfaceC1931B1 = interfaceC1931B0;
                                            obj = null;
                                        }
                                        c3237h = this.f9639f;
                                    } catch (Exception e17) {
                                        e = e17;
                                        interfaceC1931B1 = interfaceC1931B0;
                                        c2079d = null;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        interfaceC1931B1 = interfaceC1931B0;
                                        obj = null;
                                    }
                                    c2766g = this.f9640g;
                                } catch (Exception e18) {
                                    e = e18;
                                    interfaceC1931B1 = interfaceC1931B0;
                                    c2079d = null;
                                } catch (Throwable th7) {
                                    th = th7;
                                    interfaceC1931B1 = interfaceC1931B0;
                                    obj = null;
                                }
                                c6360d = this.f9635b;
                            } catch (Exception e19) {
                                e = e19;
                                interfaceC1931B1 = interfaceC1931B0;
                                c2079d = null;
                            } catch (Throwable th8) {
                                th = th8;
                                interfaceC1931B1 = interfaceC1931B0;
                                obj = null;
                            }
                            context = this.f9634a;
                        } catch (Exception e20) {
                            e = e20;
                            interfaceC1931B1 = interfaceC1931B0;
                            c2079d = null;
                        } catch (Throwable th9) {
                            th = th9;
                            interfaceC1931B1 = interfaceC1931B0;
                            obj = null;
                        }
                        dVar = (AbstractC2707j.d) objM10526o;
                        aVar = C2718u.f9703w;
                    } catch (Exception e21) {
                        e = e21;
                        interfaceC1931B1 = interfaceC1931B0;
                        c2079d = null;
                    } catch (Throwable th10) {
                        th = th10;
                        interfaceC1931B1 = interfaceC1931B0;
                        obj = null;
                    }
                    updatesDatabase2 = updatesDatabase;
                    interfaceC1931B0 = interfaceC1931B0M7755d;
                } catch (Throwable th11) {
                    th = th11;
                    r10 = i11;
                }
            } catch (Exception e22) {
                e = e22;
                c2079d = null;
            }
        } catch (Throwable th12) {
            th = th12;
            r15 = 0;
            r10 = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m10555o(C2713p c2713p, double d10) {
        c2713p.f9641h.mo10573j(d10);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final AbstractC2707j.e m10556p(C2713p c2713p, C2721x updateResponse) {
        Intrinsics.checkNotNullParameter(updateResponse, "updateResponse");
        AbstractC2722y.a aVarM10598a = updateResponse.m10598a();
        AbstractC2720w abstractC2720wM10601a = aVarM10598a != null ? aVarM10598a.m10601a() : null;
        if (abstractC2720wM10601a != null) {
            if (abstractC2720wM10601a instanceof AbstractC2720w.c) {
                c2713p.f9647n = true;
                c2713p.f9641h.mo10569f(new c.b(((AbstractC2720w.c) abstractC2720wM10601a).m10597b()));
                return new AbstractC2707j.e(false);
            }
            if (!(abstractC2720wM10601a instanceof AbstractC2720w.b)) {
                throw new C8206k();
            }
            c2713p.f9647n = true;
            c2713p.f9641h.mo10569f(new c.a(d.NO_UPDATE_AVAILABLE_ON_SERVER));
            return new AbstractC2707j.e(false);
        }
        AbstractC2722y.b bVarM10599b = updateResponse.m10599b();
        InterfaceC2861q interfaceC2861qM10602a = bVarM10599b != null ? bVarM10599b.m10602a() : null;
        if (interfaceC2861qM10602a == null) {
            c2713p.f9647n = true;
            c2713p.f9641h.mo10569f(new c.a(d.NO_UPDATE_AVAILABLE_ON_SERVER));
            return new AbstractC2707j.e(false);
        }
        C3237h c3237h = c2713p.f9639f;
        C2079d c2079dMo11138d = interfaceC2861qM10602a.mo11138d();
        InterfaceC2518b interfaceC2518b = c2713p.f9649p;
        C2079d c2079dMo9779d = interfaceC2518b != null ? interfaceC2518b.mo9779d() : null;
        C2858n c2858nM10600c = updateResponse.m10600c();
        if (!c3237h.m12558c(c2079dMo11138d, c2079dMo9779d, c2858nM10600c != null ? c2858nM10600c.m11168d() : null)) {
            c2713p.f9647n = true;
            c2713p.f9641h.mo10569f(new c.a(d.UPDATE_REJECTED_BY_SELECTION_POLICY));
            return new AbstractC2707j.e(false);
        }
        c2713p.f9647n = false;
        c2713p.f9641h.mo10568e(interfaceC2861qM10602a);
        c2713p.f9641h.mo10569f(new c.d(interfaceC2861qM10602a.mo11135a().m40366f()));
        c2713p.f9641h.mo10566c();
        return new AbstractC2707j.e(true);
    }

    /* JADX INFO: renamed from: q */
    private final synchronized void m10557q() {
        if (this.f9644k && this.f9645l) {
            m10550i(null);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m10558r() {
        synchronized (this) {
            try {
                InterfaceC2518b interfaceC2518b = this.f9650q;
                C2079d c2079dMo9779d = interfaceC2518b != null ? interfaceC2518b.mo9779d() : null;
                if (c2079dMo9779d != null) {
                    C1824d.m7090a(this.f9635b, this.f9636c.m7088c(), this.f9637d, c2079dMo9779d, this.f9639f);
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m10559t(C2713p c2713p) {
        c2713p.m10561v();
    }

    /* JADX INFO: renamed from: u */
    private final synchronized void m10560u() {
        this.f9645l = true;
        this.f9648o.quitSafely();
    }

    /* JADX INFO: renamed from: v */
    private final synchronized void m10561v() {
        try {
            if (!this.f9645l) {
                this.f9645l = true;
                m10557q();
            }
            m10560u();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10562j() {
        return this.f9643j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m10563s(InterfaceC8486c interfaceC8486c) {
        j jVar;
        Exception exc;
        boolean zM27272l;
        if (interfaceC8486c instanceof j) {
            jVar = (j) interfaceC8486c;
            int i10 = jVar.f9696e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f9696e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC8486c);
            }
        } else {
            jVar = new j(interfaceC8486c);
        }
        Object obj = jVar.f9694c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = jVar.f9696e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                this.f9643j = true;
                zM27272l = C6374g.f24218a.m27272l(this.f9635b, this.f9640g, this.f9634a);
                int iM27156l = this.f9635b.m27156l();
                if (iM27156l <= 0 || !zM27272l) {
                    this.f9645l = true;
                } else {
                    this.f9648o.start();
                    AbstractC7993b.m34579a(new Handler(this.f9648o.getLooper()).postDelayed(new Runnable() { // from class: V7.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2713p.m10559t(this.f9629a);
                        }
                    }, iM27156l));
                }
                jVar.f9692a = zM27272l;
                jVar.f9696e = 1;
                if (m10551k(jVar) == objE) {
                }
                return objE;
            }
            if (i11 == 1) {
                zM27272l = jVar.f9692a;
                AbstractC8209n.m35242b(obj);
            } else if (i11 == 2 || i11 == 3) {
                boolean z10 = jVar.f9692a;
                AbstractC8209n.m35242b(obj);
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                exc = (Exception) jVar.f9693b;
                AbstractC8209n.m35242b(obj);
                e = exc;
                this.f9640g.m10733f("Failed to launch embedded or launchable update", e, EnumC2761b.UpdateFailedToLoad);
            }
            return Unit.f30640a;
            InterfaceC2518b interfaceC2518b = this.f9649p;
            Intrinsics.m34619d(interfaceC2518b);
            if (interfaceC2518b.mo9779d() != null) {
                b bVar = this.f9641h;
                InterfaceC2518b interfaceC2518b2 = this.f9649p;
                Intrinsics.m34619d(interfaceC2518b2);
                C2079d c2079dMo9779d = interfaceC2518b2.mo9779d();
                Intrinsics.m34619d(c2079dMo9779d);
                if (!bVar.mo10572i(c2079dMo9779d)) {
                    m10560u();
                    this.f9649p = null;
                    jVar.f9692a = zM27272l;
                    jVar.f9696e = 2;
                    if (m10553m(jVar) == objE) {
                        return objE;
                    }
                    return Unit.f30640a;
                }
            }
            synchronized (this) {
                this.f9644k = true;
                m10557q();
                Unit unit = Unit.f30640a;
            }
            if (zM27272l) {
                jVar.f9692a = zM27272l;
                jVar.f9696e = 3;
                if (m10553m(jVar) == objE) {
                    return objE;
                }
            } else {
                this.f9643j = false;
                m10558r();
                this.f9641h.mo10570g();
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            e = e11;
            if (i11 != 0) {
                jVar.f9693b = e;
                jVar.f9696e = 4;
                if (m10553m(jVar) != objE) {
                    exc = e;
                }
                return objE;
            }
            m10550i(e);
            this.f9643j = false;
            this.f9641h.mo10570g();
        }
        return Unit.f30640a;
    }
}
