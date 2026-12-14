package p123K2;

import p098I1.AbstractC0924k;
import p134L1.InterfaceC1291c;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: K2.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1198n extends InterfaceC1208x, InterfaceC1291c {

    /* JADX INFO: renamed from: K2.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Object f3863a;

        /* JADX INFO: renamed from: b */
        public final AbstractC1460a f3864b;

        /* JADX INFO: renamed from: e */
        public final b f3867e;

        /* JADX INFO: renamed from: g */
        public int f3869g;

        /* JADX INFO: renamed from: c */
        public int f3865c = 0;

        /* JADX INFO: renamed from: d */
        public boolean f3866d = false;

        /* JADX INFO: renamed from: f */
        public int f3868f = 0;

        private a(Object obj, AbstractC1460a abstractC1460a, b bVar, int i10) {
            this.f3863a = AbstractC0924k.m3502g(obj);
            this.f3864b = (AbstractC1460a) AbstractC0924k.m3502g(AbstractC1460a.m5388o(abstractC1460a));
            this.f3867e = bVar;
            this.f3869g = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m4479a(Object obj, AbstractC1460a abstractC1460a, int i10, b bVar) {
            return new a(obj, abstractC1460a, bVar, i10);
        }

        /* JADX INFO: renamed from: b */
        public static a m4480b(Object obj, AbstractC1460a abstractC1460a, b bVar) {
            return m4479a(obj, abstractC1460a, -1, bVar);
        }
    }

    /* JADX INFO: renamed from: K2.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3120a(Object obj, boolean z10);
    }

    /* JADX INFO: renamed from: d */
    AbstractC1460a mo4477d(Object obj);

    /* JADX INFO: renamed from: f */
    AbstractC1460a mo4478f(Object obj, AbstractC1460a abstractC1460a, b bVar);
}
