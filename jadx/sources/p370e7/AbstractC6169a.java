package p370e7;

import expo.modules.kotlin.exception.C6279a;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.InvalidArgsNumberException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p523q7.C8770b;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: e7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6169a {

    /* JADX INFO: renamed from: a */
    private final String f23534a;

    /* JADX INFO: renamed from: b */
    private final C8770b[] f23535b;

    /* JADX INFO: renamed from: c */
    private boolean f23536c;

    /* JADX INFO: renamed from: d */
    private C8884d f23537d;

    /* JADX INFO: renamed from: e */
    private boolean f23538e;

    /* JADX INFO: renamed from: f */
    private final int f23539f;

    public AbstractC6169a(String name, C8770b[] desiredArgsTypes) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desiredArgsTypes, "desiredArgsTypes");
        this.f23534a = name;
        this.f23535b = desiredArgsTypes;
        this.f23538e = true;
        Iterator it = AbstractC7967j.m34502r0(desiredArgsTypes).iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (!((C8770b) it.next()).m37552g().m38010c().mo38002a()) {
                break;
            } else {
                i10++;
            }
        }
        this.f23539f = i10 >= 0 ? this.f23535b.length - i10 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object[] m26462c(AbstractC6169a abstractC6169a, Object[] objArr, C2676d c2676d, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertArgs");
        }
        if ((i10 & 2) != 0) {
            c2676d = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return abstractC6169a.m26464b(objArr, c2676d, z10);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo26463a(C2676d c2676d, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str);

    /* JADX INFO: renamed from: b */
    protected final Object[] m26464b(Object[] args, C2676d c2676d, boolean z10) throws C6279a, InvalidArgsNumberException {
        CodedException unexpectedException;
        CodedException codedException;
        Intrinsics.checkNotNullParameter(args, "args");
        if (this.f23539f <= args.length) {
            int length = args.length;
            C8770b[] c8770bArr = this.f23535b;
            if (length <= c8770bArr.length) {
                Object[] objArr = c8770bArr.length == args.length ? args : new Object[c8770bArr.length];
                int length2 = args.length;
                for (int i10 = 0; i10 < length2; i10++) {
                    Object obj = args[i10];
                    C8770b c8770b = this.f23535b[i10];
                    try {
                        objArr[i10] = c8770b.m37550b(obj, c2676d, z10);
                        Unit unit = Unit.f30640a;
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
                        throw new C6279a(c8770b.m37552g(), i10, String.valueOf(obj != null ? obj.getClass() : null), codedException);
                    }
                }
                return objArr;
            }
        }
        throw new InvalidArgsNumberException(args.length, this.f23535b.length, this.f23539f);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC6169a m26465d(boolean z10) {
        this.f23538e = z10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final List m26466e() {
        C8770b[] c8770bArr = this.f23535b;
        ArrayList arrayList = new ArrayList(c8770bArr.length);
        for (C8770b c8770b : c8770bArr) {
            arrayList.add(c8770b.m37551f());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    protected final C8770b[] m26467f() {
        return this.f23535b;
    }

    /* JADX INFO: renamed from: g */
    protected final String m26468g() {
        return this.f23534a;
    }

    /* JADX INFO: renamed from: h */
    public final C8884d m26469h() {
        return this.f23537d;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m26470i() {
        C8770b c8770b;
        C8884d c8884dM37552g;
        Class clsMo38003b;
        InterfaceC8881a interfaceC8881aM38010c;
        Class clsMo38003b2;
        if (this.f23536c && (c8770b = (C8770b) AbstractC7967j.m34446H(this.f23535b)) != null && (c8884dM37552g = c8770b.m37552g()) != null && (clsMo38003b = c8884dM37552g.m38010c().mo38003b()) != null) {
            if (Intrinsics.m34617b(clsMo38003b, JavaScriptObject.class)) {
                return true;
            }
            C8884d c8884d = this.f23537d;
            if (c8884d != null && (interfaceC8881aM38010c = c8884d.m38010c()) != null && (clsMo38003b2 = interfaceC8881aM38010c.mo38003b()) != null) {
                return Intrinsics.m34617b(clsMo38003b, clsMo38003b2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m26471j() {
        return this.f23538e;
    }

    /* JADX INFO: renamed from: k */
    public final void m26472k(boolean z10) {
        this.f23536c = z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m26473l(C8884d c8884d) {
        this.f23537d = c8884d;
    }
}
