package androidx.work;

/* JADX INFO: renamed from: androidx.work.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3952l {

    /* JADX INFO: renamed from: androidx.work.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3952l {
        a() {
        }

        @Override // androidx.work.AbstractC3952l
        /* JADX INFO: renamed from: a */
        public AbstractC3951k mo17982a(String str) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC3952l m17981c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC3951k mo17982a(String str);

    /* JADX INFO: renamed from: b */
    public final AbstractC3951k m17983b(String str) {
        AbstractC3951k abstractC3951kMo17982a = mo17982a(str);
        return abstractC3951kMo17982a == null ? AbstractC3951k.m17980a(str) : abstractC3951kMo17982a;
    }
}
