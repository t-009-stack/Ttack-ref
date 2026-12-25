package r3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.oxprobabillity.hardtack.xa;
import d9.p1;
import java.util.ArrayList;
import x3.r1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 extends y2.q implements y, u4.c, r1 {

    /* renamed from: d0, reason: collision with root package name */
    public Object f7916d0;

    /* renamed from: e0, reason: collision with root package name */
    public Object f7917e0;

    /* renamed from: f0, reason: collision with root package name */
    public PointerInputEventHandler f7918f0;

    /* renamed from: g0, reason: collision with root package name */
    public p1 f7919g0;

    /* renamed from: h0, reason: collision with root package name */
    public l f7920h0 = h0.f7895a;

    /* renamed from: i0, reason: collision with root package name */
    public final m2.e f7921i0;

    /* renamed from: j0, reason: collision with root package name */
    public final m2.e f7922j0;

    /* renamed from: k0, reason: collision with root package name */
    public final m2.e f7923k0;

    /* renamed from: l0, reason: collision with root package name */
    public l f7924l0;

    /* renamed from: m0, reason: collision with root package name */
    public long f7925m0;

    public l0(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        this.f7916d0 = obj;
        this.f7917e0 = obj2;
        this.f7918f0 = pointerInputEventHandler;
        m2.e eVar = new m2.e(new k0[16]);
        this.f7921i0 = eVar;
        this.f7922j0 = eVar;
        this.f7923k0 = new m2.e(new k0[16]);
        this.f7925m0 = 0L;
    }

    @Override // y2.q
    public final void H0() {
        Q0();
    }

    public final Object O0(r8.e eVar, h8.c cVar) {
        d9.k kVar = new d9.k(1, f2.f.B(cVar));
        kVar.s();
        k0 k0Var = new k0(this, kVar);
        synchronized (this.f7922j0) {
            this.f7921i0.b(k0Var);
            h8.c B = f2.f.B(f2.f.k(k0Var, k0Var, eVar));
            i8.a aVar = i8.a.P;
            new h8.j(B).q(c8.a0.f1343a);
        }
        kVar.v(new a1.h(15, k0Var));
        return kVar.r();
    }

    public final void P0(l lVar, m mVar) {
        d9.k kVar;
        d9.k kVar2;
        synchronized (this.f7922j0) {
            m2.e eVar = this.f7923k0;
            eVar.c(eVar.R, this.f7921i0);
        }
        try {
            int ordinal = mVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                } else {
                    m2.e eVar2 = this.f7923k0;
                    int i10 = eVar2.R - 1;
                    Object[] objArr = eVar2.P;
                    if (i10 < objArr.length) {
                        while (i10 >= 0) {
                            k0 k0Var = (k0) objArr[i10];
                            if (mVar == k0Var.S && (kVar2 = k0Var.R) != null) {
                                k0Var.R = null;
                                kVar2.q(lVar);
                            }
                            i10--;
                        }
                    }
                    this.f7923k0.g();
                }
            }
            m2.e eVar3 = this.f7923k0;
            Object[] objArr2 = eVar3.P;
            int i11 = eVar3.R;
            for (int i12 = 0; i12 < i11; i12++) {
                k0 k0Var2 = (k0) objArr2[i12];
                if (mVar == k0Var2.S && (kVar = k0Var2.R) != null) {
                    k0Var2.R = null;
                    kVar.q(lVar);
                }
            }
            this.f7923k0.g();
        } catch (Throwable th) {
            this.f7923k0.g();
            throw th;
        }
    }

    public final void Q0() {
        p1 p1Var = this.f7919g0;
        if (p1Var != null) {
            p1Var.E(new i1.c("Pointer input was reset", 2));
            this.f7919g0 = null;
        }
    }

    @Override // x3.j
    public final void a() {
        Q0();
    }

    @Override // x3.r1
    public final void a0() {
        Q0();
    }

    @Override // u4.c
    public final float b() {
        return x3.l.v(this).f9305o0.b();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // x3.r1
    public final void e0() {
        l lVar = this.f7924l0;
        if (lVar != null) {
            ?? r12 = lVar.f7911a;
            int size = r12.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((u) r12.get(i10)).f7936d) {
                    ArrayList arrayList = new ArrayList(r12.size());
                    int size2 = r12.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        u uVar = (u) r12.get(i11);
                        long j7 = uVar.f7933a;
                        long j9 = uVar.f7935c;
                        long j10 = uVar.f7934b;
                        float f10 = uVar.e;
                        boolean z3 = uVar.f7936d;
                        arrayList.add(new u(j7, j10, j9, false, f10, j10, j9, z3, z3, uVar.f7940i, 0L));
                    }
                    l lVar2 = new l(arrayList, null);
                    this.f7920h0 = lVar2;
                    P0(lVar2, m.P);
                    P0(lVar2, m.Q);
                    P0(lVar2, m.R);
                    this.f7924l0 = null;
                    return;
                }
            }
        }
    }

    @Override // u4.c
    public final float j() {
        return x3.l.v(this).f9305o0.j();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // x3.r1
    public final void y(l lVar, m mVar, long j7) {
        this.f7925m0 = j7;
        if (mVar == m.P) {
            this.f7920h0 = lVar;
        }
        h8.c cVar = null;
        if (this.f7919g0 == null) {
            this.f7919g0 = d9.z.r(C0(), null, d9.y.S, new xa(this, cVar, 23), 1);
        }
        P0(lVar, mVar);
        ?? r52 = lVar.f7911a;
        int size = r52.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                if (!t.d((u) r52.get(i10))) {
                    break;
                } else {
                    i10++;
                }
            } else {
                lVar = null;
                break;
            }
        }
        this.f7924l0 = lVar;
    }
}
