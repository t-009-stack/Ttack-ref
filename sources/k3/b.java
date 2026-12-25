package k3;

import a8.u0;
import com.github.luben.zstd.BuildConfig;
import f3.q0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends b0 {

    /* renamed from: b, reason: collision with root package name */
    public float[] f5735b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f5736c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f5737d = true;
    public long e = f3.s.f3586g;

    /* renamed from: f, reason: collision with root package name */
    public List f5738f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5739g;

    /* renamed from: h, reason: collision with root package name */
    public f3.i f5740h;

    /* renamed from: i, reason: collision with root package name */
    public r8.c f5741i;

    /* renamed from: j, reason: collision with root package name */
    public final a1.h f5742j;

    /* renamed from: k, reason: collision with root package name */
    public String f5743k;

    /* renamed from: l, reason: collision with root package name */
    public float f5744l;

    /* renamed from: m, reason: collision with root package name */
    public float f5745m;

    /* renamed from: n, reason: collision with root package name */
    public float f5746n;

    /* renamed from: o, reason: collision with root package name */
    public float f5747o;

    /* renamed from: p, reason: collision with root package name */
    public float f5748p;

    /* renamed from: q, reason: collision with root package name */
    public float f5749q;

    /* renamed from: r, reason: collision with root package name */
    public float f5750r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5751s;

    public b() {
        int i10 = g0.f5813a;
        this.f5738f = d8.v.P;
        this.f5739g = true;
        this.f5742j = new a1.h(13, this);
        this.f5743k = BuildConfig.FLAVOR;
        this.f5747o = 1.0f;
        this.f5748p = 1.0f;
        this.f5751s = true;
    }

    @Override // k3.b0
    public final void a(h3.e eVar) {
        if (this.f5751s) {
            float[] fArr = this.f5735b;
            if (fArr == null) {
                fArr = f3.d0.a();
                this.f5735b = fArr;
            } else {
                f3.d0.d(fArr);
            }
            f3.d0.f(fArr, this.f5749q + this.f5745m, this.f5750r + this.f5746n);
            float f10 = this.f5744l;
            if (fArr.length >= 16) {
                double d10 = f10 * 0.017453292519943295d;
                float sin = (float) Math.sin(d10);
                float cos = (float) Math.cos(d10);
                float f11 = fArr[0];
                float f12 = fArr[4];
                float f13 = (sin * f12) + (cos * f11);
                float f14 = -sin;
                float f15 = fArr[1];
                float f16 = fArr[5];
                float f17 = (sin * f16) + (cos * f15);
                float f18 = fArr[2];
                float f19 = fArr[6];
                float f20 = (sin * f19) + (cos * f18);
                float f21 = fArr[3];
                float f22 = fArr[7];
                fArr[0] = f13;
                fArr[1] = f17;
                fArr[2] = f20;
                fArr[3] = (sin * f22) + (cos * f21);
                fArr[4] = (f12 * cos) + (f11 * f14);
                fArr[5] = (f16 * cos) + (f15 * f14);
                fArr[6] = (f19 * cos) + (f18 * f14);
                fArr[7] = (cos * f22) + (f14 * f21);
            }
            float f23 = this.f5747o;
            float f24 = this.f5748p;
            if (fArr.length >= 16) {
                fArr[0] = fArr[0] * f23;
                fArr[1] = fArr[1] * f23;
                fArr[2] = fArr[2] * f23;
                fArr[3] = fArr[3] * f23;
                fArr[4] = fArr[4] * f24;
                fArr[5] = fArr[5] * f24;
                fArr[6] = fArr[6] * f24;
                fArr[7] = fArr[7] * f24;
                fArr[8] = fArr[8] * 1.0f;
                fArr[9] = fArr[9] * 1.0f;
                fArr[10] = fArr[10] * 1.0f;
                fArr[11] = fArr[11] * 1.0f;
            }
            f3.d0.f(fArr, -this.f5745m, -this.f5746n);
            this.f5751s = false;
        }
        if (this.f5739g) {
            if (!this.f5738f.isEmpty()) {
                f3.i iVar = this.f5740h;
                if (iVar == null) {
                    iVar = f3.l.a();
                    this.f5740h = iVar;
                }
                a.e(this.f5738f, iVar);
            }
            this.f5739g = false;
        }
        u0 G = eVar.G();
        long u10 = G.u();
        G.n().m();
        try {
            u0 u0Var = (u0) ((h3.c) G.R).Q;
            float[] fArr2 = this.f5735b;
            if (fArr2 != null) {
                u0Var.n().q(fArr2);
            }
            f3.i iVar2 = this.f5740h;
            if (!this.f5738f.isEmpty() && iVar2 != null) {
                u0Var.n().l(iVar2);
            }
            ArrayList arrayList = this.f5736c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b0) arrayList.get(i10)).a(eVar);
            }
        } finally {
            a1.a.s(G, u10);
        }
    }

    @Override // k3.b0
    public final r8.c b() {
        return this.f5741i;
    }

    @Override // k3.b0
    public final void d(a1.h hVar) {
        this.f5741i = hVar;
    }

    public final void e(int i10, b0 b0Var) {
        ArrayList arrayList = this.f5736c;
        if (i10 < arrayList.size()) {
            arrayList.set(i10, b0Var);
        } else {
            arrayList.add(b0Var);
        }
        g(b0Var);
        b0Var.d(this.f5742j);
        c();
    }

    public final void f(long j7) {
        if (this.f5737d && j7 != 16) {
            long j9 = this.e;
            if (j9 == 16) {
                this.e = j7;
                return;
            }
            int i10 = g0.f5813a;
            if (f3.s.h(j9) != f3.s.h(j7) || f3.s.g(j9) != f3.s.g(j7) || f3.s.e(j9) != f3.s.e(j7)) {
                this.f5737d = false;
                this.e = f3.s.f3586g;
            }
        }
    }

    public final void g(b0 b0Var) {
        if (b0Var instanceof g) {
            g gVar = (g) b0Var;
            f3.p pVar = gVar.f5794b;
            if (this.f5737d && pVar != null) {
                if (pVar instanceof q0) {
                    f(((q0) pVar).f3578a);
                } else {
                    this.f5737d = false;
                    this.e = f3.s.f3586g;
                }
            }
            f3.p pVar2 = gVar.f5798g;
            if (this.f5737d && pVar2 != null) {
                if (pVar2 instanceof q0) {
                    f(((q0) pVar2).f3578a);
                    return;
                } else {
                    this.f5737d = false;
                    this.e = f3.s.f3586g;
                    return;
                }
            }
            return;
        }
        if (b0Var instanceof b) {
            b bVar = (b) b0Var;
            if (bVar.f5737d && this.f5737d) {
                f(bVar.e);
            } else {
                this.f5737d = false;
                this.e = f3.s.f3586g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.f5743k);
        ArrayList arrayList = this.f5736c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b0 b0Var = (b0) arrayList.get(i10);
            sb2.append("\t");
            sb2.append(b0Var.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
