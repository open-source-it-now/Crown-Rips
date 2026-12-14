package p217S0;

import android.os.Build;
import java.util.HashSet;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: S0.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C2252N {

    /* JADX INFO: renamed from: a */
    private final HashSet f7648a = new HashSet();

    C2252N() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m8803a(EnumC2251M enumC2251M, boolean z10) {
        if (!z10) {
            return this.f7648a.remove(enumC2251M);
        }
        if (Build.VERSION.SDK_INT >= enumC2251M.f7647a) {
            return this.f7648a.add(enumC2251M);
        }
        AbstractC6407e.m27306c(String.format("%s is not supported pre SDK %d", enumC2251M.name(), Integer.valueOf(enumC2251M.f7647a)));
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m8804b(EnumC2251M enumC2251M) {
        return this.f7648a.contains(enumC2251M);
    }
}
