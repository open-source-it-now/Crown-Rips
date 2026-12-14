package p105I8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p449k9.C7918b;
import p449k9.C7922f;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: I8.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0999s {

    /* JADX INFO: renamed from: a */
    public static final C0999s f3256a = new C0999s();

    /* JADX INFO: renamed from: b */
    private static final Set f3257b;

    /* JADX INFO: renamed from: c */
    private static final Set f3258c;

    /* JADX INFO: renamed from: d */
    private static final HashMap f3259d;

    /* JADX INFO: renamed from: e */
    private static final HashMap f3260e;

    /* JADX INFO: renamed from: f */
    private static final HashMap f3261f;

    /* JADX INFO: renamed from: g */
    private static final Set f3262g;

    static {
        EnumC0998r[] enumC0998rArrValues = EnumC0998r.values();
        ArrayList arrayList = new ArrayList(enumC0998rArrValues.length);
        for (EnumC0998r enumC0998r : enumC0998rArrValues) {
            arrayList.add(enumC0998r.m3838d());
        }
        f3257b = CollectionsKt.m34272Y0(arrayList);
        EnumC0997q[] enumC0997qArrValues = EnumC0997q.values();
        ArrayList arrayList2 = new ArrayList(enumC0997qArrValues.length);
        for (EnumC0997q enumC0997q : enumC0997qArrValues) {
            arrayList2.add(enumC0997q.m3834b());
        }
        f3258c = CollectionsKt.m34272Y0(arrayList2);
        f3259d = new HashMap();
        f3260e = new HashMap();
        f3261f = AbstractC7944L.m34335k(AbstractC8213r.m35247a(EnumC0997q.f3239c, C7922f.m34180f("ubyteArrayOf")), AbstractC8213r.m35247a(EnumC0997q.f3240d, C7922f.m34180f("ushortArrayOf")), AbstractC8213r.m35247a(EnumC0997q.f3241e, C7922f.m34180f("uintArrayOf")), AbstractC8213r.m35247a(EnumC0997q.f3242f, C7922f.m34180f("ulongArrayOf")));
        EnumC0998r[] enumC0998rArrValues2 = EnumC0998r.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC0998r enumC0998r2 : enumC0998rArrValues2) {
            linkedHashSet.add(enumC0998r2.m3836b().m34141h());
        }
        f3262g = linkedHashSet;
        for (EnumC0998r enumC0998r3 : EnumC0998r.values()) {
            f3259d.put(enumC0998r3.m3836b(), enumC0998r3.m3837c());
            f3260e.put(enumC0998r3.m3837c(), enumC0998r3.m3836b());
        }
    }

    private C0999s() {
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3839d(AbstractC0367S type) {
        InterfaceC1399h interfaceC1399hMo267q;
        Intrinsics.checkNotNullParameter(type, "type");
        if (AbstractC0354J0.m1362w(type) || (interfaceC1399hMo267q = type.mo1242L0().mo267q()) == null) {
            return false;
        }
        return f3256a.m3842c(interfaceC1399hMo267q);
    }

    /* JADX INFO: renamed from: a */
    public final C7918b m3840a(C7918b arrayClassId) {
        Intrinsics.checkNotNullParameter(arrayClassId, "arrayClassId");
        return (C7918b) f3259d.get(arrayClassId);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3841b(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f3262g.contains(name);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3842c(InterfaceC1409m descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        InterfaceC1409m interfaceC1409mMo230b = descriptor.mo230b();
        return (interfaceC1409mMo230b instanceof InterfaceC1373N) && Intrinsics.m34617b(((InterfaceC1373N) interfaceC1409mMo230b).mo5180d(), C0995o.f3102A) && f3257b.contains(descriptor.getName());
    }
}
