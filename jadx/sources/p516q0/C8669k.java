package p516q0;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8669k {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f32576a;

    /* JADX INFO: renamed from: b */
    private final Set f32577b;

    public C8669k(AbstractC8675q database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f32576a = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.f32577b = setNewSetFromMap;
    }
}
