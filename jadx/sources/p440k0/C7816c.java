package p440k0;

import androidx.lifecycle.C3725G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: k0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7816c {

    /* JADX INFO: renamed from: a */
    private final List f30214a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m33955a(InterfaceC8064d clazz, Function1 initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f30214a.add(new C7819f(AbstractC9303a.m39842b(clazz), initializer));
    }

    /* JADX INFO: renamed from: b */
    public final C3725G.b m33956b() {
        C7819f[] c7819fArr = (C7819f[]) this.f30214a.toArray(new C7819f[0]);
        return new C7815b((C7819f[]) Arrays.copyOf(c7819fArr, c7819fArr.length));
    }
}
