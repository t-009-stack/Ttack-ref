package g9;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 extends h9.b implements p, f {
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(d0.class, Object.class, "_state$volatile");
    public int T;
    private volatile /* synthetic */ Object _state$volatile;

    public d0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // h9.b
    public final h9.d b() {
        return new e0();
    }

    @Override // h9.b
    public final h9.d[] c() {
        return new e0[2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        r2 = r2;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
    
        if (r13.equals(r15) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f8, code lost:
    
        if (r9 == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007c, code lost:
    
        if (r15 != r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:13:0x0034, B:14:0x007c, B:16:0x0084, B:19:0x008b, B:20:0x008f, B:24:0x0092, B:26:0x00b3, B:29:0x00c3, B:30:0x00df, B:36:0x00ef, B:32:0x00e6, B:35:0x00ec, B:45:0x0098, B:48:0x009f, B:56:0x004d), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:13:0x0034, B:14:0x007c, B:16:0x0084, B:19:0x008b, B:20:0x008f, B:24:0x0092, B:26:0x00b3, B:29:0x00c3, B:30:0x00df, B:36:0x00ef, B:32:0x00e6, B:35:0x00ec, B:45:0x0098, B:48:0x009f, B:56:0x004d), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [g9.e0] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [h9.d] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [g9.e0] */
    /* JADX WARN: Type inference failed for: r2v7, types: [g9.e0] */
    /* JADX WARN: Type inference failed for: r2v8, types: [g9.e0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [h9.b] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [g9.d0] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, g9.d0] */
    /* JADX WARN: Type inference failed for: r8v7, types: [g9.d0] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c2 -> B:14:0x007c). Please report as a decompilation issue!!! */
    @Override // g9.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(g9.g r14, h8.c r15) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.d0.e(g9.g, h8.c):java.lang.Object");
    }

    public final void g(Object obj) {
        if (obj == null) {
            obj = h9.c.f4503b;
        }
        h(null, obj);
    }

    @Override // g9.b0
    public final Object getValue() {
        i9.t tVar = h9.c.f4503b;
        Object obj = U.get(this);
        if (obj == tVar) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        int i10;
        h9.d[] dVarArr;
        i9.t tVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !s8.j.b(obj3, obj)) {
                return false;
            }
            if (s8.j.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.T;
            if ((i11 & 1) == 0) {
                int i12 = i11 + 1;
                this.T = i12;
                h9.d[] dVarArr2 = this.P;
                while (true) {
                    e0[] e0VarArr = (e0[]) dVarArr2;
                    if (e0VarArr != null) {
                        for (e0 e0Var : e0VarArr) {
                            if (e0Var != null) {
                                AtomicReference atomicReference = e0Var.f3929a;
                                while (true) {
                                    Object obj4 = atomicReference.get();
                                    if (obj4 != null && obj4 != (tVar = u.f3934c)) {
                                        i9.t tVar2 = u.f3933b;
                                        if (obj4 == tVar2) {
                                            while (!atomicReference.compareAndSet(obj4, tVar)) {
                                                if (atomicReference.get() != obj4) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj4, tVar2)) {
                                                if (atomicReference.get() != obj4) {
                                                    break;
                                                }
                                            }
                                            ((d9.k) obj4).q(c8.a0.f1343a);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    synchronized (this) {
                        i10 = this.T;
                        if (i10 == i12) {
                            this.T = i12 + 1;
                            return true;
                        }
                        dVarArr = this.P;
                    }
                    dVarArr2 = dVarArr;
                    i12 = i10;
                }
            } else {
                this.T = i11 + 2;
                return true;
            }
        }
    }

    @Override // g9.g
    public final Object k(Object obj, h8.c cVar) {
        g(obj);
        return c8.a0.f1343a;
    }
}
