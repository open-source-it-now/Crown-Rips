package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p108J.C1016f;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.emoji2.text.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3648c {

    /* JADX INFO: renamed from: androidx.emoji2.text.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final b f14402a;

        public a(b bVar) {
            this.f14402a = bVar == null ? m15625e() : bVar;
        }

        /* JADX INFO: renamed from: a */
        private C3650e.c m15622a(Context context, C1016f c1016f) {
            if (c1016f == null) {
                return null;
            }
            return new C3655j(context, c1016f);
        }

        /* JADX INFO: renamed from: b */
        private List m15623b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* JADX INFO: renamed from: d */
        private C1016f m15624d(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C1016f(str, str2, "emojicompat-emoji-font", m15623b(this.f14402a.mo15631b(packageManager, str2)));
        }

        /* JADX INFO: renamed from: e */
        private static b m15625e() {
            return new d();
        }

        /* JADX INFO: renamed from: f */
        private boolean m15626f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        private ProviderInfo m15627g(PackageManager packageManager) {
            Iterator it = this.f14402a.mo15632c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo15630a = this.f14402a.mo15630a((ResolveInfo) it.next());
                if (m15626f(providerInfoMo15630a)) {
                    return providerInfoMo15630a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public C3650e.c m15628c(Context context) {
            return m15622a(context, m15629h(context));
        }

        /* JADX INFO: renamed from: h */
        C1016f m15629h(Context context) {
            PackageManager packageManager = context.getPackageManager();
            AbstractC1455f.m5378h(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM15627g = m15627g(packageManager);
            if (providerInfoM15627g == null) {
                return null;
            }
            try {
                return m15624d(providerInfoM15627g, packageManager);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {
        /* JADX INFO: renamed from: a */
        public abstract ProviderInfo mo15630a(ResolveInfo resolveInfo);

        /* JADX INFO: renamed from: b */
        public abstract Signature[] mo15631b(PackageManager packageManager, String str);

        /* JADX INFO: renamed from: c */
        public abstract List mo15632c(PackageManager packageManager, Intent intent, int i10);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends b {
        @Override // androidx.emoji2.text.AbstractC3648c.b
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo15630a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.AbstractC3648c.b
        /* JADX INFO: renamed from: c */
        public List mo15632c(PackageManager packageManager, Intent intent, int i10) {
            return packageManager.queryIntentContentProviders(intent, i10);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d extends c {
        @Override // androidx.emoji2.text.AbstractC3648c.b
        /* JADX INFO: renamed from: b */
        public Signature[] mo15631b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3655j m15621a(Context context) {
        return (C3655j) new a(null).m15628c(context);
    }
}
