package p593w4;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9296b {

    /* JADX INFO: renamed from: a */
    public static final C9296b f34905a = new C9296b();

    /* JADX INFO: renamed from: b */
    public static boolean f34906b;

    /* JADX INFO: renamed from: w4.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract a mo39829a(String str, Object obj);

        /* JADX INFO: renamed from: b */
        public abstract void mo39830b();
    }

    /* JADX INFO: renamed from: w4.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends a {

        /* JADX INFO: renamed from: a */
        private final long f34907a;

        public b(long j10) {
            this.f34907a = j10;
        }

        @Override // p593w4.C9296b.a
        /* JADX INFO: renamed from: a */
        public a mo39829a(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return this;
        }

        @Override // p593w4.C9296b.a
        /* JADX INFO: renamed from: b */
        public void mo39830b() {
            C9295a.m39822f(this.f34907a);
        }
    }

    /* JADX INFO: renamed from: w4.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends a {

        /* JADX INFO: renamed from: a */
        private final long f34908a;

        /* JADX INFO: renamed from: b */
        private final String f34909b;

        /* JADX INFO: renamed from: c */
        private final List f34910c;

        public c(long j10, String sectionName) {
            Intrinsics.checkNotNullParameter(sectionName, "sectionName");
            this.f34908a = j10;
            this.f34909b = sectionName;
            this.f34910c = new ArrayList();
        }

        /* JADX INFO: renamed from: c */
        private final void m39831c(String str, String str2) {
            this.f34910c.add(str + ": " + str2);
        }

        @Override // p593w4.C9296b.a
        /* JADX INFO: renamed from: a */
        public a mo39829a(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            m39831c(key, value.toString());
            return this;
        }

        @Override // p593w4.C9296b.a
        /* JADX INFO: renamed from: b */
        public void mo39830b() {
            String str;
            long j10 = this.f34908a;
            String str2 = this.f34909b;
            if (!C9296b.f34906b || this.f34910c.isEmpty()) {
                str = "";
            } else {
                str = " (" + String.join(", ", this.f34910c) + ")";
            }
            C9295a.m39818b(j10, str2 + str);
        }
    }

    private C9296b() {
    }

    /* JADX INFO: renamed from: a */
    public static final a m39827a(long j10, String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        return new c(j10, sectionName);
    }

    /* JADX INFO: renamed from: b */
    public static final a m39828b(long j10) {
        return new b(j10);
    }
}
