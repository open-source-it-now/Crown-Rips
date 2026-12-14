package com.google.gson;

import java.io.IOException;
import java.math.BigDecimal;
import p030C5.C0317f;
import p078G5.C0799a;
import p078G5.C0802d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC5739p implements InterfaceC5740q {

    /* JADX INFO: renamed from: a */
    public static final EnumC5739p f22193a;

    /* JADX INFO: renamed from: b */
    public static final EnumC5739p f22194b;

    /* JADX INFO: renamed from: c */
    public static final EnumC5739p f22195c;

    /* JADX INFO: renamed from: d */
    public static final EnumC5739p f22196d;

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ EnumC5739p[] f22197e;

    /* JADX INFO: renamed from: com.google.gson.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final enum a extends EnumC5739p {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.InterfaceC5740q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double mo24480a(C0799a c0799a) {
            return Double.valueOf(c0799a.nextDouble());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f22193a = aVar;
        EnumC5739p enumC5739p = new EnumC5739p("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.p.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5740q
            /* JADX INFO: renamed from: a */
            public Number mo24480a(C0799a c0799a) {
                return new C0317f(c0799a.m3163I());
            }
        };
        f22194b = enumC5739p;
        EnumC5739p enumC5739p2 = new EnumC5739p("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.p.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5740q
            /* JADX INFO: renamed from: a */
            public Number mo24480a(C0799a c0799a) throws IOException {
                String strM3163I = c0799a.m3163I();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strM3163I));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strM3163I);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!c0799a.m3166j()) {
                                throw new C0802d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c0799a.m3170t());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e10) {
                    throw new C5734k("Cannot parse " + strM3163I + "; at path " + c0799a.m3170t(), e10);
                }
            }
        };
        f22195c = enumC5739p2;
        EnumC5739p enumC5739p3 = new EnumC5739p("BIG_DECIMAL", 3) { // from class: com.google.gson.p.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5740q
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public BigDecimal mo24480a(C0799a c0799a) throws IOException {
                String strM3163I = c0799a.m3163I();
                try {
                    return new BigDecimal(strM3163I);
                } catch (NumberFormatException e10) {
                    throw new C5734k("Cannot parse " + strM3163I + "; at path " + c0799a.m3170t(), e10);
                }
            }
        };
        f22196d = enumC5739p3;
        f22197e = new EnumC5739p[]{aVar, enumC5739p, enumC5739p2, enumC5739p3};
    }

    private EnumC5739p(String str, int i10) {
        super(str, i10);
    }

    public static EnumC5739p valueOf(String str) {
        return (EnumC5739p) Enum.valueOf(EnumC5739p.class, str);
    }

    public static EnumC5739p[] values() {
        return (EnumC5739p[]) f22197e.clone();
    }

    /* synthetic */ EnumC5739p(String str, int i10, a aVar) {
        this(str, i10);
    }
}
