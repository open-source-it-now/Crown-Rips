package p386f9;

import p474m9.AbstractC8297j;

/* JADX INFO: renamed from: f9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6516k implements AbstractC8297j.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);


    /* JADX INFO: renamed from: f */
    private static AbstractC8297j.b f25430f = new AbstractC8297j.b() { // from class: f9.k.a
        @Override // p474m9.AbstractC8297j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC6516k mo27766a(int i10) {
            return EnumC6516k.m28199a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f25432a;

    EnumC6516k(int i10, int i11) {
        this.f25432a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC6516k m28199a(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i10 == 2) {
            return DELEGATION;
        }
        if (i10 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }

    @Override // p474m9.AbstractC8297j.a
    public final int getNumber() {
        return this.f25432a;
    }
}
