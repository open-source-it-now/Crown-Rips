package p462l8;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8221z implements Lazy, Serializable {

    /* JADX INFO: renamed from: a */
    private Function0 f31159a;

    /* JADX INFO: renamed from: b */
    private Object f31160b;

    public C8221z(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f31159a = initializer;
        this.f31160b = C8218w.f31156a;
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
        return this.f31160b != C8218w.f31156a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        if (this.f31160b == C8218w.f31156a) {
            Function0 function0 = this.f31159a;
            Intrinsics.m34619d(function0);
            this.f31160b = function0.invoke();
            this.f31159a = null;
        }
        return this.f31160b;
    }

    public String toString() {
        return mo34228d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
