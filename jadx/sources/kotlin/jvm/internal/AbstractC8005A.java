package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8071k;

/* JADX INFO: renamed from: kotlin.jvm.internal.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8005A extends AbstractC8022d implements InterfaceC8071k {
    private final boolean syntheticJavaProperty;

    public AbstractC8005A() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.AbstractC8022d
    public InterfaceC8063c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8005A) {
            AbstractC8005A abstractC8005A = (AbstractC8005A) obj;
            return getOwner().equals(abstractC8005A.getOwner()) && getName().equals(abstractC8005A.getName()) && getSignature().equals(abstractC8005A.getSignature()) && Intrinsics.m34617b(getBoundReceiver(), abstractC8005A.getBoundReceiver());
        }
        if (obj instanceof InterfaceC8071k) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC8071k
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // kotlin.reflect.InterfaceC8071k
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        InterfaceC8063c interfaceC8063cCompute = compute();
        if (interfaceC8063cCompute != this) {
            return interfaceC8063cCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC8022d
    public InterfaceC8071k getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (InterfaceC8071k) super.getReflected();
    }

    public AbstractC8005A(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }
}
