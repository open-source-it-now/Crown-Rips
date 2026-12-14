package com.facebook.soloader;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.soloader.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5045D {
    /* JADX INFO: renamed from: a */
    private static boolean m22080a(String str) {
        Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
        if (!matcher.find()) {
            return false;
        }
        AbstractC5065p.m22187g("SoLoader", "Library name is corrupted, contains non-ASCII characters " + matcher.group());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static C5044C m22081b(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        C5044C c5044c;
        if (unsatisfiedLinkError.getMessage() != null && unsatisfiedLinkError.getMessage().contains("ELF")) {
            AbstractC5065p.m22181a("SoLoader", "Corrupted lib file detected");
            c5044c = new C5075z(str, unsatisfiedLinkError.toString());
        } else if (m22080a(str)) {
            AbstractC5065p.m22181a("SoLoader", "Corrupted lib name detected");
            c5044c = new C5042A(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
        } else {
            c5044c = new C5044C(str, unsatisfiedLinkError.toString());
        }
        c5044c.initCause(unsatisfiedLinkError);
        return c5044c;
    }
}
