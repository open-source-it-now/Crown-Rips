package io.sentry;

import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.a4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7050a4 extends AbstractC7044Z3 implements Queue {
    private static final long serialVersionUID = 1;

    private C7050a4(Queue queue) {
        super(queue);
    }

    /* JADX INFO: renamed from: d */
    static C7050a4 m30848d(Queue queue) {
        return new C7050a4(queue);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.sentry.AbstractC7044Z3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Queue mo30827a() {
        return (Queue) super.mo30827a();
    }

    @Override // java.util.Queue
    public Object element() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            Object objElement = mo30827a().element();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return objElement;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            boolean zEquals = mo30827a().equals(obj);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return zEquals;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public int hashCode() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            int iHashCode = mo30827a().hashCode();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return iHashCode;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            boolean zOffer = mo30827a().offer(obj);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return zOffer;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public Object peek() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            Object objPeek = mo30827a().peek();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return objPeek;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public Object poll() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            Object objPoll = mo30827a().poll();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return objPoll;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public Object remove() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            Object objRemove = mo30827a().remove();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return objRemove;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            Object[] array = mo30827a().toArray();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return array;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27813b.m33360a();
        try {
            Object[] array = mo30827a().toArray(objArr);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return array;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
