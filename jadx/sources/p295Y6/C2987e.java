package p295Y6;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8070j;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: Y6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2987e {
    /* JADX INFO: renamed from: e */
    private final InterfaceC2983a m11527e(Class cls) {
        try {
            final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new InterfaceC2983a() { // from class: Y6.c
                @Override // p295Y6.InterfaceC2983a
                /* JADX INFO: renamed from: a */
                public final Object mo11523a() {
                    return C2987e.m11528f(declaredConstructor);
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Object m11528f(Constructor constructor) {
        return constructor.newInstance(null);
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC2983a m11529g(InterfaceC8064d interfaceC8064d) {
        Iterator it = interfaceC8064d.mo2721f().iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            List parameters = ((InterfaceC8067g) next).getParameters();
            if (parameters == null || !parameters.isEmpty()) {
                Iterator it2 = parameters.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((InterfaceC8070j) it2.next()).mo2986t()) {
                        }
                    }
                }
            }
            if (!z10) {
                z10 = true;
                obj = next;
            }
            obj = null;
            break;
        }
        final InterfaceC8067g interfaceC8067g = (InterfaceC8067g) obj;
        if (interfaceC8067g == null) {
            return null;
        }
        return new InterfaceC2983a() { // from class: Y6.d
            @Override // p295Y6.InterfaceC2983a
            /* JADX INFO: renamed from: a */
            public final Object mo11523a() {
                return C2987e.m11530h(interfaceC8067g);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Object m11530h(InterfaceC8067g interfaceC8067g) {
        return interfaceC8067g.callBy(AbstractC7944L.m34333i());
    }

    /* JADX INFO: renamed from: i */
    private final InterfaceC2983a m11531i(Class cls) {
        final InterfaceC2991i interfaceC2991iM11541d = InterfaceC2991i.f10643a.m11541d(cls);
        return new InterfaceC2983a() { // from class: Y6.b
            @Override // p295Y6.InterfaceC2983a
            /* JADX INFO: renamed from: a */
            public final Object mo11523a() {
                return C2987e.m11532j(interfaceC2991iM11541d);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Object m11532j(InterfaceC2991i interfaceC2991i) {
        return interfaceC2991i.mo11534b();
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC2983a m11533d(InterfaceC8064d clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC2983a interfaceC2983aM11527e = m11527e(AbstractC9303a.m39842b(clazz));
        return (interfaceC2983aM11527e == null && (interfaceC2983aM11527e = m11529g(clazz)) == null) ? m11531i(AbstractC9303a.m39842b(clazz)) : interfaceC2983aM11527e;
    }
}
