package p288Y;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p226S9.InterfaceC2322b;
import p240U.InterfaceC2428i;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2893d implements InterfaceC2428i {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2428i f10375a;

    /* JADX INFO: renamed from: Y.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f10376a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f10377b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function2 f10378c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f10378c = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC2895f abstractC2895f, InterfaceC8486c interfaceC8486c) {
            return ((a) create(abstractC2895f, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(this.f10378c, interfaceC8486c);
            aVar.f10377b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10376a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC2895f abstractC2895f = (AbstractC2895f) this.f10377b;
                Function2 function2 = this.f10378c;
                this.f10376a = 1;
                obj = function2.invoke(abstractC2895f, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            AbstractC2895f abstractC2895f2 = (AbstractC2895f) obj;
            Intrinsics.m34620e(abstractC2895f2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((C2892c) abstractC2895f2).m11316g();
            return abstractC2895f2;
        }
    }

    public C2893d(InterfaceC2428i delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f10375a = delegate;
    }

    @Override // p240U.InterfaceC2428i
    /* JADX INFO: renamed from: a */
    public Object mo9392a(Function2 function2, InterfaceC8486c interfaceC8486c) {
        return this.f10375a.mo9392a(new a(function2, null), interfaceC8486c);
    }

    @Override // p240U.InterfaceC2428i
    public InterfaceC2322b getData() {
        return this.f10375a.getData();
    }
}
