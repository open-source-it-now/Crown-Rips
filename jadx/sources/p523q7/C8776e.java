package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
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

/* JADX INFO: renamed from: q7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8776e extends AbstractC8792s {

    /* JADX INFO: renamed from: a */
    private final C8884d f32919a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6298b f32920b;

    public C8776e(InterfaceC8764W converterProvider, C8884d arrayType) {
        List listM;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        this.f32919a = arrayType;
        InterfaceC8881a interfaceC8881aM38010c = arrayType.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) arrayType.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i10 = 0;
            for (Object obj : listM38005d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(arrayType, i10)));
                i10 = i11;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull(listM);
        if (objFirstOrNull == null) {
            throw new IllegalArgumentException("The array type should contain the type of the elements.");
        }
        this.f32920b = converterProvider.mo37518a((C8884d) objFirstOrNull);
    }

    /* JADX INFO: renamed from: k */
    private final Object[] m37629k(int i10) {
        List listM;
        C8884d c8884d = this.f32919a;
        InterfaceC8881a interfaceC8881aM38010c = c8884d.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) c8884d.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i11 = 0;
            for (Object obj : listM38005d) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(c8884d, i11)));
                i11 = i12;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        Object objNewInstance = Array.newInstance((Class<?>) AbstractC8784k.m37640a(((C8884d) CollectionsKt.m34288j0(listM)).m38010c().mo38003b()), i10);
        Intrinsics.m34620e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return (Object[]) objNewInstance;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return this.f32920b.mo26961b();
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return ExpectedType.INSTANCE.m26857a(this.f32920b.mo26963c());
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Object[] mo34121e(Object value, C2676d c2676d, boolean z10) throws C6020a {
        CodedException unexpectedException;
        CodedException codedException;
        List listM;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f32920b.mo26961b() && !z10) {
            return (Object[]) value;
        }
        Object[] objArr = (Object[]) value;
        ArrayList arrayList = new ArrayList(objArr.length);
        int i10 = 0;
        for (Object obj : objArr) {
            try {
                arrayList.add(this.f32920b.mo26960a(obj, c2676d, z10));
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
                C8884d c8884d = this.f32919a;
                C8884d c8884d2 = this.f32919a;
                InterfaceC8881a interfaceC8881aM38010c = c8884d2.m38010c();
                if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
                    listM = CollectionsKt.m34527m();
                } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
                    List listM38005d = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
                    listM = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
                    for (Object obj2 : listM38005d) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.m34537w();
                        }
                        listM.add(new C8884d((InterfaceC8881a) obj2, new C8883c(c8884d2, i10)));
                        i10 = i11;
                    }
                } else {
                    if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                        throw new C8206k();
                    }
                    listM = CollectionsKt.m34527m();
                }
                C8884d c8884d3 = (C8884d) CollectionsKt.m34288j0(listM);
                Intrinsics.m34619d(obj);
                throw new C6020a(c8884d, c8884d3, C8010F.m34599b(obj.getClass()), codedException);
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object[] mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
        List listM;
        Intrinsics.checkNotNullParameter(value, "value");
        ReadableArray readableArrayAsArray = value.asArray();
        if (readableArrayAsArray == null) {
            throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
        }
        Object[] objArrM37629k = m37629k(readableArrayAsArray.size());
        int size = readableArrayAsArray.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Dynamic dynamic = readableArrayAsArray.getDynamic(i11);
            try {
                Object objMo26960a = this.f32920b.mo26960a(dynamic, c2676d, z10);
                dynamic.recycle();
                objArrM37629k[i11] = objMo26960a;
            } catch (Throwable th) {
                try {
                    CodedException codedException = th instanceof CodedException ? (CodedException) th : th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                    C8884d c8884d = this.f32919a;
                    C8884d c8884d2 = this.f32919a;
                    InterfaceC8881a interfaceC8881aM38010c = c8884d2.m38010c();
                    if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
                        listM = CollectionsKt.m34527m();
                    } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
                        List listM38005d = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
                        listM = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
                        for (Object obj : listM38005d) {
                            int i12 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.m34537w();
                            }
                            listM.add(new C8884d((InterfaceC8881a) obj, new C8883c(c8884d2, i10)));
                            i10 = i12;
                        }
                    } else {
                        if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                            throw new C8206k();
                        }
                        listM = CollectionsKt.m34527m();
                    }
                    throw new C6020a(c8884d, (C8884d) CollectionsKt.m34288j0(listM), dynamic.getType(), codedException);
                } catch (Throwable th2) {
                    dynamic.recycle();
                    throw th2;
                }
            }
        }
        return objArrM37629k;
    }
}
