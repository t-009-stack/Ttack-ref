package x4;

import a8.l0;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.m0;
import com.oxprobabillity.hardtack.v5;
import com.oxprobabillity.hardtack.z2;
import d9.z;
import f3.y;
import java.util.LinkedHashMap;
import l5.u0;
import l5.y0;
import r3.a0;
import r3.b0;
import v3.x;
import x3.a2;
import x3.f0;
import x3.m1;
import x3.n1;
import x3.o1;
import x3.z0;
import y3.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h extends ViewGroup implements l5.f, k2.i, n1, l5.g {
    public final q3.d P;
    public final View Q;
    public final m1 R;
    public r8.a S;
    public boolean T;
    public r8.a U;
    public r8.a V;
    public y2.r W;

    /* renamed from: a0, reason: collision with root package name */
    public r8.c f9453a0;

    /* renamed from: b0, reason: collision with root package name */
    public u4.c f9454b0;

    /* renamed from: c0, reason: collision with root package name */
    public r8.c f9455c0;

    /* renamed from: d0, reason: collision with root package name */
    public androidx.lifecycle.t f9456d0;

    /* renamed from: e0, reason: collision with root package name */
    public e6.e f9457e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int[] f9458f0;

    /* renamed from: g0, reason: collision with root package name */
    public long f9459g0;

    /* renamed from: h0, reason: collision with root package name */
    public y0 f9460h0;

    /* renamed from: i0, reason: collision with root package name */
    public r8.c f9461i0;

    /* renamed from: j0, reason: collision with root package name */
    public final g f9462j0;

    /* renamed from: k0, reason: collision with root package name */
    public final g f9463k0;

    /* renamed from: l0, reason: collision with root package name */
    public r8.c f9464l0;

    /* renamed from: m0, reason: collision with root package name */
    public final int[] f9465m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f9466n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f9467o0;

    /* renamed from: p0, reason: collision with root package name */
    public final d7.a f9468p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f9469q0;

    /* renamed from: r0, reason: collision with root package name */
    public final f0 f9470r0;

    public h(Context context, k2.p pVar, int i10, q3.d dVar, View view, m1 m1Var) {
        super(context);
        this.P = dVar;
        this.Q = view;
        this.R = m1Var;
        LinkedHashMap linkedHashMap = u2.f9844a;
        setTag(2131296320, pVar);
        int i11 = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        w wVar = (w) this;
        l5.w.c(this, new a(wVar, i11));
        l5.r.f(this, this);
        this.S = f.T;
        this.U = f.S;
        this.V = f.R;
        y2.o oVar = y2.o.f9663a;
        this.W = oVar;
        this.f9454b0 = f2.f.a();
        int i12 = 2;
        this.f9458f0 = new int[2];
        this.f9459g0 = 0L;
        int i13 = 1;
        this.f9462j0 = new g(wVar, i13);
        this.f9463k0 = new g(wVar, i11);
        this.f9465m0 = new int[2];
        this.f9466n0 = Integer.MIN_VALUE;
        this.f9467o0 = Integer.MIN_VALUE;
        this.f9468p0 = new d7.a(2);
        f0 f0Var = new f0(3);
        f0Var.f9295e0 = wVar;
        y2.r b10 = f4.p.b(q3.f.a(oVar, j.f9471a, dVar), true, b.T);
        a0 a0Var = new a0();
        a0Var.f7871a = new b0(wVar, i11);
        z2 z2Var = new z2();
        z2 z2Var2 = a0Var.f7872b;
        if (z2Var2 != null) {
            z2Var2.Q = null;
        }
        a0Var.f7872b = z2Var;
        z2Var.Q = a0Var;
        setOnRequestDisallowInterceptTouchEvent$ui(z2Var);
        y2.r e = x.m(c3.h.c(b10.e(a0Var), new a1.k(wVar, f0Var, wVar, 5)), new c(wVar, f0Var, i12)).e(new n(new b0(wVar, i12)));
        f0Var.f0(this.W.e(e));
        this.f9453a0 = new a1.f(4, f0Var, e);
        f0Var.b0(this.f9454b0);
        this.f9455c0 = new a1.h(18, f0Var);
        f0Var.C0 = new c(wVar, f0Var, i11);
        f0Var.D0 = new b0(wVar, i13);
        f0Var.e0(new d(wVar, f0Var));
        this.f9470r0 = f0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o1 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            u3.a.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((y3.t) this.R).getSnapshotObserver();
    }

    public static final int k(w wVar, int i10, int i11, int i12) {
        if (i12 < 0 && i10 != i11) {
            if (i12 == -2 && i11 != Integer.MAX_VALUE) {
                return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
            }
            if (i12 == -1 && i11 != Integer.MAX_VALUE) {
                return View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            }
            return View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        return View.MeasureSpec.makeMeasureSpec(f2.e.l(i12, i10, i11), 1073741824);
    }

    public static e5.b l(e5.b bVar, int i10, int i11, int i12, int i13) {
        int i14 = bVar.f3067a - i10;
        int i15 = 0;
        if (i14 < 0) {
            i14 = 0;
        }
        int i16 = bVar.f3068b - i11;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = bVar.f3069c - i12;
        if (i17 < 0) {
            i17 = 0;
        }
        int i18 = bVar.f3070d - i13;
        if (i18 >= 0) {
            i15 = i18;
        }
        return e5.b.c(i14, i16, i17, i15);
    }

    @Override // x3.n1
    public final boolean A() {
        return isAttachedToWindow();
    }

    @Override // l5.e
    public final void a(View view, View view2, int i10, int i11) {
        d7.a aVar = this.f9468p0;
        if (i11 == 1) {
            aVar.f2921c = i10;
        } else {
            aVar.f2920b = i10;
        }
    }

    @Override // l5.e
    public final void b(View view, int i10) {
        d7.a aVar = this.f9468p0;
        if (i10 == 1) {
            aVar.f2921c = 0;
        } else {
            aVar.f2920b = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [y2.q] */
    @Override // l5.f
    public final void c(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        int i15;
        char c10;
        long j7;
        long j9;
        z0 z0Var;
        char c11;
        long j10;
        m2.e eVar;
        if (!this.Q.isNestedScrollingEnabled()) {
            return;
        }
        char c12 = 65535;
        float f10 = -1;
        char c13 = ' ';
        long j11 = 4294967295L;
        long floatToRawIntBits = (Float.floatToRawIntBits(i10 * f10) << 32) | (Float.floatToRawIntBits(i11 * f10) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(i13 * f10) & 4294967295L) | (Float.floatToRawIntBits(i12 * f10) << 32);
        if (i14 == 0) {
            i15 = 1;
        } else {
            i15 = 2;
        }
        q3.i iVar = this.P.f7647a;
        q3.i iVar2 = null;
        if (iVar != null && iVar.f9666c0) {
            if (!iVar.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = iVar.P.T;
            f0 v10 = x3.l.v(iVar);
            loop0: while (true) {
                if (v10 != null) {
                    if ((v10.v0.f9446f.S & 262144) != 0) {
                        while (qVar != null) {
                            if ((qVar.R & 262144) != 0) {
                                m2.e eVar2 = null;
                                x3.k kVar = qVar;
                                while (kVar != 0) {
                                    c10 = c13;
                                    if (kVar instanceof a2) {
                                        ?? r15 = (a2) kVar;
                                        c11 = c12;
                                        if (s8.j.b(iVar.l(), r15.l()) && q3.i.class == r15.getClass()) {
                                            iVar2 = r15;
                                            break loop0;
                                        }
                                    } else {
                                        c11 = c12;
                                        if ((kVar.R & 262144) != 0 && (kVar instanceof x3.k)) {
                                            y2.q qVar2 = kVar.f9352e0;
                                            int i16 = 0;
                                            y2.q qVar3 = kVar;
                                            while (qVar2 != null) {
                                                long j12 = j11;
                                                if ((qVar2.R & 262144) != 0) {
                                                    i16++;
                                                    if (i16 == 1) {
                                                        qVar3 = qVar2;
                                                    } else {
                                                        if (eVar2 == null) {
                                                            eVar = new m2.e(new y2.q[16]);
                                                        } else {
                                                            eVar = eVar2;
                                                        }
                                                        if (qVar3 != null) {
                                                            eVar.b(qVar3);
                                                            qVar3 = null;
                                                        }
                                                        eVar.b(qVar2);
                                                        eVar2 = eVar;
                                                    }
                                                }
                                                qVar2 = qVar2.U;
                                                j11 = j12;
                                                qVar3 = qVar3;
                                            }
                                            j10 = j11;
                                            if (i16 == 1) {
                                                c13 = c10;
                                                c12 = c11;
                                                j11 = j10;
                                                kVar = qVar3;
                                            }
                                            qVar3 = x3.l.e(eVar2);
                                            c13 = c10;
                                            c12 = c11;
                                            j11 = j10;
                                            kVar = qVar3;
                                        }
                                    }
                                    j10 = j11;
                                    qVar3 = x3.l.e(eVar2);
                                    c13 = c10;
                                    c12 = c11;
                                    j11 = j10;
                                    kVar = qVar3;
                                }
                            }
                            qVar = qVar.T;
                            c13 = c13;
                            c12 = c12;
                            j11 = j11;
                        }
                    }
                    char c14 = c13;
                    char c15 = c12;
                    long j13 = j11;
                    v10 = v10.u();
                    if (v10 != null && (z0Var = v10.v0) != null) {
                        qVar = z0Var.e;
                    } else {
                        qVar = null;
                    }
                    c13 = c14;
                    c12 = c15;
                    j11 = j13;
                } else {
                    c10 = c13;
                    break;
                }
            }
            j7 = j11;
            iVar2 = iVar2;
        } else {
            c10 = ' ';
            j7 = 4294967295L;
        }
        if (iVar2 != null) {
            j9 = iVar2.M(floatToRawIntBits, i15, floatToRawIntBits2);
        } else {
            j9 = 0;
        }
        iArr[0] = u8.b.I(Float.intBitsToFloat((int) (j9 >> c10))) * (-1);
        iArr[1] = u8.b.I(Float.intBitsToFloat((int) (j9 & j7))) * (-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [y2.q] */
    @Override // l5.e
    public final void d(int i10, int i11, int[] iArr, int i12) {
        int i13;
        char c10;
        long j7;
        long j9;
        z0 z0Var;
        char c11;
        m2.e eVar;
        long j10;
        if (!this.Q.isNestedScrollingEnabled()) {
            return;
        }
        char c12 = 65535;
        float f10 = -1;
        char c13 = ' ';
        long j11 = 4294967295L;
        long floatToRawIntBits = (Float.floatToRawIntBits(i11 * f10) & 4294967295L) | (Float.floatToRawIntBits(i10 * f10) << 32);
        if (i12 == 0) {
            i13 = 1;
        } else {
            i13 = 2;
        }
        q3.i iVar = this.P.f7647a;
        q3.i iVar2 = null;
        if (iVar != null && iVar.f9666c0) {
            if (!iVar.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = iVar.P.T;
            f0 v10 = x3.l.v(iVar);
            loop0: while (true) {
                if (v10 != null) {
                    if ((v10.v0.f9446f.S & 262144) != 0) {
                        while (qVar != null) {
                            if ((qVar.R & 262144) != 0) {
                                m2.e eVar2 = null;
                                x3.k kVar = qVar;
                                while (kVar != 0) {
                                    c10 = c13;
                                    if (kVar instanceof a2) {
                                        ?? r13 = (a2) kVar;
                                        c11 = c12;
                                        if (s8.j.b(iVar.l(), r13.l()) && q3.i.class == r13.getClass()) {
                                            iVar2 = r13;
                                            break loop0;
                                        }
                                    } else {
                                        c11 = c12;
                                        if ((kVar.R & 262144) != 0 && (kVar instanceof x3.k)) {
                                            y2.q qVar2 = kVar.f9352e0;
                                            int i14 = 0;
                                            y2.q qVar3 = kVar;
                                            eVar = eVar2;
                                            while (qVar2 != null) {
                                                long j12 = j11;
                                                if ((qVar2.R & 262144) != 0) {
                                                    i14++;
                                                    eVar = eVar;
                                                    if (i14 == 1) {
                                                        qVar3 = qVar2;
                                                    } else {
                                                        if (eVar == null) {
                                                            eVar = new m2.e(new y2.q[16]);
                                                        }
                                                        if (qVar3 != null) {
                                                            eVar.b(qVar3);
                                                            qVar3 = null;
                                                        }
                                                        eVar.b(qVar2);
                                                    }
                                                }
                                                qVar2 = qVar2.U;
                                                j11 = j12;
                                                qVar3 = qVar3;
                                                eVar = eVar;
                                            }
                                            j10 = j11;
                                            eVar = eVar;
                                            if (i14 == 1) {
                                                c13 = c10;
                                                c12 = c11;
                                                j11 = j10;
                                                kVar = qVar3;
                                                eVar2 = eVar;
                                            }
                                            qVar3 = x3.l.e(eVar);
                                            c13 = c10;
                                            c12 = c11;
                                            j11 = j10;
                                            kVar = qVar3;
                                            eVar2 = eVar;
                                        }
                                    }
                                    j10 = j11;
                                    eVar = eVar2;
                                    qVar3 = x3.l.e(eVar);
                                    c13 = c10;
                                    c12 = c11;
                                    j11 = j10;
                                    kVar = qVar3;
                                    eVar2 = eVar;
                                }
                            }
                            qVar = qVar.T;
                            c13 = c13;
                            c12 = c12;
                            j11 = j11;
                        }
                    }
                    char c14 = c13;
                    char c15 = c12;
                    long j13 = j11;
                    v10 = v10.u();
                    if (v10 != null && (z0Var = v10.v0) != null) {
                        qVar = z0Var.e;
                    } else {
                        qVar = null;
                    }
                    c13 = c14;
                    c12 = c15;
                    j11 = j13;
                } else {
                    c10 = c13;
                    break;
                }
            }
            j7 = j11;
            iVar2 = iVar2;
        } else {
            c10 = ' ';
            j7 = 4294967295L;
        }
        if (iVar2 != null) {
            j9 = iVar2.i(floatToRawIntBits, i13);
        } else {
            j9 = 0;
        }
        iArr[0] = u8.b.I(Float.intBitsToFloat((int) (j9 >> c10))) * (-1);
        iArr[1] = u8.b.I(Float.intBitsToFloat((int) (j9 & j7))) * (-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r10v9, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // l5.e
    public final void e(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13, int i14) {
        int i15;
        z0 z0Var;
        if (!this.Q.isNestedScrollingEnabled()) {
            return;
        }
        float f10 = -1;
        long floatToRawIntBits = (Float.floatToRawIntBits(i10 * f10) << 32) | (Float.floatToRawIntBits(i11 * f10) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(i12 * f10) << 32) | (Float.floatToRawIntBits(i13 * f10) & 4294967295L);
        if (i14 == 0) {
            i15 = 1;
        } else {
            i15 = 2;
        }
        q3.i iVar = this.P.f7647a;
        q3.i iVar2 = null;
        if (iVar != null && iVar.f9666c0) {
            if (!iVar.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = iVar.P.T;
            f0 v10 = x3.l.v(iVar);
            loop0: while (true) {
                if (v10 == null) {
                    break;
                }
                if ((v10.v0.f9446f.S & 262144) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 262144) != 0) {
                            ?? r12 = 0;
                            x3.k kVar = qVar;
                            while (kVar != 0) {
                                if (kVar instanceof a2) {
                                    ?? r10 = (a2) kVar;
                                    if (s8.j.b(iVar.l(), r10.l()) && q3.i.class == r10.getClass()) {
                                        iVar2 = r10;
                                        break loop0;
                                    }
                                } else if ((kVar.R & 262144) != 0 && (kVar instanceof x3.k)) {
                                    y2.q qVar2 = kVar.f9352e0;
                                    int i16 = 0;
                                    kVar = kVar;
                                    r12 = r12;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 262144) != 0) {
                                            i16++;
                                            r12 = r12;
                                            if (i16 == 1) {
                                                kVar = qVar2;
                                            } else {
                                                if (r12 == 0) {
                                                    r12 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r12.b(kVar);
                                                    kVar = 0;
                                                }
                                                r12.b(qVar2);
                                            }
                                        }
                                        qVar2 = qVar2.U;
                                        kVar = kVar;
                                        r12 = r12;
                                    }
                                    if (i16 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r12);
                            }
                        }
                        qVar = qVar.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var = v10.v0) != null) {
                    qVar = z0Var.e;
                } else {
                    qVar = null;
                }
            }
            iVar2 = iVar2;
        }
        if (iVar2 != null) {
            iVar2.M(floatToRawIntBits, i15, floatToRawIntBits2);
        }
    }

    @Override // k2.i
    public final void f() {
        this.V.a();
    }

    @Override // k2.i
    public final void g() {
        this.U.a();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f9465m0;
        getLocationInWindow(iArr);
        int i10 = iArr[0];
        region.op(i10, iArr[1], getWidth() + i10, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final u4.c getDensity() {
        return this.f9454b0;
    }

    public final View getInteropView() {
        return this.Q;
    }

    public final f0 getLayoutNode() {
        return this.f9470r0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
        if (layoutParams == null) {
            return new ViewGroup.LayoutParams(-1, -1);
        }
        return layoutParams;
    }

    public final androidx.lifecycle.t getLifecycleOwner() {
        return this.f9456d0;
    }

    public final y2.r getModifier() {
        return this.W;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        d7.a aVar = this.f9468p0;
        return aVar.f2921c | aVar.f2920b;
    }

    public final r8.c getOnDensityChanged$ui() {
        return this.f9455c0;
    }

    public final r8.c getOnModifierChanged$ui() {
        return this.f9453a0;
    }

    public final r8.c getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.f9464l0;
    }

    public final r8.a getRelease() {
        return this.V;
    }

    public final r8.a getReset() {
        return this.U;
    }

    public final e6.e getSavedStateRegistryOwner() {
        return this.f9457e0;
    }

    public final r8.a getUpdate() {
        return this.S;
    }

    public final View getView() {
        return this.Q;
    }

    @Override // l5.g
    public final y0 h(View view, y0 y0Var) {
        this.f9460h0 = new y0(y0Var);
        return m(y0Var);
    }

    @Override // l5.e
    public final boolean i(View view, View view2, int i10, int i11) {
        if ((i10 & 2) != 0 || (i10 & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (this.f9469q0) {
            this.Q.postOnAnimation(new l0(2, this.f9463k0));
            return null;
        }
        this.f9470r0.C();
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.Q.isNestedScrollingEnabled();
    }

    public final y0 m(y0 y0Var) {
        u0 u0Var = y0Var.f6240a;
        e5.b g5 = u0Var.g(-1);
        e5.b bVar = e5.b.e;
        if (!g5.equals(bVar) || !u0Var.h(-9).equals(bVar) || u0Var.f() != null) {
            x3.s sVar = this.f9470r0.v0.f9444c;
            if (sVar.G0.f9666c0) {
                long l02 = f2.h.l0(sVar.N(0L));
                int i10 = (int) (l02 >> 32);
                int i11 = 0;
                if (i10 < 0) {
                    i10 = 0;
                }
                int i12 = (int) (l02 & 4294967295L);
                if (i12 < 0) {
                    i12 = 0;
                }
                long M = x.h(sVar).M();
                int i13 = (int) (M >> 32);
                int i14 = (int) (M & 4294967295L);
                long j7 = sVar.R;
                long l03 = f2.h.l0(sVar.N((Float.floatToRawIntBits((int) (j7 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j7 & 4294967295L)) & 4294967295L)));
                int i15 = i13 - ((int) (l03 >> 32));
                if (i15 < 0) {
                    i15 = 0;
                }
                int i16 = i14 - ((int) (4294967295L & l03));
                if (i16 >= 0) {
                    i11 = i16;
                }
                if (i10 != 0 || i12 != 0 || i15 != 0 || i11 != 0) {
                    return y0Var.f6240a.n(i10, i12, i15, i11);
                }
            }
        }
        return y0Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9462j0.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (this.f9469q0) {
            this.Q.postOnAnimation(new l0(2, this.f9463k0));
        } else {
            this.f9470r0.C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0088 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:4:0x000e, B:6:0x0016, B:9:0x0080, B:11:0x0088, B:13:0x0098, B:15:0x008d, B:18:0x0029, B:21:0x0035, B:23:0x004a, B:25:0x0056, B:27:0x0060, B:29:0x0070, B:36:0x007b, B:39:0x009c), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDetachedFromWindow() {
        /*
            r22 = this;
            r0 = r22
            super.onDetachedFromWindow()
            x3.o1 r1 = r0.getSnapshotObserver()
            w2.u r1 = r1.f9372a
            java.lang.Object r2 = r1.f9186g
            monitor-enter(r2)
            m2.e r1 = r1.f9185f     // Catch: java.lang.Throwable -> L96
            int r3 = r1.R     // Catch: java.lang.Throwable -> L96
            r5 = 0
            r6 = 0
        L14:
            if (r5 >= r3) goto L9c
            java.lang.Object[] r7 = r1.P     // Catch: java.lang.Throwable -> L96
            r7 = r7[r5]     // Catch: java.lang.Throwable -> L96
            w2.t r7 = (w2.t) r7     // Catch: java.lang.Throwable -> L96
            y0.h0 r8 = r7.f9173f     // Catch: java.lang.Throwable -> L96
            java.lang.Object r8 = r8.k(r0)     // Catch: java.lang.Throwable -> L96
            y0.c0 r8 = (y0.c0) r8     // Catch: java.lang.Throwable -> L96
            if (r8 != 0) goto L29
        L26:
            r16 = r5
            goto L80
        L29:
            java.lang.Object[] r9 = r8.f9555b     // Catch: java.lang.Throwable -> L96
            int[] r10 = r8.f9556c     // Catch: java.lang.Throwable -> L96
            long[] r8 = r8.f9554a     // Catch: java.lang.Throwable -> L96
            int r11 = r8.length     // Catch: java.lang.Throwable -> L96
            int r11 = r11 + (-2)
            if (r11 < 0) goto L26
            r12 = 0
        L35:
            r13 = r8[r12]     // Catch: java.lang.Throwable -> L96
            r16 = r5
            long r4 = ~r13     // Catch: java.lang.Throwable -> L96
            r17 = 7
            long r4 = r4 << r17
            long r4 = r4 & r13
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r17
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L79
            int r4 = r12 - r11
            int r4 = ~r4     // Catch: java.lang.Throwable -> L96
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r15 = 0
        L54:
            if (r15 >= r4) goto L77
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r13 & r18
            r20 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L6e
            int r18 = r12 << 3
            int r18 = r18 + r15
            r19 = r5
            r5 = r9[r18]     // Catch: java.lang.Throwable -> L96
            r18 = r10[r18]     // Catch: java.lang.Throwable -> L96
            r7.c(r0, r5)     // Catch: java.lang.Throwable -> L96
            goto L70
        L6e:
            r19 = r5
        L70:
            long r13 = r13 >> r19
            int r15 = r15 + 1
            r5 = r19
            goto L54
        L77:
            if (r4 != r5) goto L80
        L79:
            if (r12 == r11) goto L80
            int r12 = r12 + 1
            r5 = r16
            goto L35
        L80:
            y0.h0 r4 = r7.f9173f     // Catch: java.lang.Throwable -> L96
            boolean r4 = r4.j()     // Catch: java.lang.Throwable -> L96
            if (r4 != 0) goto L8b
            int r6 = r6 + 1
            goto L98
        L8b:
            if (r6 <= 0) goto L98
            java.lang.Object[] r4 = r1.P     // Catch: java.lang.Throwable -> L96
            int r5 = r16 - r6
            r7 = r4[r16]     // Catch: java.lang.Throwable -> L96
            r4[r5] = r7     // Catch: java.lang.Throwable -> L96
            goto L98
        L96:
            r0 = move-exception
            goto La7
        L98:
            int r5 = r16 + 1
            goto L14
        L9c:
            java.lang.Object[] r0 = r1.P     // Catch: java.lang.Throwable -> L96
            int r4 = r3 - r6
            d8.l.b0(r0, r4, r3)     // Catch: java.lang.Throwable -> L96
            r1.R = r4     // Catch: java.lang.Throwable -> L96
            monitor-exit(r2)
            return
        La7:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.h.onDetachedFromWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        this.Q.layout(0, 0, i12 - i10, i13 - i11);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        View view = this.Q;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f9466n0 = i10;
        this.f9467o0 = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z3) {
        if (!this.Q.isNestedScrollingEnabled()) {
            return false;
        }
        z.r(this.P.c(), null, null, new e(z3, this, f2.d.g(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        if (!this.Q.isNestedScrollingEnabled()) {
            return false;
        }
        z.r(this.P.c(), null, null, new v5(this, f2.d.g(f10 * (-1.0f), f11 * (-1.0f)), (h8.c) null, 3), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        e3.c cVar;
        r8.c cVar2 = this.f9461i0;
        if (cVar2 != null) {
            if (rect != null) {
                cVar = y.z(rect);
            } else {
                cVar = null;
            }
            cVar2.g(cVar);
            return true;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        r8.c cVar = this.f9464l0;
        if (cVar != null) {
            cVar.g(Boolean.valueOf(z3));
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    public final void setDensity(u4.c cVar) {
        if (cVar != this.f9454b0) {
            this.f9454b0 = cVar;
            r8.c cVar2 = this.f9455c0;
            if (cVar2 != null) {
                cVar2.g(cVar);
            }
        }
    }

    public final void setLifecycleOwner(androidx.lifecycle.t tVar) {
        if (tVar != this.f9456d0) {
            this.f9456d0 = tVar;
            m0.g(this, tVar);
        }
    }

    public final void setModifier(y2.r rVar) {
        if (rVar != this.W) {
            this.W = rVar;
            r8.c cVar = this.f9453a0;
            if (cVar != null) {
                cVar.g(rVar);
            }
        }
    }

    public final void setOnDensityChanged$ui(r8.c cVar) {
        this.f9455c0 = cVar;
    }

    public final void setOnModifierChanged$ui(r8.c cVar) {
        this.f9453a0 = cVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(r8.c cVar) {
        this.f9464l0 = cVar;
    }

    public final void setRelease(r8.a aVar) {
        this.V = aVar;
    }

    public final void setReset(r8.a aVar) {
        this.U = aVar;
    }

    public final void setSavedStateRegistryOwner(e6.e eVar) {
        if (eVar != this.f9457e0) {
            this.f9457e0 = eVar;
            setTag(2131296491, eVar);
        }
    }

    public final void setUpdate(r8.a aVar) {
        this.S = aVar;
        this.T = true;
        this.f9462j0.a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
