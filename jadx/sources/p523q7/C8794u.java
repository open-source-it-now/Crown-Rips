package p523q7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.AbstractC6297a;
import expo.modules.kotlin.types.EitherOfThree;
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

/* JADX INFO: renamed from: q7.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8794u extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final C8884d f32960a;

    /* JADX INFO: renamed from: b */
    private final C8884d f32961b;

    /* JADX INFO: renamed from: c */
    private final C8884d f32962c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6298b f32963d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6298b f32964e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6298b f32965f;

    /* JADX INFO: renamed from: g */
    private final ExpectedType f32966g;

    /* JADX INFO: renamed from: h */
    private final ExpectedType f32967h;

    /* JADX INFO: renamed from: i */
    private final ExpectedType f32968i;

    public C8794u(InterfaceC8764W converterProvider, C8884d eitherTypeDescriptor) {
        List listM;
        List listM2;
        List listM3;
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
        this.f32960a = (C8884d) objL0;
        InterfaceC8881a interfaceC8881aM38010c2 = eitherTypeDescriptor.m38010c();
        if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.b) {
            listM2 = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.a) {
            List listM38005d2 = ((InterfaceC8881a.a) eitherTypeDescriptor.m38010c()).m38005d();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM38005d2, 10));
            int i13 = 0;
            for (Object obj2 : listM38005d2) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList2.add(new C8884d((InterfaceC8881a) obj2, new C8883c(eitherTypeDescriptor, i13)));
                i13 = i14;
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
        this.f32961b = (C8884d) objL1;
        InterfaceC8881a interfaceC8881aM38010c3 = eitherTypeDescriptor.m38010c();
        if (interfaceC8881aM38010c3 instanceof InterfaceC8881a.b) {
            listM3 = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c3 instanceof InterfaceC8881a.a) {
            List listM38005d3 = ((InterfaceC8881a.a) eitherTypeDescriptor.m38010c()).m38005d();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(listM38005d3, 10));
            for (Object obj3 : listM38005d3) {
                int i15 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList3.add(new C8884d((InterfaceC8881a) obj3, new C8883c(eitherTypeDescriptor, i10)));
                i10 = i15;
            }
            listM3 = arrayList3;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c3, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM3 = CollectionsKt.m34527m();
        }
        Object objL2 = CollectionsKt.m34290l0(listM3, 2);
        if (objL2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C8884d c8884d = (C8884d) objL2;
        this.f32962c = c8884d;
        InterfaceC6298b interfaceC6298bMo37518a = converterProvider.mo37518a(this.f32960a);
        this.f32963d = interfaceC6298bMo37518a;
        InterfaceC6298b interfaceC6298bMo37518a2 = converterProvider.mo37518a(this.f32961b);
        this.f32964e = interfaceC6298bMo37518a2;
        InterfaceC6298b interfaceC6298bMo37518a3 = converterProvider.mo37518a(c8884d);
        this.f32965f = interfaceC6298bMo37518a3;
        this.f32966g = interfaceC6298bMo37518a.mo26963c();
        this.f32967h = interfaceC6298bMo37518a2.mo26963c();
        this.f32968i = interfaceC6298bMo37518a3.mo26963c();
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return ExpectedType.INSTANCE.m26862f(this.f32966g, this.f32967h, this.f32968i);
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public EitherOfThree mo26962d(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        List listP = CollectionsKt.m34530p(this.f32960a, this.f32961b, this.f32962c);
        return new EitherOfThree(value, CollectionsKt.m34268W0(AbstractC8797x.m37678d(value, c2676d, CollectionsKt.m34530p(AbstractC8213r.m35247a(this.f32966g, this.f32963d), AbstractC8213r.m35247a(this.f32967h, this.f32964e), AbstractC8213r.m35247a(this.f32968i, this.f32965f)), listP)), listP);
    }
}
