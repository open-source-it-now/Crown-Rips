package p192Q;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: Q.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2050d {

    /* JADX INFO: renamed from: a */
    private final b f7079a;

    /* JADX INFO: renamed from: Q.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements b {

        /* JADX INFO: renamed from: a */
        final InputContentInfo f7080a;

        a(Object obj) {
            this.f7080a = (InputContentInfo) obj;
        }

        @Override // p192Q.C2050d.b
        /* JADX INFO: renamed from: a */
        public Uri mo7885a() {
            return this.f7080a.getContentUri();
        }

        @Override // p192Q.C2050d.b
        /* JADX INFO: renamed from: b */
        public void mo7886b() {
            this.f7080a.requestPermission();
        }

        @Override // p192Q.C2050d.b
        /* JADX INFO: renamed from: c */
        public Uri mo7887c() {
            return this.f7080a.getLinkUri();
        }

        @Override // p192Q.C2050d.b
        /* JADX INFO: renamed from: d */
        public Object mo7888d() {
            return this.f7080a;
        }

        @Override // p192Q.C2050d.b
        public ClipDescription getDescription() {
            return this.f7080a.getDescription();
        }
    }

    /* JADX INFO: renamed from: Q.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface b {
        /* JADX INFO: renamed from: a */
        Uri mo7885a();

        /* JADX INFO: renamed from: b */
        void mo7886b();

        /* JADX INFO: renamed from: c */
        Uri mo7887c();

        /* JADX INFO: renamed from: d */
        Object mo7888d();

        ClipDescription getDescription();
    }

    private C2050d(b bVar) {
        this.f7079a = bVar;
    }

    /* JADX INFO: renamed from: f */
    public static C2050d m7879f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C2050d(new a(obj));
    }

    /* JADX INFO: renamed from: a */
    public Uri m7880a() {
        return this.f7079a.mo7885a();
    }

    /* JADX INFO: renamed from: b */
    public ClipDescription m7881b() {
        return this.f7079a.getDescription();
    }

    /* JADX INFO: renamed from: c */
    public Uri m7882c() {
        return this.f7079a.mo7887c();
    }

    /* JADX INFO: renamed from: d */
    public void m7883d() {
        this.f7079a.mo7886b();
    }

    /* JADX INFO: renamed from: e */
    public Object m7884e() {
        return this.f7079a.mo7888d();
    }
}
