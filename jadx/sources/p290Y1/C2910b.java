package p290Y1;

import java.util.List;
import p098I1.AbstractC0928o;
import p098I1.C0919f;
import p098I1.InterfaceC0927n;
import p579v2.InterfaceC9219g;

/* JADX INFO: renamed from: Y1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2910b {

    /* JADX INFO: renamed from: a */
    private final C0919f f10431a;

    /* JADX INFO: renamed from: b */
    private final C2916h f10432b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0927n f10433c;

    /* JADX INFO: renamed from: Y1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private List f10434a;

        /* JADX INFO: renamed from: b */
        private InterfaceC0927n f10435b;

        /* JADX INFO: renamed from: c */
        private C2916h f10436c;

        /* JADX INFO: renamed from: c */
        static /* bridge */ /* synthetic */ InterfaceC9219g m11385c(a aVar) {
            aVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: e */
        public C2910b m11387e() {
            return new C2910b(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public static a m11378e() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public C0919f m11379a() {
        return this.f10431a;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC0927n m11380b() {
        return this.f10433c;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC9219g m11381c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public C2916h m11382d() {
        return this.f10432b;
    }

    private C2910b(a aVar) {
        this.f10431a = aVar.f10434a != null ? C0919f.m3483a(aVar.f10434a) : null;
        this.f10433c = aVar.f10435b != null ? aVar.f10435b : AbstractC0928o.m3510a(Boolean.FALSE);
        this.f10432b = aVar.f10436c;
        a.m11385c(aVar);
    }
}
