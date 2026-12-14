package com.facebook;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6135e;

/* JADX INFO: renamed from: com.facebook.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4473r {

    /* JADX INFO: renamed from: com.facebook.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final int f18173a;

        /* JADX INFO: renamed from: b */
        private final int f18174b;

        /* JADX INFO: renamed from: c */
        private final Intent f18175c;

        public a(int i10, int i11, Intent intent) {
            this.f18173a = i10;
            this.f18174b = i11;
            this.f18175c = intent;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18173a == aVar.f18173a && this.f18174b == aVar.f18174b && Intrinsics.m34617b(this.f18175c, aVar.f18175c);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.f18173a) * 31) + Integer.hashCode(this.f18174b)) * 31;
            Intent intent = this.f18175c;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        public String toString() {
            return "ActivityResultParameters(requestCode=" + this.f18173a + ", resultCode=" + this.f18174b + ", data=" + this.f18175c + ')';
        }
    }

    /* JADX INFO: renamed from: com.facebook.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f18176a = new b();

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public static final InterfaceC4473r m19981a() {
            return new C6135e();
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo19980a(int i10, int i11, Intent intent);
}
