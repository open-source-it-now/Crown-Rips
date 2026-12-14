package androidx.work;

import java.util.List;

/* JADX INFO: renamed from: androidx.work.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3951k {

    /* JADX INFO: renamed from: a */
    private static final String f16233a = AbstractC3953m.m17986f("InputMerger");

    /* JADX INFO: renamed from: a */
    public static AbstractC3951k m17980a(String str) {
        try {
            return (AbstractC3951k) Class.forName(str).newInstance();
        } catch (Exception e10) {
            AbstractC3953m.m17984c().mo17988b(f16233a, "Trouble instantiating + " + str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract C3926e mo17775b(List list);
}
