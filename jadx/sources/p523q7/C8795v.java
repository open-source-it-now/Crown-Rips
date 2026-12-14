package p523q7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.AbstractC6297a;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p535r7.C8883c;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: q7.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8795v extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final C8884d f32969a;

    /* JADX INFO: renamed from: b */
    private final C8884d f32970b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6298b f32971c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6298b f32972d;

    /* JADX INFO: renamed from: e */
    private final ExpectedType f32973e;

    /* JADX INFO: renamed from: f */
    private final ExpectedType f32974f;

    public C8795v(InterfaceC8764W converterProvider, C8884d eitherTypeDescriptor) {
        List listM;
        List listM2;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(eitherTypeDescriptor, "eitherTypeDescriptor");
        InterfaceC8881a interfaceC8881aM38010c = eitherTypeDescriptor.m38010c();
        int i10 = 0;
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) eitherTypeDescriptor.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i11 = 0;
            for (Object obj : listM38005d) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(eitherTypeDescriptor, i11)));
                i11 = i12;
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
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f32969a = (C8884d) objL0;
        InterfaceC8881a interfaceC8881aM38010c2 = eitherTypeDescriptor.m38010c();
        if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.b) {
            listM2 = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.a) {
            List listM38005d2 = ((InterfaceC8881a.a) eitherTypeDescriptor.m38010c()).m38005d();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM38005d2, 10));
            for (Object obj2 : listM38005d2) {
                int i13 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList2.add(new C8884d((InterfaceC8881a) obj2, new C8883c(eitherTypeDescriptor, i10)));
                i10 = i13;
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
            throw new IllegalArgumentException("Required value was null.");
        }
        C8884d c8884d = (C8884d) objL1;
        this.f32970b = c8884d;
        InterfaceC6298b interfaceC6298bMo37518a = converterProvider.mo37518a(this.f32969a);
        this.f32971c = interfaceC6298bMo37518a;
        InterfaceC6298b interfaceC6298bMo37518a2 = converterProvider.mo37518a(c8884d);
        this.f32972d = interfaceC6298bMo37518a2;
        this.f32973e = interfaceC6298bMo37518a.mo26963c();
        this.f32974f = interfaceC6298bMo37518a2.mo26963c();
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return ExpectedType.INSTANCE.m26862f(this.f32973e, this.f32974f);
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Either mo26962d(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        List listP = CollectionsKt.m34530p(this.f32969a, this.f32970b);
        return new Either(value, CollectionsKt.m34268W0(AbstractC8797x.m37678d(value, c2676d, CollectionsKt.m34530p(AbstractC8213r.m35247a(this.f32973e, this.f32971c), AbstractC8213r.m35247a(this.f32974f, this.f32972d)), listP)), listP);
    }
}
