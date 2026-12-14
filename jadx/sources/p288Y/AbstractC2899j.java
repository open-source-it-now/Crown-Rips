package p288Y;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p240U.InterfaceC2428i;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2899j {

    /* JADX INFO: renamed from: Y.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f10384a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f10385b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function2 f10386c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f10386c = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC2895f abstractC2895f, InterfaceC8486c interfaceC8486c) {
            return ((a) create(abstractC2895f, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(this.f10386c, interfaceC8486c);
            aVar.f10385b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10384a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C2892c c2892c = (C2892c) this.f10385b;
                AbstractC8209n.m35242b(obj);
                return c2892c;
            }
            AbstractC8209n.m35242b(obj);
            C2892c c2892cM11326d = ((AbstractC2895f) this.f10385b).m11326d();
            Function2 function2 = this.f10386c;
            this.f10385b = c2892cM11326d;
            this.f10384a = 1;
            return function2.invoke(c2892cM11326d, this) == objE ? objE : c2892cM11326d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m11343a(InterfaceC2428i interfaceC2428i, Function2 function2, InterfaceC8486c interfaceC8486c) {
        return interfaceC2428i.mo9392a(new a(function2, null), interfaceC8486c);
    }
}
