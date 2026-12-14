package p141L8;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L8.w0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1430w0 {

    /* JADX INFO: renamed from: a */
    public static final C1430w0 f4637a = new C1430w0();

    /* JADX INFO: renamed from: b */
    private static final Map f4638b;

    /* JADX INFO: renamed from: c */
    private static final h f4639c;

    /* JADX INFO: renamed from: L8.w0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final a f4640c = new a();

        private a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: renamed from: L8.w0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final b f4641c = new b();

        private b() {
            super("internal", false);
        }
    }

    /* JADX INFO: renamed from: L8.w0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final c f4642c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: renamed from: L8.w0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final d f4643c = new d();

        private d() {
            super(ImagesContract.LOCAL, false);
        }
    }

    /* JADX INFO: renamed from: L8.w0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final e f4644c = new e();

        private e() {
            super("private", false);
        }
    }

    /* JADX INFO: renamed from: L8.w0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final f f4645c = new f();

        private f() {
            super("private_to_this", false);
        }

        @Override // p141L8.AbstractC1432x0
        /* JADX INFO: renamed from: b */
        public String mo5285b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: renamed from: L8.w0$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final g f4646c = new g();

        private g() {
            super("protected", true);
        }
    }

    /* JADX INFO: renamed from: L8.w0$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final h f4647c = new h();

        private h() {
            super("public", true);
        }
    }

    /* JADX INFO: renamed from: L8.w0$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i extends AbstractC1432x0 {

        /* JADX INFO: renamed from: c */
        public static final i f4648c = new i();

        private i() {
            super("unknown", false);
        }
    }

    static {
        Map mapC = AbstractC7944L.m34327c();
        mapC.put(f.f4645c, 0);
        mapC.put(e.f4644c, 0);
        mapC.put(b.f4641c, 1);
        mapC.put(g.f4646c, 1);
        h hVar = h.f4647c;
        mapC.put(hVar, 2);
        f4638b = AbstractC7944L.m34326b(mapC);
        f4639c = hVar;
    }

    private C1430w0() {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m5283a(AbstractC1432x0 first, AbstractC1432x0 second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first == second) {
            return 0;
        }
        Map map = f4638b;
        Integer num = (Integer) map.get(first);
        Integer num2 = (Integer) map.get(second);
        if (num == null || num2 == null || Intrinsics.m34617b(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5284b(AbstractC1432x0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == e.f4644c || visibility == f.f4645c;
    }
}
