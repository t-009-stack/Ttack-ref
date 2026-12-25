package org.maplibre.android.location;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.hd;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public int f7179a;

    /* renamed from: b, reason: collision with root package name */
    public final org.maplibre.android.maps.v f7180b;

    /* renamed from: c, reason: collision with root package name */
    public final m0 f7181c;

    /* renamed from: d, reason: collision with root package name */
    public final hd f7182d;
    public x e;

    /* renamed from: f, reason: collision with root package name */
    public final gb.d f7183f;

    /* renamed from: g, reason: collision with root package name */
    public final r f7184g;

    /* renamed from: h, reason: collision with root package name */
    public final gb.a f7185h;

    /* renamed from: i, reason: collision with root package name */
    public final k f7186i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7187j;

    /* renamed from: k, reason: collision with root package name */
    public LatLng f7188k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f7189l;

    /* renamed from: m, reason: collision with root package name */
    public final f f7190m = new f(this, 0);

    /* renamed from: n, reason: collision with root package name */
    public final f f7191n = new f(this, 1);

    /* renamed from: o, reason: collision with root package name */
    public final f f7192o = new f(this, 2);

    /* renamed from: p, reason: collision with root package name */
    public final e f7193p;

    /* renamed from: q, reason: collision with root package name */
    public final e f7194q;

    /* renamed from: r, reason: collision with root package name */
    public final e f7195r;

    /* JADX WARN: Type inference failed for: r0v3, types: [org.maplibre.android.location.e] */
    /* JADX WARN: Type inference failed for: r0v4, types: [org.maplibre.android.location.e] */
    /* JADX WARN: Type inference failed for: r0v5, types: [org.maplibre.android.location.e] */
    public l(Context context, org.maplibre.android.maps.v vVar, m0 m0Var, hd hdVar, x xVar, r rVar) {
        final int i10 = 0;
        this.f7193p = new a0(this) { // from class: org.maplibre.android.location.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f7163b;

            {
                this.f7163b = this;
            }

            @Override // org.maplibre.android.location.a0
            public final void a(Object obj) {
                switch (i10) {
                    case 0:
                        float floatValue = ((Float) obj).floatValue();
                        l lVar = this.f7163b;
                        if (!lVar.f7187j) {
                            lVar.f7181c.i(lVar.f7180b, new cb.e(floatValue), null);
                            lVar.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        double[] dArr = (double[]) obj;
                        l lVar2 = this.f7163b;
                        if (!lVar2.f7187j) {
                            lVar2.f7181c.i(lVar2.f7180b, new cb.d(null, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, dArr), null);
                            lVar2.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                    default:
                        float floatValue2 = ((Float) obj).floatValue();
                        l lVar3 = this.f7163b;
                        if (!lVar3.f7187j) {
                            lVar3.f7181c.i(lVar3.f7180b, new cb.d(null, -1.0d, -1.0d, floatValue2, -1.0d, -1.0d, -1.0d, null), null);
                            lVar3.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                }
            }
        };
        final int i11 = 1;
        this.f7194q = new a0(this) { // from class: org.maplibre.android.location.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f7163b;

            {
                this.f7163b = this;
            }

            @Override // org.maplibre.android.location.a0
            public final void a(Object obj) {
                switch (i11) {
                    case 0:
                        float floatValue = ((Float) obj).floatValue();
                        l lVar = this.f7163b;
                        if (!lVar.f7187j) {
                            lVar.f7181c.i(lVar.f7180b, new cb.e(floatValue), null);
                            lVar.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        double[] dArr = (double[]) obj;
                        l lVar2 = this.f7163b;
                        if (!lVar2.f7187j) {
                            lVar2.f7181c.i(lVar2.f7180b, new cb.d(null, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, dArr), null);
                            lVar2.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                    default:
                        float floatValue2 = ((Float) obj).floatValue();
                        l lVar3 = this.f7163b;
                        if (!lVar3.f7187j) {
                            lVar3.f7181c.i(lVar3.f7180b, new cb.d(null, -1.0d, -1.0d, floatValue2, -1.0d, -1.0d, -1.0d, null), null);
                            lVar3.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                }
            }
        };
        final int i12 = 2;
        this.f7195r = new a0(this) { // from class: org.maplibre.android.location.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f7163b;

            {
                this.f7163b = this;
            }

            @Override // org.maplibre.android.location.a0
            public final void a(Object obj) {
                switch (i12) {
                    case 0:
                        float floatValue = ((Float) obj).floatValue();
                        l lVar = this.f7163b;
                        if (!lVar.f7187j) {
                            lVar.f7181c.i(lVar.f7180b, new cb.e(floatValue), null);
                            lVar.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        double[] dArr = (double[]) obj;
                        l lVar2 = this.f7163b;
                        if (!lVar2.f7187j) {
                            lVar2.f7181c.i(lVar2.f7180b, new cb.d(null, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, dArr), null);
                            lVar2.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                    default:
                        float floatValue2 = ((Float) obj).floatValue();
                        l lVar3 = this.f7163b;
                        if (!lVar3.f7187j) {
                            lVar3.f7181c.i(lVar3.f7180b, new cb.d(null, -1.0d, -1.0d, floatValue2, -1.0d, -1.0d, -1.0d, null), null);
                            lVar3.f7184g.f7201a.f7228z.a();
                            return;
                        }
                        return;
                }
            }
        };
        g gVar = new g(0, this);
        h hVar = new h(this);
        i iVar = new i(this);
        j jVar = new j(this);
        this.f7180b = vVar;
        this.f7181c = m0Var;
        this.f7185h = ((org.maplibre.android.maps.f0) vVar.f7460f.f7316a).f7369h0.f7417o;
        k kVar = new k(this, context);
        this.f7186i = kVar;
        this.f7183f = (gb.d) kVar.f3948h;
        org.maplibre.android.maps.a aVar = vVar.f7460f;
        ((org.maplibre.android.maps.f0) aVar.f7316a).f7369h0.f7412j.add(iVar);
        org.maplibre.android.maps.f0 f0Var = (org.maplibre.android.maps.f0) aVar.f7316a;
        f0Var.f7369h0.f7410h.add(jVar);
        f0Var.f7369h0.f7411i.add(hVar);
        vVar.e.f7335f.add(gVar);
        this.f7182d = hdVar;
        this.f7184g = rVar;
        c(xVar);
    }

    public static boolean a(l lVar) {
        int i10 = lVar.f7179a;
        if (i10 != 16 && i10 != 32 && i10 != 22 && i10 != 34 && i10 != 36) {
            return false;
        }
        return true;
    }

    public final void b() {
        if (this.e.f7281o0) {
            boolean d10 = d();
            gb.d dVar = this.f7183f;
            if (d10) {
                dVar.f3963y = this.e.f7282p0;
            } else {
                dVar.f3963y = ((gb.d) this.f7185h.f3948h).f3963y;
                dVar.f3962x = null;
            }
        }
    }

    public final void c(x xVar) {
        this.e = xVar;
        boolean z3 = xVar.f7281o0;
        org.maplibre.android.maps.v vVar = this.f7180b;
        if (z3) {
            org.maplibre.android.maps.f0 f0Var = (org.maplibre.android.maps.f0) vVar.f7460f.f7316a;
            org.maplibre.android.maps.n nVar = f0Var.f7369h0;
            gb.a aVar = nVar.f7417o;
            k kVar = this.f7186i;
            if (aVar != kVar) {
                Context context = f0Var.getContext();
                nVar.e(kVar);
                nVar.d(context);
            }
            b();
            return;
        }
        org.maplibre.android.maps.f0 f0Var2 = (org.maplibre.android.maps.f0) vVar.f7460f.f7316a;
        org.maplibre.android.maps.n nVar2 = f0Var2.f7369h0;
        gb.a aVar2 = nVar2.f7417o;
        gb.a aVar3 = this.f7185h;
        if (aVar2 != aVar3) {
            Context context2 = f0Var2.getContext();
            nVar2.e(aVar3);
            nVar2.d(context2);
        }
    }

    public final boolean d() {
        int i10 = this.f7179a;
        if (i10 != 24 && i10 != 32 && i10 != 34 && i10 != 36) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(int r17, android.location.Location r18, long r19, java.lang.Double r21, java.lang.Double r22, org.maplibre.android.location.r r23) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.maplibre.android.location.l.e(int, android.location.Location, long, java.lang.Double, java.lang.Double, org.maplibre.android.location.r):void");
    }
}
