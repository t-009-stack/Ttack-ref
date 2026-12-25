package a8;

import a1.p1;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ab;
import com.oxprobabillity.hardtack.ag;
import com.oxprobabillity.hardtack.b8;
import com.oxprobabillity.hardtack.bh;
import com.oxprobabillity.hardtack.bj;
import com.oxprobabillity.hardtack.c2;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.go;
import com.oxprobabillity.hardtack.h2;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.hh;
import com.oxprobabillity.hardtack.jb;
import com.oxprobabillity.hardtack.jn;
import com.oxprobabillity.hardtack.ka;
import com.oxprobabillity.hardtack.lh;
import com.oxprobabillity.hardtack.ni;
import com.oxprobabillity.hardtack.od;
import com.oxprobabillity.hardtack.of;
import com.oxprobabillity.hardtack.og;
import com.oxprobabillity.hardtack.pg;
import com.oxprobabillity.hardtack.qf;
import com.oxprobabillity.hardtack.qh;
import com.oxprobabillity.hardtack.rc;
import com.oxprobabillity.hardtack.rk;
import com.oxprobabillity.hardtack.u9;
import com.oxprobabillity.hardtack.uf;
import com.oxprobabillity.hardtack.ug;
import com.oxprobabillity.hardtack.uk;
import com.oxprobabillity.hardtack.v8;
import com.oxprobabillity.hardtack.vk;
import com.oxprobabillity.hardtack.x5;
import com.oxprobabillity.hardtack.z8;
import com.oxprobabillity.hardtack.zo;
import java.io.ByteArrayOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import k2.j1;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ u(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.a
    public final Object a() {
        Future future;
        Object bhVar;
        float f10;
        String str;
        String str2;
        String str3;
        Object obj = null;
        int i10 = 0;
        switch (this.P) {
            case 0:
                j0 j0Var = (j0) this.Q;
                j0Var.f228q.remove((h0) this.R);
                j0Var.c();
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                j0 j0Var2 = (j0) this.Q;
                g1 g1Var = (g1) this.R;
                List list = (List) j0Var2.f226o.remove(g1Var);
                c cVar = (c) j0Var2.f221j.get(g1Var);
                if (list != null && cVar != null) {
                    ArrayList b02 = d8.o.b0(list, 100);
                    int size = b02.size();
                    while (i10 < size) {
                        Object obj2 = b02.get(i10);
                        i10++;
                        byte[] bArr = z0.f261a;
                        j c10 = z0.c(new w0((List) obj2), j0Var2.f219h, j0Var2.f220i, cVar, ((Number) j0Var2.f216d.a()).longValue());
                        if (c10 != null) {
                            j0Var2.o(c10, d8.v.P);
                        }
                    }
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                j0 j0Var3 = (j0) this.Q;
                c cVar2 = (c) this.R;
                j0Var3.a(new j(i.Q, cVar2.e, u8.b.F(cVar2.f162c)), null);
                HashMap hashMap = j0Var3.f221j;
                g1 g1Var2 = cVar2.f164f;
                if (hashMap.get(g1Var2) == null) {
                    hashMap.put(g1Var2, cVar2);
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                j0 j0Var4 = (j0) this.Q;
                j0Var4.f213a = (String) this.R;
                j0Var4.i();
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                j0 j0Var5 = (j0) this.Q;
                o0 o0Var = (o0) this.R;
                byte[] bArr2 = v0.f253a;
                o oVar = j0Var5.f219h;
                String str4 = j0Var5.f213a;
                s8.j.f("me", oVar);
                s8.j.f("name", str4);
                p1 p1Var = new p1(1);
                byte[] a10 = oVar.a();
                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) p1Var.Q;
                byteArrayOutputStream.write(a10, 0, a10.length);
                byte[] bytes = e.c(str4).getBytes(a9.b.f263a);
                s8.j.e("getBytes(...)", bytes);
                p1Var.E(bytes);
                o0Var.d(p1Var);
                byteArrayOutputStream.write(oVar.e(d8.l.l0(v0.f253a, p1Var.I())), 0, 64);
                j0Var5.o(new j(i.R, p1Var.I(), u8.b.F(o0Var.f241a)), z.c.J((UUID) o0Var.f242b));
                return c8.a0.f1343a;
            case 5:
                v vVar = (v) this.Q;
                n0 n0Var = (n0) this.R;
                try {
                    vVar.a();
                    return c8.a0.f1343a;
                } finally {
                    List<Runnable> shutdownNow = ((ScheduledThreadPoolExecutor) n0Var.f235a).shutdownNow();
                    s8.j.e("shutdownNow(...)", shutdownNow);
                    for (Runnable runnable : shutdownNow) {
                        if (runnable instanceof Future) {
                            future = (Future) runnable;
                        } else {
                            future = null;
                        }
                        if (future != null) {
                            future.cancel(false);
                        }
                    }
                }
            case 6:
                return ((a9.l) this.Q).a((CharSequence) this.R);
            case 7:
                ((f9.g) this.Q).r(this.R);
                return c8.a0.f1343a;
            case 8:
                ((c.h) this.Q).f1170c = (r8.a) this.R;
                return c8.a0.f1343a;
            case j1.d.f4947d /* 9 */:
                ag agVar = (ag) this.Q;
                qh qhVar = (qh) this.R;
                r8.c cVar3 = agVar.f1449a;
                String str5 = qhVar.f2069b;
                if (str5 != null) {
                    bhVar = new ug(str5);
                } else {
                    String str6 = qhVar.f2070c;
                    s8.j.c(str6);
                    bhVar = new bh(str6, qhVar.f2071d);
                }
                cVar3.g(bhVar);
                return c8.a0.f1343a;
            case j1.d.f4948f /* 10 */:
                com.oxprobabillity.hardtack.n0 n0Var2 = (com.oxprobabillity.hardtack.n0) this.Q;
                s8.t tVar = (s8.t) this.R;
                RandomAccessFile randomAccessFile = new RandomAccessFile(n0Var2.f1944d, "r");
                randomAccessFile.seek(tVar.P);
                return new com.oxprobabillity.hardtack.u0(randomAccessFile, null == true ? 1 : 0);
            case 11:
                ((k2.z0) this.R).setValue((ab) this.Q);
                return c8.a0.f1343a;
            case 12:
                h2 h2Var = h2.f1698a;
                c cVar4 = (c) this.Q;
                ag agVar2 = (ag) this.R;
                String b10 = h2.b(cVar4, false);
                if (b10 != null) {
                    agVar2.f1449a.g(new pg(b10));
                }
                return c8.a0.f1343a;
            case 13:
                ((ag) this.Q).f1449a.g(new pg(((c2) this.R).f1504a));
                return c8.a0.f1343a;
            case 14:
                r8.a aVar = (r8.a) this.Q;
                com.oxprobabillity.hardtack.b bVar = (com.oxprobabillity.hardtack.b) this.R;
                aVar.a();
                bVar.e.a();
                return c8.a0.f1343a;
            case j1.d.f4950h /* 15 */:
                r8.a aVar2 = (r8.a) this.Q;
                r8.a aVar3 = (r8.a) this.R;
                aVar2.a();
                aVar3.a();
                return c8.a0.f1343a;
            case 16:
                k2.z0 z0Var = (k2.z0) this.Q;
                k2.e1 e1Var = (k2.e1) this.R;
                if (((Double) z0Var.getValue()) == null) {
                    obj = Double.valueOf(e1Var.h());
                }
                z0Var.setValue(obj);
                ka.a(0);
                return c8.a0.f1343a;
            case 17:
                s8.r rVar = (s8.r) this.Q;
                r3.y yVar = (r3.y) this.R;
                List list2 = jb.f1817a;
                if (jb.f().f1660d) {
                    f10 = -rVar.P;
                } else {
                    f10 = rVar.P;
                }
                if (Math.abs(rVar.P) > ((r3.l0) yVar).b() * 60) {
                    if (f10 < 0.0f) {
                        go.e();
                    } else {
                        go.a();
                    }
                }
                return c8.a0.f1343a;
            case 18:
                ag agVar3 = (ag) this.Q;
                k2.g1 g1Var3 = (k2.g1) this.R;
                r8.c cVar5 = agVar3.f1449a;
                if (g1Var3.h() == 0) {
                    str = "cpr-adult";
                } else {
                    str = "cpr-child";
                }
                cVar5.g(new ug(str));
                return c8.a0.f1343a;
            case 19:
                k2.z0 z0Var2 = (k2.z0) this.Q;
                v8 v8Var = (v8) this.R;
                z8 z8Var = (z8) z0Var2.getValue();
                List list3 = ((z8) z0Var2.getValue()).f2434g;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list3) {
                    if (!s8.j.b(((v8) obj3).f2299a, v8Var.f2299a)) {
                        arrayList.add(obj3);
                    }
                }
                x5.M(z0Var2, z8.a(z8Var, null, null, null, null, null, null, arrayList, null, 191));
                return c8.a0.f1343a;
            case 20:
                qf qfVar = (qf) this.Q;
                k2.z0 z0Var3 = (k2.z0) this.R;
                try {
                    j1 j1Var = uf.f2235a;
                    uf.i(qfVar.f2063a);
                } catch (bj e) {
                    z0Var3.setValue(e.getMessage());
                }
                return c8.a0.f1343a;
            case 21:
                ag agVar4 = (ag) this.Q;
                k2.z0 z0Var4 = (k2.z0) this.R;
                if (zo.b() != null) {
                    uk.f2252a.getClass();
                    uk.I.E(uk.f2253b[32], 0L);
                    j1 j1Var2 = rk.f2143a;
                    rk.d(jn.R);
                    r8.a aVar4 = agVar4.f1450b;
                    if (aVar4 != null) {
                        aVar4.a();
                    }
                } else if (!((Boolean) z0Var4.getValue()).booleanValue()) {
                    z0Var4.setValue(Boolean.TRUE);
                    com.oxprobabillity.hardtack.x xVar = new com.oxprobabillity.hardtack.x(z0Var4, 19);
                    d9.p1 p1Var2 = zo.e;
                    if (p1Var2 == null || !p1Var2.c()) {
                        zo.e = d9.z.r(h7.f1718b, null, null, new b2.c((Object) xVar, (h8.c) (null == true ? 1 : 0), 14), 3);
                    }
                }
                return c8.a0.f1343a;
            case 22:
                ((r8.c) this.Q).g((String) this.R);
                return c8.a0.f1343a;
            case 23:
                ((ag) this.Q).f1449a.g(new og(((u9) this.R).f2232a));
                return c8.a0.f1343a;
            case 24:
                ((ag) this.Q).f1449a.g((lh) this.R);
                return c8.a0.f1343a;
            case 25:
                of ofVar = (of) this.Q;
                k2.z0 z0Var5 = (k2.z0) this.R;
                try {
                    b8 b8Var = b8.f1465a;
                    b8.d(ofVar);
                    ka.a(0);
                } catch (bj e10) {
                    z0Var5.setValue(e10.getMessage());
                }
                return c8.a0.f1343a;
            case 26:
                ((ag) this.Q).f1449a.g(new hh(((vk) this.R).f2310a));
                return c8.a0.f1343a;
            case 27:
                d9.p1 p1Var3 = (d9.p1) this.Q;
                rc rcVar = (rc) this.R;
                if (p1Var3.c()) {
                    rcVar.a();
                }
                return c8.a0.f1343a;
            case 28:
                od odVar = (od) this.Q;
                k2.z0 z0Var6 = (k2.z0) this.R;
                y7.u uVar = odVar.f1989a;
                s8.j.f("p", uVar);
                double d10 = uVar.f10211b;
                double d11 = uVar.f10210a;
                Double valueOf = Double.valueOf(Math.abs(d11));
                if (d11 >= 0.0d) {
                    str2 = "N";
                } else {
                    str2 = "S";
                }
                Double valueOf2 = Double.valueOf(Math.abs(d10));
                if (d10 >= 0.0d) {
                    str3 = "E";
                } else {
                    str3 = "W";
                }
                com.oxprobabillity.hardtack.p.f(h7.e("%.5f° %s, %.5f° %s", valueOf, str2, valueOf2, str3));
                z0Var6.setValue(Boolean.TRUE);
                return c8.a0.f1343a;
            default:
                r8.c cVar6 = (r8.c) this.Q;
                od odVar2 = (od) this.R;
                ni niVar = odVar2.f1992d;
                String str7 = odVar2.f1990b;
                if (niVar == null) {
                    if (s8.j.b(str7, e9.F1("Dropped pin", new Object[0], null, null, 28))) {
                        str7 = BuildConfig.FLAVOR;
                    }
                    niVar = new ni(str7, odVar2.f1989a);
                }
                cVar6.g(niVar);
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ u(c cVar, ag agVar) {
        this.P = 12;
        h2 h2Var = h2.f1698a;
        this.Q = cVar;
        this.R = agVar;
    }
}
