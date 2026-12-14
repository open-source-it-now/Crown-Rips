package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.InterfaceC6298b;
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

/* JADX INFO: renamed from: q7.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8753K extends AbstractC8792s {

    /* JADX INFO: renamed from: a */
    private final C8884d f32804a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6298b f32805b;

    public C8753K(InterfaceC8764W converterProvider, C8884d listType) {
        List listM;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(listType, "listType");
        this.f32804a = listType;
        InterfaceC8881a interfaceC8881aM38010c = listType.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) listType.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i10 = 0;
            for (Object obj : listM38005d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(listType, i10)));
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
            throw new IllegalArgumentException("The list type should contain the type of elements.");
        }
        this.f32805b = converterProvider.mo37518a((C8884d) objJ0);
    }

    /* JADX INFO: renamed from: k */
    private final List m37510k(ReadableArray readableArray, C2676d c2676d, boolean z10) {
        List listM;
        int size = readableArray.size();
        ArrayList arrayList = new ArrayList(size);
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Dynamic dynamic = readableArray.getDynamic(i11);
            try {
                Object objMo26960a = this.f32805b.mo26960a(dynamic, c2676d, z10);
                dynamic.recycle();
                arrayList.add(objMo26960a);
            } catch (Throwable th) {
                try {
                    CodedException codedException = th instanceof CodedException ? (CodedException) th : th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                    C8884d c8884d = this.f32804a;
                    C8884d c8884d2 = this.f32804a;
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
        return arrayList;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return this.f32805b.mo26961b();
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return ExpectedType.INSTANCE.m26859c(this.f32805b.mo26963c());
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public List mo34121e(Object value, C2676d c2676d, boolean z10) throws C6020a {
        CodedException unexpectedException;
        CodedException codedException;
        List listM;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f32805b.mo26961b() && !z10) {
            return (List) value;
        }
        List list = (List) value;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        for (Object obj : list) {
            try {
                arrayList.add(this.f32805b.mo26960a(obj, c2676d, z10));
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
                C8884d c8884d = this.f32804a;
                C8884d c8884d2 = this.f32804a;
                InterfaceC8881a interfaceC8881aM38010c = c8884d2.m38010c();
                if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
                    listM = CollectionsKt.m34527m();
                } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
                    List listM38005d = ((InterfaceC8881a.a) c8884d2.m38010c()).m38005d();
                    listM = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
                    int i10 = 0;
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
        return arrayList;
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public List mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6020a, DynamicCastException {
        CodedException unexpectedException;
        CodedException codedException;
        List listM;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getType() == ReadableType.Array) {
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray != null) {
                return m37510k(readableArrayAsArray, c2676d, z10);
            }
            throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
        }
        try {
            return CollectionsKt.m34519e(this.f32805b.mo26960a(value, c2676d, z10));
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
            C8884d c8884d = this.f32804a;
            C8884d c8884d2 = this.f32804a;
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
            throw new C6020a(c8884d, (C8884d) CollectionsKt.m34288j0(listM), C8010F.m34599b(value.getClass()), codedException);
        }
    }
}
