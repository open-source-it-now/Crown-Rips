package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8067g;

/* JADX INFO: renamed from: kotlin.jvm.internal.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8028j extends AbstractC8022d implements InterfaceC8027i, InterfaceC8067g {
    private final int arity;
    private final int flags;

    public AbstractC8028j(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }

    @Override // kotlin.jvm.internal.AbstractC8022d
    protected InterfaceC8063c computeReflected() {
        return C8010F.m34598a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8028j) {
            AbstractC8028j abstractC8028j = (AbstractC8028j) obj;
            return getName().equals(abstractC8028j.getName()) && getSignature().equals(abstractC8028j.getSignature()) && this.flags == abstractC8028j.flags && this.arity == abstractC8028j.arity && Intrinsics.m34617b(getBoundReceiver(), abstractC8028j.getBoundReceiver()) && Intrinsics.m34617b(getOwner(), abstractC8028j.getOwner());
        }
        if (obj instanceof InterfaceC8067g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC8027i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC8067g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.InterfaceC8067g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.reflect.InterfaceC8067g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.InterfaceC8067g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC8022d, kotlin.reflect.InterfaceC8063c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC8063c interfaceC8063cCompute = compute();
        if (interfaceC8063cCompute != this) {
            return interfaceC8063cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC8022d
    public InterfaceC8067g getReflected() {
        return (InterfaceC8067g) super.getReflected();
    }
}
