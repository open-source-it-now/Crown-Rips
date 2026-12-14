package p409h8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6753k {

    /* JADX INFO: renamed from: a */
    private final Class f26742a;

    /* JADX INFO: renamed from: b */
    private final C6750h[] f26743b;

    /* JADX INFO: renamed from: c */
    private final C6755m[] f26744c;

    /* JADX INFO: renamed from: d */
    private final C6752j[] f26745d;

    /* JADX INFO: renamed from: e */
    private final C6753k f26746e;

    public C6753k(Class jClass, C6750h[] annotations, C6755m[] properties, C6752j[] functions, C6753k c6753k) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(functions, "functions");
        this.f26742a = jClass;
        this.f26743b = annotations;
        this.f26744c = properties;
        this.f26745d = functions;
        this.f26746e = c6753k;
    }

    /* JADX INFO: renamed from: a */
    public final C6755m[] m29594a() {
        return this.f26744c;
    }
}
