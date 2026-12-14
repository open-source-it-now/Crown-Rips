package p405h4;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: h4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC6720k {
    SOLID,
    DASHED,
    DOTTED;


    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ EnumEntries f26604f = AbstractC8800a.m37687a(m29494a());

    /* JADX INFO: renamed from: a */
    public static final a f26599a = new a(null);

    /* JADX INFO: renamed from: h4.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC6720k m29496a(String borderStyle) {
            Intrinsics.checkNotNullParameter(borderStyle, "borderStyle");
            String lowerCase = borderStyle.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1338941519) {
                if (lowerCase.equals("dashed")) {
                    return EnumC6720k.DASHED;
                }
                return null;
            }
            if (iHashCode == -1325970902) {
                if (lowerCase.equals("dotted")) {
                    return EnumC6720k.DOTTED;
                }
                return null;
            }
            if (iHashCode == 109618859 && lowerCase.equals("solid")) {
                return EnumC6720k.SOLID;
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC6720k m29495b(String str) {
        return f26599a.m29496a(str);
    }
}
