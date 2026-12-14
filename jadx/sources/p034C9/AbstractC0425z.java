package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0425z extends AbstractC0344E0 {

    /* JADX INFO: renamed from: c */
    private final AbstractC0344E0 f1466c;

    public AbstractC0425z(AbstractC0344E0 substitution) {
        Intrinsics.checkNotNullParameter(substitution, "substitution");
        this.f1466c = substitution;
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: a */
    public boolean mo1273a() {
        return this.f1466c.mo1273a();
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: d */
    public InterfaceC1548h mo1275d(InterfaceC1548h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f1466c.mo1275d(annotations);
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: e */
    public InterfaceC0338B0 mo1276e(AbstractC0367S key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f1466c.mo1276e(key);
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: f */
    public boolean mo1277f() {
        return this.f1466c.mo1277f();
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: g */
    public AbstractC0367S mo1278g(AbstractC0367S topLevelType, EnumC0362N0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f1466c.mo1278g(topLevelType, position);
    }
}
