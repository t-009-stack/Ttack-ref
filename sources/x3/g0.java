package x3;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final v3.c1 f9323a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9325c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9326d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9327f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9328g;

    /* renamed from: h, reason: collision with root package name */
    public a f9329h;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9331j;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9324b = true;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f9330i = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public g0(a aVar, int i10) {
        this.f9331j = i10;
        this.f9323a = (v3.c1) aVar;
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [r8.e, s8.h] */
    /* JADX WARN: Type inference failed for: r3v7, types: [v3.c1, x3.a] */
    public static final void a(g0 g0Var, v3.a aVar, int i10, c1 c1Var) {
        float intBitsToFloat;
        HashMap hashMap = g0Var.f9330i;
        float f10 = i10;
        long floatToRawIntBits = Float.floatToRawIntBits(f10) << 32;
        long floatToRawIntBits2 = Float.floatToRawIntBits(f10) & 4294967295L;
        while (true) {
            long j7 = floatToRawIntBits | floatToRawIntBits2;
            do {
                switch (g0Var.f9331j) {
                    case 0:
                        l1 l1Var = c1Var.A0;
                        if (l1Var != null) {
                            j7 = ((y3.l1) l1Var).d(j7, false);
                        }
                        j7 = f2.h.f0(j7, c1Var.f9275o0);
                        break;
                    default:
                        o0 V0 = c1Var.V0();
                        s8.j.c(V0);
                        long j9 = V0.f9367e0;
                        j7 = e3.b.f((Float.floatToRawIntBits((int) (j9 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j9 >> 32)) << 32), j7);
                        break;
                }
                c1Var = c1Var.f9266f0;
                s8.j.c(c1Var);
                if (c1Var.equals(g0Var.f9323a.q())) {
                    if (aVar instanceof v3.k) {
                        intBitsToFloat = Float.intBitsToFloat((int) (j7 & 4294967295L));
                    } else {
                        intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
                    }
                    int round = Math.round(intBitsToFloat);
                    if (hashMap.containsKey(aVar)) {
                        int intValue = ((Number) d8.c0.E(aVar, hashMap)).intValue();
                        v3.k kVar = v3.d.f9008a;
                        round = ((Number) aVar.f8998a.e(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
                    }
                    hashMap.put(aVar, Integer.valueOf(round));
                    return;
                }
            } while (!g0Var.b(c1Var).containsKey(aVar));
            float c10 = g0Var.c(c1Var, aVar);
            long floatToRawIntBits3 = Float.floatToRawIntBits(c10);
            long floatToRawIntBits4 = Float.floatToRawIntBits(c10);
            floatToRawIntBits = floatToRawIntBits3 << 32;
            floatToRawIntBits2 = floatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(c1 c1Var) {
        switch (this.f9331j) {
            case 0:
                return c1Var.F0().d();
            default:
                o0 V0 = c1Var.V0();
                s8.j.c(V0);
                return V0.F0().d();
        }
    }

    public final int c(c1 c1Var, v3.a aVar) {
        switch (this.f9331j) {
            case 0:
                return c1Var.d0(aVar);
            default:
                o0 V0 = c1Var.V0();
                s8.j.c(V0);
                return V0.d0(aVar);
        }
    }

    public final boolean d() {
        if (!this.f9325c && !this.e && !this.f9327f && !this.f9328g) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        h();
        if (this.f9329h != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [v3.c1, x3.a] */
    public final void f() {
        this.f9324b = true;
        ?? r02 = this.f9323a;
        a w10 = r02.w();
        if (w10 == null) {
            return;
        }
        if (this.f9325c) {
            w10.W();
        } else if (this.e || this.f9326d) {
            w10.requestLayout();
        }
        if (this.f9327f) {
            r02.W();
        }
        if (this.f9328g) {
            r02.requestLayout();
        }
        w10.d().f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [v3.c1, x3.a] */
    public final void g() {
        HashMap hashMap = this.f9330i;
        hashMap.clear();
        a1.h hVar = new a1.h(16, this);
        ?? r22 = this.f9323a;
        r22.n(hVar);
        hashMap.putAll(b(r22.q()));
        this.f9324b = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r0 != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [v3.c1, x3.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            r2 = this;
            boolean r0 = r2.d()
            v3.c1 r1 = r2.f9323a
            if (r0 == 0) goto L9
            goto L51
        L9:
            x3.a r0 = r1.w()
            if (r0 != 0) goto L10
            goto L53
        L10:
            x3.g0 r0 = r0.d()
            x3.a r1 = r0.f9329h
            if (r1 == 0) goto L23
            x3.g0 r0 = r1.d()
            boolean r0 = r0.d()
            if (r0 == 0) goto L23
            goto L51
        L23:
            x3.a r0 = r2.f9329h
            if (r0 == 0) goto L53
            x3.g0 r1 = r0.d()
            boolean r1 = r1.d()
            if (r1 == 0) goto L32
            goto L53
        L32:
            x3.a r1 = r0.w()
            if (r1 == 0) goto L41
            x3.g0 r1 = r1.d()
            if (r1 == 0) goto L41
            r1.h()
        L41:
            x3.a r0 = r0.w()
            if (r0 == 0) goto L50
            x3.g0 r0 = r0.d()
            if (r0 == 0) goto L50
            x3.a r1 = r0.f9329h
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f9329h = r1
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.g0.h():void");
    }
}
