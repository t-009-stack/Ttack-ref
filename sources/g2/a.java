package g2;

import a8.u0;
import android.view.View;
import android.view.ViewGroup;
import b2.s;
import com.oxprobabillity.hardtack.jp;
import d9.z;
import f3.r;
import h1.k;
import h1.m;
import h1.o;
import h2.u2;
import h2.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import s8.j;
import x3.h0;
import x3.i;
import x3.l;
import x3.n;
import x3.v;
import y0.d0;
import y2.q;
import y3.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends q implements i, n, v {

    /* renamed from: d0, reason: collision with root package name */
    public final k f3787d0;

    /* renamed from: e0, reason: collision with root package name */
    public final boolean f3788e0;

    /* renamed from: f0, reason: collision with root package name */
    public final float f3789f0;

    /* renamed from: g0, reason: collision with root package name */
    public final v2 f3790g0;

    /* renamed from: h0, reason: collision with root package name */
    public final u2 f3791h0;

    /* renamed from: i0, reason: collision with root package name */
    public g f3792i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f3793j0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f3795l0;

    /* renamed from: n0, reason: collision with root package name */
    public d f3797n0;

    /* renamed from: o0, reason: collision with root package name */
    public e f3798o0;

    /* renamed from: k0, reason: collision with root package name */
    public long f3794k0 = 0;

    /* renamed from: m0, reason: collision with root package name */
    public final d0 f3796m0 = new d0();

    public a(k kVar, boolean z3, float f10, v2 v2Var, u2 u2Var) {
        this.f3787d0 = kVar;
        this.f3788e0 = z3;
        this.f3789f0 = f10;
        this.f3790g0 = v2Var;
        this.f3791h0 = u2Var;
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void G0() {
        z.r(C0(), null, null, new b2.c(this, (h8.c) null, 25), 3);
    }

    @Override // y2.q
    public final void H0() {
        d dVar = this.f3797n0;
        if (dVar != null) {
            this.f3798o0 = null;
            l.k(this);
            s sVar = dVar.S;
            e eVar = (e) ((LinkedHashMap) sVar.Q).get(this);
            if (eVar != null) {
                eVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) sVar.Q;
                e eVar2 = (e) linkedHashMap.get(this);
                if (eVar2 != null) {
                }
                linkedHashMap.remove(this);
                dVar.R.add(eVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(o oVar) {
        e eVar;
        Object remove;
        View view;
        d dVar;
        if (oVar instanceof m) {
            m mVar = (m) oVar;
            long j7 = this.f3794k0;
            float f10 = this.f3793j0;
            d dVar2 = this.f3797n0;
            d dVar3 = dVar2;
            if (dVar2 == null) {
                Object obj = (View) l.h(this, k0.f9749f);
                while (!(obj instanceof ViewGroup)) {
                    Object parent = ((View) obj).getParent();
                    if (parent instanceof View) {
                        obj = parent;
                    } else {
                        throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
                    }
                }
                ViewGroup viewGroup = (ViewGroup) obj;
                int childCount = viewGroup.getChildCount();
                int i10 = 0;
                while (true) {
                    if (i10 < childCount) {
                        View childAt = viewGroup.getChildAt(i10);
                        if (childAt instanceof d) {
                            dVar = (d) childAt;
                            break;
                        }
                        i10++;
                    } else {
                        d dVar4 = new d(viewGroup.getContext());
                        viewGroup.addView(dVar4);
                        dVar = dVar4;
                        break;
                    }
                }
                this.f3797n0 = dVar;
                dVar3 = dVar;
            }
            ArrayList arrayList = dVar3.Q;
            s sVar = dVar3.S;
            LinkedHashMap linkedHashMap = (LinkedHashMap) sVar.Q;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) sVar.Q;
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) sVar.R;
            e eVar2 = (e) linkedHashMap.get(this);
            View view2 = eVar2;
            if (eVar2 == null) {
                ArrayList arrayList2 = dVar3.R;
                j.f("<this>", arrayList2);
                if (arrayList2.isEmpty()) {
                    remove = null;
                } else {
                    remove = arrayList2.remove(0);
                }
                e eVar3 = (e) remove;
                View view3 = eVar3;
                if (eVar3 == null) {
                    if (dVar3.T > z.c.v(arrayList)) {
                        View view4 = new View(dVar3.getContext());
                        dVar3.addView(view4);
                        arrayList.add(view4);
                        view = view4;
                    } else {
                        e eVar4 = (e) arrayList.get(dVar3.T);
                        a aVar = (a) linkedHashMap3.get(eVar4);
                        view = eVar4;
                        if (aVar != null) {
                            aVar.f3798o0 = null;
                            l.k(aVar);
                            e eVar5 = (e) linkedHashMap2.get(aVar);
                            if (eVar5 != null) {
                            }
                            linkedHashMap2.remove(aVar);
                            eVar4.c();
                            view = eVar4;
                        }
                    }
                    int i11 = dVar3.T;
                    if (i11 < dVar3.P - 1) {
                        dVar3.T = i11 + 1;
                        view3 = view;
                    } else {
                        dVar3.T = 0;
                        view3 = view;
                    }
                }
                linkedHashMap2.put(this, view3);
                linkedHashMap3.put(view3, this);
                view2 = view3;
            }
            e eVar6 = view2;
            int I = u8.b.I(f10);
            long a10 = this.f3790g0.a();
            this.f3791h0.a();
            eVar6.b(mVar, this.f3788e0, j7, I, a10, new jp(6, this));
            this.f3798o0 = eVar6;
            l.k(this);
            return;
        }
        if (oVar instanceof h1.n) {
            e eVar7 = this.f3798o0;
            if (eVar7 != null) {
                eVar7.d();
                return;
            }
            return;
        }
        if ((oVar instanceof h1.l) && (eVar = this.f3798o0) != null) {
            eVar.d();
        }
    }

    @Override // x3.v
    public final void n(long j7) {
        float z3;
        this.f3795l0 = true;
        u4.c cVar = l.v(this).f9305o0;
        this.f3794k0 = f2.b.G(j7);
        float f10 = this.f3789f0;
        if (Float.isNaN(f10)) {
            long j9 = this.f3794k0;
            float f11 = c.f3799a;
            float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
            z3 = e3.b.d((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)) / 2.0f;
            if (this.f3788e0) {
                z3 += cVar.z(c.f3799a);
            }
        } else {
            z3 = cVar.z(f10);
        }
        this.f3793j0 = z3;
        d0 d0Var = this.f3796m0;
        Object[] objArr = d0Var.f9559a;
        int i10 = d0Var.f9560b;
        for (int i11 = 0; i11 < i10; i11++) {
            O0((o) objArr[i11]);
        }
        d0Var.d();
    }

    @Override // x3.n
    public final void t(h0 h0Var) {
        h3.b bVar = h0Var.P;
        h0Var.a();
        g gVar = this.f3792i0;
        if (gVar != null) {
            float f10 = this.f3793j0;
            long a10 = this.f3790g0.a();
            float floatValue = ((Number) ((b1.d) gVar.f3803c).d()).floatValue();
            if (floatValue > 0.0f) {
                long b10 = f3.s.b(floatValue, a10);
                if (gVar.f3801a) {
                    float intBitsToFloat = Float.intBitsToFloat((int) (bVar.c() >> 32));
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (bVar.c() & 4294967295L));
                    u0 u0Var = bVar.Q;
                    long u10 = u0Var.u();
                    u0Var.n().m();
                    try {
                        ((u0) ((h3.c) u0Var.R).Q).n().h(0.0f, 0.0f, intBitsToFloat, intBitsToFloat2, 1);
                        h3.e.g0(h0Var, b10, f10, 0L, null, 0, 124);
                    } finally {
                        a1.a.s(u0Var, u10);
                    }
                } else {
                    h3.e.g0(h0Var, b10, f10, 0L, null, 0, 124);
                }
            }
        }
        r n9 = bVar.Q.n();
        e eVar = this.f3798o0;
        if (eVar != null) {
            long j7 = this.f3794k0;
            int I = u8.b.I(this.f3793j0);
            long a11 = this.f3790g0.a();
            this.f3791h0.a();
            eVar.e(j7, I, a11);
            eVar.draw(f3.b.a(n9));
        }
    }
}
