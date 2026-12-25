package n1;

import android.os.Trace;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f6768a;

    /* renamed from: c, reason: collision with root package name */
    public k2.t0 f6770c;

    /* renamed from: f, reason: collision with root package name */
    public int f6772f;

    /* renamed from: b, reason: collision with root package name */
    public final a8.u0 f6769b = new a8.u0(16, (byte) 0);

    /* renamed from: d, reason: collision with root package name */
    public int f6771d = -1;
    public int e = -1;

    public o0(r8.c cVar) {
        this.f6768a = cVar;
    }

    public final n0 a(int i10, long j7, boolean z3, r8.c cVar) {
        k2.t0 t0Var = this.f6770c;
        if (t0Var != null) {
            c1 c1Var = (c1) t0Var.f5675d;
            boolean z10 = c1Var instanceof b;
            b1 b1Var = new b1(t0Var, i10, this.f6769b, cVar);
            b1Var.f6718d = new u4.a(j7);
            if (z10) {
                if (z3) {
                    b bVar = (b) c1Var;
                    bVar.Q.add(new f1(1, b1Var));
                    if (!bVar.R) {
                        bVar.R = true;
                        bVar.P.post(bVar);
                    }
                } else {
                    b bVar2 = (b) c1Var;
                    bVar2.Q.add(new f1(0, b1Var));
                    if (!bVar2.R) {
                        bVar2.R = true;
                        bVar2.P.post(bVar2);
                    }
                }
            } else {
                c1Var.a(b1Var);
            }
            Trace.setCounter("compose:lazy:schedule_prefetch:index", i10);
            return b1Var;
        }
        return h.f6742a;
    }
}
