package p492o3;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C5106z;
import com.facebook.EnumC4332X;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C8052b;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* JADX INFO: renamed from: o3.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8411L {

    /* JADX INFO: renamed from: a */
    public static final C8411L f31869a = new C8411L();

    private C8411L() {
    }

    /* JADX INFO: renamed from: a */
    public static final C4326Q m36381a(String authorizationCode, String redirectUri, String codeVerifier) {
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString("code", authorizationCode);
        bundle.putString("client_id", C4322M.m19015n());
        bundle.putString("redirect_uri", redirectUri);
        bundle.putString("code_verifier", codeVerifier);
        C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(null, "oauth/access_token", null);
        c4326qM19111x.m19055I(EnumC4332X.GET);
        c4326qM19111x.m19056J(bundle);
        return c4326qM19111x;
    }

    /* JADX INFO: renamed from: b */
    public static final String m36382b(String codeVerifier, EnumC8421a codeChallengeMethod) {
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        if (!m36384d(codeVerifier)) {
            throw new C5106z("Invalid Code Verifier.");
        }
        if (codeChallengeMethod == EnumC8421a.PLAIN) {
            return codeVerifier;
        }
        try {
            byte[] bytes = codeVerifier.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n      // try to genera… or Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        } catch (Exception e10) {
            throw new C5106z(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m36383c() {
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(86) + 43;
        List listD0 = CollectionsKt.m34246D0(CollectionsKt.m34246D0(CollectionsKt.m34246D0(CollectionsKt.m34246D0(CollectionsKt.m34245C0(CollectionsKt.m34243A0(new C8052b('a', 'z'), new C8052b('A', 'Z')), new C8052b('0', '9')), '-'), '.'), '_'), '~');
        ArrayList arrayList = new ArrayList(iNextInt);
        for (int i10 = 0; i10 < iNextInt; i10++) {
            Character ch = (Character) listD0.get(secureRandom.nextInt(listD0.size()));
            ch.charValue();
            arrayList.add(ch);
        }
        return CollectionsKt.m34297s0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m36384d(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").m34834d(str);
    }
}
