package p057E8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.AbstractC8081u;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8068h;
import kotlin.reflect.InterfaceC8071k;
import kotlin.reflect.InterfaceC8075o;
import p069F8.AbstractC0639A;
import p069F8.AbstractC0660K0;
import p069F8.AbstractC0719j1;
import p069F8.C0679U0;
import p081G8.InterfaceC0814h;

/* JADX INFO: renamed from: E8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0551c {
    /* JADX INFO: renamed from: a */
    public static final Constructor m2222a(InterfaceC8067g interfaceC8067g) {
        InterfaceC0814h interfaceC0814hMo2626R;
        Intrinsics.checkNotNullParameter(interfaceC8067g, "<this>");
        AbstractC0639A abstractC0639AM2891b = AbstractC0719j1.m2891b(interfaceC8067g);
        Member memberMo3207b = (abstractC0639AM2891b == null || (interfaceC0814hMo2626R = abstractC0639AM2891b.mo2626R()) == null) ? null : interfaceC0814hMo2626R.mo3207b();
        if (memberMo3207b instanceof Constructor) {
            return (Constructor) memberMo3207b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Field m2223b(InterfaceC8071k interfaceC8071k) {
        Intrinsics.checkNotNullParameter(interfaceC8071k, "<this>");
        AbstractC0660K0 abstractC0660K0M2893d = AbstractC0719j1.m2893d(interfaceC8071k);
        if (abstractC0660K0M2893d != null) {
            return abstractC0660K0M2893d.m2662i0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Method m2224c(InterfaceC8071k interfaceC8071k) {
        Intrinsics.checkNotNullParameter(interfaceC8071k, "<this>");
        return m2225d(interfaceC8071k.mo2636h0());
    }

    /* JADX INFO: renamed from: d */
    public static final Method m2225d(InterfaceC8067g interfaceC8067g) {
        InterfaceC0814h interfaceC0814hMo2626R;
        Intrinsics.checkNotNullParameter(interfaceC8067g, "<this>");
        AbstractC0639A abstractC0639AM2891b = AbstractC0719j1.m2891b(interfaceC8067g);
        Member memberMo3207b = (abstractC0639AM2891b == null || (interfaceC0814hMo2626R = abstractC0639AM2891b.mo2626R()) == null) ? null : interfaceC0814hMo2626R.mo3207b();
        if (memberMo3207b instanceof Method) {
            return (Method) memberMo3207b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final Method m2226e(InterfaceC8068h interfaceC8068h) {
        Intrinsics.checkNotNullParameter(interfaceC8068h, "<this>");
        return m2225d(interfaceC8068h.mo2913g());
    }

    /* JADX INFO: renamed from: f */
    public static final Type m2227f(InterfaceC8075o interfaceC8075o) {
        Intrinsics.checkNotNullParameter(interfaceC8075o, "<this>");
        Type typeMo2695p = ((C0679U0) interfaceC8075o).mo2695p();
        return typeMo2695p == null ? AbstractC8081u.m34740f(interfaceC8075o) : typeMo2695p;
    }
}
