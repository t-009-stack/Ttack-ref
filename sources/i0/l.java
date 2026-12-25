package i0;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ q6.a Q;
    public final /* synthetic */ m R;

    public l(m mVar, int i10, q6.a aVar) {
        this.R = mVar;
        this.P = i10;
        this.Q = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z4.i iVar;
        ArrayList arrayList;
        int i10 = this.P;
        q6.a aVar = this.Q;
        m mVar = this.R;
        boolean z3 = mVar.R;
        AtomicInteger atomicInteger = mVar.S;
        ArrayList arrayList2 = mVar.Q;
        if (!mVar.isDone() && arrayList2 != null) {
            boolean z10 = true;
            try {
                try {
                    try {
                        f2.c.m("Tried to set value from future which is not done", aVar.isDone());
                        arrayList2.set(i10, i.b(aVar));
                        int decrementAndGet = atomicInteger.decrementAndGet();
                        if (decrementAndGet < 0) {
                            z10 = false;
                        }
                        f2.c.m("Less than 0 remaining futures", z10);
                        if (decrementAndGet == 0) {
                            ArrayList arrayList3 = mVar.Q;
                            if (arrayList3 != null) {
                                mVar.U.a(new ArrayList(arrayList3));
                                return;
                            } else {
                                f2.c.m(null, mVar.isDone());
                                return;
                            }
                        }
                        return;
                    } catch (RuntimeException e) {
                        if (z3) {
                            mVar.U.b(e);
                        }
                        int decrementAndGet2 = atomicInteger.decrementAndGet();
                        if (decrementAndGet2 < 0) {
                            z10 = false;
                        }
                        f2.c.m("Less than 0 remaining futures", z10);
                        if (decrementAndGet2 == 0) {
                            ArrayList arrayList4 = mVar.Q;
                            if (arrayList4 != null) {
                                iVar = mVar.U;
                                arrayList = new ArrayList(arrayList4);
                                iVar.a(arrayList);
                                return;
                            }
                            f2.c.m(null, mVar.isDone());
                            return;
                        }
                        return;
                    } catch (ExecutionException e10) {
                        if (z3) {
                            mVar.U.b(e10.getCause());
                        }
                        int decrementAndGet3 = atomicInteger.decrementAndGet();
                        if (decrementAndGet3 < 0) {
                            z10 = false;
                        }
                        f2.c.m("Less than 0 remaining futures", z10);
                        if (decrementAndGet3 == 0) {
                            ArrayList arrayList5 = mVar.Q;
                            if (arrayList5 != null) {
                                iVar = mVar.U;
                                arrayList = new ArrayList(arrayList5);
                                iVar.a(arrayList);
                                return;
                            }
                            f2.c.m(null, mVar.isDone());
                            return;
                        }
                        return;
                    }
                } catch (Error e11) {
                    mVar.U.b(e11);
                    int decrementAndGet4 = atomicInteger.decrementAndGet();
                    if (decrementAndGet4 < 0) {
                        z10 = false;
                    }
                    f2.c.m("Less than 0 remaining futures", z10);
                    if (decrementAndGet4 == 0) {
                        ArrayList arrayList6 = mVar.Q;
                        if (arrayList6 != null) {
                            iVar = mVar.U;
                            arrayList = new ArrayList(arrayList6);
                            iVar.a(arrayList);
                            return;
                        }
                        f2.c.m(null, mVar.isDone());
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    if (z3) {
                        mVar.cancel(false);
                    }
                    int decrementAndGet5 = atomicInteger.decrementAndGet();
                    if (decrementAndGet5 < 0) {
                        z10 = false;
                    }
                    f2.c.m("Less than 0 remaining futures", z10);
                    if (decrementAndGet5 == 0) {
                        ArrayList arrayList7 = mVar.Q;
                        if (arrayList7 != null) {
                            iVar = mVar.U;
                            arrayList = new ArrayList(arrayList7);
                            iVar.a(arrayList);
                            return;
                        }
                        f2.c.m(null, mVar.isDone());
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                int decrementAndGet6 = atomicInteger.decrementAndGet();
                if (decrementAndGet6 < 0) {
                    z10 = false;
                }
                f2.c.m("Less than 0 remaining futures", z10);
                if (decrementAndGet6 == 0) {
                    ArrayList arrayList8 = mVar.Q;
                    if (arrayList8 != null) {
                        mVar.U.a(new ArrayList(arrayList8));
                    } else {
                        f2.c.m(null, mVar.isDone());
                    }
                }
                throw th;
            }
        }
        f2.c.m("Future was done before all dependencies completed", z3);
    }
}
