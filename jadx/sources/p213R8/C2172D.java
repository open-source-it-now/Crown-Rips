package p213R8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4035w;
import p336b9.InterfaceC4036x;

/* JADX INFO: renamed from: R8.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2172D extends AbstractC2201y implements InterfaceC4035w {

    /* JADX INFO: renamed from: a */
    private final Object f7342a;

    public C2172D(Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        this.f7342a = recordComponent;
    }

    @Override // p213R8.AbstractC2201y
    /* JADX INFO: renamed from: R */
    public Member mo8241R() throws IllegalAccessException, InvocationTargetException {
        Method methodM8254c = C2177a.f7352a.m8254c(this.f7342a);
        if (methodM8254c != null) {
            return methodM8254c;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // p336b9.InterfaceC4035w
    /* JADX INFO: renamed from: a */
    public boolean mo8242a() {
        return false;
    }

    @Override // p336b9.InterfaceC4035w
    public InterfaceC4036x getType() throws IllegalAccessException, InvocationTargetException {
        Class clsM8255d = C2177a.f7352a.m8255d(this.f7342a);
        if (clsM8255d != null) {
            return new C2195s(clsM8255d);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
