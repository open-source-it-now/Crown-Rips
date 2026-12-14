package p525q9;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8812e extends AbstractC8825r {
    public C8812e(char c10) {
        super(Character.valueOf(c10));
    }

    /* JADX INFO: renamed from: c */
    private final String m37695c(char c10) {
        switch (c10) {
            case '\b':
                return "\\b";
            case '\t':
                return "\\t";
            case '\n':
                return "\\n";
            case 11:
            default:
                return m37696e(c10) ? String.valueOf(c10) : "?";
            case '\f':
                return "\\f";
            case '\r':
                return "\\r";
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m37696e(char c10) {
        byte type = (byte) Character.getType(c10);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 mo37692a(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC0382d0 abstractC0382d0M3792v = module.mo2265o().m3792v();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3792v, "getCharType(...)");
        return abstractC0382d0M3792v;
    }

    @Override // p525q9.AbstractC8814g
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(((Character) mo37702b()).charValue()), m37695c(((Character) mo37702b()).charValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
