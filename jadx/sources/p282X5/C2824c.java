package p282X5;

import com.optimove.android.main.sdk_configs.configs.Configs;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p306Z5.AbstractC3144c;
import p306Z5.C3142a;
import p306Z5.C3143b;
import p306Z5.C3145d;
import p306Z5.C3146e;
import p306Z5.C3148g;
import p420i6.C6842c;

/* JADX INFO: renamed from: X5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2824c {

    /* JADX INFO: renamed from: b */
    private C2822a f10130b;

    /* JADX INFO: renamed from: d */
    private C3148g f10132d;

    /* JADX INFO: renamed from: e */
    private C3145d f10133e;

    /* JADX INFO: renamed from: a */
    private final Object f10129a = new Object();

    /* JADX INFO: renamed from: c */
    private ExecutorService f10131c = Executors.newSingleThreadExecutor();

    public C2824c(C2822a c2822a) {
        this.f10130b = c2822a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11044a(C2824c c2824c, Configs configs) {
        C3146e c3146eM11033e = c2824c.f10130b.m11033e(configs.m25069c().m25079a());
        C3143b c3143bM11032d = c2824c.f10130b.m11032d(configs.m25067a(), configs.m25069c().m25079a());
        C6842c c6842cM11037i = c2824c.f10130b.m11037i(configs.m25070d());
        C3142a c3142aM11030b = c2824c.f10130b.m11030b(configs.m25067a(), c2824c.f10130b.m11036h(configs.m25069c()), c6842cM11037i, c2824c.f10130b.m11035g(configs.m25071e()), configs.m25072f(), configs.m25073g());
        c3146eM11033e.mo12245c(c3143bM11032d);
        c3143bM11032d.mo12245c(c3142aM11030b);
        c2824c.f10133e.mo12245c(c3146eM11033e);
    }

    /* JADX INFO: renamed from: b */
    private void m11045b() {
        synchronized (this.f10129a) {
            try {
                if (this.f10132d == null) {
                    this.f10133e = this.f10130b.m11031c();
                    C3148g c3148gM11034f = this.f10130b.m11034f(this.f10131c);
                    this.f10132d = c3148gM11034f;
                    c3148gM11034f.mo12245c(this.f10133e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public AbstractC3144c m11046c() {
        m11045b();
        return this.f10132d;
    }

    /* JADX INFO: renamed from: d */
    public void m11047d(final Configs configs) {
        m11045b();
        this.f10131c.submit(new Runnable() { // from class: X5.b
            @Override // java.lang.Runnable
            public final void run() {
                C2824c.m11044a(this.f10127a, configs);
            }
        });
    }
}
