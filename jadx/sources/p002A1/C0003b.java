package p002A1;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0003b implements InterfaceC0002a {

    /* JADX INFO: renamed from: b */
    public static final a f0b = new a(null);

    /* JADX INFO: renamed from: a */
    private final File f1a;

    /* JADX INFO: renamed from: A1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0003b m6a(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new C0003b(file, null);
        }

        /* JADX INFO: renamed from: b */
        public final C0003b m7b(File file) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (file != null) {
                return new C0003b(file, defaultConstructorMarker);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ C0003b(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    /* JADX INFO: renamed from: b */
    public static final C0003b m3b(File file) {
        return f0b.m6a(file);
    }

    /* JADX INFO: renamed from: c */
    public static final C0003b m4c(File file) {
        return f0b.m7b(file);
    }

    @Override // p002A1.InterfaceC0002a
    /* JADX INFO: renamed from: a */
    public InputStream mo2a() {
        return new FileInputStream(this.f1a);
    }

    /* JADX INFO: renamed from: d */
    public final File m5d() {
        return this.f1a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0003b)) {
            return false;
        }
        return Intrinsics.m34617b(this.f1a, ((C0003b) obj).f1a);
    }

    public int hashCode() {
        return this.f1a.hashCode();
    }

    @Override // p002A1.InterfaceC0002a
    public long size() {
        return this.f1a.length();
    }

    private C0003b(File file) {
        this.f1a = file;
    }
}
