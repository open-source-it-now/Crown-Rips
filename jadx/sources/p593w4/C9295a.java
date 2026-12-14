package p593w4;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: w4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9295a {

    /* JADX INFO: renamed from: a */
    public static final C9295a f34898a = new C9295a();

    /* JADX INFO: renamed from: w4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        THREAD('t'),
        PROCESS('p'),
        GLOBAL('g');


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f34903f = AbstractC8800a.m37687a(m39826a());

        /* JADX INFO: renamed from: a */
        private final char f34904a;

        a(char c10) {
            this.f34904a = c10;
        }
    }

    private C9295a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m39817a(long j10, String sectionName, int i10) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        AbstractC9476a.m40297a(sectionName, i10);
    }

    /* JADX INFO: renamed from: b */
    public static final void m39818b(long j10, String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        AbstractC9476a.m40298b(sectionName);
    }

    /* JADX INFO: renamed from: c */
    public static final void m39819c(long j10, String sectionName, String[] args, int i10) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(args, "args");
        AbstractC9476a.m40298b(sectionName + "|" + f34898a.m39820d(args, i10));
    }

    /* JADX INFO: renamed from: d */
    private final String m39820d(String[] strArr, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 1; i11 < i10; i11 += 2) {
            String str = strArr[i11 - 1];
            String str2 = strArr[i11];
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            if (i11 < i10 - 1) {
                sb2.append(';');
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public static final void m39821e(long j10, String sectionName, int i10) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        AbstractC9476a.m40299c(sectionName, i10);
    }

    /* JADX INFO: renamed from: f */
    public static final void m39822f(long j10) {
        AbstractC9476a.m40300d();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m39823g(long j10) {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final void m39825i(long j10, String sectionName, Runnable block) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(block, "block");
        m39818b(j10, sectionName);
        try {
            block.run();
        } finally {
            m39822f(j10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m39824h(long j10, String str, a aVar) {
    }
}
