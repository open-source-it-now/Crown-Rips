package p025C0;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: C0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0254j {

    /* JADX INFO: renamed from: c */
    private static final Set f926c = new HashSet();

    /* JADX INFO: renamed from: a */
    private final String f927a;

    /* JADX INFO: renamed from: b */
    private final String f928b;

    /* JADX INFO: renamed from: C0.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends AbstractC0254j {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: renamed from: C0.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends AbstractC0254j {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    AbstractC0254j(String str, String str2) {
        this.f927a = str;
        this.f928b = str2;
        f926c.add(this);
    }
}
