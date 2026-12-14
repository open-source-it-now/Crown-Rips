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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p259V6.AbstractC2697y;
import p259V6.C2676d;
import p259V6.InterfaceC2691s;
import p357d7.C6033n;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.C8770b;

/* JADX INFO: renamed from: e7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6173e extends AbstractC6175g {

    /* JADX INFO: renamed from: e7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23552a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function0 f23553b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0 function0, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23553b = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new a(this.f23553b, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f23552a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            this.f23553b.invoke();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: e7.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23554a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function0 f23555b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0 function0, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23555b = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new b(this.f23555b, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f23554a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            this.f23555b.invoke();
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6173e(String name, C8770b[] desiredArgsTypes) {
        super(name, desiredArgsTypes);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desiredArgsTypes, "desiredArgsTypes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m26480q(WeakReference weakReference, final String str, final AbstractC6173e abstractC6173e, final C2676d c2676d, final Object[] args, final PromiseImpl promiseImpl) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(promiseImpl, "promiseImpl");
        abstractC6173e.m26482t(c2676d, new Function0() { // from class: e7.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC6173e.m26481r(promiseImpl, abstractC6173e, str, args, c2676d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m26481r(PromiseImpl promiseImpl, AbstractC6173e abstractC6173e, String str, Object[] objArr, C2676d c2676d) {
        CodedException unexpectedException;
        CodedException codedException;
        CodedException codedException2;
        try {
            abstractC6173e.mo26483s(objArr, promiseImpl, c2676d);
            Unit unit = Unit.f30640a;
            return Unit.f30640a;
        } catch (Throwable th) {
            try {
                if (th instanceof CodedException) {
                    codedException2 = (CodedException) th;
                } else {
                    codedException2 = th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                }
                throw new C6033n(abstractC6173e.m26468g(), str, codedException2);
            } catch (Throwable th2) {
                if (promiseImpl.getWasSettled()) {
                    throw th2;
                }
                if (th2 instanceof CodedException) {
                    codedException = (CodedException) th2;
                } else {
                    if (th2 instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) th2;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th2);
                    }
                    codedException = unexpectedException;
                }
                promiseImpl.mo10391g(codedException);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m26482t(C2676d c2676d, Function0 function0) {
        InterfaceC6179k interfaceC6179kM26484m = m26484m();
        if (interfaceC6179kM26484m == EnumC6181m.DEFAULT) {
            AbstractC2007k.m7755d(c2676d.m10375w(), null, null, new a(function0, null), 3, null);
        } else {
            if (interfaceC6179kM26484m != EnumC6181m.MAIN) {
                throw new C8206k();
            }
            AbstractC2007k.m7755d(c2676d.m10374v(), null, null, new b(function0, null), 3, null);
        }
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
        jsObject.registerAsyncFunction(strM26468g, zM26470i, zM26471j, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new JNIAsyncFunctionBody() { // from class: e7.c
            @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
            public final void invoke(Object[] objArr, PromiseImpl promiseImpl) {
                AbstractC6173e.m26480q(weakReferenceM10453a, moduleName, this, appContext, objArr, promiseImpl);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo26483s(Object[] objArr, InterfaceC2691s interfaceC2691s, C2676d c2676d);
}
