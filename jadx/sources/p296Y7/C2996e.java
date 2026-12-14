package p296Y7;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.InterfaceC5016x;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1951L0;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p248U7.InterfaceC2518b;
import p335b8.AbstractC4005e;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2996e extends AbstractC3001j {

    /* JADX INFO: renamed from: a */
    private final Context f10689a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f10690b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2518b.a f10691c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1956O f10692d;

    /* JADX INFO: renamed from: e */
    private final String f10693e;

    /* JADX INFO: renamed from: Y7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f10694a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5016x f10695b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2996e f10696c;

        /* JADX INFO: renamed from: Y7.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9546a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f10697a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC5016x f10698b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C2996e f10699c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9546a(InterfaceC5016x interfaceC5016x, C2996e c2996e, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f10698b = interfaceC5016x;
                this.f10699c = c2996e;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new C9546a(this.f10698b, this.f10699c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9546a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f10697a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                InterfaceC5016x interfaceC5016x = this.f10698b;
                WeakReference weakReference = this.f10699c.f10690b;
                AbstractC2998g.m11567b(interfaceC5016x, weakReference != null ? (Activity) weakReference.get() : null, "Restart from RecreateReactContextProcedure");
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC5016x interfaceC5016x, C2996e c2996e, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f10695b = interfaceC5016x;
            this.f10696c = c2996e;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new a(this.f10695b, this.f10696c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10694a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC1951L0 abstractC1951L0M7740c = C1995f0.m7740c();
                C9546a c9546a = new C9546a(this.f10695b, this.f10696c, null);
                this.f10694a = 1;
                if (AbstractC2003i.m7749g(abstractC1951L0M7740c, c9546a, this) == objE) {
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

    public C2996e(Context context, WeakReference weakReference, InterfaceC2518b.a callback, InterfaceC1956O procedureScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(procedureScope, "procedureScope");
        this.f10689a = context;
        this.f10690b = weakReference;
        this.f10691c = callback;
        this.f10692d = procedureScope;
        this.f10693e = "timer-recreate-react-context";
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: a */
    public String mo11545a() {
        return this.f10693e;
    }

    @Override // p296Y7.AbstractC3001j
    /* JADX INFO: renamed from: b */
    public Object mo11546b(AbstractC3001j.a aVar, InterfaceC8486c interfaceC8486c) {
        InterfaceC5016x interfaceC5016xM11566a = AbstractC2998g.m11566a(this.f10689a);
        if (interfaceC5016xM11566a == null) {
            this.f10691c.onFailure(new Exception("Could not reload application. Ensure you have passed the correct instance of ReactApplication into UpdatesController.initialize()."));
            return Unit.f30640a;
        }
        aVar.mo11606b(new AbstractC4005e.m());
        this.f10691c.onSuccess();
        AbstractC2007k.m7755d(this.f10692d, null, null, new a(interfaceC5016xM11566a, this, null), 3, null);
        aVar.mo11607c();
        aVar.onComplete();
        return Unit.f30640a;
    }
}
