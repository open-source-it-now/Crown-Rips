package p440k0;

import androidx.lifecycle.AbstractC3724F;
import androidx.lifecycle.C3725G;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7815b implements C3725G.b {

    /* JADX INFO: renamed from: b */
    private final C7819f[] f30213b;

    public C7815b(C7819f... initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        this.f30213b = initializers;
    }

    @Override // androidx.lifecycle.C3725G.b
    /* JADX INFO: renamed from: b */
    public AbstractC3724F mo16172b(Class modelClass, AbstractC7814a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        AbstractC3724F abstractC3724F = null;
        for (C7819f c7819f : this.f30213b) {
            if (Intrinsics.m34617b(c7819f.m33958a(), modelClass)) {
                Object objInvoke = c7819f.m33959b().invoke(extras);
                abstractC3724F = objInvoke instanceof AbstractC3724F ? (AbstractC3724F) objInvoke : null;
            }
        }
        if (abstractC3724F != null) {
            return abstractC3724F;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
