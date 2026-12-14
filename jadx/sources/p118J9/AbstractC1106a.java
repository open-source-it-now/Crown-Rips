package p118J9;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: J9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1106a implements Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: J9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        private final int f3562a;

        public a(int i10) {
            this.f3562a = i10;
        }

        /* JADX INFO: renamed from: c */
        protected final Object m4215c(AbstractC1106a thisRef) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            return thisRef.mo4212a().get(this.f3562a);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract AbstractC1108c mo4212a();

    /* JADX INFO: renamed from: d */
    protected abstract AbstractC1131z mo1551d();

    /* JADX INFO: renamed from: e */
    protected abstract void mo4213e(String str, Object obj);

    /* JADX INFO: renamed from: f */
    protected final void m4214f(InterfaceC8064d tClass, Object value) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        Intrinsics.checkNotNullParameter(value, "value");
        String strMo2719c = tClass.mo2719c();
        Intrinsics.m34619d(strMo2719c);
        mo4213e(strMo2719c, value);
    }

    public final boolean isEmpty() {
        return mo4212a().mo4218a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return mo4212a().iterator();
    }
}
