package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p357d7.C6020a;
import p384f7.EnumC6485a;
import p462l8.C8206k;
import p535r7.C8883c;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: q7.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8758P extends AbstractC8792s {

    /* JADX INFO: renamed from: a */
    private final C8884d f32810a;

    /* JADX INFO: renamed from: b */
    private final List f32811b;

    public C8758P(InterfaceC8764W converterProvider, C8884d pairType) {
        List listM;
        List listM2;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(pairType, "pairType");
        this.f32810a = pairType;
        InterfaceC8881a interfaceC8881aM38010c = pairType.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) pairType.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i10 = 0;
            for (Object obj : listM38005d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(pairType, i10)));
                i10 = i11;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        Object objL0 = CollectionsKt.m34290l0(listM, 0);
        if (objL0 == null) {
            throw new IllegalArgumentException("The pair type should contain the type of the first parameter.");
        }
        InterfaceC6298b interfaceC6298bMo37518a = converterProvider.mo37518a((C8884d) objL0);
        C8884d c8884d = this.f32810a;
        InterfaceC8881a interfaceC8881aM38010c2 = c8884d.m38010c();
        if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.b) {
            listM2 = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.a) {
            List listM38005d2 = ((InterfaceC8881a.a) c8884d.m38010c()).m38005d();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM38005d2, 10));
            int i12 = 0;
            for (Object obj2 : listM38005d2) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList2.add(new C8884d((InterfaceC8881a) obj2, new C8883c(c8884d, i12)));
                i12 = i13;
            }
            listM2 = arrayList2;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c2, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM2 = CollectionsKt.m34527m();
        }
        Object objL1 = CollectionsKt.m34290l0(listM2, 1);
        if (objL1 == null) {
            throw new IllegalArgumentException("The pair type should contain the type of the second parameter.");
        }
        this.f32811b = CollectionsKt.m34530p(interfaceC6298bMo37518a, converterProvider.mo37518a((C8884d) objL1));
    }

    /* JADX INFO: renamed from: i */
    private final Object m37521i(C2676d c2676d, ReadableArray readableArray, int i10, boolean z10) {
        List listM;
        Dynamic dynamic = readableArray.getDynamic(i10);
        try {
            Object objMo26960a = ((InterfaceC6298b) this.f32811b.get(i10)).mo26960a(dynamic, c2676d, z10);
            dynamic.recycle();
            return objMo26960a;
        } catch (Throwable th) {
            try {
                CodedException codedException = th instanceof CodedException ? (CodedException) th : th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                C8884d c8884d = this.f32810a;
                C8884d c8884d2 = this.f32810a;
                InterfaceC8881a interfaceC8881aM38010c = c8884d2.m38010c();
                if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
                    listM = CollectionsKt.m34527m();
                } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
                    List listM38005d = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
                    listM = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
                    int i11 = 0;
                    for (Object obj : listM38005d) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.m34537w();
                        }
                        listM.add(new C8884d((InterfaceC8881a) obj, new C8883c(c8884d2, i11)));
                        i11 = i12;
                    }
                } else {
                    if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                        throw new C8206k();
                    }
                    listM = CollectionsKt.m34527m();
                }
                throw new C6020a(c8884d, (C8884d) listM.get(i10), dynamic.getType(), codedException);
            } catch (Throwable th2) {
                dynamic.recycle();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private final Pair m37522l(ReadableArray readableArray, C2676d c2676d, boolean z10) {
        return new Pair(m37521i(c2676d, readableArray, 0, z10), m37521i(c2676d, readableArray, 1, z10));
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(new SingleType(EnumC6485a.f25048r, null, 2, null));
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Pair mo34121e(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value instanceof ReadableArray ? m37522l((ReadableArray) value, c2676d, z10) : (Pair) value;
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Pair mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        ReadableArray readableArrayAsArray = value.asArray();
        if (readableArrayAsArray != null) {
            return m37522l(readableArrayAsArray, c2676d, z10);
        }
        throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
    }
}
