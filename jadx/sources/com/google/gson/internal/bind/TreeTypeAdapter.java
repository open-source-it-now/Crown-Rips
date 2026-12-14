package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.InterfaceC5673f;
import com.google.gson.InterfaceC5736m;
import com.google.gson.InterfaceC5742s;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class TreeTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: a */
    final C5671d f22089a;

    /* JADX INFO: renamed from: b */
    private final C0617a f22090b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5742s f22091c;

    /* JADX INFO: renamed from: d */
    private final C5690b f22092d = new C5690b();

    /* JADX INFO: renamed from: e */
    private AbstractC5741r f22093e;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class SingleTypeFactory implements InterfaceC5742s {

        /* JADX INFO: renamed from: a */
        private final C0617a f22094a;

        /* JADX INFO: renamed from: b */
        private final boolean f22095b;

        /* JADX INFO: renamed from: c */
        private final Class f22096c;

        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            boolean zIsAssignableFrom;
            C0617a c0617a2 = this.f22094a;
            if (c0617a2 != null) {
                zIsAssignableFrom = c0617a2.equals(c0617a) || (this.f22095b && this.f22094a.m2537d() == c0617a.m2536c());
            } else {
                zIsAssignableFrom = this.f22096c.isAssignableFrom(c0617a.m2536c());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(null, null, c5671d, c0617a, this);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TreeTypeAdapter$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class C5690b {
        private C5690b() {
        }
    }

    public TreeTypeAdapter(InterfaceC5736m interfaceC5736m, InterfaceC5673f interfaceC5673f, C5671d c5671d, C0617a c0617a, InterfaceC5742s interfaceC5742s) {
        this.f22089a = c5671d;
        this.f22090b = c0617a;
        this.f22091c = interfaceC5742s;
    }

    /* JADX INFO: renamed from: e */
    private AbstractC5741r m24399e() {
        AbstractC5741r abstractC5741r = this.f22093e;
        if (abstractC5741r != null) {
            return abstractC5741r;
        }
        AbstractC5741r abstractC5741rM24331m = this.f22089a.m24331m(this.f22091c, this.f22090b);
        this.f22093e = abstractC5741rM24331m;
        return abstractC5741rM24331m;
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: b */
    public Object mo24341b(C0799a c0799a) {
        return m24399e().mo24341b(c0799a);
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: d */
    public void mo24342d(C0801c c0801c, Object obj) {
        m24399e().mo24342d(c0801c, obj);
    }
}
