package com.facebook;

import java.security.SecureRandom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p366e3.C6149s;
import p443k3.C7843e;

/* JADX INFO: renamed from: com.facebook.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5106z extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public static final a f20323a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final SecureRandom f20324b = new SecureRandom();
    public static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: com.facebook.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5106z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m22308b(String str, boolean z10) {
        if (z10) {
            try {
                C7843e.m34060g(str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }

    public C5106z(final String str) {
        super(str);
        if (str == null || !C4322M.m18979J() || f20324b.nextInt(100) <= 50) {
            return;
        }
        C6149s.m26307a(C6149s.b.ErrorReport, new C6149s.a() { // from class: com.facebook.y
            @Override // p366e3.C6149s.a
            /* JADX INFO: renamed from: a */
            public final void mo18966a(boolean z10) {
                C5106z.m22308b(str, z10);
            }
        });
    }

    public C5106z(String str, Throwable th) {
        super(str, th);
    }

    public C5106z(Throwable th) {
        super(th);
    }
}
