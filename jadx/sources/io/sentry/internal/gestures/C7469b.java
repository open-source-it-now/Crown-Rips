package io.sentry.internal.gestures;

import io.sentry.util.AbstractC7706w;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.internal.gestures.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7469b {

    /* JADX INFO: renamed from: a */
    final WeakReference f29190a;

    /* JADX INFO: renamed from: b */
    final String f29191b;

    /* JADX INFO: renamed from: c */
    final String f29192c;

    /* JADX INFO: renamed from: d */
    final String f29193d;

    /* JADX INFO: renamed from: e */
    final String f29194e;

    /* JADX INFO: renamed from: io.sentry.internal.gestures.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        CLICKABLE,
        SCROLLABLE
    }

    public C7469b(Object obj, String str, String str2, String str3, String str4) {
        this.f29190a = new WeakReference(obj);
        this.f29191b = str;
        this.f29192c = str2;
        this.f29193d = str3;
        this.f29194e = str4;
    }

    /* JADX INFO: renamed from: a */
    public String m32285a() {
        return this.f29191b;
    }

    /* JADX INFO: renamed from: b */
    public String m32286b() {
        String str = this.f29192c;
        return str != null ? str : (String) AbstractC7706w.m33458c(this.f29193d, "UiElement.tag can't be null");
    }

    /* JADX INFO: renamed from: c */
    public String m32287c() {
        return this.f29194e;
    }

    /* JADX INFO: renamed from: d */
    public String m32288d() {
        return this.f29192c;
    }

    /* JADX INFO: renamed from: e */
    public String m32289e() {
        return this.f29193d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7469b.class == obj.getClass()) {
            C7469b c7469b = (C7469b) obj;
            if (AbstractC7706w.m33456a(this.f29191b, c7469b.f29191b) && AbstractC7706w.m33456a(this.f29192c, c7469b.f29192c) && AbstractC7706w.m33456a(this.f29193d, c7469b.f29193d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Object m32290f() {
        return this.f29190a.get();
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29190a, this.f29192c, this.f29193d);
    }
}
