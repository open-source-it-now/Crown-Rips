package p386f9;

import p474m9.AbstractC8297j;

/* JADX INFO: renamed from: f9.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6530y implements AbstractC8297j.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);


    /* JADX INFO: renamed from: n */
    private static AbstractC8297j.b f25728n = new AbstractC8297j.b() { // from class: f9.y.a
        @Override // p474m9.AbstractC8297j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC6530y mo27766a(int i10) {
            return EnumC6530y.m28793a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f25730a;

    EnumC6530y(int i10, int i11) {
        this.f25730a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC6530y m28793a(int i10) {
        if (i10 == 0) {
            return INTERNAL;
        }
        if (i10 == 1) {
            return PRIVATE;
        }
        if (i10 == 2) {
            return PROTECTED;
        }
        if (i10 == 3) {
            return PUBLIC;
        }
        if (i10 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i10 != 5) {
            return null;
        }
        return LOCAL;
    }

    @Override // p474m9.AbstractC8297j.a
    public final int getNumber() {
        return this.f25730a;
    }
}
