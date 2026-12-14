package p098I1;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: I1.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0926m {
    /* JADX INFO: renamed from: a */
    public static CopyOnWriteArraySet m3507a() {
        return new CopyOnWriteArraySet();
    }

    /* JADX INFO: renamed from: b */
    public static Set m3508b() {
        return m3509c(new IdentityHashMap());
    }

    /* JADX INFO: renamed from: c */
    public static Set m3509c(Map map) {
        return Collections.newSetFromMap(map);
    }
}
