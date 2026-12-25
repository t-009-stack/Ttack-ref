package i9;

import d9.q0;
import d9.r0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class v {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4885b = AtomicIntegerFieldUpdater.newUpdater(v.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public q0[] f4886a;

    public final void a(q0 q0Var) {
        q0Var.d((r0) this);
        q0[] q0VarArr = this.f4886a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4885b;
        if (q0VarArr == null) {
            q0VarArr = new q0[4];
            this.f4886a = q0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= q0VarArr.length) {
            Object[] copyOf = Arrays.copyOf(q0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            s8.j.e("copyOf(...)", copyOf);
            q0VarArr = (q0[]) copyOf;
            this.f4886a = q0VarArr;
        }
        int i10 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i10 + 1);
        q0VarArr[i10] = q0Var;
        q0Var.Q = i10;
        c(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final d9.q0 b(int r9) {
        /*
            r8 = this;
            d9.q0[] r0 = r8.f4886a
            s8.j.c(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = i9.v.f4885b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            s8.j.c(r4)
            r5 = r0[r2]
            s8.j.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.d(r9, r2)
            r8.c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            d9.q0[] r5 = r8.f4886a
            s8.j.c(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            s8.j.c(r6)
            r7 = r5[r4]
            s8.j.c(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            s8.j.c(r4)
            r5 = r5[r2]
            s8.j.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            s8.j.c(r9)
            r2 = 0
            r9.d(r2)
            r9.Q = r3
            int r8 = r1.get(r8)
            r0[r8] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i9.v.b(int):d9.q0");
    }

    public final void c(int i10) {
        while (i10 > 0) {
            q0[] q0VarArr = this.f4886a;
            s8.j.c(q0VarArr);
            int i11 = (i10 - 1) / 2;
            q0 q0Var = q0VarArr[i11];
            s8.j.c(q0Var);
            q0 q0Var2 = q0VarArr[i10];
            s8.j.c(q0Var2);
            if (q0Var.compareTo(q0Var2) <= 0) {
                return;
            }
            d(i10, i11);
            i10 = i11;
        }
    }

    public final void d(int i10, int i11) {
        q0[] q0VarArr = this.f4886a;
        s8.j.c(q0VarArr);
        q0 q0Var = q0VarArr[i11];
        s8.j.c(q0Var);
        q0 q0Var2 = q0VarArr[i10];
        s8.j.c(q0Var2);
        q0VarArr[i10] = q0Var;
        q0VarArr[i11] = q0Var2;
        q0Var.Q = i10;
        q0Var2.Q = i11;
    }
}
