package p126K5;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: K5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1225c {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, "ISO-8859-1"),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, 170}, "US-ASCII"),
    Big5(28),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");


    /* JADX INFO: renamed from: J */
    private static final Map f4011J = new HashMap();

    /* JADX INFO: renamed from: K */
    private static final Map f4012K = new HashMap();

    /* JADX INFO: renamed from: a */
    private final int[] f4032a;

    /* JADX INFO: renamed from: b */
    private final String[] f4033b;

    static {
        for (EnumC1225c enumC1225c : values()) {
            for (int i10 : enumC1225c.f4032a) {
                f4011J.put(Integer.valueOf(i10), enumC1225c);
            }
            f4012K.put(enumC1225c.name(), enumC1225c);
            for (String str : enumC1225c.f4033b) {
                f4012K.put(str, enumC1225c);
            }
        }
    }

    EnumC1225c(int i10) {
        this(new int[]{i10}, new String[0]);
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1225c m4594a(String str) {
        return (EnumC1225c) f4012K.get(str);
    }

    /* JADX INFO: renamed from: b */
    public int m4595b() {
        return this.f4032a[0];
    }

    EnumC1225c(int i10, String... strArr) {
        this.f4032a = new int[]{i10};
        this.f4033b = strArr;
    }

    EnumC1225c(int[] iArr, String... strArr) {
        this.f4032a = iArr;
        this.f4033b = strArr;
    }
}
