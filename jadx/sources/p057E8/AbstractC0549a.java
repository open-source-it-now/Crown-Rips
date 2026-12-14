package p057E8;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8068h;
import kotlin.reflect.InterfaceC8071k;
import p069F8.AbstractC0639A;
import p069F8.AbstractC0719j1;
import p081G8.InterfaceC0814h;

/* JADX INFO: renamed from: E8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0549a {
    /* JADX INFO: renamed from: a */
    public static final boolean m2218a(InterfaceC8063c interfaceC8063c) {
        InterfaceC0814h interfaceC0814hMo2628T;
        Intrinsics.checkNotNullParameter(interfaceC8063c, "<this>");
        if (interfaceC8063c instanceof InterfaceC8068h) {
            InterfaceC8071k interfaceC8071k = (InterfaceC8071k) interfaceC8063c;
            Field fieldM2223b = AbstractC0551c.m2223b(interfaceC8071k);
            if (fieldM2223b != null ? fieldM2223b.isAccessible() : true) {
                Method methodM2224c = AbstractC0551c.m2224c(interfaceC8071k);
                if (methodM2224c != null ? methodM2224c.isAccessible() : true) {
                    Method methodM2226e = AbstractC0551c.m2226e((InterfaceC8068h) interfaceC8063c);
                    if (methodM2226e != null ? methodM2226e.isAccessible() : true) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (interfaceC8063c instanceof InterfaceC8071k) {
            InterfaceC8071k interfaceC8071k2 = (InterfaceC8071k) interfaceC8063c;
            Field fieldM2223b2 = AbstractC0551c.m2223b(interfaceC8071k2);
            if (fieldM2223b2 != null ? fieldM2223b2.isAccessible() : true) {
                Method methodM2224c2 = AbstractC0551c.m2224c(interfaceC8071k2);
                if (methodM2224c2 != null ? methodM2224c2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (interfaceC8063c instanceof InterfaceC8071k.b) {
            Field fieldM2223b3 = AbstractC0551c.m2223b(((InterfaceC8071k.b) interfaceC8063c).mo2639b());
            if (fieldM2223b3 != null ? fieldM2223b3.isAccessible() : true) {
                Method methodM2225d = AbstractC0551c.m2225d((InterfaceC8067g) interfaceC8063c);
                if (methodM2225d != null ? methodM2225d.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (interfaceC8063c instanceof InterfaceC8068h.a) {
            Field fieldM2223b4 = AbstractC0551c.m2223b(((InterfaceC8068h.a) interfaceC8063c).mo2639b());
            if (fieldM2223b4 != null ? fieldM2223b4.isAccessible() : true) {
                Method methodM2225d2 = AbstractC0551c.m2225d((InterfaceC8067g) interfaceC8063c);
                if (methodM2225d2 != null ? methodM2225d2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (!(interfaceC8063c instanceof InterfaceC8067g)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC8063c + " (" + interfaceC8063c.getClass() + ')');
        }
        InterfaceC8067g interfaceC8067g = (InterfaceC8067g) interfaceC8063c;
        Method methodM2225d3 = AbstractC0551c.m2225d(interfaceC8067g);
        if (methodM2225d3 != null ? methodM2225d3.isAccessible() : true) {
            AbstractC0639A abstractC0639AM2891b = AbstractC0719j1.m2891b(interfaceC8063c);
            Member memberMo3207b = (abstractC0639AM2891b == null || (interfaceC0814hMo2628T = abstractC0639AM2891b.mo2628T()) == null) ? null : interfaceC0814hMo2628T.mo3207b();
            AccessibleObject accessibleObject = memberMo3207b instanceof AccessibleObject ? (AccessibleObject) memberMo3207b : null;
            if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                Constructor constructorM2222a = AbstractC0551c.m2222a(interfaceC8067g);
                if (constructorM2222a != null ? constructorM2222a.isAccessible() : true) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final void m2219b(InterfaceC8063c interfaceC8063c, boolean z10) {
        InterfaceC0814h interfaceC0814hMo2628T;
        Intrinsics.checkNotNullParameter(interfaceC8063c, "<this>");
        if (interfaceC8063c instanceof InterfaceC8068h) {
            InterfaceC8071k interfaceC8071k = (InterfaceC8071k) interfaceC8063c;
            Field fieldM2223b = AbstractC0551c.m2223b(interfaceC8071k);
            if (fieldM2223b != null) {
                fieldM2223b.setAccessible(z10);
            }
            Method methodM2224c = AbstractC0551c.m2224c(interfaceC8071k);
            if (methodM2224c != null) {
                methodM2224c.setAccessible(z10);
            }
            Method methodM2226e = AbstractC0551c.m2226e((InterfaceC8068h) interfaceC8063c);
            if (methodM2226e != null) {
                methodM2226e.setAccessible(z10);
                return;
            }
            return;
        }
        if (interfaceC8063c instanceof InterfaceC8071k) {
            InterfaceC8071k interfaceC8071k2 = (InterfaceC8071k) interfaceC8063c;
            Field fieldM2223b2 = AbstractC0551c.m2223b(interfaceC8071k2);
            if (fieldM2223b2 != null) {
                fieldM2223b2.setAccessible(z10);
            }
            Method methodM2224c2 = AbstractC0551c.m2224c(interfaceC8071k2);
            if (methodM2224c2 != null) {
                methodM2224c2.setAccessible(z10);
                return;
            }
            return;
        }
        if (interfaceC8063c instanceof InterfaceC8071k.b) {
            Field fieldM2223b3 = AbstractC0551c.m2223b(((InterfaceC8071k.b) interfaceC8063c).mo2639b());
            if (fieldM2223b3 != null) {
                fieldM2223b3.setAccessible(z10);
            }
            Method methodM2225d = AbstractC0551c.m2225d((InterfaceC8067g) interfaceC8063c);
            if (methodM2225d != null) {
                methodM2225d.setAccessible(z10);
                return;
            }
            return;
        }
        if (interfaceC8063c instanceof InterfaceC8068h.a) {
            Field fieldM2223b4 = AbstractC0551c.m2223b(((InterfaceC8068h.a) interfaceC8063c).mo2639b());
            if (fieldM2223b4 != null) {
                fieldM2223b4.setAccessible(z10);
            }
            Method methodM2225d2 = AbstractC0551c.m2225d((InterfaceC8067g) interfaceC8063c);
            if (methodM2225d2 != null) {
                methodM2225d2.setAccessible(z10);
                return;
            }
            return;
        }
        if (!(interfaceC8063c instanceof InterfaceC8067g)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC8063c + " (" + interfaceC8063c.getClass() + ')');
        }
        InterfaceC8067g interfaceC8067g = (InterfaceC8067g) interfaceC8063c;
        Method methodM2225d3 = AbstractC0551c.m2225d(interfaceC8067g);
        if (methodM2225d3 != null) {
            methodM2225d3.setAccessible(z10);
        }
        AbstractC0639A abstractC0639AM2891b = AbstractC0719j1.m2891b(interfaceC8063c);
        Member memberMo3207b = (abstractC0639AM2891b == null || (interfaceC0814hMo2628T = abstractC0639AM2891b.mo2628T()) == null) ? null : interfaceC0814hMo2628T.mo3207b();
        AccessibleObject accessibleObject = memberMo3207b instanceof AccessibleObject ? (AccessibleObject) memberMo3207b : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        Constructor constructorM2222a = AbstractC0551c.m2222a(interfaceC8067g);
        if (constructorM2222a != null) {
            constructorM2222a.setAccessible(z10);
        }
    }
}
