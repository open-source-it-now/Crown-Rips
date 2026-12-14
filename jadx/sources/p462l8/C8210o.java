package p462l8;

import androidx.concurrent.futures.AbstractC3507b;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8210o implements Lazy, Serializable {

    /* JADX INFO: renamed from: d */
    public static final a f31139d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final AtomicReferenceFieldUpdater f31140e = AtomicReferenceFieldUpdater.newUpdater(C8210o.class, Object.class, "b");

    /* JADX INFO: renamed from: a */
    private volatile Function0 f31141a;

    /* JADX INFO: renamed from: b */
    private volatile Object f31142b;

    /* JADX INFO: renamed from: c */
    private final Object f31143c;

    /* JADX INFO: renamed from: l8.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8210o(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f31141a = initializer;
        C8218w c8218w = C8218w.f31156a;
        this.f31142b = c8218w;
        this.f31143c = c8218w;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new C8198c(getValue());
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: d */
    public boolean mo34228d() {
        return this.f31142b != C8218w.f31156a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj = this.f31142b;
        C8218w c8218w = C8218w.f31156a;
        if (obj != c8218w) {
            return obj;
        }
        Function0 function0 = this.f31141a;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            if (AbstractC3507b.m14233a(f31140e, this, c8218w, objInvoke)) {
                this.f31141a = null;
                return objInvoke;
            }
        }
        return this.f31142b;
    }

    public String toString() {
        return mo34228d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
