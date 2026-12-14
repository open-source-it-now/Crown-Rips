package p096I;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: renamed from: I.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0900e {

    /* JADX INFO: renamed from: I.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static LocaleList m3445a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0903h m3444a(Configuration configuration) {
        return C0903h.m3451h(a.m3445a(configuration));
    }
}
