package p489o0;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3772a;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3784m;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3785n;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3786o;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p477n0.AbstractC8319b;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8395a {

    /* JADX INFO: renamed from: a */
    public static final b f31795a = new b(null);

    /* JADX INFO: renamed from: o0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractC8395a {

        /* JADX INFO: renamed from: b */
        private final AbstractC3773b f31796b;

        /* JADX INFO: renamed from: o0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9631a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31797a;

            C9631a(AbstractC3772a abstractC3772a, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new C9631a(null, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9631a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31797a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    AbstractC3773b abstractC3773b = a.this.f31796b;
                    this.f31797a = 1;
                    if (abstractC3773b.mo16358a(null, this) == objE) {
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

        /* JADX INFO: renamed from: o0.a$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31799a;

            b(InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new b(interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31799a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                    return obj;
                }
                AbstractC8209n.m35242b(obj);
                AbstractC3773b abstractC3773b = a.this.f31796b;
                this.f31799a = 1;
                Object objMo16359b = abstractC3773b.mo16359b(this);
                return objMo16359b == objE ? objE : objMo16359b;
            }
        }

        /* JADX INFO: renamed from: o0.a$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31801a;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Uri f31803c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ InputEvent f31804d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Uri uri, InputEvent inputEvent, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f31803c = uri;
                this.f31804d = inputEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new c(this.f31803c, this.f31804d, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31801a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    AbstractC3773b abstractC3773b = a.this.f31796b;
                    Uri uri = this.f31803c;
                    InputEvent inputEvent = this.f31804d;
                    this.f31801a = 1;
                    if (abstractC3773b.mo16360c(uri, inputEvent, this) == objE) {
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

        /* JADX INFO: renamed from: o0.a$a$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class d extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31805a;

            d(AbstractC3784m abstractC3784m, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new d(null, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31805a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    AbstractC3773b abstractC3773b = a.this.f31796b;
                    this.f31805a = 1;
                    if (abstractC3773b.mo16361d(null, this) == objE) {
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

        /* JADX INFO: renamed from: o0.a$a$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class e extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31807a;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Uri f31809c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(Uri uri, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f31809c = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new e(this.f31809c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((e) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31807a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    AbstractC3773b abstractC3773b = a.this.f31796b;
                    Uri uri = this.f31809c;
                    this.f31807a = 1;
                    if (abstractC3773b.mo16362e(uri, this) == objE) {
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

        /* JADX INFO: renamed from: o0.a$a$f */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class f extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31810a;

            f(AbstractC3785n abstractC3785n, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new f(null, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((f) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31810a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    AbstractC3773b abstractC3773b = a.this.f31796b;
                    this.f31810a = 1;
                    if (abstractC3773b.mo16363f(null, this) == objE) {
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

        /* JADX INFO: renamed from: o0.a$a$g */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class g extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f31812a;

            g(AbstractC3786o abstractC3786o, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return a.this.new g(null, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((g) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f31812a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    AbstractC3773b abstractC3773b = a.this.f31796b;
                    this.f31812a = 1;
                    if (abstractC3773b.mo16364g(null, this) == objE) {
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

        public a(AbstractC3773b mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.f31796b = mMeasurementManager;
        }

        @Override // p489o0.AbstractC8395a
        /* JADX INFO: renamed from: b */
        public ListenableFuture mo36260b() {
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // p489o0.AbstractC8395a
        /* JADX INFO: renamed from: c */
        public ListenableFuture mo36261c(Uri trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new e(trigger, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: e */
        public ListenableFuture m36263e(AbstractC3772a deletionRequest) {
            Intrinsics.checkNotNullParameter(deletionRequest, "deletionRequest");
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new C9631a(deletionRequest, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: f */
        public ListenableFuture m36264f(Uri attributionSource, InputEvent inputEvent) {
            Intrinsics.checkNotNullParameter(attributionSource, "attributionSource");
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new c(attributionSource, inputEvent, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: g */
        public ListenableFuture m36265g(AbstractC3784m request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new d(request, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: h */
        public ListenableFuture m36266h(AbstractC3785n request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new f(request, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: i */
        public ListenableFuture m36267i(AbstractC3786o request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return AbstractC8319b.m35819c(AbstractC2007k.m7753b(AbstractC1958P.m7654a(C1995f0.m7738a()), null, null, new g(request, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: o0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC8395a m36268a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC3773b abstractC3773bM16365a = AbstractC3773b.f15020a.m16365a(context);
            if (abstractC3773bM16365a != null) {
                return new a(abstractC3773bM16365a);
            }
            return null;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC8395a m36259a(Context context) {
        return f31795a.m36268a(context);
    }

    /* JADX INFO: renamed from: b */
    public abstract ListenableFuture mo36260b();

    /* JADX INFO: renamed from: c */
    public abstract ListenableFuture mo36261c(Uri uri);
}
