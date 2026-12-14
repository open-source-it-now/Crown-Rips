package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC5669b implements InterfaceC5670c {

    /* JADX INFO: renamed from: a */
    public static final EnumC5669b f21997a;

    /* JADX INFO: renamed from: b */
    public static final EnumC5669b f21998b;

    /* JADX INFO: renamed from: c */
    public static final EnumC5669b f21999c;

    /* JADX INFO: renamed from: d */
    public static final EnumC5669b f22000d;

    /* JADX INFO: renamed from: e */
    public static final EnumC5669b f22001e;

    /* JADX INFO: renamed from: f */
    public static final EnumC5669b f22002f;

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumC5669b[] f22003i;

    /* JADX INFO: renamed from: com.google.gson.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final enum a extends EnumC5669b {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.InterfaceC5670c
        /* JADX INFO: renamed from: a */
        public String mo24317a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f21997a = aVar;
        EnumC5669b enumC5669b = new EnumC5669b("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.b.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5670c
            /* JADX INFO: renamed from: a */
            public String mo24317a(Field field) {
                return EnumC5669b.m24316c(field.getName());
            }
        };
        f21998b = enumC5669b;
        EnumC5669b enumC5669b2 = new EnumC5669b("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.b.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5670c
            /* JADX INFO: renamed from: a */
            public String mo24317a(Field field) {
                return EnumC5669b.m24316c(EnumC5669b.m24315b(field.getName(), " "));
            }
        };
        f21999c = enumC5669b2;
        EnumC5669b enumC5669b3 = new EnumC5669b("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.b.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5670c
            /* JADX INFO: renamed from: a */
            public String mo24317a(Field field) {
                return EnumC5669b.m24315b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        f22000d = enumC5669b3;
        EnumC5669b enumC5669b4 = new EnumC5669b("LOWER_CASE_WITH_DASHES", 4) { // from class: com.google.gson.b.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5670c
            /* JADX INFO: renamed from: a */
            public String mo24317a(Field field) {
                return EnumC5669b.m24315b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f22001e = enumC5669b4;
        EnumC5669b enumC5669b5 = new EnumC5669b("LOWER_CASE_WITH_DOTS", 5) { // from class: com.google.gson.b.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5670c
            /* JADX INFO: renamed from: a */
            public String mo24317a(Field field) {
                return EnumC5669b.m24315b(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        f22002f = enumC5669b5;
        f22003i = new EnumC5669b[]{aVar, enumC5669b, enumC5669b2, enumC5669b3, enumC5669b4, enumC5669b5};
    }

    private EnumC5669b(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: renamed from: b */
    static String m24315b(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(str2);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    static String m24316c(String str) {
        int length = str.length() - 1;
        int i10 = 0;
        while (!Character.isLetter(str.charAt(i10)) && i10 < length) {
            i10++;
        }
        char cCharAt = str.charAt(i10);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i10 == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i10) + upperCase + str.substring(i10 + 1);
    }

    public static EnumC5669b valueOf(String str) {
        return (EnumC5669b) Enum.valueOf(EnumC5669b.class, str);
    }

    public static EnumC5669b[] values() {
        return (EnumC5669b[]) f22003i.clone();
    }

    /* synthetic */ EnumC5669b(String str, int i10, a aVar) {
        this(str, i10);
    }
}
