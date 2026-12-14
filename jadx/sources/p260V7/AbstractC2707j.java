package p260V7;

import android.content.Context;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p188P7.AbstractC1919a;
import p188P7.AbstractC1923e;
import p190P9.InterfaceC1956O;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p212R7.EnumC2168b;
import p226S9.AbstractC2324d;
import p226S9.AbstractC2339s;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2333m;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p284X7.C2855k;
import p284X7.C2858n;
import p284X7.InterfaceC2861q;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: V7.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2707j {

    /* JADX INFO: renamed from: r */
    public static final c f9571r = new c(null);

    /* JADX INFO: renamed from: s */
    private static final String f9572s = AbstractC2707j.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final Context f9573a;

    /* JADX INFO: renamed from: b */
    private final C6360d f9574b;

    /* JADX INFO: renamed from: c */
    private final C2766g f9575c;

    /* JADX INFO: renamed from: d */
    private final UpdatesDatabase f9576d;

    /* JADX INFO: renamed from: e */
    private final File f9577e;

    /* JADX INFO: renamed from: f */
    private final C2708k f9578f;

    /* JADX INFO: renamed from: g */
    private InterfaceC1956O f9579g;

    /* JADX INFO: renamed from: h */
    private C2721x f9580h;

    /* JADX INFO: renamed from: i */
    private C2079d f9581i;

    /* JADX INFO: renamed from: j */
    private int f9582j;

    /* JADX INFO: renamed from: k */
    private List f9583k;

    /* JADX INFO: renamed from: l */
    private List f9584l;

    /* JADX INFO: renamed from: m */
    private List f9585m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC2333m f9586n;

    /* JADX INFO: renamed from: o */
    private Map f9587o;

    /* JADX INFO: renamed from: p */
    private Function1 f9588p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC2322b f9589q;

    /* JADX INFO: renamed from: V7.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C2076a f9590a;

        /* JADX INFO: renamed from: b */
        private final int f9591b;

        /* JADX INFO: renamed from: c */
        private final int f9592c;

        /* JADX INFO: renamed from: d */
        private final int f9593d;

        public a(C2076a asset, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            this.f9590a = asset;
            this.f9591b = i10;
            this.f9592c = i11;
            this.f9593d = i12;
        }

        /* JADX INFO: renamed from: a */
        public final C2076a m10528a() {
            return this.f9590a;
        }

        /* JADX INFO: renamed from: b */
        public final int m10529b() {
            return this.f9592c;
        }

        /* JADX INFO: renamed from: c */
        public final int m10530c() {
            return this.f9591b;
        }

        /* JADX INFO: renamed from: d */
        public final int m10531d() {
            return this.f9593d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f9590a, aVar.f9590a) && this.f9591b == aVar.f9591b && this.f9592c == aVar.f9592c && this.f9593d == aVar.f9593d;
        }

        public int hashCode() {
            return (((((this.f9590a.hashCode() * 31) + Integer.hashCode(this.f9591b)) * 31) + Integer.hashCode(this.f9592c)) * 31) + Integer.hashCode(this.f9593d);
        }

        public String toString() {
            return "AssetLoadProgress(asset=" + this.f9590a + ", successfulAssetCount=" + this.f9591b + ", failedAssetCount=" + this.f9592c + ", totalAssetCount=" + this.f9593d + ")";
        }
    }

    /* JADX INFO: renamed from: V7.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        FINISHED,
        ALREADY_EXISTS,
        ERRORED;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f9598e = AbstractC8800a.m37687a(m10532a());
    }

    /* JADX INFO: renamed from: V7.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: V7.j$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final C2079d f9599a;

        /* JADX INFO: renamed from: b */
        private final AbstractC2720w f9600b;

        public d(C2079d c2079d, AbstractC2720w abstractC2720w) {
            this.f9599a = c2079d;
            this.f9600b = abstractC2720w;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC2720w m10533a() {
            return this.f9600b;
        }

        /* JADX INFO: renamed from: b */
        public final C2079d m10534b() {
            return this.f9599a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m34617b(this.f9599a, dVar.f9599a) && Intrinsics.m34617b(this.f9600b, dVar.f9600b);
        }

        public int hashCode() {
            C2079d c2079d = this.f9599a;
            int iHashCode = (c2079d == null ? 0 : c2079d.hashCode()) * 31;
            AbstractC2720w abstractC2720w = this.f9600b;
            return iHashCode + (abstractC2720w != null ? abstractC2720w.hashCode() : 0);
        }

        public String toString() {
            return "LoaderResult(updateEntity=" + this.f9599a + ", updateDirective=" + this.f9600b + ")";
        }
    }

    /* JADX INFO: renamed from: V7.j$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e {

        /* JADX INFO: renamed from: a */
        private final boolean f9601a;

        public e(boolean z10) {
            this.f9601a = z10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m10535a() {
            return this.f9601a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f9601a == ((e) obj).f9601a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f9601a);
        }

        public String toString() {
            return "OnUpdateResponseLoadedResult(shouldDownloadManifestIfPresentInResponse=" + this.f9601a + ")";
        }
    }

    /* JADX INFO: renamed from: V7.j$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9602a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.ALREADY_EXISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.ERRORED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9602a = iArr;
        }
    }

    /* JADX INFO: renamed from: V7.j$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9603a;

        /* JADX INFO: renamed from: b */
        Object f9604b;

        /* JADX INFO: renamed from: c */
        Object f9605c;

        /* JADX INFO: renamed from: d */
        Object f9606d;

        /* JADX INFO: renamed from: e */
        boolean f9607e;

        /* JADX INFO: renamed from: f */
        /* synthetic */ Object f9608f;

        /* JADX INFO: renamed from: n */
        int f9610n;

        g(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9608f = obj;
            this.f9610n |= Integer.MIN_VALUE;
            return AbstractC2707j.this.m10517j(null, false, this);
        }
    }

    /* JADX INFO: renamed from: V7.j$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h extends AbstractC8004m implements Function1 {

        /* JADX INFO: renamed from: a */
        int f9611a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f9612b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC2707j f9613c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z10, AbstractC2707j abstractC2707j, InterfaceC8486c interfaceC8486c) {
            super(1, interfaceC8486c);
            this.f9612b = z10;
            this.f9613c = abstractC2707j;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC8486c interfaceC8486c) {
            return ((h) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
            return new h(this.f9612b, this.f9613c, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            byte[] bArrM27271k;
            AbstractC8638b.m37196e();
            if (this.f9611a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            if (this.f9612b) {
                AbstractC1923e abstractC1923eMo27201Q = this.f9613c.f9576d.mo27201Q();
                C2079d c2079d = this.f9613c.f9581i;
                Intrinsics.m34619d(c2079d);
                abstractC1923eMo27201Q.mo7459g(c2079d);
            }
            for (C2076a c2076a : this.f9613c.f9584l) {
                AbstractC1919a abstractC1919aMo27199O = this.f9613c.f9576d.mo27199O();
                C2079d c2079d2 = this.f9613c.f9581i;
                Intrinsics.m34619d(c2079d2);
                if (!abstractC1919aMo27199O.mo7416a(c2079d2, c2076a, c2076a.m8026t())) {
                    try {
                        bArrM27271k = C6374g.f24218a.m27271k(new File(this.f9613c.f9577e, c2076a.m8019m()));
                    } catch (Exception unused) {
                        bArrM27271k = null;
                    }
                    c2076a.m8027u(new Date());
                    c2076a.m8031y(bArrM27271k);
                    this.f9613c.f9585m.add(c2076a);
                }
            }
            AbstractC1919a abstractC1919aMo27199O2 = this.f9613c.f9576d.mo27199O();
            List list = this.f9613c.f9585m;
            C2079d c2079d3 = this.f9613c.f9581i;
            Intrinsics.m34619d(c2079d3);
            abstractC1919aMo27199O2.mo7420e(list, c2079d3);
            AbstractC1923e abstractC1923eMo27201Q2 = this.f9613c.f9576d.mo27201Q();
            C2079d c2079d4 = this.f9613c.f9581i;
            Intrinsics.m34619d(c2079d4);
            abstractC1923eMo27201Q2.m7471s(c2079d4);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: V7.j$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f9614a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8009E f9616c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC2861q f9617d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC2861q f9618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C8009E c8009e, InterfaceC2861q interfaceC2861q, InterfaceC2861q interfaceC2861q2, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f9616c = c8009e;
            this.f9617d = interfaceC2861q;
            this.f9618e = interfaceC2861q2;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return AbstractC2707j.this.new i(this.f9616c, this.f9617d, this.f9618e, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((i) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            i iVar;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f9614a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC2707j abstractC2707j = AbstractC2707j.this;
                C2076a c2076a = (C2076a) this.f9616c.f30725a;
                File file = abstractC2707j.f9577e;
                C6360d c6360d = AbstractC2707j.this.f9574b;
                C2079d c2079dMo11138d = this.f9617d.mo11138d();
                InterfaceC2861q interfaceC2861q = this.f9618e;
                C2079d c2079dMo11138d2 = interfaceC2861q != null ? interfaceC2861q.mo11138d() : null;
                this.f9614a = 1;
                iVar = this;
                obj = abstractC2707j.mo10455p(c2076a, file, c6360d, c2079dMo11138d, c2079dMo11138d2, iVar);
                if (obj != objE) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            iVar = this;
            C2705h.a aVar = (C2705h.a) obj;
            AbstractC2707j abstractC2707j2 = AbstractC2707j.this;
            C2076a c2076aM10497a = aVar.m10497a();
            b bVar = aVar.m10498b() ? b.FINISHED : b.ALREADY_EXISTS;
            iVar.f9614a = 2;
            Object objM10519n = abstractC2707j2.m10519n(c2076aM10497a, bVar, iVar);
            return objM10519n == objE ? objE : objM10519n;
        }
    }

    /* JADX INFO: renamed from: V7.j$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class j extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9619a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f9620b;

        /* JADX INFO: renamed from: d */
        int f9622d;

        j(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9620b = obj;
            this.f9622d |= Integer.MIN_VALUE;
            return AbstractC2707j.this.m10519n(null, null, this);
        }
    }

    /* JADX INFO: renamed from: V7.j$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class k extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9623a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f9624b;

        /* JADX INFO: renamed from: d */
        int f9626d;

        k(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9624b = obj;
            this.f9626d |= Integer.MIN_VALUE;
            return AbstractC2707j.this.m10526o(null, this);
        }
    }

    protected AbstractC2707j(Context context, C6360d configuration, C2766g logger, UpdatesDatabase database, File updatesDirectory, C2708k loaderFiles, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(loaderFiles, "loaderFiles");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f9573a = context;
        this.f9574b = configuration;
        this.f9575c = logger;
        this.f9576d = database;
        this.f9577e = updatesDirectory;
        this.f9578f = loaderFiles;
        this.f9579g = scope;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.f9583k = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        this.f9584l = listSynchronizedList2;
        List listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList3, "synchronizedList(...)");
        this.f9585m = listSynchronizedList3;
        InterfaceC2333m interfaceC2333mM9178b = AbstractC2339s.m9178b(0, 0, null, 7, null);
        this.f9586n = interfaceC2333mM9178b;
        this.f9587o = new ConcurrentHashMap();
        this.f9589q = AbstractC2324d.m9106a(interfaceC2333mM9178b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x011c -> B:38:0x011f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: j */
    public final java.lang.Object m10517j(p284X7.InterfaceC2861q r22, boolean r23, p497o8.InterfaceC8486c r24) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p260V7.AbstractC2707j.m10517j(X7.q, boolean, o8.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: k */
    private final d m10518k() {
        C2721x c2721x = this.f9580h;
        Intrinsics.m34619d(c2721x);
        C2858n c2858nM10600c = c2721x.m10600c();
        if (c2858nM10600c != null) {
            C2855k.f10241a.m11161h(c2858nM10600c, this.f9576d, this.f9574b);
        }
        C2721x c2721x2 = this.f9580h;
        Intrinsics.m34619d(c2721x2);
        AbstractC2722y.a aVarM10598a = c2721x2.m10598a();
        d dVar = new d(this.f9581i, aVarM10598a != null ? aVarM10598a.m10601a() : null);
        m10522t();
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m10519n(C2076a c2076a, b bVar, InterfaceC8486c interfaceC8486c) {
        j jVar;
        if (interfaceC8486c instanceof j) {
            jVar = (j) interfaceC8486c;
            int i10 = jVar.f9622d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f9622d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC8486c);
            }
        } else {
            jVar = new j(interfaceC8486c);
        }
        Object obj = jVar.f9620b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = jVar.f9622d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar2 = (b) jVar.f9619a;
            AbstractC8209n.m35242b(obj);
            return bVar2;
        }
        AbstractC8209n.m35242b(obj);
        int i12 = f.f9602a[bVar.ordinal()];
        if (i12 == 1) {
            this.f9585m.add(c2076a);
        } else if (i12 == 2) {
            this.f9584l.add(c2076a);
        } else {
            if (i12 != 3) {
                throw new C8206k();
            }
            this.f9583k.add(c2076a);
        }
        if (bVar == b.FINISHED || bVar == b.ALREADY_EXISTS) {
            this.f9587o.put(c2076a, AbstractC7993b.m34580b(1.0d));
            m10520r();
        }
        InterfaceC2333m interfaceC2333m = this.f9586n;
        a aVar = new a(c2076a, this.f9585m.size() + this.f9584l.size(), this.f9583k.size(), this.f9582j);
        jVar.f9619a = bVar;
        jVar.f9622d = 1;
        return interfaceC2333m.mo9105b(aVar, jVar) == objE ? objE : bVar;
    }

    /* JADX INFO: renamed from: r */
    private final void m10520r() {
        if (this.f9582j > 0) {
            double dL0 = CollectionsKt.m34254L0(this.f9587o.values()) / ((double) this.f9582j);
            Function1 function1 = this.f9588p;
            if (function1 != null) {
                function1.invoke(Double.valueOf(dL0));
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private final Object m10521s(InterfaceC2861q interfaceC2861q, InterfaceC8486c interfaceC8486c) {
        if (interfaceC2861q.mo11137c()) {
            C2079d c2079dMo11138d = interfaceC2861q.mo11138d();
            AbstractC1923e abstractC1923eMo27201Q = this.f9576d.mo27201Q();
            Intrinsics.m34619d(c2079dMo11138d);
            abstractC1923eMo27201Q.mo7459g(c2079dMo11138d);
            this.f9576d.mo27201Q().m7471s(c2079dMo11138d);
            this.f9581i = c2079dMo11138d;
            return m10518k();
        }
        C2079d c2079dMo11138d2 = interfaceC2861q.mo11138d();
        AbstractC1923e abstractC1923eMo27201Q2 = this.f9576d.mo27201Q();
        Intrinsics.m34619d(c2079dMo11138d2);
        C2079d c2079dM7467o = abstractC1923eMo27201Q2.m7467o(c2079dMo11138d2.m8044d());
        if (c2079dM7467o != null && !Intrinsics.m34617b(c2079dM7467o.m8052l(), c2079dMo11138d2.m8052l())) {
            C2766g.m10730q(this.f9575c, "Loaded an update with the same ID but a different scopeKey than one we already have on disk. This is a server error. Overwriting the scopeKey and loading the existing update.", null, 2, null);
            this.f9576d.mo27201Q().m7476x(c2079dM7467o, c2079dMo11138d2.m8052l());
        }
        if (c2079dM7467o != null && c2079dM7467o.m8053m() == EnumC2168b.READY && this.f9576d.mo27201Q().m7462j(c2079dM7467o.m8044d()) != null) {
            this.f9581i = c2079dM7467o;
            return m10518k();
        }
        boolean z10 = false;
        if (c2079dM7467o == null) {
            this.f9581i = c2079dMo11138d2;
            z10 = c2079dMo11138d2.m8053m() == EnumC2168b.EMBEDDED;
            if (!z10) {
                AbstractC1923e abstractC1923eMo27201Q3 = this.f9576d.mo27201Q();
                C2079d c2079d = this.f9581i;
                Intrinsics.m34619d(c2079d);
                abstractC1923eMo27201Q3.mo7459g(c2079d);
            }
        } else {
            this.f9581i = c2079dM7467o;
        }
        return m10517j(interfaceC2861q, z10, interfaceC8486c);
    }

    /* JADX INFO: renamed from: t */
    private final void m10522t() {
        this.f9580h = null;
        this.f9581i = null;
        this.f9582j = 0;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.f9583k = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        this.f9584l = listSynchronizedList2;
        List listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList3, "synchronizedList(...)");
        this.f9585m = listSynchronizedList3;
        this.f9587o = new ConcurrentHashMap();
        this.f9588p = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m10523i(C2076a asset, double d10) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.f9587o.put(asset, Double.valueOf(d10));
        m10520r();
    }

    /* JADX INFO: renamed from: l */
    protected final Context m10524l() {
        return this.f9573a;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC2322b m10525m() {
        return this.f9589q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m10526o(Function1 function1, InterfaceC8486c interfaceC8486c) {
        k kVar;
        if (interfaceC8486c instanceof k) {
            kVar = (k) interfaceC8486c;
            int i10 = kVar.f9626d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f9626d = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(interfaceC8486c);
            }
        } else {
            kVar = new k(interfaceC8486c);
        }
        Object objMo10456q = kVar.f9624b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = kVar.f9626d;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objMo10456q);
                UpdatesDatabase updatesDatabase = this.f9576d;
                C6360d c6360d = this.f9574b;
                kVar.f9623a = function1;
                kVar.f9626d = 1;
                objMo10456q = mo10456q(updatesDatabase, c6360d, kVar);
                if (objMo10456q == objE) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objMo10456q);
                return objMo10456q;
            }
            function1 = (Function1) kVar.f9623a;
            AbstractC8209n.m35242b(objMo10456q);
            C2721x c2721x = (C2721x) objMo10456q;
            this.f9580h = c2721x;
            AbstractC2722y.b bVarM10599b = c2721x.m10599b();
            InterfaceC2861q interfaceC2861qM10602a = bVarM10599b != null ? bVarM10599b.m10602a() : null;
            e eVar = (e) function1.invoke(c2721x);
            if (interfaceC2861qM10602a == null || !eVar.m10535a()) {
                this.f9581i = null;
                return m10518k();
            }
            kVar.f9623a = null;
            kVar.f9626d = 2;
            Object objM10521s = m10521s(interfaceC2861qM10602a, kVar);
            return objM10521s == objE ? objE : objM10521s;
        } catch (Exception e10) {
            this.f9575c.m10733f("Load error", e10, EnumC2761b.UpdateFailedToLoad);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: p */
    protected abstract Object mo10455p(C2076a c2076a, File file, C6360d c6360d, C2079d c2079d, C2079d c2079d2, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: q */
    protected abstract Object mo10456q(UpdatesDatabase updatesDatabase, C6360d c6360d, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: u */
    public final void m10527u(Function1 function1) {
        this.f9588p = function1;
    }
}
