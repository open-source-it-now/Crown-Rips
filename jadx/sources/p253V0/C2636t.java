package p253V0;

import java.util.Collections;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2636t extends AbstractC2617a {

    /* JADX INFO: renamed from: i */
    private final Object f9341i;

    public C2636t(C6645c c6645c) {
        this(c6645c, null);
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: c */
    float mo10149c() {
        return 1.0f;
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: h */
    public Object mo10153h() {
        C6645c c6645c = this.f9266e;
        Object obj = this.f9341i;
        return c6645c.m29062b(0.0f, 0.0f, obj, obj, m10152f(), m10152f(), m10152f());
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: i */
    Object mo10154i(C6643a c6643a, float f10) {
        return mo10153h();
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: l */
    public void mo10157l() {
        if (this.f9266e != null) {
            super.mo10157l();
        }
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: n */
    public void mo10159n(float f10) {
        this.f9265d = f10;
    }

    public C2636t(C6645c c6645c, Object obj) {
        super(Collections.EMPTY_LIST);
        m10160o(c6645c);
        this.f9341i = obj;
    }
}
