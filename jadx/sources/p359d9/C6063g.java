package p359d9;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6063g extends AbstractC6061e.a {

    /* JADX INFO: renamed from: a */
    private final Map f22956a;

    /* JADX INFO: renamed from: b */
    private final Map f22957b;

    /* JADX INFO: renamed from: c */
    private final Map f22958c;

    public C6063g(Map memberAnnotations, Map propertyConstants, Map annotationParametersDefaultValues) {
        Intrinsics.checkNotNullParameter(memberAnnotations, "memberAnnotations");
        Intrinsics.checkNotNullParameter(propertyConstants, "propertyConstants");
        Intrinsics.checkNotNullParameter(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f22956a = memberAnnotations;
        this.f22957b = propertyConstants;
        this.f22958c = annotationParametersDefaultValues;
    }

    @Override // p359d9.AbstractC6061e.a
    /* JADX INFO: renamed from: a */
    public Map mo25705a() {
        return this.f22956a;
    }

    /* JADX INFO: renamed from: b */
    public final Map m25710b() {
        return this.f22958c;
    }

    /* JADX INFO: renamed from: c */
    public final Map m25711c() {
        return this.f22957b;
    }
}
