package p405h4;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: h4.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC6729t {
    ALL { // from class: h4.t.a
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 8;
        }
    },
    LEFT { // from class: h4.t.i
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 0;
        }
    },
    RIGHT { // from class: h4.t.j
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 2;
        }
    },
    TOP { // from class: h4.t.l
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 1;
        }
    },
    BOTTOM { // from class: h4.t.e
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 3;
        }
    },
    START { // from class: h4.t.k
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 4;
        }
    },
    END { // from class: h4.t.g
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 5;
        }
    },
    HORIZONTAL { // from class: h4.t.h
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 6;
        }
    },
    VERTICAL { // from class: h4.t.m
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 7;
        }
    },
    BLOCK_START { // from class: h4.t.d
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 11;
        }
    },
    BLOCK_END { // from class: h4.t.c
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 10;
        }
    },
    BLOCK { // from class: h4.t.b
        @Override // p405h4.EnumC6729t
        /* JADX INFO: renamed from: c */
        public int mo29533c() {
            return 9;
        }
    };


    /* JADX INFO: renamed from: u */
    private static final /* synthetic */ EnumEntries f26655u = AbstractC8800a.m37687a(m29531a());

    /* JADX INFO: renamed from: a */
    public static final f f26641a = new f(null);

    /* JADX INFO: renamed from: h4.t$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f {
        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC6729t m29534a(int i10) {
            switch (i10) {
                case 0:
                    return EnumC6729t.LEFT;
                case 1:
                    return EnumC6729t.TOP;
                case 2:
                    return EnumC6729t.RIGHT;
                case 3:
                    return EnumC6729t.BOTTOM;
                case 4:
                    return EnumC6729t.START;
                case 5:
                    return EnumC6729t.END;
                case 6:
                    return EnumC6729t.HORIZONTAL;
                case 7:
                    return EnumC6729t.VERTICAL;
                case 8:
                    return EnumC6729t.ALL;
                case 9:
                    return EnumC6729t.BLOCK;
                case 10:
                    return EnumC6729t.BLOCK_END;
                case 11:
                    return EnumC6729t.BLOCK_START;
                default:
                    throw new IllegalArgumentException("Unknown spacing type: " + i10);
            }
        }

        private f() {
        }
    }

    /* synthetic */ EnumC6729t(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m29532b() {
        return f26655u;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo29533c();
}
