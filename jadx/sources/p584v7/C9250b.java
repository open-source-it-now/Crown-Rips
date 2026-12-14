package p584v7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.types.AbstractC6297a;
import expo.modules.kotlin.types.InterfaceC6298b;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;

/* JADX INFO: renamed from: v7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9250b extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6298b f34778a;

    public C9250b(InterfaceC6298b serializableTypeConverter) {
        Intrinsics.checkNotNullParameter(serializableTypeConverter, "serializableTypeConverter");
        this.f34778a = serializableTypeConverter;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return this.f34778a.mo26963c();
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Worklet mo26962d(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        Serializable serializable = (Serializable) this.f34778a.mo26960a(value, c2676d, z10);
        if (serializable == null) {
            throw new IllegalArgumentException("Cannot convert '" + value + "' to Serializable.");
        }
        if (serializable.getType() == Serializable.EnumC6289a.Worklet) {
            return new Worklet(serializable);
        }
        throw new IllegalArgumentException("Expected Serializable of type Worklet but got " + serializable.getType() + ".");
    }
}
