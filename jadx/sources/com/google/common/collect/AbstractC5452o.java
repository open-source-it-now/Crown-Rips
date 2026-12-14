package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p546s5.AbstractC8981j;

/* JADX INFO: renamed from: com.google.common.collect.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5452o {

    /* JADX INFO: renamed from: com.google.common.collect.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5436F {

        /* JADX INFO: renamed from: a */
        boolean f21672a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f21673b;

        a(Object obj) {
            this.f21673b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f21672a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f21672a) {
                throw new NoSuchElementException();
            }
            this.f21672a = true;
            return this.f21673b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24009a(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !AbstractC8981j.m38485a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: b */
    public static Object m24010b(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5436F m24011c(Object obj) {
        return new a(obj);
    }
}
