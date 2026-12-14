package p370e7;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.PromiseImpl;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p259V6.AbstractC2697y;
import p259V6.C2676d;
import p357d7.C6033n;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.C8770b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: e7.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6184p extends AbstractC6175g {

    /* JADX INFO: renamed from: h */
    private final InterfaceC9350n f23566h;

    /* JADX INFO: renamed from: e7.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f23567a;

        /* JADX INFO: renamed from: b */
        Object f23568b;

        /* JADX INFO: renamed from: c */
        Object f23569c;

        /* JADX INFO: renamed from: d */
        int f23570d;

        /* JADX INFO: renamed from: e */
        private /* synthetic */ Object f23571e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ PromiseImpl f23572f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ C6184p f23573i;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f23574n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Object[] f23575o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C2676d f23576p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PromiseImpl promiseImpl, C6184p c6184p, String str, Object[] objArr, C2676d c2676d, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23572f = promiseImpl;
            this.f23573i = c6184p;
            this.f23574n = str;
            this.f23575o = objArr;
            this.f23576p = c2676d;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(this.f23572f, this.f23573i, this.f23574n, this.f23575o, this.f23576p, interfaceC8486c);
            aVar.f23571e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x008d, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x006b, B:27:0x006f, B:29:0x0073, B:34:0x0099, B:35:0x00a2, B:32:0x0090, B:33:0x0096, B:13:0x0031), top: B:52:0x0031 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x008d, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x006b, B:27:0x006f, B:29:0x0073, B:34:0x0099, B:35:0x00a2, B:32:0x0090, B:33:0x0096, B:13:0x0031), top: B:52:0x0031 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0090 A[Catch: all -> 0x008d, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x006b, B:27:0x006f, B:29:0x0073, B:34:0x0099, B:35:0x00a2, B:32:0x0090, B:33:0x0096, B:13:0x0031), top: B:52:0x0031 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0096 A[Catch: all -> 0x008d, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x006b, B:27:0x006f, B:29:0x0073, B:34:0x0099, B:35:0x00a2, B:32:0x0090, B:33:0x0096, B:13:0x0031), top: B:52:0x0031 }] */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            C6184p c6184p;
            AbstractC0324a abstractC0324a;
            String str;
            InterfaceC1956O interfaceC1956O;
            PromiseImpl promiseImpl;
            CodedException unexpectedException;
            CodedException codedException;
            CodedException unexpectedException2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f23570d;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC1956O interfaceC1956O2 = (InterfaceC1956O) this.f23571e;
                try {
                    c6184p = this.f23573i;
                    String str2 = this.f23574n;
                    Object[] objArr = this.f23575o;
                    C2676d c2676d = this.f23576p;
                    PromiseImpl promiseImpl2 = this.f23572f;
                    try {
                        InterfaceC9350n interfaceC9350n = c6184p.f23566h;
                        Object[] objArrM26462c = AbstractC6169a.m26462c(c6184p, objArr, c2676d, false, 4, null);
                        this.f23571e = c6184p;
                        this.f23567a = str2;
                        this.f23568b = promiseImpl2;
                        this.f23569c = interfaceC1956O2;
                        this.f23570d = 1;
                        Object objMo741k = interfaceC9350n.mo741k(interfaceC1956O2, objArrM26462c, this);
                        if (objMo741k == objE) {
                            return objE;
                        }
                        interfaceC1956O = interfaceC1956O2;
                        obj = objMo741k;
                        str = str2;
                        promiseImpl = promiseImpl2;
                    } catch (Throwable th) {
                        abstractC0324a = th;
                        str = str2;
                        if (!(abstractC0324a instanceof CodedException)) {
                            unexpectedException2 = (CodedException) abstractC0324a;
                        } else if (abstractC0324a instanceof AbstractC0324a) {
                            unexpectedException2 = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                        } else {
                            unexpectedException2 = new UnexpectedException(abstractC0324a);
                        }
                        throw new C6033n(c6184p.m26468g(), str, unexpectedException2);
                    }
                } catch (Throwable th2) {
                    if (this.f23572f.getWasSettled()) {
                        throw th2;
                    }
                    PromiseImpl promiseImpl3 = this.f23572f;
                    if (th2 instanceof CodedException) {
                        codedException = (CodedException) th2;
                    } else {
                        if (th2 instanceof AbstractC0324a) {
                            AbstractC0324a abstractC0324a2 = (AbstractC0324a) th2;
                            unexpectedException = new CodedException(abstractC0324a2.mo1228a(), abstractC0324a2.getMessage(), abstractC0324a2.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(th2);
                        }
                        codedException = unexpectedException;
                    }
                    promiseImpl3.mo10391g(codedException);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1956O = (InterfaceC1956O) this.f23569c;
                promiseImpl = (PromiseImpl) this.f23568b;
                str = (String) this.f23567a;
                c6184p = (C6184p) this.f23571e;
                try {
                    AbstractC8209n.m35242b(obj);
                } catch (Throwable th3) {
                    abstractC0324a = th3;
                    if (!(abstractC0324a instanceof CodedException)) {
                        unexpectedException2 = (CodedException) abstractC0324a;
                    } else if (abstractC0324a instanceof AbstractC0324a) {
                        unexpectedException2 = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException2 = new UnexpectedException(abstractC0324a);
                    }
                    throw new C6033n(c6184p.m26468g(), str, unexpectedException2);
                }
            }
            if (AbstractC1958P.m7660g(interfaceC1956O)) {
                promiseImpl.resolve(obj);
            }
            Unit unit = Unit.f30640a;
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6184p(String name, C8770b[] desiredArgsTypes, InterfaceC9350n body) {
        super(name, desiredArgsTypes);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desiredArgsTypes, "desiredArgsTypes");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f23566h = body;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m26489q(WeakReference weakReference, String str, C6184p c6184p, C2676d c2676d, Object[] args, PromiseImpl promiseImpl) {
        InterfaceC1956O interfaceC1956OM10375w;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(promiseImpl, "promiseImpl");
        InterfaceC6179k interfaceC6179kM26484m = c6184p.m26484m();
        if (interfaceC6179kM26484m == EnumC6181m.MAIN) {
            interfaceC1956OM10375w = c2676d.m10374v();
        } else {
            if (interfaceC6179kM26484m != EnumC6181m.DEFAULT) {
                throw new C8206k();
            }
            interfaceC1956OM10375w = c2676d.m10375w();
        }
        AbstractC2007k.m7755d(interfaceC1956OM10375w, null, null, new a(promiseImpl, c6184p, str, args, c2676d, null), 3, null);
    }

    @Override // p370e7.AbstractC6169a
    /* JADX INFO: renamed from: a */
    public void mo26463a(final C2676d appContext, JSDecoratorsBridgingObject jsObject, final String moduleName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsObject, "jsObject");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        final WeakReference weakReferenceM10453a = AbstractC2697y.m10453a(appContext);
        String strM26468g = m26468g();
        boolean zM26470i = m26470i();
        boolean zM26471j = m26471j();
        C8770b[] c8770bArrM26467f = m26467f();
        ArrayList arrayList = new ArrayList(c8770bArrM26467f.length);
        for (C8770b c8770b : c8770bArrM26467f) {
            arrayList.add(c8770b.m37551f());
        }
        jsObject.registerAsyncFunction(strM26468g, zM26470i, zM26471j, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new JNIAsyncFunctionBody() { // from class: e7.o
            @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
            public final void invoke(Object[] objArr, PromiseImpl promiseImpl) {
                C6184p.m26489q(weakReferenceM10453a, moduleName, this, appContext, objArr, promiseImpl);
            }
        });
    }
}
