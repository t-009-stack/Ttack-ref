package k9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater X = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");
    public final m P;
    public final a9.l Q;
    public b R;
    public long S;
    public long T;
    public int U;
    public boolean V;
    public final /* synthetic */ c W;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i10) {
        this.W = cVar;
        setDaemon(true);
        setContextClassLoader(c.class.getClassLoader());
        this.P = new m();
        this.Q = new a9.l();
        this.R = b.S;
        this.nextParkedWorker = c.Z;
        int nanoTime = (int) System.nanoTime();
        this.U = nanoTime == 0 ? 42 : nanoTime;
        f(i10);
    }

    public final i a(boolean z3) {
        i e;
        i e10;
        long j7;
        b bVar = this.R;
        b bVar2 = b.P;
        c cVar = this.W;
        i iVar = null;
        boolean z10 = true;
        m mVar = this.P;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.X;
            do {
                j7 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j7) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f5884b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.Q) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                            if (atomicReferenceFieldUpdater.get(mVar) != iVar2) {
                                break;
                            }
                        }
                        iVar = iVar2;
                    }
                    int i10 = m.f5886d.get(mVar);
                    int i11 = m.f5885c.get(mVar);
                    while (true) {
                        if (i10 == i11 || m.e.get(mVar) == 0) {
                            break;
                        }
                        i11--;
                        i c10 = mVar.c(i11, true);
                        if (c10 != null) {
                            iVar = c10;
                            break;
                        }
                    }
                    if (iVar == null) {
                        i iVar3 = (i) cVar.U.d();
                        if (iVar3 == null) {
                            return i(1);
                        }
                        return iVar3;
                    }
                    return iVar;
                }
            } while (!c.X.compareAndSet(cVar, j7, j7 - 4398046511104L));
            this.R = b.P;
        }
        if (z3) {
            if (d(cVar.P * 2) != 0) {
                z10 = false;
            }
            if (z10 && (e10 = e()) != null) {
                return e10;
            }
            mVar.getClass();
            i iVar4 = (i) m.f5884b.getAndSet(mVar, null);
            if (iVar4 == null) {
                iVar4 = mVar.b();
            }
            if (iVar4 != null) {
                return iVar4;
            }
            if (!z10 && (e = e()) != null) {
                return e;
            }
        } else {
            i e11 = e();
            if (e11 != null) {
                return e11;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i10) {
        int i11 = this.U;
        int i12 = i11 ^ (i11 << 13);
        int i13 = i12 ^ (i12 >> 17);
        int i14 = i13 ^ (i13 << 5);
        this.U = i14;
        int i15 = i10 - 1;
        if ((i15 & i10) == 0) {
            return i15 & i14;
        }
        return (Integer.MAX_VALUE & i14) % i10;
    }

    public final i e() {
        int d10 = d(2);
        c cVar = this.W;
        if (d10 == 0) {
            i iVar = (i) cVar.T.d();
            if (iVar != null) {
                return iVar;
            }
            return (i) cVar.U.d();
        }
        i iVar2 = (i) cVar.U.d();
        if (iVar2 != null) {
            return iVar2;
        }
        return (i) cVar.T.d();
    }

    public final void f(int i10) {
        String valueOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.W.S);
        sb2.append("-worker-");
        if (i10 == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i10);
        }
        sb2.append(valueOf);
        setName(sb2.toString());
        this.indexInArray = i10;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        boolean z3;
        b bVar2 = this.R;
        if (bVar2 == b.P) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            c.X.addAndGet(this.W, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.R = bVar;
        }
        return z3;
    }

    public final i i(int i10) {
        boolean z3;
        long j7;
        i iVar;
        long j9;
        long j10;
        i iVar2;
        int i11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.X;
        c cVar = this.W;
        int i12 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        i iVar3 = null;
        if (i12 < 2) {
            return null;
        }
        int d10 = d(i12);
        int i13 = 0;
        long j11 = Long.MAX_VALUE;
        while (i13 < i12) {
            d10++;
            if (d10 > i12) {
                d10 = 1;
            }
            a aVar = (a) cVar.V.b(d10);
            if (aVar != null && aVar != this) {
                m mVar = aVar.P;
                if (i10 == 3) {
                    iVar = mVar.b();
                    j7 = 0;
                } else {
                    mVar.getClass();
                    int i14 = m.f5886d.get(mVar);
                    int i15 = m.f5885c.get(mVar);
                    if (i10 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    while (true) {
                        if (i14 != i15) {
                            j7 = 0;
                            if (!z3 || m.e.get(mVar) != 0) {
                                int i16 = i14 + 1;
                                iVar = mVar.c(i14, z3);
                                if (iVar != null) {
                                    break;
                                }
                                i14 = i16;
                            } else {
                                break;
                            }
                        } else {
                            j7 = 0;
                            break;
                        }
                    }
                    iVar = iVar3;
                }
                a9.l lVar = this.Q;
                if (iVar != null) {
                    lVar.Q = iVar;
                    iVar2 = iVar3;
                    j10 = -1;
                    j9 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f5884b;
                        i iVar4 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar4 == null) {
                            j9 = -1;
                            break;
                        }
                        j9 = -1;
                        if (iVar4.Q) {
                            i11 = 1;
                        } else {
                            i11 = 2;
                        }
                        if ((i11 & i10) == 0) {
                            break;
                        }
                        k.f5883f.getClass();
                        m mVar2 = mVar;
                        long nanoTime = System.nanoTime() - iVar4.P;
                        long j12 = k.f5880b;
                        if (nanoTime < j12) {
                            j10 = j12 - nanoTime;
                            iVar2 = null;
                            break;
                        }
                        do {
                            iVar2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar2, iVar4, null)) {
                                lVar.Q = iVar4;
                                j10 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar2) == iVar4);
                        mVar = mVar2;
                        iVar3 = null;
                    }
                    j10 = -2;
                    iVar2 = iVar3;
                }
                if (j10 == j9) {
                    i iVar5 = (i) lVar.Q;
                    lVar.Q = iVar2;
                    return iVar5;
                }
                if (j10 > j7) {
                    j11 = Math.min(j11, j10);
                }
            }
            i13++;
            iVar3 = null;
        }
        if (j11 == Long.MAX_VALUE) {
            j11 = 0;
        }
        this.T = j11;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.a.run():void");
    }
}
