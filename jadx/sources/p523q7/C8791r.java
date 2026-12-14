package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.jni.ExpectedType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import p178O9.EnumC1888b;
import p259V6.C2676d;
import p384f7.EnumC6485a;

/* JADX INFO: renamed from: q7.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8791r extends AbstractC8792s {
    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25040d);
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ Object mo34121e(Object obj, C2676d c2676d, boolean z10) {
        return C8135a.m35036b(m37670g(obj, c2676d, z10));
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ Object mo34122f(Dynamic dynamic, C2676d c2676d, boolean z10) {
        return C8135a.m35036b(m37671h(dynamic, c2676d, z10));
    }

    /* JADX INFO: renamed from: g */
    public long m37670g(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        return AbstractC8136b.m35068i(((Double) value).doubleValue(), EnumC1888b.SECONDS);
    }

    /* JADX INFO: renamed from: h */
    public long m37671h(Dynamic value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getType() == ReadableType.Number) {
            return AbstractC8136b.m35068i(value.asDouble(), EnumC1888b.SECONDS);
        }
        throw new IllegalArgumentException("Expected a number, but received " + value.getType());
    }
}
