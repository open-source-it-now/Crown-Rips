package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.reflect.EnumC8078r;
import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8066f;
import kotlin.reflect.InterfaceC8070j;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.InterfaceC8076p;
import p597w8.C9304b;

/* JADX INFO: renamed from: kotlin.jvm.internal.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8022d implements InterfaceC8063c, Serializable {
    public static final Object NO_RECEIVER = a.f30748a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC8063c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: a */
        private static final a f30748a = new a();

        private a() {
        }

        private Object readResolve() {
            return f30748a;
        }
    }

    public AbstractC8022d() {
        this(NO_RECEIVER);
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC8063c compute() {
        InterfaceC8063c interfaceC8063c = this.reflected;
        if (interfaceC8063c != null) {
            return interfaceC8063c;
        }
        InterfaceC8063c interfaceC8063cComputeReflected = computeReflected();
        this.reflected = interfaceC8063cComputeReflected;
        return interfaceC8063cComputeReflected;
    }

    protected abstract InterfaceC8063c computeReflected();

    @Override // kotlin.reflect.InterfaceC8062b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public String getName() {
        return this.name;
    }

    public InterfaceC8066f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C8010F.m34600c(cls) : C8010F.m34599b(cls);
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public List<InterfaceC8070j> getParameters() {
        return getReflected().getParameters();
    }

    protected InterfaceC8063c getReflected() {
        InterfaceC8063c interfaceC8063cCompute = compute();
        if (interfaceC8063cCompute != this) {
            return interfaceC8063cCompute;
        }
        throw new C9304b();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public InterfaceC8075o getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public List<InterfaceC8076p> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public EnumC8078r getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected AbstractC8022d(Object obj) {
        this(obj, null, null, null, false);
    }

    protected AbstractC8022d(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
