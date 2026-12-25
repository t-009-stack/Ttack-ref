package w2;

import java.util.Arrays;
import java.util.HashMap;
import y0.i0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends b {

    /* renamed from: o, reason: collision with root package name */
    public final b f9134o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9135p;

    public c(long j7, j jVar, r8.c cVar, r8.c cVar2, b bVar) {
        super(j7, jVar, cVar, cVar2);
        this.f9134o = bVar;
        bVar.k();
    }

    @Override // w2.b, w2.f
    public final void c() {
        if (!this.f9150c) {
            super.c();
            if (!this.f9135p) {
                this.f9135p = true;
                this.f9134o.l();
            }
        }
    }

    @Override // w2.b
    public final q w() {
        HashMap hashMap;
        c cVar;
        b bVar = this.f9134o;
        if (!bVar.f9133m && !bVar.f9150c) {
            i0 i0Var = this.f9128h;
            long j7 = this.f9149b;
            if (i0Var != null) {
                hashMap = l.b(bVar.g(), this, this.f9134o.d());
            } else {
                hashMap = null;
            }
            Object obj = l.f9156c;
            synchronized (obj) {
                try {
                    l.c(this);
                    if (i0Var == null || i0Var.f9579d == 0) {
                        cVar = this;
                        cVar.a();
                    } else {
                        cVar = this;
                        q z3 = cVar.z(this.f9134o.g(), i0Var, hashMap, this.f9134o.d());
                        if (!z3.equals(h.f9153c)) {
                            return z3;
                        }
                        i0 x10 = cVar.f9134o.x();
                        if (x10 != null) {
                            x10.k(i0Var);
                        } else {
                            cVar.f9134o.B(i0Var);
                            cVar.f9128h = null;
                        }
                    }
                    if (s8.j.h(cVar.f9134o.g(), j7) < 0) {
                        cVar.f9134o.v();
                    }
                    b bVar2 = cVar.f9134o;
                    bVar2.r(bVar2.d().b(j7).a(cVar.f9130j));
                    cVar.f9134o.A(j7);
                    b bVar3 = cVar.f9134o;
                    int i10 = cVar.f9151d;
                    cVar.f9151d = -1;
                    if (i10 >= 0) {
                        int[] iArr = bVar3.f9131k;
                        s8.j.f("<this>", iArr);
                        int length = iArr.length;
                        int[] copyOf = Arrays.copyOf(iArr, length + 1);
                        copyOf[length] = i10;
                        bVar3.f9131k = copyOf;
                    } else {
                        bVar3.getClass();
                    }
                    b bVar4 = cVar.f9134o;
                    j jVar = cVar.f9130j;
                    bVar4.getClass();
                    synchronized (obj) {
                        bVar4.f9130j = bVar4.f9130j.d(jVar);
                        b bVar5 = cVar.f9134o;
                        int[] iArr2 = cVar.f9131k;
                        bVar5.getClass();
                        if (iArr2.length != 0) {
                            int[] iArr3 = bVar5.f9131k;
                            if (iArr3.length != 0) {
                                int length2 = iArr3.length;
                                int length3 = iArr2.length;
                                int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                                System.arraycopy(iArr2, 0, copyOf2, length2, length3);
                                s8.j.c(copyOf2);
                                iArr2 = copyOf2;
                            }
                            bVar5.f9131k = iArr2;
                        }
                    }
                    cVar.f9133m = true;
                    if (!cVar.f9135p) {
                        cVar.f9135p = true;
                        cVar.f9134o.l();
                    }
                    return h.f9153c;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new g(this);
    }
}
