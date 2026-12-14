package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p384f7.EnumC6485a;
import p462l8.C8206k;
import p523q7.InterfaceC8764W;
import p535r7.C8883c;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: expo.modules.kotlin.types.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6300d implements InterfaceC6298b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6298b f23957a;

    public C6300d(InterfaceC8764W converterProvider, C8884d typeDescriptor) {
        List listM;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        InterfaceC8881a interfaceC8881aM38010c = typeDescriptor.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) typeDescriptor.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i10 = 0;
            for (Object obj : listM38005d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(typeDescriptor, i10)));
                i10 = i11;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        Object objJ0 = CollectionsKt.m34288j0(listM);
        if (objJ0 == null) {
            throw new IllegalArgumentException("The ValueOrUndefined type should contain the argument type.");
        }
        this.f23957a = converterProvider.mo37518a((C8884d) objJ0);
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(new SingleType(EnumC6485a.f25033E, new ExpectedType[]{this.f23957a.mo26963c()}));
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ValueOrUndefined mo26960a(Object obj, C2676d c2676d, boolean z10) {
        return obj instanceof ValueOrUndefined.C6295b ? ValueOrUndefined.C6295b.f23955b : new ValueOrUndefined.C6296c(InterfaceC6298b.a.m26964a(this.f23957a, obj, c2676d, false, 4, null));
    }
}
