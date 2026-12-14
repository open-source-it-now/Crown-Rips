package p477n0;

import androidx.concurrent.futures.AbstractC3508c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1971W;

/* JADX INFO: renamed from: n0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8319b {

    /* JADX INFO: renamed from: n0.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3508c.a f31524a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC1971W f31525b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3508c.a aVar, InterfaceC1971W interfaceC1971W) {
            super(1);
            this.f31524a = aVar;
            this.f31525b = interfaceC1971W;
        }

        /* JADX INFO: renamed from: a */
        public final void m35821a(Throwable th) {
            if (th == null) {
                this.f31524a.m14237b(this.f31525b.getCompleted());
            } else if (th instanceof CancellationException) {
                this.f31524a.m14238c();
            } else {
                this.f31524a.m14239e(th);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m35821a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ListenableFuture m35818b(final InterfaceC1971W interfaceC1971W, final Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC1971W, "<this>");
        ListenableFuture listenableFutureM14234a = AbstractC3508c.m14234a(new AbstractC3508c.c() { // from class: n0.a
            @Override // androidx.concurrent.futures.AbstractC3508c.c
            /* JADX INFO: renamed from: a */
            public final Object mo14240a(AbstractC3508c.a aVar) {
                return AbstractC8319b.m35820d(interfaceC1971W, obj, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureM14234a, "getFuture { completer ->…      }\n        tag\n    }");
        return listenableFutureM14234a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ListenableFuture m35819c(InterfaceC1971W interfaceC1971W, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m35818b(interfaceC1971W, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m35820d(InterfaceC1971W this_asListenableFuture, Object obj, AbstractC3508c.a completer) {
        Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(completer, "completer");
        this_asListenableFuture.invokeOnCompletion(new a(completer, this_asListenableFuture));
        return obj;
    }
}
