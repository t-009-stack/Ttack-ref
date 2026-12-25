package b2;

import a8.u0;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Trace;
import android.util.Size;
import b8.y0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ag;
import com.oxprobabillity.hardtack.cm;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.ec;
import com.oxprobabillity.hardtack.hl;
import com.oxprobabillity.hardtack.i2;
import com.oxprobabillity.hardtack.il;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.qc;
import com.oxprobabillity.hardtack.s5;
import com.oxprobabillity.hardtack.w3;
import com.oxprobabillity.hardtack.x3;
import com.oxprobabillity.hardtack.x5;
import com.oxprobabillity.hardtack.y2;
import d2.v1;
import f1.h1;
import f1.i1;
import h2.k1;
import i4.o0;
import j1.g2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k2.i0;
import k2.z0;
import org.maplibre.android.log.Logger;
import s1.q0;
import s1.x0;
import x3.h0;
import y3.e1;
import y3.l2;
import y7.v0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ a(o oVar, n4.p pVar, n4.v vVar, q0 q0Var, f3.q0 q0Var2) {
        this.P = 7;
        this.R = oVar;
        this.S = pVar;
        this.Q = vVar;
        this.T = q0Var;
        this.U = q0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, s8.q] */
    @Override // r8.c
    public final Object g(Object obj) {
        q0 q0Var;
        v1 v1Var;
        q6.a aVar;
        e3.c cVar;
        float rint;
        l2 l2Var = null;
        boolean z3 = false;
        int i10 = 1;
        switch (this.P) {
            case 0:
                n4.v vVar = (n4.v) this.Q;
                f fVar = (f) this.R;
                n4.j jVar = (n4.j) this.S;
                q2 q2Var = (q2) this.T;
                r8.c cVar2 = (r8.c) this.U;
                z zVar = (z) obj;
                u uVar = fVar.f728a;
                zVar.f783h = vVar;
                zVar.f784i = jVar;
                zVar.f779c = q2Var;
                zVar.f780d = cVar2;
                if (uVar != null) {
                    q0Var = uVar.f757e0;
                } else {
                    q0Var = null;
                }
                zVar.e = q0Var;
                if (uVar != null) {
                    v1Var = uVar.f758f0;
                } else {
                    v1Var = null;
                }
                zVar.f781f = v1Var;
                if (uVar != null) {
                    l2Var = (l2) x3.l.h(uVar, e1.f9710s);
                }
                zVar.f782g = l2Var;
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                c.a aVar2 = (c.a) this.Q;
                b.k kVar = (b.k) this.R;
                String str = (String) this.S;
                g.b bVar = (g.b) this.T;
                b.y yVar = new b.y(1, (z0) this.U);
                Bundle bundle = kVar.f536g;
                s8.j.f("key", str);
                kVar.c(str);
                kVar.e.put(str, new f.d(yVar, bVar));
                LinkedHashMap linkedHashMap = kVar.f535f;
                if (linkedHashMap.containsKey(str)) {
                    Object obj2 = linkedHashMap.get(str);
                    linkedHashMap.remove(str);
                    yVar.e(obj2);
                }
                f.a aVar3 = (f.a) f2.b.l(str, bundle);
                if (aVar3 != null) {
                    bundle.remove(str);
                    yVar.e(bVar.K(aVar3.Q, aVar3.P));
                }
                aVar2.f1161a = new f.f(kVar, str, bVar, 1);
                return new c.b(0, aVar2);
            case Logger.VERBOSE /* 2 */:
                Context context = (Context) this.Q;
                final androidx.lifecycle.t tVar = (androidx.lifecycle.t) this.R;
                final u0.j jVar2 = (u0.j) this.S;
                final z0 z0Var = (z0) this.T;
                final r8.c cVar3 = (r8.c) this.U;
                final i0 i0Var = (i0) obj;
                s8.j.f("$this$DisposableEffect", i0Var);
                final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                final Executor mainExecutor = context.getMainExecutor();
                s8.j.e("getMainExecutor(...)", mainExecutor);
                gb.a aVar4 = t0.g.f8556b.f8557a;
                synchronized (aVar4.f3942a) {
                    aVar = (i0.d) aVar4.f3943b;
                    if (aVar == null) {
                        z.s sVar = new z.s(context, null);
                        i0.b g5 = i0.i.g(i0.d.b((q6.a) aVar4.f3944c), new b.y(12, new k1(22, sVar)), f2.g.w());
                        aVar4.f3943b = g5;
                        g5.a(new i0.h(0, g5, new u0(aVar4, sVar, context, 26)), f2.g.w());
                        aVar = i0.i.d(g5);
                    }
                }
                final i0.b g10 = i0.i.g(aVar, new h3.c(2, new b1.z(new g2(27))), f2.g.w());
                final ?? obj3 = new Object();
                final a9.l lVar = new a9.l();
                g10.a(new Runnable(i0Var, g10, lVar, newSingleThreadExecutor, tVar, jVar2, mainExecutor, z0Var, cVar3) { // from class: com.oxprobabillity.hardtack.k2
                    public final /* synthetic */ i0.b Q;
                    public final /* synthetic */ a9.l R;
                    public final /* synthetic */ ExecutorService S;
                    public final /* synthetic */ androidx.lifecycle.t T;
                    public final /* synthetic */ u0.j U;
                    public final /* synthetic */ Executor V;
                    public final /* synthetic */ k2.z0 W;
                    public final /* synthetic */ r8.c X;

                    {
                        this.Q = g10;
                        this.R = lVar;
                        this.S = newSingleThreadExecutor;
                        this.T = tVar;
                        this.U = jVar2;
                        this.V = mainExecutor;
                        this.W = z0Var;
                        this.X = cVar3;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r9v4, types: [z.e1, z.p1] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Object d10;
                        boolean z10;
                        s8.q qVar = s8.q.this;
                        i0.b bVar2 = this.Q;
                        a9.l lVar2 = this.R;
                        ExecutorService executorService = this.S;
                        androidx.lifecycle.t tVar2 = this.T;
                        u0.j jVar3 = this.U;
                        Executor executor = this.V;
                        k2.z0 z0Var2 = this.W;
                        r8.c cVar4 = this.X;
                        if (!qVar.P) {
                            try {
                                t0.g gVar = (t0.g) bVar2.get();
                                lVar2.Q = gVar;
                                b2.s sVar2 = new b2.s(8);
                                f0.u1 u1Var = new f0.u1(f0.t1.g(new r.a(6).f7831b));
                                f0.e1.k(u1Var);
                                ?? p1Var = new z.p1(u1Var);
                                p1Var.f10448q = z.e1.f10446x;
                                p1Var.D(jVar3.getSurfaceProvider());
                                r.a aVar5 = new r.a(4);
                                aVar5.f7831b.t(f0.b1.Q, 0);
                                aVar5.f7831b.t(f0.e1.f3161r, new q0.b(q0.a.f7631a, new q0.c(new Size(1280, 720))));
                                f0.b1 b1Var = new f0.b1(f0.t1.g(aVar5.f7831b));
                                f0.e1.k(b1Var);
                                z.f0 f0Var = new z.f0(b1Var);
                                l2 l2Var2 = new l2(executor, sVar2, qVar, z0Var2);
                                synchronized (f0Var.f10459p) {
                                    try {
                                        z.i0 i0Var2 = f0Var.f10460q;
                                        if (i0Var2 != null) {
                                            b.y yVar2 = new b.y(17, l2Var2);
                                            synchronized (i0Var2.f10489i0) {
                                                i0Var2.P = yVar2;
                                                i0Var2.V = executorService;
                                            }
                                        }
                                        if (f0Var.f10462s == null) {
                                            f0Var.f10522c = 1;
                                            f0Var.p();
                                        }
                                        f0Var.f10461r = executorService;
                                        f0Var.f10462s = l2Var2;
                                    } finally {
                                    }
                                }
                                gVar.f8557a.f();
                                z.p pVar = z.p.f10518c;
                                s8.j.e("DEFAULT_BACK_CAMERA", pVar);
                                gb.a aVar6 = gVar.f8557a;
                                Trace.beginSection(f2.d.E("CX:hasCamera"));
                                try {
                                    z.s sVar3 = (z.s) aVar6.e;
                                    s8.j.c(sVar3);
                                    pVar.c(sVar3.f10546a.c());
                                    z10 = true;
                                } catch (IllegalArgumentException unused) {
                                    z10 = false;
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                                Trace.endSection();
                                if (!z10) {
                                    pVar = z.p.f10517b;
                                }
                                s8.j.c(pVar);
                                d10 = gVar.a(tVar2, pVar, p1Var, f0Var);
                            } catch (Throwable th2) {
                                d10 = za.b.d(th2);
                            }
                            if (c8.m.a(d10) != null) {
                                cVar4.g(e9.F1("The camera can't start. Another app may be using it.", new Object[0], null, null, 28));
                            }
                        }
                    }
                }, mainExecutor);
                return new a1.j(obj3, lVar, newSingleThreadExecutor, i10);
            case Logger.DEBUG /* 3 */:
                ArrayList arrayList = (ArrayList) this.Q;
                ag agVar = (ag) this.R;
                String str2 = (String) this.S;
                y0 y0Var = (y0) this.T;
                z0 z0Var2 = (z0) this.U;
                l1.i iVar = (l1.i) obj;
                s8.j.f("$this$ListFrame", iVar);
                iVar.q(arrayList.size(), null, new w3(0, arrayList), new s2.d(new x3(arrayList, agVar, str2, y0Var, z0Var2), true, 802480018));
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                List list = (List) this.Q;
                List list2 = (List) this.R;
                r8.a aVar5 = (r8.a) this.S;
                hl hlVar = (hl) this.T;
                il ilVar = (il) this.U;
                l1.i iVar2 = (l1.i) obj;
                s8.j.f("$this$LazyColumn", iVar2);
                for (c8.j jVar3 : z.c.K(new c8.j(e9.F1("Up now", new Object[0], null, null, 28), list), new c8.j(e9.F1("Below the horizon", new Object[0], null, null, 28), list2))) {
                    String str3 = (String) jVar3.P;
                    List list3 = (List) jVar3.Q;
                    if (!list3.isEmpty()) {
                        l1.i.p(iVar2, str3, new s2.d(new i2(str3, 7), true, 707236549), 2);
                        iVar2.q(list3.size(), new y2(8, new cm(1), list3), new ec(list3, 9), new s2.d(new s5(list3, aVar5, hlVar, ilVar), true, 802480018));
                    }
                }
                if (list.isEmpty() && list2.isEmpty()) {
                    l1.i.p(iVar2, null, x5.M, 3);
                }
                return c8.a0.f1343a;
            case 5:
                d6.a aVar6 = (d6.a) this.Q;
                a9.l lVar2 = (a9.l) this.R;
                s8.r rVar = (s8.r) this.S;
                f1.q2 q2Var2 = (f1.q2) this.T;
                s8.q qVar = (s8.q) this.U;
                float floatValue = ((Float) obj).floatValue();
                i1 l10 = d6.a.l((f9.c) aVar6.U);
                if (l10 != null) {
                    aVar6.m(l10);
                    i1 a10 = ((i1) lVar2.Q).a(l10);
                    lVar2.Q = a10;
                    rVar.P = q2Var2.i(q2Var2.e(a10.f3377a));
                    qVar.P = !h1.a(r1 - floatValue);
                }
                if (l10 != null) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 6:
                d9.x xVar = (d9.x) this.Q;
                z0 z0Var3 = (z0) this.R;
                l1.w wVar = (l1.w) this.S;
                x8.d dVar = (x8.d) this.T;
                i2.z zVar2 = (i2.z) this.U;
                int intValue = ((Integer) obj).intValue();
                float f10 = h2.q2.f4324a;
                z0Var3.setValue(Boolean.valueOf(!((Boolean) z0Var3.getValue()).booleanValue()));
                d9.z.r(xVar, null, null, new qc(wVar, intValue, dVar, zVar2, null), 3);
                return c8.a0.f1343a;
            case 7:
                o oVar = (o) this.R;
                n4.p pVar = (n4.p) this.S;
                n4.v vVar2 = (n4.v) this.Q;
                q0 q0Var2 = (q0) this.T;
                f3.q0 q0Var3 = (f3.q0) this.U;
                h0 h0Var = (h0) obj;
                h0Var.a();
                h3.b bVar2 = h0Var.P;
                float h6 = oVar.f749c.h();
                if (h6 != 0.0f) {
                    long j7 = vVar2.f6872b;
                    int i11 = o0.f4777c;
                    int y5 = pVar.y((int) (j7 >> 32));
                    s1.h1 d10 = q0Var2.d();
                    if (d10 != null) {
                        cVar = d10.f8323a.c(y5);
                    } else {
                        cVar = new e3.c(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    float floor = (float) Math.floor(h0Var.z(x0.f8454a));
                    if (floor < 1.0f) {
                        floor = 1.0f;
                    }
                    float f11 = floor / 2;
                    float f12 = cVar.f3042a + f11;
                    float intBitsToFloat = Float.intBitsToFloat((int) (bVar2.c() >> 32)) - f11;
                    if (f12 > intBitsToFloat) {
                        f12 = intBitsToFloat;
                    }
                    if (f12 >= f11) {
                        f11 = f12;
                    }
                    if (((int) floor) % 2 == 1) {
                        rint = ((float) Math.floor(f11)) + 0.5f;
                    } else {
                        rint = (float) Math.rint(f11);
                    }
                    float f13 = cVar.f3043b;
                    long floatToRawIntBits = (Float.floatToRawIntBits(rint) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L);
                    float f14 = cVar.f3045d;
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(rint) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L);
                    f3.r rVar2 = bVar2.P.f4491c;
                    f3.g gVar = bVar2.S;
                    if (gVar == null) {
                        gVar = f3.y.g();
                        gVar.J(1);
                        bVar2.S = gVar;
                    }
                    Paint paint = (Paint) gVar.f3530c;
                    q0Var3.a(h6, bVar2.c(), gVar);
                    if (!s8.j.b((f3.m) gVar.e, null)) {
                        gVar.C(null);
                    }
                    if (gVar.f3529b != 3) {
                        gVar.A(3);
                    }
                    if (paint.getStrokeWidth() != floor) {
                        gVar.I(floor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (gVar.t() != 0) {
                        gVar.G(0);
                    }
                    if (gVar.u() != 0) {
                        gVar.H(0);
                    }
                    if (!s8.j.b((f3.j) gVar.f3532f, null)) {
                        gVar.E(null);
                    }
                    if (!paint.isFilterBitmap()) {
                        gVar.D(1);
                    }
                    rVar2.b(floatToRawIntBits, floatToRawIntBits2, gVar);
                }
                return c8.a0.f1343a;
            default:
                y7.u0 u0Var = (y7.u0) this.Q;
                final v0 v0Var = (v0) this.R;
                y7.h[] hVarArr = (y7.h[]) this.S;
                d2.h hVar = (d2.h) this.T;
                final byte[] bArr = (byte[]) this.U;
                int intValue2 = ((Integer) obj).intValue();
                final int i12 = u0Var.f10214c + intValue2;
                final int i13 = (int) (v0Var.f10229a[i12] - u0Var.f10212a);
                final int i14 = v0Var.f10231c[i12];
                final int i15 = v0Var.f10232d[i12];
                hVarArr[intValue2] = hVar.l(new r8.c() { // from class: y7.e1
                    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
                        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
                        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
                        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
                        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
                        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
                        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
                        */
                    @Override // r8.c
                    public final java.lang.Object g(java.lang.Object r62) {
                        /*
                            Method dump skipped, instructions count: 3698
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: y7.e1.g(java.lang.Object):java.lang.Object");
                    }
                });
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
    }
}
