package p025C0;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0245a implements InterfaceC0249e {

    /* JADX INFO: renamed from: c */
    private static final Set f918c = new HashSet();

    /* JADX INFO: renamed from: a */
    private final String f919a;

    /* JADX INFO: renamed from: b */
    private final String f920b;

    /* JADX INFO: renamed from: C0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        static final Set f921a = new HashSet(Arrays.asList(AbstractC0261q.m982d().mo953b()));
    }

    /* JADX INFO: renamed from: C0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends AbstractC0245a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C0.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends AbstractC0245a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C0.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d extends AbstractC0245a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: C0.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class e extends AbstractC0245a {
        e(String str) {
            super("IMPLEMENTATION_ONLY_FEATURE", str);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: C0.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class f extends AbstractC0245a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C0.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class g extends AbstractC0245a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C0.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class h extends AbstractC0245a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C0.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class i extends AbstractC0245a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C0.a$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class j extends AbstractC0245a {
        j(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: b */
        public final boolean mo963b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    AbstractC0245a(String str, String str2) {
        this.f919a = str;
        this.f920b = str2;
        f918c.add(this);
    }

    /* JADX INFO: renamed from: d */
    public static Set m961d() {
        return Collections.unmodifiableSet(f918c);
    }

    @Override // p025C0.InterfaceC0249e
    /* JADX INFO: renamed from: a */
    public String mo962a() {
        return this.f919a;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo963b();

    /* JADX INFO: renamed from: c */
    public boolean mo964c() {
        return AbstractC9469a.m40246b(a.f921a, this.f920b);
    }

    @Override // p025C0.InterfaceC0249e
    public boolean isSupported() {
        return mo963b() || mo964c();
    }
}
