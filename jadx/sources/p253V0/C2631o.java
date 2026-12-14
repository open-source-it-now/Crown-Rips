package p253V0;

import java.util.List;
import p289Y0.C2901b;
import p391g1.C6643a;
import p391g1.C6644b;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2631o extends AbstractC2623g {

    /* JADX INFO: renamed from: V0.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C6645c {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C6644b f9310d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C6645c f9311e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C2901b f9312f;

        a(C6644b c6644b, C6645c c6645c, C2901b c2901b) {
            this.f9310d = c6644b;
            this.f9311e = c6645c;
            this.f9312f = c2901b;
        }

        @Override // p391g1.C6645c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C2901b mo10177a(C6644b c6644b) {
            this.f9310d.m29061h(c6644b.m29059f(), c6644b.m29054a(), ((C2901b) c6644b.m29060g()).f10390a, ((C2901b) c6644b.m29055b()).f10390a, c6644b.m29057d(), c6644b.m29056c(), c6644b.m29058e());
            String str = (String) this.f9311e.mo10177a(this.f9310d);
            C2901b c2901b = (C2901b) (c6644b.m29056c() == 1.0f ? c6644b.m29055b() : c6644b.m29060g());
            this.f9312f.m11351a(str, c2901b.f10391b, c2901b.f10392c, c2901b.f10393d, c2901b.f10394e, c2901b.f10395f, c2901b.f10396g, c2901b.f10397h, c2901b.f10398i, c2901b.f10399j, c2901b.f10400k, c2901b.f10401l, c2901b.f10402m);
            return this.f9312f;
        }
    }

    public C2631o(List list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C2901b mo10154i(C6643a c6643a, float f10) {
        Object obj;
        C6645c c6645c = this.f9266e;
        if (c6645c == null) {
            return (f10 != 1.0f || (obj = c6643a.f25907c) == null) ? (C2901b) c6643a.f25906b : (C2901b) obj;
        }
        float f11 = c6643a.f25911g;
        Float f12 = c6643a.f25912h;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        Object obj2 = c6643a.f25906b;
        C2901b c2901b = (C2901b) obj2;
        Object obj3 = c6643a.f25907c;
        return (C2901b) c6645c.m29062b(f11, fFloatValue, c2901b, obj3 == null ? (C2901b) obj2 : (C2901b) obj3, f10, m10150d(), m10152f());
    }

    /* JADX INFO: renamed from: s */
    public void m10201s(C6645c c6645c) {
        super.m10160o(new a(new C6644b(), c6645c, new C2901b()));
    }
}
