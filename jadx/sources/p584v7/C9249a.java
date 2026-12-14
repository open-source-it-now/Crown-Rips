package p584v7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.types.AbstractC6297a;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p384f7.EnumC6485a;

/* JADX INFO: renamed from: v7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9249a extends AbstractC6297a {
    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return true;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25036H);
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Serializable mo26962d(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (Serializable) value;
    }
}
