package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5762U {

    /* JADX INFO: renamed from: a */
    private static final Class f22241a = m24618b();

    /* JADX INFO: renamed from: b */
    private static final AbstractC5766Y f22242b = m24619c();

    /* JADX INFO: renamed from: c */
    private static final AbstractC5766Y f22243c = new C5769a0();

    /* JADX INFO: renamed from: a */
    static Object m24617a(Object obj, int i10, List list, AbstractC5789q.a aVar, Object obj2, AbstractC5766Y abstractC5766Y) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!aVar.m24963a(iIntValue)) {
                    obj2 = m24626j(obj, i10, iIntValue, obj2, abstractC5766Y);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (aVar.m24963a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = m24626j(obj, i10, iIntValue2, obj2, abstractC5766Y);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: b */
    private static Class m24618b() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC5766Y m24619c() {
        try {
            Class clsM24620d = m24620d();
            if (clsM24620d == null) {
                return null;
            }
            return (AbstractC5766Y) clsM24620d.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Class m24620d() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    static void m24621e(AbstractC5783k abstractC5783k, Object obj, Object obj2) {
        AbstractC5786n abstractC5786nMo24908b = abstractC5783k.mo24908b(obj2);
        if (abstractC5786nMo24908b.m24918a()) {
            return;
        }
        abstractC5783k.mo24909c(obj).m24921d(abstractC5786nMo24908b);
    }

    /* JADX INFO: renamed from: f */
    static void m24622f(InterfaceC5797y interfaceC5797y, Object obj, Object obj2, long j10) {
        AbstractC5773c0.m24703O(obj, j10, interfaceC5797y.mo25008a(AbstractC5773c0.m24689A(obj, j10), AbstractC5773c0.m24689A(obj2, j10)));
    }

    /* JADX INFO: renamed from: g */
    static void m24623g(AbstractC5766Y abstractC5766Y, Object obj, Object obj2) {
        abstractC5766Y.mo24647n(obj, abstractC5766Y.mo24643i(abstractC5766Y.mo24641g(obj), abstractC5766Y.mo24641g(obj2)));
    }

    /* JADX INFO: renamed from: h */
    public static void m24624h(Class cls) {
        Class cls2;
        if (!AbstractC5788p.class.isAssignableFrom(cls) && (cls2 = f22241a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: i */
    static boolean m24625i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    static Object m24626j(Object obj, int i10, int i11, Object obj2, AbstractC5766Y abstractC5766Y) {
        if (obj2 == null) {
            obj2 = abstractC5766Y.mo24640f(obj);
        }
        abstractC5766Y.mo24639e(obj2, i10, i11);
        return obj2;
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC5766Y m24627k() {
        return f22242b;
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC5766Y m24628l() {
        return f22243c;
    }
}
