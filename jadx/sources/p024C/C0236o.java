package p024C;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import p108J.AbstractC1020j;

/* JADX INFO: renamed from: C.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0236o extends C0235n {
    /* JADX INFO: renamed from: k */
    private static Typeface m944k(String str) {
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @Override // p024C.C0235n
    /* JADX INFO: renamed from: i */
    protected Font mo943i(AbstractC1020j.b bVar) {
        Typeface typefaceM944k;
        Font fontM931j;
        String strM3918c = bVar.m3918c();
        if (strM3918c == null || (typefaceM944k = m944k(strM3918c)) == null || (fontM931j = AbstractC0234m.m931j(typefaceM944k)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(bVar.m3921f())) {
            return fontM931j;
        }
        try {
            return new Font.Builder(fontM931j).setFontVariationSettings(bVar.m3921f()).build();
        } catch (IOException unused) {
            Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
            return null;
        }
    }
}
