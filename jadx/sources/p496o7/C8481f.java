package p496o7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.types.AbstractC6297a;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p357d7.C6024e;
import p384f7.EnumC6485a;
import p535r7.C8884d;

/* JADX INFO: renamed from: o7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8481f extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final C8884d f32173a;

    public C8481f(C8884d typeDescriptor) {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f32173a = typeDescriptor;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25029A, EnumC6485a.f25041e);
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SharedObject mo26962d(Object value, C2676d c2676d, boolean z10) throws C6024e {
        Intrinsics.checkNotNullParameter(value, "value");
        int iM36651b = C8478c.m36651b(value instanceof Dynamic ? ((Dynamic) value).asInt() : ((Integer) value).intValue());
        if (c2676d == null) {
            throw new C6024e();
        }
        SharedObject sharedObjectM36655f = C8478c.m36655f(iM36651b, c2676d.m10346B());
        Intrinsics.m34620e(sharedObjectM36655f, "null cannot be cast to non-null type T of expo.modules.kotlin.sharedobjects.SharedObjectTypeConverter");
        return sharedObjectM36655f;
    }
}
