package p447k7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p357d7.C6031l;
import p357d7.C6032m;
import p409h8.C6750h;
import p409h8.C6753k;
import p409h8.C6755m;
import p462l8.AbstractC8202g;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: k7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7909d extends AbstractC7911f {

    /* JADX INFO: renamed from: d */
    private final Lazy f30470d;

    /* JADX INFO: renamed from: k7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final String f30471a;

        /* JADX INFO: renamed from: b */
        private final C8884d f30472b;

        /* JADX INFO: renamed from: c */
        private final Function2 f30473c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC6298b f30474d;

        /* JADX INFO: renamed from: e */
        private final boolean f30475e;

        public a(String key, C8884d typeDescriptor, Function2 setter, InterfaceC6298b typeConverter, boolean z10) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
            Intrinsics.checkNotNullParameter(setter, "setter");
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            this.f30471a = key;
            this.f30472b = typeDescriptor;
            this.f30473c = setter;
            this.f30474d = typeConverter;
            this.f30475e = z10;
        }

        /* JADX INFO: renamed from: a */
        public final String m34113a() {
            return this.f30471a;
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m34114b() {
            return this.f30473c;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC6298b m34115c() {
            return this.f30474d;
        }

        /* JADX INFO: renamed from: d */
        public final C8884d m34116d() {
            return this.f30472b;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m34117e() {
            return this.f30475e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f30471a, aVar.f30471a) && Intrinsics.m34617b(this.f30472b, aVar.f30472b) && Intrinsics.m34617b(this.f30473c, aVar.f30473c) && Intrinsics.m34617b(this.f30474d, aVar.f30474d) && this.f30475e == aVar.f30475e;
        }

        public int hashCode() {
            return (((((((this.f30471a.hashCode() * 31) + this.f30472b.hashCode()) * 31) + this.f30473c.hashCode()) * 31) + this.f30474d.hashCode()) * 31) + Boolean.hashCode(this.f30475e);
        }

        public String toString() {
            return "PropertyDescriptor(key=" + this.f30471a + ", typeDescriptor=" + this.f30472b + ", setter=" + this.f30473c + ", typeConverter=" + this.f30474d + ", isRequired=" + this.f30475e + ")";
        }
    }

    /* JADX INFO: renamed from: k7.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function2 {
        b(Object obj) {
            super(2, obj, C6755m.class, "set", "set(Ljava/lang/Object;Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m34118b(Object p10, Object obj) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((C6755m) this.receiver).m29599e(p10, obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m34118b(obj, obj2);
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7909d(final InterfaceC8764W converterProvider, C8884d typeDescriptor) {
        super(converterProvider, typeDescriptor);
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f30470d = AbstractC8202g.m35228a(new Function0() { // from class: k7.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7909d.m34108i(this.f30468a, converterProvider);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private final List m34107h() {
        return (List) this.f30470d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final List m34108i(C7909d c7909d, InterfaceC8764W interfaceC8764W) {
        a aVar;
        C6750h c6750h;
        boolean z10;
        C6755m[] c6755mArrM29594a = c7909d.m34112g().m29594a();
        ArrayList arrayList = new ArrayList();
        for (C6755m c6755m : c6755mArrM29594a) {
            C6750h[] c6750hArrM29596b = c6755m.m29596b();
            int length = c6750hArrM29596b.length;
            int i10 = 0;
            while (true) {
                aVar = null;
                if (i10 >= length) {
                    c6750h = null;
                    break;
                }
                c6750h = c6750hArrM29596b[i10];
                if (Intrinsics.m34617b(c6750h.m29593b(), InterfaceC7906a.class)) {
                    break;
                }
                i10++;
            }
            if (c6750h != null) {
                Object orDefault = c6750h.m29592a().getOrDefault("key", c6755m.m29597c());
                Intrinsics.m34620e(orDefault, "null cannot be cast to non-null type kotlin.String");
                String strM29597c = (String) orDefault;
                if (strM29597c.length() == 0) {
                    strM29597c = c6755m.m29597c();
                }
                String str = strM29597c;
                C6750h[] c6750hArrM29596b2 = c6755m.m29596b();
                int length2 = c6750hArrM29596b2.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        z10 = false;
                        break;
                    }
                    if (Intrinsics.m34617b(c6750hArrM29596b2[i11].m29593b(), InterfaceC7915j.class)) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
                C8884d c8884d = new C8884d(AbstractC8888h.m38016a(c6755m.m29598d()), new Function0() { // from class: k7.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7909d.m34109j();
                    }
                });
                aVar = new a(str, c8884d, (Function2) C8015K.m34641f(new b(c6755m), 2), interfaceC8764W.mo37518a(c8884d), z10);
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final InterfaceC8075o m34109j() {
        throw new IllegalStateException("CT type can't be obtain as KType");
    }

    @Override // p447k7.AbstractC7911f
    /* JADX INFO: renamed from: a */
    public InterfaceC7910e mo34110a(Map map, C2676d c2676d, boolean z10) throws C6032m, C6031l {
        CodedException unexpectedException;
        Intrinsics.checkNotNullParameter(map, "map");
        Object objMo11523a = m34119c(AbstractC9303a.m39845e(m34120d().m38010c().mo38003b())).mo11523a();
        for (a aVar : m34107h()) {
            String strM34113a = aVar.m34113a();
            if (map.containsKey(strM34113a)) {
                Object objValueOf = map.get(strM34113a);
                if (objValueOf instanceof Number) {
                    Class clsMo38003b = aVar.m34116d().m38010c().mo38003b();
                    if (Intrinsics.m34617b(clsMo38003b, Integer.TYPE)) {
                        objValueOf = Integer.valueOf(((Number) objValueOf).intValue());
                    } else if (Intrinsics.m34617b(clsMo38003b, Long.TYPE)) {
                        objValueOf = Long.valueOf(((Number) objValueOf).longValue());
                    } else if (Intrinsics.m34617b(clsMo38003b, Float.TYPE)) {
                        objValueOf = Float.valueOf(((Number) objValueOf).floatValue());
                    } else {
                        objValueOf = Intrinsics.m34617b(clsMo38003b, Double.TYPE) ? Double.valueOf(((Number) objValueOf).doubleValue()) : (Number) objValueOf;
                    }
                }
                try {
                    aVar.m34114b().invoke(objMo11523a, aVar.m34115c().mo26960a(objValueOf, c2676d, z10));
                } catch (Throwable th) {
                    if (th instanceof CodedException) {
                        unexpectedException = (CodedException) th;
                    } else if (th instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    throw new C6031l(aVar.m34113a(), aVar.m34116d(), objValueOf, unexpectedException);
                }
            } else if (aVar.m34117e()) {
                throw new C6032m(strM34113a);
            }
        }
        Intrinsics.m34620e(objMo11523a, "null cannot be cast to non-null type T of expo.modules.kotlin.records.IntrospectableRecordConversionStrategy");
        return (InterfaceC7910e) objMo11523a;
    }

    @Override // p447k7.AbstractC7911f
    /* JADX INFO: renamed from: b */
    public InterfaceC7910e mo34111b(ReadableMap jsMap, C2676d c2676d, boolean z10) throws C6032m {
        Intrinsics.checkNotNullParameter(jsMap, "jsMap");
        Object objMo11523a = m34119c(AbstractC9303a.m39845e(m34120d().m38010c().mo38003b())).mo11523a();
        for (a aVar : m34107h()) {
            String strM34113a = aVar.m34113a();
            if (jsMap.hasKey(strM34113a)) {
                Dynamic dynamic = jsMap.getDynamic(strM34113a);
                try {
                    try {
                        aVar.m34114b().invoke(objMo11523a, aVar.m34115c().mo26960a(dynamic, c2676d, z10));
                        Unit unit = Unit.f30640a;
                        dynamic.recycle();
                    } catch (Throwable th) {
                        dynamic.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw new C6031l(aVar.m34113a(), aVar.m34116d(), m34120d(), th2 instanceof CodedException ? (CodedException) th2 : th2 instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th2).mo1228a(), ((AbstractC0324a) th2).getMessage(), ((AbstractC0324a) th2).getCause()) : new UnexpectedException(th2));
                }
            } else if (aVar.m34117e()) {
                throw new C6032m(strM34113a);
            }
        }
        Intrinsics.m34620e(objMo11523a, "null cannot be cast to non-null type T of expo.modules.kotlin.records.IntrospectableRecordConversionStrategy");
        return (InterfaceC7910e) objMo11523a;
    }

    /* JADX INFO: renamed from: g */
    public final C6753k m34112g() {
        C6753k c6753kMo38004c = m34120d().m38010c().mo38004c();
        if (c6753kMo38004c != null) {
            return c6753kMo38004c;
        }
        throw new IllegalArgumentException("Introspectable data is required for IntrospectableRecordConversionStrategy");
    }
}
