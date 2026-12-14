package p409h8;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6750h {

    /* JADX INFO: renamed from: a */
    private final Class f26735a;

    /* JADX INFO: renamed from: b */
    private final Map f26736b;

    public C6750h(Class jClass, Map arguments) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f26735a = jClass;
        this.f26736b = arguments;
    }

    /* JADX INFO: renamed from: a */
    public final Map m29592a() {
        return this.f26736b;
    }

    /* JADX INFO: renamed from: b */
    public final Class m29593b() {
        return this.f26735a;
    }
}
