package p421i7;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6845c {

    /* JADX INFO: renamed from: a */
    private final String f27109a;

    /* JADX INFO: renamed from: b */
    private Function0 f27110b;

    public C6845c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f27109a = name;
    }

    /* JADX INFO: renamed from: a */
    public final C6844b m29931a() {
        String str = this.f27109a;
        Function0 function0 = this.f27110b;
        if (function0 != null) {
            return new C6844b(str, function0);
        }
        throw new IllegalArgumentException(("The constant '" + str + "' doesn't have getter.").toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m29932b(Function0 function0) {
        this.f27110b = function0;
    }
}
