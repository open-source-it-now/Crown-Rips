package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5737n;
import com.google.gson.EnumC5739p;
import com.google.gson.InterfaceC5740q;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class NumberTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC5742s f22063b = m24386f(EnumC5739p.f22194b);

    /* JADX INFO: renamed from: a */
    private final InterfaceC5740q f22064a;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.NumberTypeAdapter$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C5683a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22066a;

        static {
            int[] iArr = new int[EnumC0800b.values().length];
            f22066a = iArr;
            try {
                iArr[EnumC0800b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22066a[EnumC0800b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22066a[EnumC0800b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private NumberTypeAdapter(InterfaceC5740q interfaceC5740q) {
        this.f22064a = interfaceC5740q;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5742s m24385e(InterfaceC5740q interfaceC5740q) {
        return interfaceC5740q == EnumC5739p.f22194b ? f22063b : m24386f(interfaceC5740q);
    }

    /* JADX INFO: renamed from: f */
    private static InterfaceC5742s m24386f(InterfaceC5740q interfaceC5740q) {
        return new InterfaceC5742s() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                if (c0617a.m2536c() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number mo24341b(C0799a c0799a) throws IOException {
        EnumC0800b enumC0800bM3174x0 = c0799a.m3174x0();
        int i10 = C5683a.f22066a[enumC0800bM3174x0.ordinal()];
        if (i10 == 1) {
            c0799a.m3162B();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f22064a.mo24480a(c0799a);
        }
        throw new C5737n("Expecting number, got: " + enumC0800bM3174x0);
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo24342d(C0801c c0801c, Number number) throws IOException {
        c0801c.mo3192J1(number);
    }
}
