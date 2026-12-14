package p241U0;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p378f1.AbstractC6418p;

/* JADX INFO: renamed from: U0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2447b {

    /* JADX INFO: renamed from: a */
    private final List f8555a = new ArrayList();

    /* JADX INFO: renamed from: a */
    void m9481a(C2466u c2466u) {
        this.f8555a.add(c2466u);
    }

    /* JADX INFO: renamed from: b */
    public void m9482b(Path path) {
        for (int size = this.f8555a.size() - 1; size >= 0; size--) {
            AbstractC6418p.m27372b(path, (C2466u) this.f8555a.get(size));
        }
    }
}
