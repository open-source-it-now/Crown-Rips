package p497o8;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8208m;
import p512p8.AbstractC8638b;
import p512p8.EnumC8637a;

/* JADX INFO: renamed from: o8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8489f implements InterfaceC8486c, InterfaceC7996e {

    /* JADX INFO: renamed from: b */
    private static final a f32178b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final AtomicReferenceFieldUpdater f32179c = AtomicReferenceFieldUpdater.newUpdater(C8489f.class, Object.class, "result");

    /* JADX INFO: renamed from: a */
    private final InterfaceC8486c f32180a;
    private volatile Object result;

    /* JADX INFO: renamed from: o8.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8489f(InterfaceC8486c delegate, Object obj) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f32180a = delegate;
        this.result = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m36674a() throws Throwable {
        Object obj = this.result;
        EnumC8637a enumC8637a = EnumC8637a.UNDECIDED;
        if (obj == enumC8637a) {
            if (AbstractC3507b.m14233a(f32179c, this, enumC8637a, AbstractC8638b.m37196e())) {
                return AbstractC8638b.m37196e();
            }
            obj = this.result;
        }
        if (obj == EnumC8637a.RESUMED) {
            return AbstractC8638b.m37196e();
        }
        if (obj instanceof C8208m.b) {
            throw ((C8208m.b) obj).f31138a;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC7996e
    public InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.f32180a;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        return this.f32180a.getContext();
    }

    @Override // p497o8.InterfaceC8486c
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC8637a enumC8637a = EnumC8637a.UNDECIDED;
            if (obj2 == enumC8637a) {
                if (AbstractC3507b.m14233a(f32179c, this, enumC8637a, obj)) {
                    return;
                }
            } else {
                if (obj2 != AbstractC8638b.m37196e()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (AbstractC3507b.m14233a(f32179c, this, AbstractC8638b.m37196e(), EnumC8637a.RESUMED)) {
                    this.f32180a.resumeWith(obj);
                    return;
                }
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.f32180a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8489f(InterfaceC8486c delegate) {
        this(delegate, EnumC8637a.UNDECIDED);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }
}
