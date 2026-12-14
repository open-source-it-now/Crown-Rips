package p238T9;

import kotlin.Unit;
import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p190P9.AbstractC1937E0;
import p226S9.InterfaceC2323c;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: T9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2395o extends AbstractC7995d implements InterfaceC2323c, InterfaceC7996e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2323c f8211a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f8212b;

    /* JADX INFO: renamed from: c */
    public final int f8213c;

    /* JADX INFO: renamed from: d */
    private CoroutineContext f8214d;

    /* JADX INFO: renamed from: e */
    private InterfaceC8486c f8215e;

    public C2395o(InterfaceC2323c interfaceC2323c, CoroutineContext coroutineContext) {
        super(C2392l.f8206a, C7991e.f30709a);
        this.f8211a = interfaceC2323c;
        this.f8212b = coroutineContext;
        this.f8213c = ((Number) coroutineContext.fold(0, new Function2() { // from class: T9.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2395o.m9338m(((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: j */
    private final void m9337j(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Object obj) {
        if (coroutineContext2 instanceof C2389i) {
            m9340t((C2389i) coroutineContext2, obj);
        }
        AbstractC2398r.m9344b(this, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final int m9338m(int i10, CoroutineContext.Element element) {
        return i10 + 1;
    }

    /* JADX INFO: renamed from: p */
    private final Object m9339p(InterfaceC8486c interfaceC8486c, Object obj) {
        CoroutineContext context = interfaceC8486c.getContext();
        AbstractC1937E0.m7512i(context);
        CoroutineContext coroutineContext = this.f8214d;
        if (coroutineContext != context) {
            m9337j(context, coroutineContext, obj);
            this.f8214d = context;
        }
        this.f8215e = interfaceC8486c;
        InterfaceC9350n interfaceC9350n = AbstractC2396p.f8216a;
        InterfaceC2323c interfaceC2323c = this.f8211a;
        Intrinsics.m34620e(interfaceC2323c, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.m34620e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objMo741k = interfaceC9350n.mo741k(interfaceC2323c, obj, this);
        if (!Intrinsics.m34617b(objMo741k, AbstractC8638b.m37196e())) {
            this.f8215e = null;
        }
        return objMo741k;
    }

    /* JADX INFO: renamed from: t */
    private final void m9340t(C2389i c2389i, Object obj) {
        throw new IllegalStateException(StringsKt.m35001j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c2389i.f8205b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p226S9.InterfaceC2323c
    /* JADX INFO: renamed from: b */
    public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
        try {
            Object objM9339p = m9339p(interfaceC8486c, obj);
            if (objM9339p == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(interfaceC8486c);
            }
            return objM9339p == AbstractC8638b.m37196e() ? objM9339p : Unit.f30640a;
        } catch (Throwable th) {
            this.f8214d = new C2389i(th, interfaceC8486c.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a, kotlin.coroutines.jvm.internal.InterfaceC7996e
    public InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.f8215e;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7995d, p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.f8214d;
        return coroutineContext == null ? C7991e.f30709a : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    protected Object invokeSuspend(Object obj) {
        Throwable thM35235d = C8208m.m35235d(obj);
        if (thM35235d != null) {
            this.f8214d = new C2389i(thM35235d, getContext());
        }
        InterfaceC8486c interfaceC8486c = this.f8215e;
        if (interfaceC8486c != null) {
            interfaceC8486c.resumeWith(obj);
        }
        return AbstractC8638b.m37196e();
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7995d, kotlin.coroutines.jvm.internal.AbstractC7992a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
