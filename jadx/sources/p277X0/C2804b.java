package p277X0;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.Map;
import p217S0.C2253O;
import p217S0.InterfaceC2268c;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6418p;

/* JADX INFO: renamed from: X0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2804b {

    /* JADX INFO: renamed from: d */
    private static final Object f10012d = new Object();

    /* JADX INFO: renamed from: a */
    private final Context f10013a;

    /* JADX INFO: renamed from: b */
    private final String f10014b;

    /* JADX INFO: renamed from: c */
    private final Map f10015c;

    public C2804b(Drawable.Callback callback, String str, InterfaceC2268c interfaceC2268c, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f10014b = str;
        } else {
            this.f10014b = str + '/';
        }
        this.f10015c = map;
        m10909d(interfaceC2268c);
        if (callback instanceof View) {
            this.f10013a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f10013a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private Bitmap m10906c(String str, Bitmap bitmap) {
        synchronized (f10012d) {
            ((C2253O) this.f10015c.get(str)).m8811g(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m10907a(String str) {
        C2253O c2253o = (C2253O) this.f10015c.get(str);
        if (c2253o == null) {
            return null;
        }
        Bitmap bitmapM8806b = c2253o.m8806b();
        if (bitmapM8806b != null) {
            return bitmapM8806b;
        }
        Context context = this.f10013a;
        if (context == null) {
            return null;
        }
        String strM8807c = c2253o.m8807c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM8807c.startsWith("data:") && strM8807c.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM8807c.substring(strM8807c.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return m10906c(str, AbstractC6418p.m27383m(bitmapDecodeByteArray, c2253o.m8810f(), c2253o.m8808d()));
                    }
                    AbstractC6407e.m27306c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e10) {
                    AbstractC6407e.m27307d("Unable to decode image `" + str + "`.", e10);
                    return null;
                }
            } catch (IllegalArgumentException e11) {
                AbstractC6407e.m27307d("data URL did not have correct base64 format.", e11);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f10014b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f10014b + strM8807c), null, options);
                if (bitmapDecodeStream != null) {
                    return m10906c(str, AbstractC6418p.m27383m(bitmapDecodeStream, c2253o.m8810f(), c2253o.m8808d()));
                }
                AbstractC6407e.m27306c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e12) {
                AbstractC6407e.m27307d("Unable to decode image `" + str + "`.", e12);
                return null;
            }
        } catch (IOException e13) {
            AbstractC6407e.m27307d("Unable to open asset.", e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m10908b(Context context) {
        if (context == null) {
            return this.f10013a == null;
        }
        if (this.f10013a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f10013a;
    }

    /* JADX INFO: renamed from: d */
    public void m10909d(InterfaceC2268c interfaceC2268c) {
    }
}
