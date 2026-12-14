package p291Y2;

import android.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2917a implements C2918b.c {
    @Override // p291Y2.C2918b.c
    /* JADX INFO: renamed from: a */
    public void mo11437a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (isTracing()) {
            Trace.beginSection(name);
        }
    }

    @Override // p291Y2.C2918b.c
    /* JADX INFO: renamed from: b */
    public void mo11438b() {
        if (isTracing()) {
            Trace.endSection();
        }
    }

    @Override // p291Y2.C2918b.c
    public boolean isTracing() {
        return false;
    }
}
