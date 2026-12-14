package p243U2;

import com.facebook.imagepipeline.memory.AbstractC4372f;
import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.C4369c;
import com.facebook.imagepipeline.memory.C4370d;
import com.facebook.imagepipeline.memory.C4371e;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import java.lang.reflect.InvocationTargetException;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p134L1.C1300l;
import p134L1.InterfaceC1289a;
import p134L1.InterfaceC1292d;
import p134L1.InterfaceC1297i;
import p147M2.AbstractC1516z;

/* JADX INFO: renamed from: U2.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2495y {

    /* JADX INFO: renamed from: a */
    private final C2493w f8762a;

    /* JADX INFO: renamed from: b */
    private AbstractC4372f f8763b;

    /* JADX INFO: renamed from: c */
    private InterfaceC2474d f8764c;

    /* JADX INFO: renamed from: d */
    private AbstractC4372f f8765d;

    /* JADX INFO: renamed from: e */
    private C4370d f8766e;

    /* JADX INFO: renamed from: f */
    private AbstractC4372f f8767f;

    /* JADX INFO: renamed from: g */
    private InterfaceC1297i f8768g;

    /* JADX INFO: renamed from: h */
    private C1300l f8769h;

    /* JADX INFO: renamed from: i */
    private InterfaceC1289a f8770i;

    public C2495y(C2493w c2493w) {
        this.f8762a = (C2493w) AbstractC0924k.m3502g(c2493w);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4372f m9615a() {
        if (this.f8763b == null) {
            try {
                this.f8763b = (AbstractC4372f) AshmemMemoryChunkPool.class.getConstructor(InterfaceC1292d.class, C2496z.class, InterfaceC2470A.class).newInstance(this.f8762a.m9597i(), this.f8762a.m9595g(), this.f8762a.m9596h());
            } catch (ClassNotFoundException unused) {
                this.f8763b = null;
            } catch (IllegalAccessException unused2) {
                this.f8763b = null;
            } catch (InstantiationException unused3) {
                this.f8763b = null;
            } catch (NoSuchMethodException unused4) {
                this.f8763b = null;
            } catch (InvocationTargetException unused5) {
                this.f8763b = null;
            }
        }
        return this.f8763b;
    }

    /* JADX INFO: renamed from: f */
    private AbstractC4372f m9616f(int i10) {
        if (i10 == 0) {
            return m9621g();
        }
        if (i10 == 1) {
            return m9618c();
        }
        if (i10 == 2) {
            return m9615a();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX INFO: renamed from: b */
    public InterfaceC2474d m9617b() {
        if (this.f8764c == null) {
            String strM9593e = this.f8762a.m9593e();
            switch (strM9593e.hashCode()) {
                case -1868884870:
                    if (!strM9593e.equals("legacy_default_params")) {
                        this.f8764c = new C4369c(this.f8762a.m9597i(), this.f8762a.m9591c(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    } else {
                        this.f8764c = new C4369c(this.f8762a.m9597i(), C2479i.m9561a(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    }
                    break;
                case -1106578487:
                    strM9593e.equals("legacy");
                    this.f8764c = new C4369c(this.f8762a.m9597i(), this.f8762a.m9591c(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    break;
                case -404562712:
                    if (!strM9593e.equals("experimental")) {
                        this.f8764c = new C4369c(this.f8762a.m9597i(), this.f8762a.m9591c(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    } else {
                        this.f8764c = new C2485o(this.f8762a.m9590b(), this.f8762a.m9589a(), C2491u.m9587h(), this.f8762a.m9601m() ? this.f8762a.m9597i() : null);
                    }
                    break;
                case -402149703:
                    if (!strM9593e.equals("dummy_with_tracking")) {
                        this.f8764c = new C4369c(this.f8762a.m9597i(), this.f8762a.m9591c(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    } else {
                        this.f8764c = new C2484n();
                    }
                    break;
                case 95945896:
                    if (!strM9593e.equals("dummy")) {
                        this.f8764c = new C4369c(this.f8762a.m9597i(), this.f8762a.m9591c(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    } else {
                        this.f8764c = new C2483m();
                    }
                    break;
                default:
                    this.f8764c = new C4369c(this.f8762a.m9597i(), this.f8762a.m9591c(), this.f8762a.m9592d(), this.f8762a.m9600l());
                    break;
            }
        }
        return this.f8764c;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC4372f m9618c() {
        if (this.f8765d == null) {
            try {
                this.f8765d = (AbstractC4372f) BufferMemoryChunkPool.class.getConstructor(InterfaceC1292d.class, C2496z.class, InterfaceC2470A.class).newInstance(this.f8762a.m9597i(), this.f8762a.m9595g(), this.f8762a.m9596h());
            } catch (ClassNotFoundException unused) {
                this.f8765d = null;
            } catch (IllegalAccessException unused2) {
                this.f8765d = null;
            } catch (InstantiationException unused3) {
                this.f8765d = null;
            } catch (NoSuchMethodException unused4) {
                this.f8765d = null;
            } catch (InvocationTargetException unused5) {
                this.f8765d = null;
            }
        }
        return this.f8765d;
    }

    /* JADX INFO: renamed from: d */
    public C4370d m9619d() {
        if (this.f8766e == null) {
            this.f8766e = new C4370d(this.f8762a.m9597i(), this.f8762a.m9594f());
        }
        return this.f8766e;
    }

    /* JADX INFO: renamed from: e */
    public int m9620e() {
        return this.f8762a.m9594f().f8777g;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC4372f m9621g() {
        if (this.f8767f == null) {
            try {
                this.f8767f = (AbstractC4372f) NativeMemoryChunkPool.class.getConstructor(InterfaceC1292d.class, C2496z.class, InterfaceC2470A.class).newInstance(this.f8762a.m9597i(), this.f8762a.m9595g(), this.f8762a.m9596h());
            } catch (ClassNotFoundException e10) {
                AbstractC1026a.m3960k("PoolFactory", "", e10);
                this.f8767f = null;
            } catch (IllegalAccessException e11) {
                AbstractC1026a.m3960k("PoolFactory", "", e11);
                this.f8767f = null;
            } catch (InstantiationException e12) {
                AbstractC1026a.m3960k("PoolFactory", "", e12);
                this.f8767f = null;
            } catch (NoSuchMethodException e13) {
                AbstractC1026a.m3960k("PoolFactory", "", e13);
                this.f8767f = null;
            } catch (InvocationTargetException e14) {
                AbstractC1026a.m3960k("PoolFactory", "", e14);
                this.f8767f = null;
            }
        }
        return this.f8767f;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1297i m9622h() {
        return m9623i(!AbstractC1516z.m5754a() ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC1297i m9623i(int i10) {
        if (this.f8768g == null) {
            AbstractC4372f abstractC4372fM9616f = m9616f(i10);
            AbstractC0924k.m3503h(abstractC4372fM9616f, "failed to get pool for chunk type: " + i10);
            this.f8768g = new C2490t(abstractC4372fM9616f, m9624j());
        }
        return this.f8768g;
    }

    /* JADX INFO: renamed from: j */
    public C1300l m9624j() {
        if (this.f8769h == null) {
            this.f8769h = new C1300l(m9625k());
        }
        return this.f8769h;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC1289a m9625k() {
        if (this.f8770i == null) {
            this.f8770i = new C4371e(this.f8762a.m9597i(), this.f8762a.m9598j(), this.f8762a.m9599k());
        }
        return this.f8770i;
    }
}
