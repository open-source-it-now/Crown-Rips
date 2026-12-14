package com.facebook.hermes.intl;

import android.icu.text.CompactDecimalFormat;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.MeasureFormat;
import android.icu.text.NumberingSystem;
import android.icu.util.Currency;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import android.os.Build;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.text.AttributedCharacterIterator;
import java.text.Format;
import java.util.ArrayList;
import p015B2.AbstractC0133d;
import p015B2.C0135f;
import p015B2.C0137h;
import p015B2.InterfaceC0131b;

/* JADX INFO: renamed from: com.facebook.hermes.intl.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4363j implements InterfaceC4356c {

    /* JADX INFO: renamed from: a */
    private Format f17637a;

    /* JADX INFO: renamed from: b */
    private android.icu.text.NumberFormat f17638b;

    /* JADX INFO: renamed from: c */
    private C0137h f17639c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4356c.h f17640d;

    /* JADX INFO: renamed from: e */
    private MeasureUnit f17641e;

    /* JADX INFO: renamed from: com.facebook.hermes.intl.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17642a;

        static {
            int[] iArr = new int[InterfaceC4356c.g.values().length];
            f17642a = iArr;
            try {
                iArr[InterfaceC4356c.g.NEVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17642a[InterfaceC4356c.g.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17642a[InterfaceC4356c.g.EXCEPTZERO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    C4363j() {
    }

    /* JADX INFO: renamed from: n */
    public static int m19379n(String str) throws C0135f {
        try {
            return Currency.getInstance(str).getDefaultFractionDigits();
        } catch (IllegalArgumentException unused) {
            throw new C0135f("Invalid currency code !");
        }
    }

    /* JADX INFO: renamed from: o */
    private void m19380o(android.icu.text.NumberFormat numberFormat, InterfaceC0131b interfaceC0131b, InterfaceC4356c.h hVar) {
        this.f17638b = numberFormat;
        this.f17637a = numberFormat;
        this.f17639c = (C0137h) interfaceC0131b;
        this.f17640d = hVar;
        numberFormat.setRoundingMode(4);
    }

    /* JADX INFO: renamed from: p */
    private static MeasureUnit m19381p(String str) throws C0135f {
        for (MeasureUnit measureUnit : MeasureUnit.getAvailable()) {
            if (!measureUnit.getSubtype().equals(str)) {
                if (measureUnit.getSubtype().equals(measureUnit.getType() + "-" + str)) {
                }
            }
            return measureUnit;
        }
        throw new C0135f("Unknown unit: " + str);
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: a */
    public AttributedCharacterIterator mo19335a(double d10) {
        try {
            try {
                Format format = this.f17637a;
                return (!(format instanceof MeasureFormat) || this.f17641e == null) ? format.formatToCharacterIterator(Double.valueOf(d10)) : format.formatToCharacterIterator(new Measure(Double.valueOf(d10), this.f17641e));
            } catch (RuntimeException unused) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d10));
            }
        } catch (NumberFormatException unused2) {
            return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).formatToCharacterIterator(Double.valueOf(d10));
        } catch (Exception unused3) {
            return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d10));
        }
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: b */
    public String mo19336b(double d10) {
        try {
            try {
                Format format = this.f17637a;
                return (!(format instanceof MeasureFormat) || this.f17641e == null) ? format.format(Double.valueOf(d10)) : format.format(new Measure(Double.valueOf(d10), this.f17641e));
            } catch (NumberFormatException unused) {
                return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).format(d10);
            }
        } catch (RuntimeException unused2) {
            return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).format(d10);
        }
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: c */
    public String mo19337c(InterfaceC0131b interfaceC0131b) {
        return NumberingSystem.getInstance((ULocale) interfaceC0131b.mo531h()).getName();
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: h */
    public String mo19342h(AttributedCharacterIterator.Attribute attribute, double d10) {
        if (attribute == android.icu.text.NumberFormat.Field.SIGN) {
            return Double.compare(d10, 0.0d) >= 0 ? "plusSign" : "minusSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.INTEGER) {
            if (Double.isNaN(d10)) {
                return "nan";
            }
            return Double.isInfinite(d10) ? "infinity" : "integer";
        }
        if (attribute == android.icu.text.NumberFormat.Field.FRACTION) {
            return "fraction";
        }
        if (attribute == android.icu.text.NumberFormat.Field.EXPONENT) {
            return "exponentInteger";
        }
        if (attribute == android.icu.text.NumberFormat.Field.EXPONENT_SIGN) {
            return "exponentMinusSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.EXPONENT_SYMBOL) {
            return "exponentSeparator";
        }
        if (attribute == android.icu.text.NumberFormat.Field.DECIMAL_SEPARATOR) {
            return "decimal";
        }
        if (attribute == android.icu.text.NumberFormat.Field.GROUPING_SEPARATOR) {
            return "group";
        }
        if (attribute == android.icu.text.NumberFormat.Field.PERCENT) {
            return "percentSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.PERMILLE) {
            return "permilleSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.CURRENCY) {
            return FirebaseAnalytics.Param.CURRENCY;
        }
        return attribute.toString().equals("android.icu.text.NumberFormat$Field(compact)") ? "compact" : "literal";
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C4363j mo19346l(InterfaceC0131b interfaceC0131b, String str, InterfaceC4356c.h hVar, InterfaceC4356c.d dVar, InterfaceC4356c.e eVar, InterfaceC4356c.b bVar) throws C0135f {
        if (!str.isEmpty()) {
            try {
                if (NumberingSystem.getInstanceByName(AbstractC0133d.m544h(str)) == null) {
                    throw new C0135f("Invalid numbering system: " + str);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(AbstractC0133d.m544h(str));
                interfaceC0131b.mo530g("nu", arrayList);
            } catch (RuntimeException unused) {
                throw new C0135f("Invalid numbering system: " + str);
            }
        }
        if (eVar == InterfaceC4356c.e.COMPACT && (hVar == InterfaceC4356c.h.DECIMAL || hVar == InterfaceC4356c.h.UNIT)) {
            m19380o(CompactDecimalFormat.getInstance((ULocale) interfaceC0131b.mo531h(), bVar == InterfaceC4356c.b.SHORT ? CompactDecimalFormat.CompactStyle.SHORT : CompactDecimalFormat.CompactStyle.LONG), interfaceC0131b, hVar);
            return this;
        }
        android.icu.text.NumberFormat numberFormat = android.icu.text.NumberFormat.getInstance((ULocale) interfaceC0131b.mo531h(), hVar.m19355b(eVar, dVar));
        if (eVar == InterfaceC4356c.e.ENGINEERING) {
            numberFormat.setMaximumIntegerDigits(3);
        }
        m19380o(numberFormat, interfaceC0131b, hVar);
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public C4363j mo19340f(String str, InterfaceC4356c.c cVar) {
        if (this.f17640d == InterfaceC4356c.h.CURRENCY) {
            Currency currency = Currency.getInstance(str);
            this.f17638b.setCurrency(currency);
            if (cVar != InterfaceC4356c.c.CODE) {
                str = currency.getName(this.f17639c.mo531h(), cVar.m19349b(), (boolean[]) null);
            }
            android.icu.text.NumberFormat numberFormat = this.f17638b;
            if (numberFormat instanceof DecimalFormat) {
                DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
                DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                decimalFormatSymbols.setCurrencySymbol(str);
                decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C4363j mo19345k(InterfaceC4356c.f fVar, int i10, int i11) {
        if (fVar == InterfaceC4356c.f.FRACTION_DIGITS) {
            if (i10 >= 0) {
                this.f17638b.setMinimumFractionDigits(i10);
            }
            if (i11 >= 0) {
                this.f17638b.setMaximumFractionDigits(i11);
            }
            android.icu.text.NumberFormat numberFormat = this.f17638b;
            if (numberFormat instanceof DecimalFormat) {
                ((DecimalFormat) numberFormat).setSignificantDigitsUsed(false);
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C4363j mo19344j(boolean z10) {
        this.f17638b.setGroupingUsed(z10);
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C4363j mo19343i(int i10) {
        if (i10 != -1) {
            this.f17638b.setMinimumIntegerDigits(i10);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public C4363j mo19339e(InterfaceC4356c.g gVar) {
        android.icu.text.NumberFormat numberFormat = this.f17638b;
        if (numberFormat instanceof DecimalFormat) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            if (Build.VERSION.SDK_INT >= 31) {
                int i10 = a.f17642a[gVar.ordinal()];
                if (i10 == 1) {
                    decimalFormat.setSignAlwaysShown(false);
                    return this;
                }
                if (i10 == 2 || i10 == 3) {
                    decimalFormat.setSignAlwaysShown(true);
                    return this;
                }
            } else {
                int i11 = a.f17642a[gVar.ordinal()];
                if (i11 == 1) {
                    decimalFormat.setPositivePrefix("");
                    decimalFormat.setPositiveSuffix("");
                    decimalFormat.setNegativePrefix("");
                    decimalFormat.setNegativeSuffix("");
                } else if (i11 == 2 || i11 == 3) {
                    if (!decimalFormat.getNegativePrefix().isEmpty()) {
                        decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                    }
                    if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                        decimalFormat.setPositiveSuffix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        return this;
                    }
                }
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C4363j mo19341g(InterfaceC4356c.f fVar, int i10, int i11) throws C0135f {
        android.icu.text.NumberFormat numberFormat = this.f17638b;
        if ((numberFormat instanceof DecimalFormat) && fVar == InterfaceC4356c.f.SIGNIFICANT_DIGITS) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            if (i10 >= 0) {
                decimalFormat.setMinimumSignificantDigits(i10);
            }
            if (i11 >= 0) {
                if (i11 < decimalFormat.getMinimumSignificantDigits()) {
                    throw new C0135f("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                }
                decimalFormat.setMaximumSignificantDigits(i11);
            }
            decimalFormat.setSignificantDigitsUsed(true);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4356c
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public C4363j mo19338d(String str, InterfaceC4356c.i iVar) {
        if (this.f17640d == InterfaceC4356c.h.UNIT) {
            this.f17641e = m19381p(str);
            this.f17637a = MeasureFormat.getInstance(this.f17639c.mo531h(), iVar.m19357b(), this.f17638b);
        }
        return this;
    }
}
