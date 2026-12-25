package f1;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f3322a;

    /* renamed from: b, reason: collision with root package name */
    public w0 f3323b;

    /* renamed from: c, reason: collision with root package name */
    public z0 f3324c;

    /* renamed from: d, reason: collision with root package name */
    public y0 f3325d;
    public x0 e;

    /* renamed from: f, reason: collision with root package name */
    public b3 f3326f;

    /* renamed from: g, reason: collision with root package name */
    public s.r0 f3327g;

    /* renamed from: h, reason: collision with root package name */
    public long f3328h = 9205357640488583168L;

    /* renamed from: i, reason: collision with root package name */
    public aa.a f3329i;

    /* renamed from: j, reason: collision with root package name */
    public final c1 f3330j;

    /* renamed from: k, reason: collision with root package name */
    public final c1 f3331k;

    /* renamed from: l, reason: collision with root package name */
    public long f3332l;

    /* JADX WARN: Type inference failed for: r3v1, types: [f1.c1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [f1.c1, java.lang.Object] */
    public b1(n0 n0Var) {
        this.f3322a = n0Var;
        ?? obj = new Object();
        obj.f3338b = new ArrayList();
        this.f3330j = obj;
        ?? obj2 = new Object();
        obj2.f3338b = new ArrayList();
        this.f3331k = obj2;
        this.f3332l = 0L;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, f1.y0] */
    public static void c(b1 b1Var, o3.b bVar, long j7, long j9, int i10) {
        if ((i10 & 4) != 0) {
            j9 = 0;
        }
        n0 n0Var = b1Var.f3322a;
        y0 y0Var = b1Var.f3325d;
        y0 y0Var2 = y0Var;
        if (y0Var == null) {
            ?? obj = new Object();
            obj.f3468b = null;
            obj.f3469c = Long.MAX_VALUE;
            obj.f3470d = false;
            b1Var.f3325d = obj;
            y0Var2 = obj;
        }
        y0Var2.f3468b = bVar;
        y0Var2.f3469c = j7;
        aa.a aVar = b1Var.f3329i;
        if (aVar == null) {
            b1Var.f3329i = new aa.a(n0Var.f3398f0, 2);
        } else {
            aVar.f277b = n0Var.f3398f0;
            aVar.f276a = j9;
        }
        y0Var2.f3470d = false;
        b1Var.f3326f = y0Var2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [f1.w0, java.lang.Object] */
    public final void a() {
        w0 w0Var = this.f3323b;
        w0 w0Var2 = w0Var;
        if (w0Var == null) {
            v0 v0Var = v0.R;
            ?? obj = new Object();
            obj.f3456b = v0Var;
            obj.f3457c = false;
            this.f3323b = obj;
            w0Var2 = obj;
        }
        w0Var2.f3456b = v0.R;
        w0Var2.f3457c = false;
        this.f3326f = w0Var2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, f1.x0] */
    public final void b(o3.b bVar, long j7, aa.a aVar) {
        x0 x0Var = this.e;
        x0 x0Var2 = x0Var;
        if (x0Var == null) {
            ?? obj = new Object();
            obj.f3460b = null;
            obj.f3461c = Long.MAX_VALUE;
            this.e = obj;
            x0Var2 = obj;
        }
        x0Var2.f3460b = bVar;
        x0Var2.f3461c = j7;
        aVar.f276a = 0L;
        this.f3326f = x0Var2;
    }

    public final s.r0 d() {
        s.r0 r0Var = this.f3327g;
        if (r0Var != null) {
            return r0Var;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    public final void e(o3.b bVar, o3.a aVar, long j7) {
        long j9;
        n0 n0Var = this.f3322a;
        long a10 = x3.l.u(n0Var).a(0L);
        if (!e3.b.c(this.f3328h, 9205357640488583168L) && !e3.b.c(a10, this.f3328h)) {
            this.f3332l = e3.b.f(this.f3332l, e3.b.e(a10, this.f3328h));
        }
        this.f3328h = a10;
        n1 n1Var = n0Var.f3398f0;
        s8.j.c(n1Var);
        p0 p0Var = q0.f3432a;
        if (n1Var == n1.P) {
            j9 = j7 & 4294967295L;
        } else {
            j9 = j7 >> 32;
        }
        if (Math.abs(Float.intBitsToFloat((int) j9)) > 2.0f) {
            b3.a(d(), bVar, n0Var.f3398f0, aVar, this.f3330j, this.f3332l);
            c1 c1Var = this.f3331k;
            ArrayList arrayList = c1Var.f3338b;
            if (arrayList.size() == 3) {
                int i10 = c1Var.f3337a;
                c1Var.f3337a = i10 + 1;
                arrayList.set(i10, new e3.b(j7));
            } else {
                arrayList.add(new e3.b(j7));
            }
            if (c1Var.f3337a == 3) {
                c1Var.f3337a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((e3.b) arrayList.get(i11)).f3041a >> 32))));
            }
            float a02 = (float) d8.o.a0(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((e3.b) arrayList.get(i12)).f3041a & 4294967295L))));
            }
            float a03 = (float) d8.o.a0(arrayList3);
            n0Var.Z0(new t((Float.floatToRawIntBits(a03) & 4294967295L) | (Float.floatToRawIntBits(a02) << 32), true));
        }
    }

    public final void f(o3.b bVar, o3.b bVar2, o3.a aVar, long j7) {
        if (this.f3327g == null) {
            this.f3327g = new s.r0(5);
        }
        this.f3332l = 0L;
        s.r0 d10 = d();
        n0 n0Var = this.f3322a;
        b3.a(d10, bVar, n0Var.f3398f0, aVar, this.f3330j, this.f3332l);
        long e = e3.b.e(b3.i(bVar2, n0Var.f3398f0, aVar), j7);
        if (((Boolean) n0Var.f3399g0.g(new r3.d0(1))).booleanValue()) {
            this.f3328h = x3.l.u(n0Var).a(0L);
            n0Var.Z0(new u(e));
        }
        c1 c1Var = this.f3331k;
        c1Var.f3337a = 0;
        c1Var.f3338b.clear();
    }
}
