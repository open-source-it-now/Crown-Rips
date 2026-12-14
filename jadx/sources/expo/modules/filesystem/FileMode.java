package expo.modules.filesystem;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p357d7.C6026g;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0013"}, m34231d2 = {"Lexpo/modules/filesystem/FileMode;", "Lexpo/modules/kotlin/types/Enumerable;", "", "descriptor", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescriptor", "()Ljava/lang/String;", "READ", "WRITE", "APPEND", "TRUNCATE", "READ_WRITE", "rafMode", "getRafMode", "ensureCanRead", "", "ensureCanWrite", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public enum FileMode implements Enumerable {
    READ("r"),
    WRITE("w"),
    APPEND("wa"),
    TRUNCATE("wt"),
    READ_WRITE("rw");

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC8800a.m37687a(values());
    private final String descriptor;

    /* JADX INFO: renamed from: expo.modules.filesystem.FileMode$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C6235a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23749a;

        static {
            int[] iArr = new int[FileMode.values().length];
            try {
                iArr[FileMode.READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileMode.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FileMode.WRITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FileMode.APPEND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FileMode.TRUNCATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f23749a = iArr;
        }
    }

    FileMode(String str) {
        this.descriptor = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final void ensureCanRead() throws C6026g {
        int i10 = C6235a.f23749a[ordinal()];
        if (i10 == 1 || i10 == 2) {
            return;
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new C8206k();
        }
        throw new C6026g("Cannot read. File opened in write-only mode.", null, 2, null);
    }

    public final void ensureCanWrite() throws C6026g {
        int i10 = C6235a.f23749a[ordinal()];
        if (i10 == 1) {
            throw new C6026g("Cannot write. File opened in read-only mode.", null, 2, null);
        }
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5) {
            throw new C8206k();
        }
    }

    public final String getDescriptor() {
        return this.descriptor;
    }

    public final String getRafMode() {
        return this == READ ? "r" : "rw";
    }
}
