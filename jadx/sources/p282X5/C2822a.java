package p282X5;

import android.content.Context;
import com.optimove.android.main.sdk_configs.configs.OptitrackConfigs;
import com.optimove.android.main.sdk_configs.configs.RealtimeConfigs;
import com.optimove.android.optistream.C5885a;
import com.optimove.android.optistream.C5886b;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import p306Z5.C3142a;
import p306Z5.C3143b;
import p306Z5.C3145d;
import p306Z5.C3146e;
import p306Z5.C3148g;
import p369e6.C6168a;
import p420i6.C6842c;

/* JADX INFO: renamed from: X5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2822a {

    /* JADX INFO: renamed from: a */
    private C6168a f10115a;

    /* JADX INFO: renamed from: b */
    private C2828g f10116b;

    /* JADX INFO: renamed from: c */
    private int f10117c;

    /* JADX INFO: renamed from: d */
    private C5885a f10118d;

    /* JADX INFO: renamed from: e */
    private C2825d f10119e;

    /* JADX INFO: renamed from: f */
    private Context f10120f;

    /* JADX INFO: renamed from: X5.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        C2822a build();
    }

    /* JADX INFO: renamed from: X5.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c implements h, g, e, i, f, d, b {

        /* JADX INFO: renamed from: a */
        private C6168a f10121a;

        /* JADX INFO: renamed from: b */
        private C2828g f10122b;

        /* JADX INFO: renamed from: c */
        private int f10123c;

        /* JADX INFO: renamed from: d */
        private C5885a f10124d;

        /* JADX INFO: renamed from: e */
        private C2825d f10125e;

        /* JADX INFO: renamed from: f */
        private Context f10126f;

        @Override // p282X5.C2822a.e
        /* JADX INFO: renamed from: a */
        public g mo11038a(C6168a c6168a) {
            this.f10121a = c6168a;
            return this;
        }

        @Override // p282X5.C2822a.d
        /* JADX INFO: renamed from: b */
        public b mo11039b(Context context) {
            this.f10126f = context;
            return this;
        }

        @Override // p282X5.C2822a.b
        public C2822a build() {
            return new C2822a(this.f10121a, this.f10122b, this.f10123c, this.f10124d, this.f10125e, this.f10126f);
        }

        @Override // p282X5.C2822a.h
        /* JADX INFO: renamed from: c */
        public f mo11040c(C5885a c5885a) {
            this.f10124d = c5885a;
            return this;
        }

        @Override // p282X5.C2822a.i
        /* JADX INFO: renamed from: d */
        public e mo11041d(C2828g c2828g) {
            this.f10122b = c2828g;
            return this;
        }

        @Override // p282X5.C2822a.f
        /* JADX INFO: renamed from: e */
        public d mo11042e(C2825d c2825d) {
            this.f10125e = c2825d;
            return this;
        }

        @Override // p282X5.C2822a.g
        /* JADX INFO: renamed from: f */
        public h mo11043f(int i10) {
            this.f10123c = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: X5.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: b */
        b mo11039b(Context context);
    }

    /* JADX INFO: renamed from: X5.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        g mo11038a(C6168a c6168a);
    }

    /* JADX INFO: renamed from: X5.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface f {
        /* JADX INFO: renamed from: e */
        d mo11042e(C2825d c2825d);
    }

    /* JADX INFO: renamed from: X5.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface g {
        /* JADX INFO: renamed from: f */
        h mo11043f(int i10);
    }

    /* JADX INFO: renamed from: X5.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface h {
        /* JADX INFO: renamed from: c */
        f mo11040c(C5885a c5885a);
    }

    /* JADX INFO: renamed from: X5.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface i {
        /* JADX INFO: renamed from: d */
        e mo11041d(C2828g c2828g);
    }

    /* JADX INFO: renamed from: a */
    public static i m11029a() {
        return new c();
    }

    /* JADX INFO: renamed from: b */
    public C3142a m11030b(Map map, C5886b c5886b, C6842c c6842c, C2826e c2826e, boolean z10, boolean z11) {
        return new C3142a(map, c5886b, c6842c, c2826e, z10, z11);
    }

    /* JADX INFO: renamed from: c */
    public C3145d m11031c() {
        return new C3145d(this.f10117c);
    }

    /* JADX INFO: renamed from: d */
    public C3143b m11032d(Map map, int i10) {
        return new C3143b(map, i10);
    }

    /* JADX INFO: renamed from: e */
    public C3146e m11033e(int i10) {
        return new C3146e(i10);
    }

    /* JADX INFO: renamed from: f */
    public C3148g m11034f(ExecutorService executorService) {
        return new C3148g(executorService);
    }

    /* JADX INFO: renamed from: g */
    public C2826e m11035g(int i10) {
        return new C2826e(i10, this.f10116b);
    }

    /* JADX INFO: renamed from: h */
    public C5886b m11036h(OptitrackConfigs optitrackConfigs) {
        return new C5886b(this.f10115a, this.f10119e, this.f10118d, optitrackConfigs);
    }

    /* JADX INFO: renamed from: i */
    public C6842c m11037i(RealtimeConfigs realtimeConfigs) {
        return new C6842c(this.f10115a, realtimeConfigs, this.f10120f);
    }

    private C2822a(C6168a c6168a, C2828g c2828g, int i10, C5885a c5885a, C2825d c2825d, Context context) {
        this.f10115a = c6168a;
        this.f10116b = c2828g;
        this.f10117c = i10;
        this.f10118d = c5885a;
        this.f10119e = c2825d;
        this.f10120f = context;
    }
}
