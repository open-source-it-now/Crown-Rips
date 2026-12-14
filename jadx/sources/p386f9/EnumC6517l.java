package p386f9;

import p474m9.AbstractC8297j;

/* JADX INFO: renamed from: f9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6517l implements AbstractC8297j.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);


    /* JADX INFO: renamed from: f */
    private static AbstractC8297j.b f25437f = new AbstractC8297j.b() { // from class: f9.l.a
        @Override // p474m9.AbstractC8297j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC6517l mo27766a(int i10) {
            return EnumC6517l.m28201a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f25439a;

    EnumC6517l(int i10, int i11) {
        this.f25439a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC6517l m28201a(int i10) {
        if (i10 == 0) {
            return FINAL;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 == 2) {
            return ABSTRACT;
        }
        if (i10 != 3) {
            return null;
        }
        return SEALED;
    }

    @Override // p474m9.AbstractC8297j.a
    public final int getNumber() {
        return this.f25439a;
    }
}
