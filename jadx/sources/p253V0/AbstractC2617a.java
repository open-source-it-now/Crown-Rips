package p253V0;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import p217S0.AbstractC2271e;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2617a {

    /* JADX INFO: renamed from: c */
    private final d f9264c;

    /* JADX INFO: renamed from: e */
    protected C6645c f9266e;

    /* JADX INFO: renamed from: a */
    final List f9262a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    private boolean f9263b = false;

    /* JADX INFO: renamed from: d */
    protected float f9265d = 0.0f;

    /* JADX INFO: renamed from: f */
    private Object f9267f = null;

    /* JADX INFO: renamed from: g */
    private float f9268g = -1.0f;

    /* JADX INFO: renamed from: h */
    private float f9269h = -1.0f;

    /* JADX INFO: renamed from: V0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo9473a();
    }

    /* JADX INFO: renamed from: V0.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements d {
        private c() {
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: a */
        public boolean mo10162a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: b */
        public C6643a mo10163b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: c */
        public boolean mo10164c(float f10) {
            return false;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: d */
        public float mo10165d() {
            return 1.0f;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: e */
        public float mo10166e() {
            return 0.0f;
        }

        @Override // p253V0.AbstractC2617a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: V0.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface d {
        /* JADX INFO: renamed from: a */
        boolean mo10162a(float f10);

        /* JADX INFO: renamed from: b */
        C6643a mo10163b();

        /* JADX INFO: renamed from: c */
        boolean mo10164c(float f10);

        /* JADX INFO: renamed from: d */
        float mo10165d();

        /* JADX INFO: renamed from: e */
        float mo10166e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: V0.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e implements d {

        /* JADX INFO: renamed from: a */
        private final List f9270a;

        /* JADX INFO: renamed from: c */
        private C6643a f9272c = null;

        /* JADX INFO: renamed from: d */
        private float f9273d = -1.0f;

        /* JADX INFO: renamed from: b */
        private C6643a f9271b = m10167f(0.0f);

        e(List list) {
            this.f9270a = list;
        }

        /* JADX INFO: renamed from: f */
        private C6643a m10167f(float f10) {
            List list = this.f9270a;
            C6643a c6643a = (C6643a) list.get(list.size() - 1);
            if (f10 >= c6643a.m29050f()) {
                return c6643a;
            }
            for (int size = this.f9270a.size() - 2; size >= 1; size--) {
                C6643a c6643a2 = (C6643a) this.f9270a.get(size);
                if (this.f9271b != c6643a2 && c6643a2.m29045a(f10)) {
                    return c6643a2;
                }
            }
            return (C6643a) this.f9270a.get(0);
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: a */
        public boolean mo10162a(float f10) {
            C6643a c6643a = this.f9272c;
            C6643a c6643a2 = this.f9271b;
            if (c6643a == c6643a2 && this.f9273d == f10) {
                return true;
            }
            this.f9272c = c6643a2;
            this.f9273d = f10;
            return false;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: b */
        public C6643a mo10163b() {
            return this.f9271b;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: c */
        public boolean mo10164c(float f10) {
            if (this.f9271b.m29045a(f10)) {
                return !this.f9271b.m29053i();
            }
            this.f9271b = m10167f(f10);
            return true;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: d */
        public float mo10165d() {
            List list = this.f9270a;
            return ((C6643a) list.get(list.size() - 1)).m29047c();
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: e */
        public float mo10166e() {
            return ((C6643a) this.f9270a.get(0)).m29050f();
        }

        @Override // p253V0.AbstractC2617a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: V0.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f implements d {

        /* JADX INFO: renamed from: a */
        private final C6643a f9274a;

        /* JADX INFO: renamed from: b */
        private float f9275b = -1.0f;

        f(List list) {
            this.f9274a = (C6643a) list.get(0);
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: a */
        public boolean mo10162a(float f10) {
            if (this.f9275b == f10) {
                return true;
            }
            this.f9275b = f10;
            return false;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: b */
        public C6643a mo10163b() {
            return this.f9274a;
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: c */
        public boolean mo10164c(float f10) {
            return !this.f9274a.m29053i();
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: d */
        public float mo10165d() {
            return this.f9274a.m29047c();
        }

        @Override // p253V0.AbstractC2617a.d
        /* JADX INFO: renamed from: e */
        public float mo10166e() {
            return this.f9274a.m29050f();
        }

        @Override // p253V0.AbstractC2617a.d
        public boolean isEmpty() {
            return false;
        }
    }

    AbstractC2617a(List list) {
        this.f9264c = m10146q(list);
    }

    /* JADX INFO: renamed from: g */
    private float m10145g() {
        if (this.f9268g == -1.0f) {
            this.f9268g = this.f9264c.mo10166e();
        }
        return this.f9268g;
    }

    /* JADX INFO: renamed from: q */
    private static d m10146q(List list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    /* JADX INFO: renamed from: a */
    public void m10147a(b bVar) {
        this.f9262a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    protected C6643a m10148b() {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C6643a c6643aMo10163b = this.f9264c.mo10163b();
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return c6643aMo10163b;
    }

    /* JADX INFO: renamed from: c */
    float mo10149c() {
        if (this.f9269h == -1.0f) {
            this.f9269h = this.f9264c.mo10165d();
        }
        return this.f9269h;
    }

    /* JADX INFO: renamed from: d */
    protected float m10150d() {
        Interpolator interpolator;
        C6643a c6643aM10148b = m10148b();
        if (c6643aM10148b == null || c6643aM10148b.m29053i() || (interpolator = c6643aM10148b.f25908d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(m10151e());
    }

    /* JADX INFO: renamed from: e */
    float m10151e() {
        if (this.f9263b) {
            return 0.0f;
        }
        C6643a c6643aM10148b = m10148b();
        if (c6643aM10148b.m29053i()) {
            return 0.0f;
        }
        return (this.f9265d - c6643aM10148b.m29050f()) / (c6643aM10148b.m29047c() - c6643aM10148b.m29050f());
    }

    /* JADX INFO: renamed from: f */
    public float m10152f() {
        return this.f9265d;
    }

    /* JADX INFO: renamed from: h */
    public Object mo10153h() {
        float fM10151e = m10151e();
        if (this.f9266e == null && this.f9264c.mo10162a(fM10151e) && !mo10161p()) {
            return this.f9267f;
        }
        C6643a c6643aM10148b = m10148b();
        Interpolator interpolator = c6643aM10148b.f25909e;
        Object objMo10154i = (interpolator == null || c6643aM10148b.f25910f == null) ? mo10154i(c6643aM10148b, m10150d()) : mo10155j(c6643aM10148b, fM10151e, interpolator.getInterpolation(fM10151e), c6643aM10148b.f25910f.getInterpolation(fM10151e));
        this.f9267f = objMo10154i;
        return objMo10154i;
    }

    /* JADX INFO: renamed from: i */
    abstract Object mo10154i(C6643a c6643a, float f10);

    /* JADX INFO: renamed from: j */
    protected Object mo10155j(C6643a c6643a, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public boolean m10156k() {
        return this.f9266e != null;
    }

    /* JADX INFO: renamed from: l */
    public void mo10157l() {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i10 = 0; i10 < this.f9262a.size(); i10++) {
            ((b) this.f9262a.get(i10)).mo9473a();
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m10158m() {
        this.f9263b = true;
    }

    /* JADX INFO: renamed from: n */
    public void mo10159n(float f10) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f9264c.isEmpty()) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f10 < m10145g()) {
            f10 = m10145g();
        } else if (f10 > mo10149c()) {
            f10 = mo10149c();
        }
        if (f10 == this.f9265d) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f9265d = f10;
            if (this.f9264c.mo10164c(f10)) {
                mo10157l();
            }
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m10160o(C6645c c6645c) {
        C6645c c6645c2 = this.f9266e;
        if (c6645c2 != null) {
            c6645c2.m29063c(null);
        }
        this.f9266e = c6645c;
        if (c6645c != null) {
            c6645c.m29063c(this);
        }
    }

    /* JADX INFO: renamed from: p */
    protected boolean mo10161p() {
        return false;
    }
}
