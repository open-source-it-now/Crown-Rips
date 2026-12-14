package p447k7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8073m;
import kotlin.text.StringsKt;
import p031C6.AbstractC0324a;
import p045D8.AbstractC0464c;
import p057E8.AbstractC0551c;
import p259V6.C2676d;
import p357d7.C6031l;
import p357d7.C6032m;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.C8884d;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: k7.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7914i extends AbstractC7911f {

    /* JADX INFO: renamed from: d */
    private final Lazy f30483d;

    /* JADX INFO: renamed from: k7.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6298b f30484a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC7906a f30485b;

        /* JADX INFO: renamed from: c */
        private final boolean f30486c;

        public a(InterfaceC6298b typeConverter, InterfaceC7906a fieldAnnotation, boolean z10) {
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            Intrinsics.checkNotNullParameter(fieldAnnotation, "fieldAnnotation");
            this.f30484a = typeConverter;
            this.f30485b = fieldAnnotation;
            this.f30486c = z10;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC7906a m34130a() {
            return this.f30485b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC6298b m34131b() {
            return this.f30484a;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m34132c() {
            return this.f30486c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f30484a, aVar.f30484a) && Intrinsics.m34617b(this.f30485b, aVar.f30485b) && this.f30486c == aVar.f30486c;
        }

        public int hashCode() {
            return (((this.f30484a.hashCode() * 31) + this.f30485b.hashCode()) * 31) + Boolean.hashCode(this.f30486c);
        }

        public String toString() {
            return "PropertyDescriptor(typeConverter=" + this.f30484a + ", fieldAnnotation=" + this.f30485b + ", isRequired=" + this.f30486c + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7914i(final InterfaceC8764W converterProvider, final C8884d typeDescriptor) {
        super(converterProvider, typeDescriptor);
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f30483d = AbstractC8202g.m35228a(new Function0() { // from class: k7.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7914i.m34129g(typeDescriptor, converterProvider);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private final Map m34128f() {
        return (Map) this.f30483d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Map m34129g(C8884d c8884d, InterfaceC8764W interfaceC8764W) {
        Object objM35247a;
        Object next;
        Collection<InterfaceC8073m> collectionM1768b = AbstractC0464c.m1768b(AbstractC9303a.m39845e(c8884d.m38010c().mo38003b()));
        ArrayList arrayList = new ArrayList();
        for (InterfaceC8073m interfaceC8073m : collectionM1768b) {
            Iterator it = interfaceC8073m.getAnnotations().iterator();
            do {
                objM35247a = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((Annotation) next) instanceof InterfaceC7906a));
            InterfaceC7906a interfaceC7906a = (InterfaceC7906a) next;
            if (interfaceC7906a != null) {
                InterfaceC6298b interfaceC6298bMo37518a = interfaceC8764W.mo37518a(AbstractC8887g.m38013c(interfaceC8073m.getReturnType()));
                for (Object obj : interfaceC8073m.getAnnotations()) {
                    if (((Annotation) obj) instanceof InterfaceC7915j) {
                        objM35247a = obj;
                        break;
                    }
                }
                objM35247a = AbstractC8213r.m35247a(interfaceC8073m, new a(interfaceC6298bMo37518a, interfaceC7906a, ((InterfaceC7915j) objM35247a) != null));
            }
            if (objM35247a != null) {
                arrayList.add(objM35247a);
            }
        }
        return AbstractC7944L.m34342r(arrayList);
    }

    @Override // p447k7.AbstractC7911f
    /* JADX INFO: renamed from: a */
    public InterfaceC7910e mo34110a(Map map, C2676d c2676d, boolean z10) throws IllegalAccessException, C6032m, C6031l {
        CodedException unexpectedException;
        Intrinsics.checkNotNullParameter(map, "map");
        Object objMo11523a = m34119c(AbstractC9303a.m39845e(m34120d().m38010c().mo38003b())).mo11523a();
        for (Map.Entry entry : m34128f().entrySet()) {
            InterfaceC8073m interfaceC8073m = (InterfaceC8073m) entry.getKey();
            a aVar = (a) entry.getValue();
            String strKey = aVar.m34130a().key();
            if (StringsKt.m34894f0(strKey)) {
                strKey = null;
            }
            if (strKey == null) {
                strKey = interfaceC8073m.getName();
            }
            if (map.containsKey(strKey)) {
                Object objValueOf = map.get(strKey);
                if (objValueOf instanceof Number) {
                    InterfaceC8065e interfaceC8065eMo2694j = interfaceC8073m.getReturnType().mo2694j();
                    if (Intrinsics.m34617b(interfaceC8065eMo2694j, C8010F.m34599b(Integer.TYPE))) {
                        objValueOf = Integer.valueOf(((Number) objValueOf).intValue());
                    } else if (Intrinsics.m34617b(interfaceC8065eMo2694j, C8010F.m34599b(Long.TYPE))) {
                        objValueOf = Long.valueOf(((Number) objValueOf).longValue());
                    } else if (Intrinsics.m34617b(interfaceC8065eMo2694j, C8010F.m34599b(Float.TYPE))) {
                        objValueOf = Float.valueOf(((Number) objValueOf).floatValue());
                    } else {
                        objValueOf = Intrinsics.m34617b(interfaceC8065eMo2694j, C8010F.m34599b(Double.TYPE)) ? Double.valueOf(((Number) objValueOf).doubleValue()) : (Number) objValueOf;
                    }
                }
                Field fieldM2223b = AbstractC0551c.m2223b(interfaceC8073m);
                Intrinsics.m34619d(fieldM2223b);
                try {
                    Object objMo26960a = aVar.m34131b().mo26960a(objValueOf, c2676d, z10);
                    fieldM2223b.setAccessible(true);
                    fieldM2223b.set(objMo11523a, objMo26960a);
                } catch (Throwable th) {
                    if (th instanceof CodedException) {
                        unexpectedException = (CodedException) th;
                    } else if (th instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    throw new C6031l(interfaceC8073m.getName(), interfaceC8073m.getReturnType(), m34120d(), unexpectedException);
                }
            } else if (aVar.m34132c()) {
                throw new C6032m(interfaceC8073m);
            }
        }
        Intrinsics.m34620e(objMo11523a, "null cannot be cast to non-null type T of expo.modules.kotlin.records.ReflectionRecordConversionStrategy");
        return (InterfaceC7910e) objMo11523a;
    }

    @Override // p447k7.AbstractC7911f
    /* JADX INFO: renamed from: b */
    public InterfaceC7910e mo34111b(ReadableMap jsMap, C2676d c2676d, boolean z10) throws C6032m {
        Intrinsics.checkNotNullParameter(jsMap, "jsMap");
        Object objMo11523a = m34119c(AbstractC9303a.m39845e(m34120d().m38010c().mo38003b())).mo11523a();
        for (Map.Entry entry : m34128f().entrySet()) {
            InterfaceC8073m interfaceC8073m = (InterfaceC8073m) entry.getKey();
            a aVar = (a) entry.getValue();
            String strKey = aVar.m34130a().key();
            if (StringsKt.m34894f0(strKey)) {
                strKey = null;
            }
            if (strKey == null) {
                strKey = interfaceC8073m.getName();
            }
            if (jsMap.hasKey(strKey)) {
                Dynamic dynamic = jsMap.getDynamic(strKey);
                try {
                    Field fieldM2223b = AbstractC0551c.m2223b(interfaceC8073m);
                    Intrinsics.m34619d(fieldM2223b);
                    try {
                        Object objMo26960a = aVar.m34131b().mo26960a(dynamic, c2676d, z10);
                        fieldM2223b.setAccessible(true);
                        fieldM2223b.set(objMo11523a, objMo26960a);
                        Unit unit = Unit.f30640a;
                        dynamic.recycle();
                    } catch (Throwable th) {
                        throw new C6031l(interfaceC8073m.getName(), interfaceC8073m.getReturnType(), m34120d(), th instanceof CodedException ? (CodedException) th : th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th));
                    }
                } catch (Throwable th2) {
                    dynamic.recycle();
                    throw th2;
                }
            } else if (aVar.m34132c()) {
                throw new C6032m(interfaceC8073m);
            }
        }
        Intrinsics.m34620e(objMo11523a, "null cannot be cast to non-null type T of expo.modules.kotlin.records.ReflectionRecordConversionStrategy");
        return (InterfaceC7910e) objMo11523a;
    }
}
