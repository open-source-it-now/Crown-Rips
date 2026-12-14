package p523q7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.InterfaceC6298b;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p384f7.EnumC6485a;

/* JADX INFO: renamed from: q7.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8756N implements InterfaceC6298b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6298b f32809a;

    public C8756N(InterfaceC6298b innerConverter) {
        Intrinsics.checkNotNullParameter(innerConverter, "innerConverter");
        this.f32809a = innerConverter;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: a */
    public Object mo26960a(Object obj, C2676d c2676d, boolean z10) {
        if (obj == null) {
            return null;
        }
        boolean z11 = obj instanceof Dynamic;
        if (z11 && ((Dynamic) obj).isNull()) {
            return null;
        }
        return (!this.f32809a.mo26961b() || z10 || z11) ? this.f32809a.mo26960a(obj, c2676d, z10) : obj;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return this.f32809a.mo26961b();
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(new SingleType(EnumC6485a.f25032D, new ExpectedType[]{this.f32809a.mo26963c()}));
    }
}
