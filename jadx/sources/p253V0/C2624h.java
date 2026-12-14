package p253V0;

import java.util.ArrayList;
import java.util.List;
import p314a1.C3187i;

/* JADX INFO: renamed from: V0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2624h {

    /* JADX INFO: renamed from: a */
    private final List f9287a;

    /* JADX INFO: renamed from: b */
    private final List f9288b;

    /* JADX INFO: renamed from: c */
    private final List f9289c;

    public C2624h(List list) {
        this.f9289c = list;
        this.f9287a = new ArrayList(list.size());
        this.f9288b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f9287a.add(((C3187i) list.get(i10)).m12386b().mo12123l());
            this.f9288b.add(((C3187i) list.get(i10)).m12387c().mo12123l());
        }
    }

    /* JADX INFO: renamed from: a */
    public List m10185a() {
        return this.f9287a;
    }

    /* JADX INFO: renamed from: b */
    public List m10186b() {
        return this.f9289c;
    }

    /* JADX INFO: renamed from: c */
    public List m10187c() {
        return this.f9288b;
    }
}
