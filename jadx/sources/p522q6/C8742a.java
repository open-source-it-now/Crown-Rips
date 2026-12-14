package p522q6;

import android.app.Application;
import android.content.Context;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8034p;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1972W0;
import p190P9.AbstractC1987c1;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC1971W;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p370e7.C6170b;
import p370e7.C6184p;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.AbstractC6765w;
import p409h8.InterfaceC6758p;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p610x8.InterfaceC9350n;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: q6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 $2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000f\u0010\bJ\u001e\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, m34231d2 = {"Lq6/a;", "Lh7/c;", "<init>", "()V", "", "siteKey", "", "u", "(Ljava/lang/String;Lo8/c;)Ljava/lang/Object;", "action", "", "r", "(Ljava/lang/String;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;", "LP9/W;", "Lcom/google/android/recaptcha/RecaptchaClient;", "s", "failed", "", "t", "(LP9/W;Lo8/c;)Ljava/lang/Object;", "Lh7/e;", "e", "()Lh7/e;", "LP9/O;", "d", "LP9/O;", "fetchScope", "LY9/a;", "LY9/a;", "stateLock", "f", "Ljava/lang/String;", "fetchSiteKey", "i", "LP9/W;", "fetch", "n", "b", "a", "recaptcha_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C8742a extends AbstractC6740c {

    /* JADX INFO: renamed from: n */
    private static final a f32732n = new a(null);

    /* JADX INFO: renamed from: o */
    private static final Map f32733o = AbstractC7944L.m34330f(AbstractC8213r.m35247a("failure", "sdk-failed"));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final InterfaceC1956O fetchScope = AbstractC1958P.m7654a(AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7738a()));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final InterfaceC3057a stateLock = AbstractC3063g.m11855b(false, 1, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String fetchSiteKey;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private InterfaceC1971W fetch;

    /* JADX INFO: renamed from: q6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: q6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends Exception {
    }

    /* JADX INFO: renamed from: q6.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f32738a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: q6.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f32739a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f32740b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8742a f32741c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8486c interfaceC8486c, C8742a c8742a) {
            super(3, interfaceC8486c);
            this.f32741c = c8742a;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            d dVar = new d(interfaceC8486c, this.f32741c);
            dVar.f32740b = objArr;
            return dVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f32739a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            String str = (String) ((Object[]) this.f32740b)[0];
            C8742a c8742a = this.f32741c;
            this.f32739a = 1;
            Object objM37464u = c8742a.m37464u(str, this);
            return objM37464u == objE ? objE : objM37464u;
        }
    }

    /* JADX INFO: renamed from: q6.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f32742a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: q6.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f f32743a = new f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: q6.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f32744a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f32745b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8742a f32746c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC8486c interfaceC8486c, C8742a c8742a) {
            super(3, interfaceC8486c);
            this.f32746c = c8742a;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            g gVar = new g(interfaceC8486c, this.f32746c);
            gVar.f32745b = objArr;
            return gVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f32744a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f32745b;
            Object obj2 = objArr[0];
            String str = (String) objArr[1];
            C8742a c8742a = this.f32746c;
            this.f32744a = 1;
            Object objM37461r = c8742a.m37461r((String) obj2, str, this);
            return objM37461r == objE ? objE : objM37461r;
        }
    }

    /* JADX INFO: renamed from: q6.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {
        public h() {
        }

        /* JADX INFO: renamed from: a */
        public final void m37470a() {
            AbstractC1958P.m7657d(C8742a.this.fetchScope, null, 1, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m37470a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: q6.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f32748a;

        /* JADX INFO: renamed from: b */
        Object f32749b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f32750c;

        /* JADX INFO: renamed from: e */
        int f32752e;

        i(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f32750c = obj;
            this.f32752e |= Integer.MIN_VALUE;
            return C8742a.this.m37461r(null, null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class j extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f32753a;

        /* JADX INFO: renamed from: b */
        Object f32754b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f32755c;

        /* JADX INFO: renamed from: e */
        int f32757e;

        j(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f32755c = obj;
            this.f32757e |= Integer.MIN_VALUE;
            return C8742a.this.m37462s(null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class k extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f32758a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Application f32759b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f32760c;

        /* JADX INFO: renamed from: q6.a$k$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f32761a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Application f32762b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ String f32763c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Application application, String str, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f32762b = application;
                this.f32763c = str;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f32762b, this.f32763c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f32761a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                    return obj;
                }
                AbstractC8209n.m35242b(obj);
                Recaptcha recaptcha = Recaptcha.INSTANCE;
                Application application = this.f32762b;
                String str = this.f32763c;
                this.f32761a = 1;
                Object objFetchClient = recaptcha.fetchClient(application, str, this);
                return objFetchClient == objE ? objE : objFetchClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Application application, String str, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f32759b = application;
            this.f32760c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new k(this.f32759b, this.f32760c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((k) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws b {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f32758a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                a aVar = new a(this.f32759b, this.f32760c, null);
                this.f32758a = 1;
                obj = AbstractC1987c1.m7713d(15000L, aVar, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            RecaptchaClient recaptchaClient = (RecaptchaClient) obj;
            if (recaptchaClient != null) {
                return recaptchaClient;
            }
            throw new b();
        }
    }

    /* JADX INFO: renamed from: q6.a$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class l extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f32764a;

        /* JADX INFO: renamed from: b */
        Object f32765b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f32766c;

        /* JADX INFO: renamed from: e */
        int f32768e;

        l(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f32766c = obj;
            this.f32768e |= Integer.MIN_VALUE;
            return C8742a.this.m37463t(null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class m extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f32769a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f32770b;

        /* JADX INFO: renamed from: d */
        int f32772d;

        m(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f32770b = obj;
            this.f32772d |= Integer.MIN_VALUE;
            return C8742a.this.m37464u(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4 A[Catch: Exception -> 0x00d8, CancellationException -> 0x00e8, PHI: r10 r11
  0x00b4: PHI (r10v4 P9.W) = (r10v3 P9.W), (r10v10 P9.W) binds: [B:45:0x00b1, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r11v8 java.lang.Object) = (r11v7 java.lang.Object), (r11v15 java.lang.Object) binds: [B:45:0x00b1, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00e8, Exception -> 0x00d8, blocks: (B:19:0x0043, B:52:0x00ca, B:22:0x004c, B:47:0x00b4, B:49:0x00bf, B:54:0x00cd, B:25:0x005e, B:44:0x00a3, B:41:0x0096), top: B:65:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf A[Catch: Exception -> 0x00d8, CancellationException -> 0x00e8, TryCatch #2 {CancellationException -> 0x00e8, Exception -> 0x00d8, blocks: (B:19:0x0043, B:52:0x00ca, B:22:0x004c, B:47:0x00b4, B:49:0x00bf, B:54:0x00cd, B:25:0x005e, B:44:0x00a3, B:41:0x0096), top: B:65:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd A[Catch: Exception -> 0x00d8, CancellationException -> 0x00e8, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00e8, Exception -> 0x00d8, blocks: (B:19:0x0043, B:52:0x00ca, B:22:0x004c, B:47:0x00b4, B:49:0x00bf, B:54:0x00cd, B:25:0x005e, B:44:0x00a3, B:41:0x0096), top: B:65:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        if (m37463t(r10, r0) == r1) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m37461r(String str, String str2, InterfaceC8486c interfaceC8486c) {
        i iVar;
        RecaptchaAction recaptchaAction;
        InterfaceC1971W interfaceC1971W;
        Object objMo40396execute0E7RQCE;
        String str3;
        if (interfaceC8486c instanceof i) {
            iVar = (i) interfaceC8486c;
            int i10 = iVar.f32752e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f32752e = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC8486c);
            }
        } else {
            iVar = new i(interfaceC8486c);
        }
        Object objM37462s = iVar.f32750c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = iVar.f32752e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM37462s);
                if (Intrinsics.m34617b(str2, FirebaseAnalytics.Event.LOGIN)) {
                    recaptchaAction = RecaptchaAction.LOGIN;
                } else {
                    if (!Intrinsics.m34617b(str2, "signup")) {
                        return f32733o;
                    }
                    recaptchaAction = RecaptchaAction.SIGNUP;
                }
                iVar.f32748a = recaptchaAction;
                iVar.f32752e = 1;
                objM37462s = m37462s(str, iVar);
                if (objM37462s != objE) {
                }
                return objE;
            }
            if (i11 == 1) {
                RecaptchaAction recaptchaAction2 = (RecaptchaAction) iVar.f32748a;
                AbstractC8209n.m35242b(objM37462s);
                recaptchaAction = recaptchaAction2;
            } else {
                if (i11 == 2) {
                    interfaceC1971W = (InterfaceC1971W) iVar.f32749b;
                    recaptchaAction = (RecaptchaAction) iVar.f32748a;
                    AbstractC8209n.m35242b(objM37462s);
                    iVar.f32748a = interfaceC1971W;
                    iVar.f32749b = null;
                    iVar.f32752e = 3;
                    objMo40396execute0E7RQCE = ((RecaptchaClient) objM37462s).mo40396execute0E7RQCE(recaptchaAction, 15000L, iVar);
                    if (objMo40396execute0E7RQCE == objE) {
                        AbstractC8209n.m35242b(objMo40396execute0E7RQCE);
                        str3 = (String) objMo40396execute0E7RQCE;
                        if (str3.length() != 0) {
                            return AbstractC7944L.m34330f(AbstractC8213r.m35247a("token", str3));
                        }
                        iVar.f32748a = interfaceC1971W;
                        iVar.f32752e = 4;
                        if (m37463t(interfaceC1971W, iVar) == objE) {
                        }
                    }
                    return objE;
                }
                if (i11 == 3) {
                    interfaceC1971W = (InterfaceC1971W) iVar.f32748a;
                    AbstractC8209n.m35242b(objM37462s);
                    objMo40396execute0E7RQCE = ((C8208m) objM37462s).m35240i();
                    AbstractC8209n.m35242b(objMo40396execute0E7RQCE);
                    str3 = (String) objMo40396execute0E7RQCE;
                    if (str3.length() != 0) {
                        return AbstractC7944L.m34330f(AbstractC8213r.m35247a("token", str3));
                    }
                    iVar.f32748a = interfaceC1971W;
                    iVar.f32752e = 4;
                    if (m37463t(interfaceC1971W, iVar) == objE) {
                        return objE;
                    }
                } else {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC8209n.m35242b(objM37462s);
                        return f32733o;
                    }
                    AbstractC8209n.m35242b(objM37462s);
                }
            }
            return f32733o;
            interfaceC1971W = (InterfaceC1971W) objM37462s;
            if (interfaceC1971W == null) {
                return f32733o;
            }
            iVar.f32748a = recaptchaAction;
            iVar.f32749b = interfaceC1971W;
            iVar.f32752e = 2;
            objM37462s = interfaceC1971W.await(iVar);
            if (objM37462s != objE) {
                iVar.f32748a = interfaceC1971W;
                iVar.f32749b = null;
                iVar.f32752e = 3;
                objMo40396execute0E7RQCE = ((RecaptchaClient) objM37462s).mo40396execute0E7RQCE(recaptchaAction, 15000L, iVar);
                if (objMo40396execute0E7RQCE == objE) {
                    AbstractC8209n.m35242b(objMo40396execute0E7RQCE);
                    str3 = (String) objMo40396execute0E7RQCE;
                    if (str3.length() != 0) {
                        return AbstractC7944L.m34330f(AbstractC8213r.m35247a("token", str3));
                    }
                    iVar.f32748a = interfaceC1971W;
                    iVar.f32752e = 4;
                    if (m37463t(interfaceC1971W, iVar) == objE) {
                    }
                    return f32733o;
                }
            }
            return objE;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            iVar.f32748a = null;
            iVar.f32749b = null;
            iVar.f32752e = 5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m37462s(String str, InterfaceC8486c interfaceC8486c) {
        j jVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof j) {
            jVar = (j) interfaceC8486c;
            int i10 = jVar.f32757e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f32757e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC8486c);
            }
        } else {
            jVar = new j(interfaceC8486c);
        }
        Object obj = jVar.f32755c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = jVar.f32757e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = this.stateLock;
            jVar.f32753a = str;
            jVar.f32754b = interfaceC3057a;
            jVar.f32757e = 1;
            if (interfaceC3057a.mo11831a(null, jVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) jVar.f32754b;
            String str2 = (String) jVar.f32753a;
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = interfaceC3057a2;
            str = str2;
        }
        try {
            InterfaceC1971W interfaceC1971WM7753b = this.fetch;
            if (interfaceC1971WM7753b == null || !Intrinsics.m34617b(this.fetchSiteKey, str) || interfaceC1971WM7753b.isCancelled()) {
                Context contextM10378z = mo29572a().m10378z();
                Context applicationContext = contextM10378z != null ? contextM10378z.getApplicationContext() : null;
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    interfaceC1971WM7753b = null;
                } else {
                    interfaceC1971WM7753b = AbstractC2007k.m7753b(this.fetchScope, null, null, new k(application, str, null), 3, null);
                    this.fetch = interfaceC1971WM7753b;
                    this.fetchSiteKey = str;
                }
            }
            return interfaceC1971WM7753b;
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m37463t(InterfaceC1971W interfaceC1971W, InterfaceC8486c interfaceC8486c) {
        l lVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof l) {
            lVar = (l) interfaceC8486c;
            int i10 = lVar.f32768e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f32768e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC8486c);
            }
        } else {
            lVar = new l(interfaceC8486c);
        }
        Object obj = lVar.f32766c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = lVar.f32768e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = this.stateLock;
            lVar.f32764a = interfaceC1971W;
            lVar.f32765b = interfaceC3057a;
            lVar.f32768e = 1;
            if (interfaceC3057a.mo11831a(null, lVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) lVar.f32765b;
            InterfaceC1971W interfaceC1971W2 = (InterfaceC1971W) lVar.f32764a;
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = interfaceC3057a2;
            interfaceC1971W = interfaceC1971W2;
        }
        try {
            if (this.fetch == interfaceC1971W) {
                this.fetch = null;
                this.fetchSiteKey = null;
            }
            return Unit.f30640a;
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        if (r7 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        if (r7.m37463t(r8, r0) == r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [q6.a] */
    /* JADX WARN: Type inference failed for: r7v1, types: [q6.a] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [P9.W] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m37464u(String str, InterfaceC8486c interfaceC8486c) {
        m mVar;
        if (interfaceC8486c instanceof m) {
            mVar = (m) interfaceC8486c;
            int i10 = mVar.f32772d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f32772d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(interfaceC8486c);
            }
        } else {
            mVar = new m(interfaceC8486c);
        }
        Object objM37462s = mVar.f32770b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = mVar.f32772d;
        boolean z10 = false;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM37462s);
                mVar.f32772d = 1;
                objM37462s = m37462s(str, mVar);
                if (objM37462s != objE) {
                }
                return objE;
            }
            if (i11 == 1) {
                AbstractC8209n.m35242b(objM37462s);
            } else if (i11 == 2) {
                InterfaceC1971W interfaceC1971W = (InterfaceC1971W) mVar.f32769a;
                AbstractC8209n.m35242b(objM37462s);
                this = this;
                str = interfaceC1971W;
                z10 = true;
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objM37462s);
            }
            return AbstractC7993b.m34579a(z10);
            InterfaceC1971W interfaceC1971W2 = (InterfaceC1971W) objM37462s;
            if (interfaceC1971W2 == null) {
                return AbstractC7993b.m34579a(false);
            }
            mVar.f32769a = interfaceC1971W2;
            mVar.f32772d = 2;
            Object objAwait = interfaceC1971W2.await(mVar);
            this = objAwait;
            str = interfaceC1971W2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            mVar.f32769a = null;
            mVar.f32772d = 3;
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        Object objM35233b3;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("Recaptcha");
            C6170b c6170bM29942b = c6741d.m29942b("warmUp");
            String strM26476c = c6170bM29942b.m26476c();
            InterfaceC8764W interfaceC8764WM26475b = c6170bM29942b.m26475b();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P0");
                    InterfaceC6758p interfaceC6758pM29616a = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a), c.f32738a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM26475b);
            }
            c6170bM29942b.m26477d(new C6184p(strM26476c, new C8770b[]{c8770b}, new d(null, this)));
            C6170b c6170bM29942b2 = c6741d.m29942b("execute");
            String strM26476c2 = c6170bM29942b2.m26476c();
            InterfaceC8764W interfaceC8764WM26475b2 = c6170bM29942b2.m26475b();
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P0");
                    InterfaceC6758p interfaceC6758pM29616a2 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a2), e.f32742a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM26475b2);
            }
            C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b3 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P1");
                    InterfaceC6758p interfaceC6758pM29616a3 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a3), f.f32743a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM26475b2);
            }
            c6170bM29942b2.m26477d(new C6184p(strM26476c2, new C8770b[]{c8770b2, c8770b3}, new g(null, this)));
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_DESTROY;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new h()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th4) {
            AbstractC9476a.m40300d();
            throw th4;
        }
    }
}
