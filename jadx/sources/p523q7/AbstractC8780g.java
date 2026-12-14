package p523q7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.types.AbstractC6297a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p384f7.EnumC6485a;
import p511p7.InterfaceC8631j;

/* JADX INFO: renamed from: q7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8780g extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final Function1 f32925a;

    public AbstractC8780g(Function1 typedArrayWrapper) {
        Intrinsics.checkNotNullParameter(typedArrayWrapper, "typedArrayWrapper");
        this.f32925a = typedArrayWrapper;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25051u);
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC8631j mo26962d(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m37636f((JavaScriptTypedArray) value);
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC8631j m37636f(JavaScriptTypedArray value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (InterfaceC8631j) this.f32925a.invoke(value);
    }
}
