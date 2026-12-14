package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p357d7.C6020a;
import p462l8.C8206k;
import p535r7.C8883c;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: q7.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8754L extends AbstractC8792s {

    /* JADX INFO: renamed from: a */
    private final C8884d f32806a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6298b f32807b;

    public C8754L(InterfaceC8764W converterProvider, C8884d mapType) {
        List listM;
        List listM2;
        List listM3;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.f32806a = mapType;
        InterfaceC8881a interfaceC8881aM38010c = mapType.m38010c();
        int i10 = 0;
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) mapType.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i11 = 0;
            for (Object obj : listM38005d) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(mapType, i11)));
                i11 = i12;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        if (Intrinsics.m34617b(((C8884d) CollectionsKt.m34288j0(listM)).m38010c().mo38003b(), String.class)) {
            C8884d c8884d = this.f32806a;
            InterfaceC8881a interfaceC8881aM38010c2 = c8884d.m38010c();
            if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.b) {
                listM2 = CollectionsKt.m34527m();
            } else if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.a) {
                List listM38005d2 = ((InterfaceC8881a.a) c8884d.m38010c()).m38005d();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM38005d2, 10));
                for (Object obj2 : listM38005d2) {
                    int i13 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.m34537w();
                    }
                    arrayList2.add(new C8884d((InterfaceC8881a) obj2, new C8883c(c8884d, i10)));
                    i10 = i13;
                }
                listM2 = arrayList2;
            } else {
                if (!Intrinsics.m34617b(interfaceC8881aM38010c2, InterfaceC8881a.c.f33256a)) {
                    throw new C8206k();
                }
                listM2 = CollectionsKt.m34527m();
            }
            Object objL0 = CollectionsKt.m34290l0(listM2, 1);
            if (objL0 == null) {
                throw new IllegalArgumentException("The map type should contain the key type.");
            }
            this.f32807b = converterProvider.mo37518a((C8884d) objL0);
            return;
        }
        C8884d c8884d2 = this.f32806a;
        InterfaceC8881a interfaceC8881aM38010c3 = c8884d2.m38010c();
        if (interfaceC8881aM38010c3 instanceof InterfaceC8881a.b) {
            listM3 = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c3 instanceof InterfaceC8881a.a) {
            List listM38005d3 = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
            listM3 = new ArrayList(CollectionsKt.m34538x(listM38005d3, 10));
            for (Object obj3 : listM38005d3) {
                int i14 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                listM3.add(new C8884d((InterfaceC8881a) obj3, new C8883c(c8884d2, i10)));
                i10 = i14;
            }
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c3, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM3 = CollectionsKt.m34527m();
        }
        throw new IllegalArgumentException(("The map key type should be String, but received " + CollectionsKt.m34288j0(listM3) + ".").toString());
    }

    /* JADX INFO: renamed from: k */
    private final Map m37515k(ReadableMap readableMap, C2676d c2676d, boolean z10) {
        List listM;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, Object>> entryIterator = readableMap.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            String key = next.getKey();
            DynamicFromObject dynamicFromObject = new DynamicFromObject(next.getValue());
            try {
                linkedHashMap.put(key, this.f32807b.mo26960a(dynamicFromObject, c2676d, z10));
                Unit unit = Unit.f30640a;
                dynamicFromObject.recycle();
            } catch (Throwable th) {
                try {
                    CodedException codedException = th instanceof CodedException ? (CodedException) th : th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                    C8884d c8884d = this.f32806a;
                    C8884d c8884d2 = this.f32806a;
                    InterfaceC8881a interfaceC8881aM38010c = c8884d2.m38010c();
                    if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
                        listM = CollectionsKt.m34527m();
                    } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
                        List listM38005d = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
                        listM = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
                        int i10 = 0;
                        for (Object obj : listM38005d) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.m34537w();
                            }
                            listM.add(new C8884d((InterfaceC8881a) obj, new C8883c(c8884d2, i10)));
                            i10 = i11;
                        }
                    } else {
                        if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                            throw new C8206k();
                        }
                        listM = CollectionsKt.m34527m();
                    }
                    throw new C6020a(c8884d, (C8884d) listM.get(1), dynamicFromObject.getType(), codedException);
                } catch (Throwable th2) {
                    dynamicFromObject.recycle();
                    throw th2;
                }
            }
        }
        return linkedHashMap;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return this.f32807b.mo26961b();
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return ExpectedType.INSTANCE.m26860d(this.f32807b.mo26963c());
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Map mo34121e(Object value, C2676d c2676d, boolean z10) throws C6020a {
        CodedException unexpectedException;
        CodedException codedException;
        List listM;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f32807b.mo26961b() && !z10) {
            return (Map) value;
        }
        Map map = (Map) value;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value2 = entry.getValue();
            try {
                linkedHashMap.put(key, this.f32807b.mo26960a(value2, c2676d, z10));
            } catch (Throwable th) {
                if (th instanceof CodedException) {
                    codedException = (CodedException) th;
                } else {
                    if (th instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    codedException = unexpectedException;
                }
                C8884d c8884d = this.f32806a;
                C8884d c8884d2 = this.f32806a;
                InterfaceC8881a interfaceC8881aM38010c = c8884d2.m38010c();
                if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
                    listM = CollectionsKt.m34527m();
                } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
                    List listM38005d = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
                    listM = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
                    int i10 = 0;
                    for (Object obj : listM38005d) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.m34537w();
                        }
                        listM.add(new C8884d((InterfaceC8881a) obj, new C8883c(c8884d2, i10)));
                        i10 = i11;
                    }
                } else {
                    if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                        throw new C8206k();
                    }
                    listM = CollectionsKt.m34527m();
                }
                C8884d c8884d3 = (C8884d) listM.get(1);
                Intrinsics.m34619d(value2);
                throw new C6020a(c8884d, c8884d3, C8010F.m34599b(value2.getClass()), codedException);
            }
        }
        return linkedHashMap;
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Map mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        ReadableMap readableMapAsMap = value.asMap();
        if (readableMapAsMap != null) {
            return m37515k(readableMapAsMap, c2676d, z10);
        }
        throw new DynamicCastException(C8010F.m34599b(ReadableMap.class));
    }
}
