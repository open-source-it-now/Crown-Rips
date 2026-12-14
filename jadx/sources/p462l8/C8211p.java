package p462l8;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8211p implements Lazy, Serializable {

    /* JADX INFO: renamed from: a */
    private Function0 f31144a;

    /* JADX INFO: renamed from: b */
    private volatile Object f31145b;

    /* JADX INFO: renamed from: c */
    private final Object f31146c;

    public C8211p(Function0 initializer, Object obj) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f31144a = initializer;
        this.f31145b = C8218w.f31156a;
        this.f31146c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new C8198c(getValue());
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: d */
    public boolean mo34228d() {
        return this.f31145b != C8218w.f31156a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f31145b;
        C8218w c8218w = C8218w.f31156a;
        if (obj != c8218w) {
            return obj;
        }
        synchronized (this.f31146c) {
            objInvoke = this.f31145b;
            if (objInvoke == c8218w) {
                Function0 function0 = this.f31144a;
                Intrinsics.m34619d(function0);
                objInvoke = function0.invoke();
                this.f31145b = objInvoke;
                this.f31144a = null;
            }
        }
        return objInvoke;
    }

    public String toString() {
        return mo34228d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C8211p(Function0 function0, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? null : obj);
    }
}
