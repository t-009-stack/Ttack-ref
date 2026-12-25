package i3;

import a1.h;
import android.graphics.Outline;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import f3.e0;
import f3.f0;
import f3.g;
import f3.g0;
import f3.i;
import f3.y;
import h3.d;
import h3.e;
import java.util.Locale;
import s8.j;
import s8.k;
import u4.m;
import y0.i0;
import y0.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f4640a;

    /* renamed from: f, reason: collision with root package name */
    public Outline f4644f;

    /* renamed from: j, reason: collision with root package name */
    public float f4648j;

    /* renamed from: k, reason: collision with root package name */
    public y f4649k;

    /* renamed from: l, reason: collision with root package name */
    public i f4650l;

    /* renamed from: m, reason: collision with root package name */
    public i f4651m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f4652n;

    /* renamed from: o, reason: collision with root package name */
    public h3.b f4653o;

    /* renamed from: p, reason: collision with root package name */
    public g f4654p;

    /* renamed from: q, reason: collision with root package name */
    public int f4655q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f4657s;

    /* renamed from: t, reason: collision with root package name */
    public long f4658t;

    /* renamed from: u, reason: collision with root package name */
    public long f4659u;

    /* renamed from: v, reason: collision with root package name */
    public long f4660v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4661w;

    /* renamed from: x, reason: collision with root package name */
    public RectF f4662x;

    /* renamed from: b, reason: collision with root package name */
    public u4.c f4641b = d.f4493a;

    /* renamed from: c, reason: collision with root package name */
    public m f4642c = m.P;

    /* renamed from: d, reason: collision with root package name */
    public k f4643d = a.Q;
    public final h e = new h(12, this);

    /* renamed from: g, reason: collision with root package name */
    public boolean f4645g = true;

    /* renamed from: h, reason: collision with root package name */
    public long f4646h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f4647i = 9205357640488583168L;

    /* renamed from: r, reason: collision with root package name */
    public final g2.g f4656r = new Object();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        j.e("toLowerCase(...)", lowerCase);
        lowerCase.equals("robolectric");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, g2.g] */
    public b(c cVar) {
        this.f4640a = cVar;
        cVar.c(false);
        this.f4658t = 0L;
        this.f4659u = 0L;
        this.f4660v = 9205357640488583168L;
    }

    public final void a() {
        c cVar = this.f4640a;
        RenderNode renderNode = cVar.f4665c;
        if (this.f4645g) {
            boolean z3 = this.f4661w;
            if (!z3 && cVar.f4674m <= 0.0f) {
                cVar.c(false);
                renderNode.setOutline(null);
                cVar.f4668g = false;
                cVar.a();
            } else {
                i iVar = this.f4650l;
                if (iVar != null) {
                    RectF rectF = this.f4662x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f4662x = rectF;
                    }
                    boolean z10 = iVar instanceof i;
                    if (z10) {
                        iVar.f3537a.computeBounds(rectF, false);
                        int i10 = Build.VERSION.SDK_INT;
                        Outline outline = this.f4644f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f4644f = outline;
                        }
                        if (i10 >= 30) {
                            if (z10) {
                                outline.setPath(iVar.f3537a);
                            } else {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                        } else if (z10) {
                            outline.setConvexPath(iVar.f3537a);
                        } else {
                            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                        }
                        this.f4652n = !outline.canClip();
                        this.f4650l = iVar;
                        outline.setAlpha(cVar.f4669h);
                        Math.round(rectF.width());
                        Math.round(rectF.height());
                        renderNode.setOutline(outline);
                        cVar.f4668g = true;
                        cVar.a();
                        if (this.f4652n && this.f4661w) {
                            cVar.c(false);
                            renderNode.discardDisplayList();
                        } else {
                            cVar.c(this.f4661w);
                        }
                    } else {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                } else {
                    cVar.c(z3);
                    Outline outline2 = this.f4644f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f4644f = outline2;
                    }
                    Outline outline3 = outline2;
                    long G = f2.b.G(this.f4659u);
                    long j7 = this.f4646h;
                    long j9 = this.f4647i;
                    if (j9 != 9205357640488583168L) {
                        G = j9;
                    }
                    int i11 = (int) (j7 >> 32);
                    int i12 = (int) (j7 & 4294967295L);
                    int i13 = (int) (G >> 32);
                    int i14 = (int) (G & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat(i12)), Math.round(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i12)), this.f4648j);
                    outline3.setAlpha(cVar.f4669h);
                    Math.round(Float.intBitsToFloat(i13));
                    Math.round(Float.intBitsToFloat(i14));
                    renderNode.setOutline(outline3);
                    cVar.f4668g = true;
                    cVar.a();
                }
            }
        }
        this.f4645g = false;
    }

    public final void b() {
        if (this.f4657s && this.f4655q == 0) {
            g2.g gVar = this.f4656r;
            b bVar = (b) gVar.f3802b;
            if (bVar != null) {
                bVar.e();
                gVar.f3802b = null;
            }
            i0 i0Var = (i0) gVar.f3804d;
            if (i0Var != null) {
                Object[] objArr = i0Var.f9577b;
                long[] jArr = i0Var.f9576a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j7 = jArr[i10];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j7) < 128) {
                                    ((b) objArr[(i10 << 3) + i12]).e();
                                }
                                j7 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            }
                        }
                        if (i10 == length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                i0Var.b();
            }
            this.f4640a.f4665c.discardDisplayList();
        }
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [s8.k, r8.c] */
    public final void c(e eVar) {
        g2.g gVar = this.f4656r;
        gVar.f3803c = (b) gVar.f3802b;
        i0 i0Var = (i0) gVar.f3804d;
        if (i0Var != null && i0Var.h()) {
            i0 i0Var2 = (i0) gVar.e;
            if (i0Var2 == null) {
                i0 i0Var3 = p0.f9598a;
                i0Var2 = new i0();
                gVar.e = i0Var2;
            }
            i0Var2.k(i0Var);
            i0Var.b();
        }
        gVar.f3801a = true;
        this.f4643d.g(eVar);
        gVar.f3801a = false;
        b bVar = (b) gVar.f3803c;
        if (bVar != null) {
            bVar.e();
        }
        i0 i0Var4 = (i0) gVar.e;
        if (i0Var4 != null && i0Var4.h()) {
            Object[] objArr = i0Var4.f9577b;
            long[] jArr = i0Var4.f9576a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j7 = jArr[i10];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j7) < 128) {
                                ((b) objArr[(i10 << 3) + i12]).e();
                            }
                            j7 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            i0Var4.b();
        }
    }

    public final y d() {
        y f0Var;
        y yVar = this.f4649k;
        i iVar = this.f4650l;
        if (yVar != null) {
            return yVar;
        }
        if (iVar != null) {
            e0 e0Var = new e0(iVar);
            this.f4649k = e0Var;
            return e0Var;
        }
        long G = f2.b.G(this.f4659u);
        long j7 = this.f4646h;
        long j9 = this.f4647i;
        if (j9 != 9205357640488583168L) {
            G = j9;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (G >> 32)) + intBitsToFloat;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (G & 4294967295L)) + intBitsToFloat2;
        if (this.f4648j > 0.0f) {
            f0Var = new g0(h0.j.a(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            f0Var = new f0(new e3.c(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4));
        }
        this.f4649k = f0Var;
        return f0Var;
    }

    public final void e() {
        this.f4655q--;
        b();
    }

    public final void f(long j7, long j9, float f10) {
        if (e3.b.c(this.f4646h, j7) && e3.e.a(this.f4647i, j9) && this.f4648j == f10 && this.f4650l == null) {
            return;
        }
        this.f4649k = null;
        this.f4650l = null;
        this.f4645g = true;
        this.f4652n = false;
        this.f4646h = j7;
        this.f4647i = j9;
        this.f4648j = f10;
        a();
    }
}
