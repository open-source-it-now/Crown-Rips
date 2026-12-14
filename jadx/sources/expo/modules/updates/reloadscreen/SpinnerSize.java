package expo.modules.updates.reloadscreen;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, m34231d2 = {"Lexpo/modules/updates/reloadscreen/SpinnerSize;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SMALL", "MEDIUM", "LARGE", "getSize", "", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public enum SpinnerSize implements Enumerable {
    SMALL("small"),
    MEDIUM("medium"),
    LARGE("large");

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC8800a.m37687a(values());
    private final String value;

    /* JADX INFO: renamed from: expo.modules.updates.reloadscreen.SpinnerSize$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C6378a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24229a;

        static {
            int[] iArr = new int[SpinnerSize.values().length];
            try {
                iArr[SpinnerSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpinnerSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpinnerSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24229a = iArr;
        }
    }

    SpinnerSize(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getSize() {
        int i10 = C6378a.f24229a[ordinal()];
        if (i10 == 1) {
            return 24;
        }
        if (i10 == 2) {
            return 48;
        }
        if (i10 == 3) {
            return 72;
        }
        throw new C8206k();
    }

    public final String getValue() {
        return this.value;
    }
}
