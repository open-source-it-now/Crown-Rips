package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC5738o {

    /* JADX INFO: renamed from: a */
    public static final EnumC5738o f22190a;

    /* JADX INFO: renamed from: b */
    public static final EnumC5738o f22191b;

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ EnumC5738o[] f22192c;

    /* JADX INFO: renamed from: com.google.gson.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final enum a extends EnumC5738o {
        a(String str, int i10) {
            super(str, i10, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f22190a = aVar;
        EnumC5738o enumC5738o = new EnumC5738o("STRING", 1) { // from class: com.google.gson.o.b
            {
                a aVar2 = null;
            }
        };
        f22191b = enumC5738o;
        f22192c = new EnumC5738o[]{aVar, enumC5738o};
    }

    private EnumC5738o(String str, int i10) {
        super(str, i10);
    }

    public static EnumC5738o valueOf(String str) {
        return (EnumC5738o) Enum.valueOf(EnumC5738o.class, str);
    }

    public static EnumC5738o[] values() {
        return (EnumC5738o[]) f22192c.clone();
    }

    /* synthetic */ EnumC5738o(String str, int i10, a aVar) {
        this(str, i10);
    }
}
