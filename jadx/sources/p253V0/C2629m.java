package p253V0;

import android.graphics.Path;
import java.util.List;
import p241U0.InterfaceC2464s;
import p314a1.C3193o;
import p378f1.AbstractC6412j;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2629m extends AbstractC2617a {

    /* JADX INFO: renamed from: i */
    private final C3193o f9299i;

    /* JADX INFO: renamed from: j */
    private final Path f9300j;

    /* JADX INFO: renamed from: k */
    private Path f9301k;

    /* JADX INFO: renamed from: l */
    private Path f9302l;

    /* JADX INFO: renamed from: m */
    private List f9303m;

    public C2629m(List list) {
        super(list);
        this.f9299i = new C3193o();
        this.f9300j = new Path();
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: p */
    protected boolean mo10161p() {
        List list = this.f9303m;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Path mo10154i(C6643a c6643a, float f10) {
        C3193o c3193o = (C3193o) c6643a.f25906b;
        C3193o c3193o2 = (C3193o) c6643a.f25907c;
        this.f9299i.m12422c(c3193o, c3193o2 == null ? c3193o : c3193o2, f10);
        C3193o c3193oMo9509b = this.f9299i;
        List list = this.f9303m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c3193oMo9509b = ((InterfaceC2464s) this.f9303m.get(size)).mo9509b(c3193oMo9509b);
            }
        }
        AbstractC6412j.m27343h(c3193oMo9509b, this.f9300j);
        if (this.f9266e == null) {
            return this.f9300j;
        }
        if (this.f9301k == null) {
            this.f9301k = new Path();
            this.f9302l = new Path();
        }
        AbstractC6412j.m27343h(c3193o, this.f9301k);
        if (c3193o2 != null) {
            AbstractC6412j.m27343h(c3193o2, this.f9302l);
        }
        C6645c c6645c = this.f9266e;
        float f11 = c6643a.f25911g;
        float fFloatValue = c6643a.f25912h.floatValue();
        Path path = this.f9301k;
        return (Path) c6645c.m29062b(f11, fFloatValue, path, c3193o2 == null ? path : this.f9302l, f10, m10151e(), m10152f());
    }

    /* JADX INFO: renamed from: s */
    public void m10195s(List list) {
        this.f9303m = list;
    }
}
