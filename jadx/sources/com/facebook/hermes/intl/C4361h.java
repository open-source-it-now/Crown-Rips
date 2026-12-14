package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import p015B2.AbstractC0133d;
import p015B2.C0137h;
import p015B2.InterfaceC0131b;

/* JADX INFO: renamed from: com.facebook.hermes.intl.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4361h implements InterfaceC4354a {

    /* JADX INFO: renamed from: a */
    private RuleBasedCollator f17631a = null;

    /* JADX INFO: renamed from: com.facebook.hermes.intl.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17632a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f17633b;

        static {
            int[] iArr = new int[InterfaceC4354a.b.values().length];
            f17633b = iArr;
            try {
                iArr[InterfaceC4354a.b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17633b[InterfaceC4354a.b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17633b[InterfaceC4354a.b.FALSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InterfaceC4354a.c.values().length];
            f17632a = iArr2;
            try {
                iArr2[InterfaceC4354a.c.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17632a[InterfaceC4354a.c.ACCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17632a[InterfaceC4354a.c.CASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17632a[InterfaceC4354a.c.VARIANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    C4361h() {
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: a */
    public int mo19294a(String str, String str2) {
        return this.f17631a.compare(str, str2);
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: b */
    public InterfaceC4354a.c mo19295b() {
        RuleBasedCollator ruleBasedCollator = this.f17631a;
        if (ruleBasedCollator == null) {
            return InterfaceC4354a.c.LOCALE;
        }
        int strength = ruleBasedCollator.getStrength();
        if (strength == 0) {
            return this.f17631a.isCaseLevel() ? InterfaceC4354a.c.CASE : InterfaceC4354a.c.BASE;
        }
        return strength == 1 ? InterfaceC4354a.c.ACCENT : InterfaceC4354a.c.VARIANT;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: c */
    public InterfaceC4354a mo19296c(InterfaceC4354a.b bVar) {
        int i10 = a.f17633b[bVar.ordinal()];
        if (i10 == 1) {
            this.f17631a.setUpperCaseFirst(true);
            return this;
        }
        if (i10 != 2) {
            this.f17631a.setCaseFirstDefault();
            return this;
        }
        this.f17631a.setLowerCaseFirst(true);
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: d */
    public InterfaceC4354a mo19297d(boolean z10) {
        if (z10) {
            this.f17631a.setNumericCollation(AbstractC0133d.m541e(Boolean.TRUE));
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: e */
    public InterfaceC4354a mo19298e(InterfaceC0131b interfaceC0131b) {
        RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) android.icu.text.Collator.getInstance(((C0137h) interfaceC0131b).mo531h());
        this.f17631a = ruleBasedCollator;
        ruleBasedCollator.setDecomposition(17);
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: f */
    public InterfaceC4354a mo19299f(InterfaceC4354a.c cVar) {
        int i10 = a.f17632a[cVar.ordinal()];
        if (i10 == 1) {
            this.f17631a.setStrength(0);
            return this;
        }
        if (i10 == 2) {
            this.f17631a.setStrength(1);
            return this;
        }
        if (i10 == 3) {
            this.f17631a.setStrength(0);
            this.f17631a.setCaseLevel(true);
            return this;
        }
        if (i10 != 4) {
            return this;
        }
        this.f17631a.setStrength(2);
        return this;
    }

    @Override // com.facebook.hermes.intl.InterfaceC4354a
    /* JADX INFO: renamed from: g */
    public InterfaceC4354a mo19300g(boolean z10) {
        if (z10) {
            this.f17631a.setAlternateHandlingShifted(true);
        }
        return this;
    }
}
