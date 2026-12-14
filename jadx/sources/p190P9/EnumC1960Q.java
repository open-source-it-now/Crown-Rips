package p190P9;

import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import p262V9.AbstractC2738a;
import p262V9.AbstractC2739b;
import p462l8.C8206k;
import p497o8.AbstractC8487d;
import p497o8.InterfaceC8486c;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: P9.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1960Q {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ EnumEntries f6940f = AbstractC8800a.m37687a(m7661a());

    /* JADX INFO: renamed from: P9.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6941a;

        static {
            int[] iArr = new int[EnumC1960Q.values().length];
            try {
                iArr[EnumC1960Q.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1960Q.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1960Q.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1960Q.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6941a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7662b(Function2 function2, Object obj, InterfaceC8486c interfaceC8486c) {
        int i10 = a.f6941a[ordinal()];
        if (i10 == 1) {
            AbstractC2738a.m10652b(function2, obj, interfaceC8486c);
            return;
        }
        if (i10 == 2) {
            AbstractC8487d.m36673a(function2, obj, interfaceC8486c);
        } else if (i10 == 3) {
            AbstractC2739b.m10656c(function2, obj, interfaceC8486c);
        } else if (i10 != 4) {
            throw new C8206k();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7663c() {
        return this == LAZY;
    }
}
