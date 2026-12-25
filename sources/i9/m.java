package i9;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4873f = AtomicLongFieldUpdater.newUpdater(m.class, "_state$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final t f4874g = new t("REMOVE_FROZEN", 0);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f4875a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4876b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4877c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4878d;

    public m(int i10, boolean z3) {
        this.f4875a = i10;
        this.f4876b = z3;
        int i11 = i10 - 1;
        this.f4877c = i11;
        this.f4878d = new AtomicReferenceArray(i10);
        if (i11 <= 1073741823) {
            if ((i10 & i11) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4873f;
            long j7 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j7) != 0) {
                if ((2305843009213693952L & j7) != 0) {
                    return 2;
                }
                return 1;
            }
            int i10 = (int) (1073741823 & j7);
            int i11 = (int) ((1152921503533105152L & j7) >> 30);
            int i12 = this.f4877c;
            if (((i11 + 2) & i12) != (i10 & i12)) {
                boolean z3 = this.f4876b;
                AtomicReferenceArray atomicReferenceArray = this.f4878d;
                if (!z3 && atomicReferenceArray.get(i11 & i12) != null) {
                    int i13 = this.f4875a;
                    if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                        return 1;
                    }
                } else {
                    m mVar = this;
                    if (f4873f.compareAndSet(mVar, j7, ((-1152921503533105153L) & j7) | (((i11 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i11 & i12, obj);
                        m mVar2 = mVar;
                        while ((atomicLongFieldUpdater.get(mVar2) & 1152921504606846976L) != 0) {
                            mVar2 = mVar2.c();
                            AtomicReferenceArray atomicReferenceArray2 = mVar2.f4878d;
                            int i14 = mVar2.f4877c & i11;
                            Object obj2 = atomicReferenceArray2.get(i14);
                            if ((obj2 instanceof l) && ((l) obj2).f4872a == i11) {
                                atomicReferenceArray2.set(i14, obj);
                            } else {
                                mVar2 = null;
                            }
                            if (mVar2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    this = mVar;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4873f;
            long j7 = atomicLongFieldUpdater.get(this);
            if ((j7 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j7) != 0) {
                return false;
            }
            m mVar = this;
            if (atomicLongFieldUpdater.compareAndSet(mVar, j7, 2305843009213693952L | j7)) {
                return true;
            }
            this = mVar;
        }
    }

    public final m c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j7;
        m mVar;
        while (true) {
            atomicLongFieldUpdater = f4873f;
            j7 = atomicLongFieldUpdater.get(this);
            if ((j7 & 1152921504606846976L) != 0) {
                mVar = this;
                break;
            }
            long j9 = 1152921504606846976L | j7;
            mVar = this;
            if (atomicLongFieldUpdater.compareAndSet(mVar, j7, j9)) {
                j7 = j9;
                break;
            }
            this = mVar;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            m mVar2 = (m) atomicReferenceFieldUpdater.get(mVar);
            if (mVar2 != null) {
                return mVar2;
            }
            m mVar3 = new m(mVar.f4875a * 2, mVar.f4876b);
            int i10 = (int) (1073741823 & j7);
            int i11 = (int) ((1152921503533105152L & j7) >> 30);
            while (true) {
                int i12 = mVar.f4877c;
                int i13 = i10 & i12;
                if (i13 == (i12 & i11)) {
                    break;
                }
                Object obj = mVar.f4878d.get(i13);
                if (obj == null) {
                    obj = new l(i10);
                }
                mVar3.f4878d.set(mVar3.f4877c & i10, obj);
                i10++;
            }
            atomicLongFieldUpdater.set(mVar3, (-1152921504606846977L) & j7);
            while (!atomicReferenceFieldUpdater.compareAndSet(mVar, null, mVar3) && atomicReferenceFieldUpdater.get(mVar) == null) {
            }
        }
    }

    public final Object d() {
        m mVar = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4873f;
            long j7 = atomicLongFieldUpdater.get(mVar);
            if ((j7 & 1152921504606846976L) != 0) {
                return f4874g;
            }
            int i10 = (int) (j7 & 1073741823);
            int i11 = mVar.f4877c;
            int i12 = i10 & i11;
            if ((((int) ((1152921503533105152L & j7) >> 30)) & i11) == i12) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = mVar.f4878d;
            Object obj = atomicReferenceArray.get(i12);
            boolean z3 = mVar.f4876b;
            if (obj == null) {
                if (z3) {
                    break;
                }
            } else {
                if (obj instanceof l) {
                    break;
                }
                long j9 = (i10 + 1) & 1073741823;
                if (f4873f.compareAndSet(mVar, j7, (j7 & (-1073741824)) | j9)) {
                    atomicReferenceArray.set(i12, null);
                    return obj;
                }
                mVar = this;
                if (z3) {
                    while (true) {
                        long j10 = atomicLongFieldUpdater.get(mVar);
                        int i13 = (int) (j10 & 1073741823);
                        if ((j10 & 1152921504606846976L) != 0) {
                            mVar = mVar.c();
                        } else {
                            m mVar2 = mVar;
                            if (f4873f.compareAndSet(mVar2, j10, (j10 & (-1073741824)) | j9)) {
                                mVar2.f4878d.set(i13 & mVar2.f4877c, null);
                                mVar = null;
                            } else {
                                mVar = mVar2;
                            }
                        }
                        if (mVar == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
