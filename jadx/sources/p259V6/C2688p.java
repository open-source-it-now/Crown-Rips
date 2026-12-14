package p259V6;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JavaScriptModuleObject_;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p283X6.C2844p;
import p345c7.AbstractC4080c;
import p345c7.C4078a;
import p345c7.C4081d;
import p345c7.EnumC4082e;
import p357d7.C6033n;
import p357d7.C6037r;
import p370e7.AbstractC6173e;
import p370e7.AbstractC6175g;
import p408h7.AbstractC6740c;
import p408h7.C6742e;
import p421i7.C6850h;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p472m7.AbstractC8276b;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: V6.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2688p {

    /* JADX INFO: renamed from: a */
    private final AbstractC6740c f9491a;

    /* JADX INFO: renamed from: b */
    private final String f9492b;

    /* JADX INFO: renamed from: c */
    private final C6742e f9493c;

    /* JADX INFO: renamed from: d */
    private boolean f9494d;

    /* JADX INFO: renamed from: e */
    private final Lazy f9495e;

    /* JADX INFO: renamed from: V6.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f9496a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function2 f9497b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2688p f9498c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, C2688p c2688p, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f9497b = function2;
            this.f9498c = c2688p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new a(this.f9497b, this.f9498c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f9496a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Function2 function2 = this.f9497b;
                C2844p c2844pM10366m = this.f9498c.m10412g().mo29572a().m10366m();
                this.f9496a = 1;
                if (function2.invoke(c2844pM10366m, this) == objE) {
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

    public C2688p(AbstractC6740c module, String str) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.f9491a = module;
        this.f9492b = str;
        this.f9493c = module.mo130e();
        this.f9495e = AbstractC8202g.m35228a(new Function0() { // from class: V6.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2688p.m10408j(this.f9490a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m10407d(JSDecoratorsBridgingObject jSDecoratorsBridgingObject, C2676d c2676d, AbstractC8276b abstractC8276b) {
        jSDecoratorsBridgingObject.m26920k(m10413h());
        C6742e c6742e = this.f9493c;
        C6850h c6850hM29584f = c6742e.m29584f();
        jSDecoratorsBridgingObject.m26914e(c6850hM29584f);
        jSDecoratorsBridgingObject.m26915f(c6850hM29584f, c6742e.m29583e(), c2676d);
        jSDecoratorsBridgingObject.m26916g(c6850hM29584f, c2676d);
        jSDecoratorsBridgingObject.m26919j(c6742e.m29586h(), c6742e.m29583e(), c2676d, abstractC8276b);
        jSDecoratorsBridgingObject.m26913d(c6742e.m29580b(), c2676d, abstractC8276b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final JavaScriptModuleObject_ m10408j(C2688p c2688p) {
        c2688p.f9494d = true;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (c2688p.m10413h() + ".jsObject"));
        try {
            C2676d c2676dMo29572a = c2688p.m10412g().mo29572a();
            AbstractC8276b abstractC8276bM29574g = c2688p.m10412g().m29574g();
            JNIDeallocator jNIDeallocatorMo35369c = abstractC8276bM29574g.mo35369c();
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(jNIDeallocatorMo35369c);
            c2688p.m10407d(jSDecoratorsBridgingObject, c2676dMo29572a, abstractC8276bM29574g);
            JavaScriptModuleObject_ javaScriptModuleObject_ = new JavaScriptModuleObject_(jNIDeallocatorMo35369c, c2688p.m10413h());
            javaScriptModuleObject_.decorate(jSDecoratorsBridgingObject);
            return javaScriptModuleObject_;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10409c(String methodName, Object[] args, InterfaceC2691s promise) throws C6033n {
        CodedException unexpectedException;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            AbstractC6175g abstractC6175g = (AbstractC6175g) m10410e().m29579a().get(methodName);
            if (abstractC6175g == null) {
                throw new C6037r();
            }
            if (abstractC6175g instanceof AbstractC6173e) {
                ((AbstractC6173e) abstractC6175g).mo26483s(args, promise, m10412g().mo29572a());
                Unit unit = Unit.f30640a;
            } else {
                throw new IllegalStateException("Cannot call a " + abstractC6175g + " method in test context");
            }
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof AbstractC0324a) {
                AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new C6033n(methodName, m10413h(), unexpectedException);
        }
    }

    /* JADX INFO: renamed from: e */
    public final C6742e m10410e() {
        return this.f9493c;
    }

    /* JADX INFO: renamed from: f */
    public final JavaScriptModuleObject_ m10411f() {
        return (JavaScriptModuleObject_) this.f9495e.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC6740c m10412g() {
        return this.f9491a;
    }

    /* JADX INFO: renamed from: h */
    public final String m10413h() {
        String str = this.f9492b;
        return str == null ? this.f9493c.m29583e() : str;
    }

    /* JADX INFO: renamed from: i */
    public final JavaScriptModuleObject_ m10414i() {
        if (this.f9494d) {
            return m10411f();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final void m10415k(EnumC4082e eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AbstractC4080c abstractC4080c = (AbstractC4080c) this.f9493c.m29581c().get(eventName);
        if (abstractC4080c == null) {
            return;
        }
        C4078a c4078a = abstractC4080c instanceof C4078a ? (C4078a) abstractC4080c : null;
        if (c4078a != null) {
            c4078a.m18468a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10416l(EnumC4082e eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    /* JADX INFO: renamed from: m */
    public final void m10417m(EnumC4082e eventName, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AbstractC4080c abstractC4080c = (AbstractC4080c) this.f9493c.m29581c().get(eventName);
        if (abstractC4080c == null) {
            return;
        }
        C4081d c4081d = abstractC4080c instanceof C4081d ? (C4081d) abstractC4080c : null;
        if (c4081d != null) {
            c4081d.m18471a(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m10418n() {
        Function2 function2M29585g = this.f9493c.m29585g();
        if (function2M29585g != null) {
            AbstractC2007k.m7755d(this.f9491a.mo29572a().m10374v(), null, null, new a(function2M29585g, this, null), 3, null);
        }
    }
}
