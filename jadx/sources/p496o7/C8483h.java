package p496o7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.AbstractC6297a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p357d7.C6035p;
import p462l8.C8206k;
import p535r7.C8883c;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: o7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8483h extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final C8884d f32174a;

    /* JADX INFO: renamed from: b */
    private final C8481f f32175b;

    public C8483h(C8884d typeDescriptor) {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f32174a = typeDescriptor;
        this.f32175b = new C8481f(typeDescriptor);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m36671e(SharedRef sharedRef) {
        List listM;
        if (!Intrinsics.m34617b(this.f32174a.m38010c().mo38003b(), SharedRef.class)) {
            return this.f32174a.m38010c().mo38003b().isAssignableFrom(sharedRef.getClass());
        }
        C8884d c8884d = this.f32174a;
        InterfaceC8881a interfaceC8881aM38010c = c8884d.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) c8884d.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i10 = 0;
            for (Object obj : listM38005d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(c8884d, i10)));
                i10 = i11;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        C8884d c8884d2 = (C8884d) CollectionsKt.m34288j0(listM);
        if (Intrinsics.m34617b(c8884d2.m38010c(), InterfaceC8881a.c.f33256a)) {
            return true;
        }
        return c8884d2.m38010c().mo38003b().isAssignableFrom(sharedRef.getRef().getClass());
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return this.f32175b.mo26961b();
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return this.f32175b.mo26963c();
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SharedRef mo26962d(Object value, C2676d c2676d, boolean z10) throws C6035p {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedRef sharedRef = (SharedRef) this.f32175b.mo26960a(value, c2676d, z10);
        if (m36671e(sharedRef)) {
            return sharedRef;
        }
        throw new C6035p(this.f32174a, sharedRef.getClass());
    }
}
