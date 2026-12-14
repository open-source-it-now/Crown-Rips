package io.sentry;

import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6940F {

    /* JADX INFO: renamed from: a */
    private final String f27587a;

    /* JADX INFO: renamed from: b */
    private final Pattern f27588b;

    public C6940F(String str) {
        Pattern patternCompile;
        this.f27587a = str;
        try {
            patternCompile = Pattern.compile(str);
        } catch (Throwable unused) {
            AbstractC7431g2.m32213r().mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "Only using filter string for String comparison as it could not be parsed as regex: %s", str);
            patternCompile = null;
        }
        this.f27588b = patternCompile;
    }

    /* JADX INFO: renamed from: a */
    public String m30433a() {
        return this.f27587a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m30434b(String str) {
        Pattern pattern = this.f27588b;
        if (pattern == null) {
            return false;
        }
        return pattern.matcher(str).matches();
    }

    public boolean equals(Object obj) {
        if (obj == null || C6940F.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f27587a, ((C6940F) obj).f27587a);
    }

    public int hashCode() {
        return Objects.hash(this.f27587a);
    }
}
