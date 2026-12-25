package z;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import com.oxprobabillity.hardtack.l2;
import f0.b2;
import f0.c2;
import f0.t1;
import f0.u2;
import f0.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends p1 {

    /* renamed from: y, reason: collision with root package name */
    public static final d0 f10458y = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final Object f10459p;

    /* renamed from: q, reason: collision with root package name */
    public i0 f10460q;

    /* renamed from: r, reason: collision with root package name */
    public Executor f10461r;

    /* renamed from: s, reason: collision with root package name */
    public l2 f10462s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f10463t;

    /* renamed from: u, reason: collision with root package name */
    public Matrix f10464u;

    /* renamed from: v, reason: collision with root package name */
    public b2 f10465v;

    /* renamed from: w, reason: collision with root package name */
    public f0.h1 f10466w;

    /* renamed from: x, reason: collision with root package name */
    public c2 f10467x;

    public f0(f0.b1 b1Var) {
        super(b1Var);
        this.f10459p = new Object();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.b2 C(f0.b1 r18, f0.l r19) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.f0.C(f0.b1, f0.l):f0.b2");
    }

    public final int D() {
        return ((Integer) ((f0.b1) this.f10525g).i(f0.b1.T, 1)).intValue();
    }

    public final void E() {
        boolean z3;
        l2 l2Var;
        synchronized (this.f10459p) {
            try {
                f0.b1 b1Var = (f0.b1) this.f10525g;
                if (((Integer) b1Var.i(f0.b1.Q, 0)).intValue() == 1) {
                    this.f10460q = new i0();
                } else {
                    this.f10460q = new n0((Executor) b1Var.i(j0.m.M, f2.g.K()));
                }
                this.f10460q.S = D();
                this.f10460q.T = ((Boolean) ((f0.b1) this.f10525g).i(f0.b1.V, Boolean.FALSE)).booleanValue();
                f0.c0 c10 = c();
                Boolean bool = (Boolean) ((f0.b1) this.f10525g).i(f0.b1.U, null);
                if (c10 != null) {
                    z3 = c10.o().n().g(OnePixelShiftQuirk.class);
                } else {
                    z3 = false;
                }
                i0 i0Var = this.f10460q;
                if (bool != null) {
                    z3 = bool.booleanValue();
                }
                i0Var.U = z3;
                if (c10 != null) {
                    this.f10460q.Q = h(c10, false);
                }
                Rect rect = this.f10463t;
                if (rect != null) {
                    this.f10460q.j(rect);
                }
                Matrix matrix = this.f10464u;
                if (matrix != null) {
                    this.f10460q.i(matrix);
                }
                Executor executor = this.f10461r;
                if (executor != null && (l2Var = this.f10462s) != null) {
                    i0 i0Var2 = this.f10460q;
                    synchronized (i0Var2.f10489i0) {
                        i0Var2.P = l2Var;
                        i0Var2.V = executor;
                    }
                }
            } finally {
            }
        }
    }

    @Override // z.p1
    public final u2 f(boolean z3, x2 x2Var) {
        f10458y.getClass();
        f0.b1 b1Var = d0.f10442a;
        f0.t0 a10 = x2Var.a(b1Var.n(), 1);
        if (z3) {
            a10 = f0.t0.s(a10, b1Var);
        }
        if (a10 == null) {
            return null;
        }
        return new f0.b1(t1.g(l(a10).f7831b));
    }

    @Override // z.p1
    public final r.a l(f0.t0 t0Var) {
        return new r.a(f0.o1.p(t0Var), 4);
    }

    @Override // z.p1
    public final u2 s(f0.a0 a0Var, r.a aVar) {
        synchronized (this.f10459p) {
        }
        return aVar.d();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(g());
    }

    @Override // z.p1
    public final f0.l v(f0.t0 t0Var) {
        this.f10465v.a(t0Var);
        Object[] objArr = {this.f10465v.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        f0.k b10 = this.f10526h.b();
        b10.f3217f = t0Var;
        return b10.a();
    }

    @Override // z.p1
    public final f0.l w(f0.l lVar, f0.l lVar2) {
        f2.c.q("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + lVar + ", secondaryStreamSpec " + lVar2);
        f0.b1 b1Var = (f0.b1) this.f10525g;
        e();
        b2 C = C(b1Var, lVar);
        this.f10465v = C;
        Object[] objArr = {C.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        return lVar;
    }

    @Override // z.p1
    public final void x() {
        f2.a.e();
        c2 c2Var = this.f10467x;
        if (c2Var != null) {
            c2Var.b();
            this.f10467x = null;
        }
        f0.h1 h1Var = this.f10466w;
        if (h1Var != null) {
            h1Var.a();
            this.f10466w = null;
        }
        synchronized (this.f10459p) {
            i0 i0Var = this.f10460q;
            i0Var.f10490j0 = false;
            i0Var.d();
            this.f10460q = null;
        }
    }

    @Override // z.p1
    public final void y(Matrix matrix) {
        super.y(matrix);
        synchronized (this.f10459p) {
            try {
                i0 i0Var = this.f10460q;
                if (i0Var != null) {
                    i0Var.i(matrix);
                }
                this.f10464u = matrix;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // z.p1
    public final void z(Rect rect) {
        this.f10528j = rect;
        synchronized (this.f10459p) {
            try {
                i0 i0Var = this.f10460q;
                if (i0Var != null) {
                    i0Var.j(rect);
                }
                this.f10463t = rect;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
