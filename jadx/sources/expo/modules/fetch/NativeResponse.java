package expo.modules.fetch;

import android.util.Log;
import com.google.firebase.messaging.Constants;
import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.InterfaceC8551j;
import p067F6.AbstractC0623f;
import p127K6.C1233h;
import p127K6.C1234i;
import p127K6.C1239n;
import p127K6.C1241p;
import p127K6.EnumC1242q;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2007k;
import p190P9.C1955N0;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p259V6.C2676d;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0001ZB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\r\u0010 \u001a\u00020\u0016¢\u0006\u0004\b \u0010\u001aJ/\u0010%\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00160#¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R*\u0010<\u001a\u00020\n2\u0006\u00106\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\u0012\n\u0004\b*\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010A\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0#j\u0002`>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R(\u0010F\u001a\u0004\u0018\u00010\u00112\b\u00106\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER4\u0010M\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`H2\u000e\u00106\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`H8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0011\u0010X\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006["}, m34231d2 = {"Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lokhttp3/Callback;", "LV6/d;", "appContext", "LP9/O;", "coroutineScope", "<init>", "(LV6/d;LP9/O;)V", "", "LK6/q;", "validStates", "", "P1", "([LK6/q;)Z", "Lokhttp3/Response;", "response", "LK6/n;", "I1", "(Lokhttp3/Response;)LK6/n;", "Lokio/j;", "stream", "", "S1", "(Lokio/j;Lo8/c;)Ljava/lang/Object;", "c", "()V", "R1", "", "V1", "()[B", "H1", "J1", "", "states", "Lkotlin/Function1;", "callback", "W1", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lokhttp3/Call;", "call", "Ljava/io/IOException;", "e", "onFailure", "(Lokhttp3/Call;Ljava/io/IOException;)V", "onResponse", "(Lokhttp3/Call;Lokhttp3/Response;)V", "LP9/O;", "LK6/p;", "d", "LK6/p;", "N1", "()LK6/p;", "sink", "value", "LK6/q;", "O1", "()LK6/q;", "U1", "(LK6/q;)V", "state", "", "Lexpo/modules/fetch/StateChangeListener;", "f", "Ljava/util/List;", "stateChangeOnceListeners", "i", "LK6/n;", "M1", "()LK6/n;", "responseInit", "Ljava/lang/Exception;", "Lkotlin/Exception;", "n", "Ljava/lang/Exception;", "L1", "()Ljava/lang/Exception;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lexpo/modules/fetch/NativeRequestRedirect;", "o", "Lexpo/modules/fetch/NativeRequestRedirect;", "getRedirectMode", "()Lexpo/modules/fetch/NativeRequestRedirect;", "T1", "(Lexpo/modules/fetch/NativeRequestRedirect;)V", "redirectMode", "K1", "()Z", "bodyUsed", "p", "a", "expo_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class NativeResponse extends SharedObject implements Callback {

    /* JADX INFO: renamed from: q */
    private static final String f23712q = NativeResponse.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InterfaceC1956O coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C1241p sink;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private EnumC1242q state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List stateChangeOnceListeners;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private C1239n responseInit;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Exception error;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private NativeRequestRedirect redirectMode;

    /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6223b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f23720a;

        /* JADX INFO: renamed from: b */
        int f23721b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Response f23722c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ NativeResponse f23723d;

        /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f23724a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Response f23725b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Response response, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f23725b = response;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f23725b, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f23724a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                this.f23725b.close();
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6223b(Response response, NativeResponse nativeResponse, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23722c = response;
            this.f23723d = nativeResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new C6223b(this.f23722c, this.f23723d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6223b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
        
            if (p190P9.AbstractC2003i.m7749g(r7, r1, r6) == r0) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v2, types: [okhttp3.Response] */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC8551j bodySource;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f23721b;
            int i11 = 3;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    ResponseBody responseBodyBody = this.f23722c.body();
                    if (responseBodyBody == null || (bodySource = responseBodyBody.getBodySource()) == null) {
                        return Unit.f30640a;
                    }
                    NativeResponse nativeResponse = this.f23723d;
                    this.f23721b = 1;
                    if (nativeResponse.m26680S1(bodySource, this) != objE) {
                    }
                    return objE;
                }
                if (i10 == 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) this.f23720a;
                        AbstractC8209n.m35242b(obj);
                        throw th;
                    }
                    AbstractC8209n.m35242b(obj);
                }
                if (this.f23723d.m26677O1() == EnumC1242q.BODY_STREAMING_STARTED) {
                    this.f23723d.m26946g("didComplete");
                }
                this.f23723d.m26681U1(EnumC1242q.BODY_COMPLETED);
                this.f23723d.m26946g("readyForJSFinalization");
                return Unit.f30640a;
                CoroutineContext coroutineContextPlus = C1955N0.f6933b.plus(C1995f0.m7739b());
                i11 = this.f23722c;
                a aVar = new a(i11, null);
                this.f23721b = 2;
            } catch (Throwable th2) {
                CoroutineContext coroutineContextPlus2 = C1955N0.f6933b.plus(C1995f0.m7739b());
                a aVar2 = new a(this.f23722c, null);
                this.f23720a = th2;
                this.f23721b = i11;
                if (AbstractC2003i.m7749g(coroutineContextPlus2, aVar2, this) != objE) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6224c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f23726a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f23727b;

        /* JADX INFO: renamed from: d */
        int f23729d;

        C6224c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f23727b = obj;
            this.f23729d |= Integer.MIN_VALUE;
            return NativeResponse.this.m26680S1(null, this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6225d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23730a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC8551j f23731b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6225d(InterfaceC8551j interfaceC8551j, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23731b = interfaceC8551j;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new C6225d(this.f23731b, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6225d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f23730a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            if (this.f23731b.mo36864b0()) {
                return null;
            }
            return this.f23731b.mo36874l().mo36862Y();
        }
    }

    /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6226e extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23732a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ EnumC1242q f23734c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6226e(EnumC1242q enumC1242q, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23734c = enumC1242q;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final boolean m26701j(EnumC1242q enumC1242q, Function1 function1) {
            return ((Boolean) function1.invoke(enumC1242q)).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return NativeResponse.this.new C6226e(this.f23734c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6226e) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f23732a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            List list = NativeResponse.this.stateChangeOnceListeners;
            final EnumC1242q enumC1242q = this.f23734c;
            CollectionsKt.m34549I(list, new Function1() { // from class: expo.modules.fetch.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(NativeResponse.C6226e.m26701j(enumC1242q, (Function1) obj2));
                }
            });
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeResponse(C2676d appContext, InterfaceC1956O coroutineScope) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.sink = new C1241p();
        this.state = EnumC1242q.INITIALIZED;
        this.stateChangeOnceListeners = new ArrayList();
    }

    /* JADX INFO: renamed from: I1 */
    private final C1239n m26676I1(Response response) {
        int iCode = response.code();
        String strMessage = response.message();
        Headers headers = response.headers();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(headers, 10));
        for (Pair<? extends String, ? extends String> pair : headers) {
            arrayList.add(AbstractC8213r.m35247a(pair.m34239c(), pair.m34240d()));
        }
        return new C1239n(arrayList, iCode, strMessage, response.request().url().getUrl(), response.isRedirect());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O1 */
    public final EnumC1242q m26677O1() {
        EnumC1242q enumC1242q;
        synchronized (this) {
            enumC1242q = this.state;
        }
        return enumC1242q;
    }

    /* JADX INFO: renamed from: P1 */
    private final boolean m26678P1(EnumC1242q... validStates) {
        if (AbstractC7967j.m34436C(validStates, m26677O1())) {
            return false;
        }
        String strM0 = AbstractC7967j.m34497m0(validStates, ",", null, null, 0, null, new Function1() { // from class: K6.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeResponse.m26679Q1((EnumC1242q) obj);
            }
        }, 30, null);
        Log.w(f23712q, "Invalid state - currentState[" + m26677O1().m4663b() + "] validStates[" + strM0 + "]");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1 */
    public static final CharSequence m26679Q1(EnumC1242q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.m4663b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:12:0x0029, B:22:0x004f, B:25:0x0054, B:28:0x0065, B:30:0x006b, B:19:0x003a, B:31:0x0071, B:33:0x0077), top: B:41:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:12:0x0029, B:22:0x004f, B:25:0x0054, B:28:0x0065, B:30:0x006b, B:19:0x003a, B:31:0x0071, B:33:0x0077), top: B:41:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:12:0x0029, B:22:0x004f, B:25:0x0054, B:28:0x0065, B:30:0x006b, B:19:0x003a, B:31:0x0071, B:33:0x0077), top: B:41:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:12:0x0029, B:22:0x004f, B:25:0x0054, B:28:0x0065, B:30:0x006b, B:19:0x003a, B:31:0x0071, B:33:0x0077), top: B:41:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: IOException -> 0x002d, TRY_LEAVE, TryCatch #0 {IOException -> 0x002d, blocks: (B:12:0x0029, B:22:0x004f, B:25:0x0054, B:28:0x0065, B:30:0x006b, B:19:0x003a, B:31:0x0071, B:33:0x0077), top: B:41:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004c -> B:22:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: S1 */
    public final java.lang.Object m26680S1(okio.InterfaceC8551j r7, p497o8.InterfaceC8486c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof expo.modules.fetch.NativeResponse.C6224c
            if (r0 == 0) goto L13
            r0 = r8
            expo.modules.fetch.NativeResponse$c r0 = (expo.modules.fetch.NativeResponse.C6224c) r0
            int r1 = r0.f23729d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23729d = r1
            goto L18
        L13:
            expo.modules.fetch.NativeResponse$c r0 = new expo.modules.fetch.NativeResponse$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f23727b
            java.lang.Object r1 = p512p8.AbstractC8638b.m37196e()
            int r2 = r0.f23729d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r7 = r0.f23726a
            okio.j r7 = (okio.InterfaceC8551j) r7
            p462l8.AbstractC8209n.m35242b(r8)     // Catch: java.io.IOException -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L7d
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p462l8.AbstractC8209n.m35242b(r8)
        L3a:
            P9.K r8 = p190P9.C1995f0.m7739b()     // Catch: java.io.IOException -> L2d
            expo.modules.fetch.NativeResponse$d r2 = new expo.modules.fetch.NativeResponse$d     // Catch: java.io.IOException -> L2d
            r4 = 0
            r2.<init>(r7, r4)     // Catch: java.io.IOException -> L2d
            r0.f23726a = r7     // Catch: java.io.IOException -> L2d
            r0.f23729d = r3     // Catch: java.io.IOException -> L2d
            java.lang.Object r8 = p190P9.AbstractC2003i.m7749g(r8, r2, r0)     // Catch: java.io.IOException -> L2d
            if (r8 != r1) goto L4f
            return r1
        L4f:
            byte[] r8 = (byte[]) r8     // Catch: java.io.IOException -> L2d
            if (r8 != 0) goto L54
            goto L95
        L54:
            K6.q r2 = p127K6.EnumC1242q.RESPONSE_RECEIVED     // Catch: java.io.IOException -> L2d
            K6.q r4 = p127K6.EnumC1242q.BODY_STREAMING_STARTED     // Catch: java.io.IOException -> L2d
            K6.q r5 = p127K6.EnumC1242q.BODY_STREAMING_CANCELED     // Catch: java.io.IOException -> L2d
            K6.q[] r5 = new p127K6.EnumC1242q[]{r2, r4, r5}     // Catch: java.io.IOException -> L2d
            boolean r5 = r6.m26678P1(r5)     // Catch: java.io.IOException -> L2d
            if (r5 == 0) goto L65
            goto L95
        L65:
            K6.q r5 = r6.m26677O1()     // Catch: java.io.IOException -> L2d
            if (r5 != r2) goto L71
            K6.p r2 = r6.sink     // Catch: java.io.IOException -> L2d
            r2.m4659a(r8)     // Catch: java.io.IOException -> L2d
            goto L3a
        L71:
            K6.q r2 = r6.m26677O1()     // Catch: java.io.IOException -> L2d
            if (r2 != r4) goto L95
            java.lang.String r2 = "didReceiveResponseData"
            r6.m26947h(r2, r8)     // Catch: java.io.IOException -> L2d
            goto L3a
        L7d:
            r6.error = r7
            K6.q r8 = r6.m26677O1()
            K6.q r0 = p127K6.EnumC1242q.BODY_STREAMING_STARTED
            if (r8 != r0) goto L90
            java.lang.String r8 = "didFailWithError"
            java.lang.String r7 = p067F6.AbstractC0623f.m2554a(r7)
            r6.m26947h(r8, r7)
        L90:
            K6.q r7 = p127K6.EnumC1242q.ERROR_RECEIVED
            r6.m26681U1(r7)
        L95:
            kotlin.Unit r6 = kotlin.Unit.f30640a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse.m26680S1(okio.j, o8.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U1 */
    public final void m26681U1(EnumC1242q enumC1242q) {
        synchronized (this) {
            this.state = enumC1242q;
            Unit unit = Unit.f30640a;
        }
        AbstractC2007k.m7755d(this.coroutineScope, null, null, new C6226e(enumC1242q, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public static final boolean m26682X1(List list, Function1 function1, EnumC1242q newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (!list.contains(newState)) {
            return false;
        }
        function1.invoke(newState);
        return true;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m26689H1() {
        if (m26678P1(EnumC1242q.BODY_STREAMING_STARTED)) {
            return;
        }
        m26681U1(EnumC1242q.BODY_STREAMING_CANCELED);
    }

    /* JADX INFO: renamed from: J1 */
    public final void m26690J1() {
        C1234i c1234i = new C1234i();
        this.error = c1234i;
        if (m26677O1() == EnumC1242q.BODY_STREAMING_STARTED) {
            m26947h("didFailWithError", AbstractC0623f.m2554a(c1234i));
        }
        m26681U1(EnumC1242q.ERROR_RECEIVED);
    }

    /* JADX INFO: renamed from: K1 */
    public final boolean m26691K1() {
        return this.sink.m4661c();
    }

    /* JADX INFO: renamed from: L1, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public final C1239n getResponseInit() {
        return this.responseInit;
    }

    /* JADX INFO: renamed from: N1, reason: from getter */
    public final C1241p getSink() {
        return this.sink;
    }

    /* JADX INFO: renamed from: R1 */
    public final void m26695R1() {
        if (m26678P1(EnumC1242q.INITIALIZED)) {
            return;
        }
        m26681U1(EnumC1242q.STARTED);
    }

    /* JADX INFO: renamed from: T1 */
    public final void m26696T1(NativeRequestRedirect nativeRequestRedirect) {
        this.redirectMode = nativeRequestRedirect;
    }

    /* JADX INFO: renamed from: V1 */
    public final byte[] m26697V1() {
        EnumC1242q enumC1242q = EnumC1242q.RESPONSE_RECEIVED;
        EnumC1242q enumC1242q2 = EnumC1242q.BODY_COMPLETED;
        if (m26678P1(enumC1242q, enumC1242q2)) {
            return null;
        }
        if (m26677O1() == enumC1242q) {
            m26681U1(EnumC1242q.BODY_STREAMING_STARTED);
            m26947h("didReceiveResponseData", this.sink.m4660b(false).array());
        } else if (m26677O1() == enumC1242q2) {
            return this.sink.m4660b(false).array();
        }
        return null;
    }

    /* JADX INFO: renamed from: W1 */
    public final void m26698W1(final List states, final Function1 callback) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (states.contains(m26677O1())) {
            callback.invoke(m26677O1());
        } else {
            this.stateChangeOnceListeners.add(new Function1() { // from class: K6.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(NativeResponse.m26682X1(states, callback, (EnumC1242q) obj));
                }
            });
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    /* JADX INFO: renamed from: c */
    public void mo26699c() {
        this.sink.m4660b(false);
        super.mo26699c();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (Intrinsics.m34617b(e10.getMessage(), "Canceled")) {
            return;
        }
        EnumC1242q enumC1242q = EnumC1242q.STARTED;
        EnumC1242q enumC1242q2 = EnumC1242q.RESPONSE_RECEIVED;
        EnumC1242q enumC1242q3 = EnumC1242q.BODY_STREAMING_STARTED;
        if (m26678P1(enumC1242q, enumC1242q2, enumC1242q3, EnumC1242q.BODY_STREAMING_CANCELED)) {
            return;
        }
        if (m26677O1() == enumC1242q3) {
            m26947h("didFailWithError", AbstractC0623f.m2554a(e10));
        }
        this.error = e10;
        m26681U1(EnumC1242q.ERROR_RECEIVED);
        m26946g("readyForJSFinalization");
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!response.isRedirect() || this.redirectMode != NativeRequestRedirect.ERROR) {
            this.responseInit = m26676I1(response);
            m26681U1(EnumC1242q.RESPONSE_RECEIVED);
            AbstractC2007k.m7755d(this.coroutineScope, null, null, new C6223b(response, this, null), 3, null);
            return;
        }
        response.close();
        C1233h c1233h = new C1233h();
        this.error = c1233h;
        if (m26677O1() == EnumC1242q.BODY_STREAMING_STARTED) {
            m26947h("didFailWithError", AbstractC0623f.m2554a(c1233h));
        }
        m26681U1(EnumC1242q.ERROR_RECEIVED);
        m26946g("readyForJSFinalization");
    }
}
