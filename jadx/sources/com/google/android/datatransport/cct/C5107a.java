package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p017B4.InterfaceC0157g;
import p632z4.C9486c;

/* JADX INFO: renamed from: com.google.android.datatransport.cct.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5107a implements InterfaceC0157g {

    /* JADX INFO: renamed from: c */
    static final String f20325c;

    /* JADX INFO: renamed from: d */
    static final String f20326d;

    /* JADX INFO: renamed from: e */
    private static final String f20327e;

    /* JADX INFO: renamed from: f */
    private static final Set f20328f;

    /* JADX INFO: renamed from: g */
    public static final C5107a f20329g;

    /* JADX INFO: renamed from: h */
    public static final C5107a f20330h;

    /* JADX INFO: renamed from: a */
    private final String f20331a;

    /* JADX INFO: renamed from: b */
    private final String f20332b;

    static {
        String strM22325a = AbstractC5111e.m22325a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f20325c = strM22325a;
        String strM22325a2 = AbstractC5111e.m22325a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f20326d = strM22325a2;
        String strM22325a3 = AbstractC5111e.m22325a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f20327e = strM22325a3;
        f20328f = Collections.unmodifiableSet(new HashSet(Arrays.asList(C9486c.m40342b("proto"), C9486c.m40342b("json"))));
        f20329g = new C5107a(strM22325a, null);
        f20330h = new C5107a(strM22325a2, strM22325a3);
    }

    public C5107a(String str, String str2) {
        this.f20331a = str;
        this.f20332b = str2;
    }

    /* JADX INFO: renamed from: c */
    public static C5107a m22309c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C5107a(str2, str3);
    }

    @Override // p017B4.InterfaceC0157g
    /* JADX INFO: renamed from: a */
    public Set mo663a() {
        return f20328f;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m22310b() {
        String str = this.f20332b;
        if (str == null && this.f20331a == null) {
            return null;
        }
        String str2 = this.f20331a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    /* JADX INFO: renamed from: d */
    public String m22311d() {
        return this.f20332b;
    }

    /* JADX INFO: renamed from: e */
    public String m22312e() {
        return this.f20331a;
    }

    @Override // p017B4.InterfaceC0156f
    public byte[] getExtras() {
        return m22310b();
    }

    @Override // p017B4.InterfaceC0156f
    public String getName() {
        return "cct";
    }
}
