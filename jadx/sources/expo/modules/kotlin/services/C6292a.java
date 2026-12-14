package expo.modules.kotlin.services;

import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p484n7.InterfaceC8342a;

/* JADX INFO: renamed from: expo.modules.kotlin.services.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6292a {

    /* JADX INFO: renamed from: a */
    private final WeakReference f23942a;

    /* JADX INFO: renamed from: b */
    private final Map f23943b;

    public C6292a(WeakReference appContextHolder) {
        Intrinsics.checkNotNullParameter(appContextHolder, "appContextHolder");
        this.f23942a = appContextHolder;
        this.f23943b = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: b */
    private final List m26934b(Service service) {
        Class<?> cls = service.getClass();
        Annotation[] annotationsByType = cls.getAnnotationsByType(InterfaceC8342a.class);
        Intrinsics.checkNotNullExpressionValue(annotationsByType, "getAnnotationsByType(...)");
        ArrayList arrayList = new ArrayList(annotationsByType.length);
        for (Annotation annotation : annotationsByType) {
            arrayList.add(((InterfaceC8342a) annotation).clazz());
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return arrayList == null ? CollectionsKt.m34519e(cls) : arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final Map m26935a() {
        return this.f23943b;
    }

    /* JADX INFO: renamed from: c */
    public final C6292a m26936c(Class serviceClass) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Object obj = this.f23942a.get();
        if (obj == null) {
            throw new IllegalArgumentException("Cannot register a service to an invalid app context.");
        }
        Service serviceM26933a = Service.INSTANCE.m26933a(serviceClass, (C2676d) obj);
        Iterator it = m26934b(serviceM26933a).iterator();
        while (it.hasNext()) {
            this.f23943b.put((Class) it.next(), serviceM26933a);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final C6292a m26937d(List serviceClasses) {
        Intrinsics.checkNotNullParameter(serviceClasses, "serviceClasses");
        Iterator it = serviceClasses.iterator();
        while (it.hasNext()) {
            m26936c((Class) it.next());
        }
        return this;
    }
}
