package y7;

import com.oxprobabillity.hardtack.jp;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 {

    /* renamed from: q, reason: collision with root package name */
    public static final long f10270q;

    /* renamed from: a, reason: collision with root package name */
    public final v1 f10271a;

    /* renamed from: b, reason: collision with root package name */
    public final d3 f10272b;

    /* renamed from: c, reason: collision with root package name */
    public final w1 f10273c;

    /* renamed from: d, reason: collision with root package name */
    public final u f10274d;
    public final u e;

    /* renamed from: f, reason: collision with root package name */
    public final jp f10275f;

    /* renamed from: g, reason: collision with root package name */
    public final double f10276g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f10277h;

    /* renamed from: i, reason: collision with root package name */
    public final m0 f10278i;

    /* renamed from: j, reason: collision with root package name */
    public final s3.b f10279j;

    /* renamed from: k, reason: collision with root package name */
    public long f10280k;

    /* renamed from: l, reason: collision with root package name */
    public int f10281l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10282m;

    /* renamed from: n, reason: collision with root package name */
    public double f10283n;

    /* renamed from: o, reason: collision with root package name */
    public double f10284o;

    /* renamed from: p, reason: collision with root package name */
    public float f10285p;

    static {
        long maxMemory = Runtime.getRuntime().maxMemory() / 4;
        if (maxMemory < 33554432) {
            maxMemory = 33554432;
        }
        f10270q = maxMemory;
    }

    public y1(v1 v1Var, d3 d3Var, w1 w1Var, u uVar, u uVar2, jp jpVar) {
        s8.j.f("profile", d3Var);
        s8.j.f("options", w1Var);
        s8.j.f("start", uVar);
        s8.j.f("end", uVar2);
        this.f10271a = v1Var;
        this.f10272b = d3Var;
        this.f10273c = w1Var;
        this.f10274d = uVar;
        this.e = uVar2;
        this.f10275f = jpVar;
        this.f10276g = uVar.b(uVar2);
        this.f10277h = new ArrayList();
        this.f10278i = new m0(256);
        this.f10279j = new s3.b(256);
    }

    public static long c(int i10, int i11) {
        return i11 | (i10 << 20);
    }

    public static final void d(x1 x1Var, d2.h hVar, y1 y1Var, z1 z1Var, int i10, int i11, float f10, byte b10) {
        float[] fArr = x1Var.f10261d;
        if (f10 >= fArr[i11]) {
            return;
        }
        fArr[i11] = f10;
        x1Var.e[i11] = -1;
        x1Var.f10262f[i11] = b10;
        hVar.h(y1Var.a(z1Var, i11) + f10, c(i10, i11));
    }

    public final float a(z1 z1Var, int i10) {
        int i11 = z1Var.f10289c[i10];
        float f10 = 4096;
        float f11 = ((i11 >> 16) / f10) + ((float) (z1Var.f10287a - this.f10283n));
        float f12 = ((i11 & 65535) / f10) + ((float) (z1Var.f10288b - this.f10284o));
        return ((float) Math.sqrt((f12 * f12) + (f11 * f11))) * this.f10285p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x017c, code lost:
    
        if (r1 > r13[r26]) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r29, int r30) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.y1.b(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.y1.e(int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a7, code lost:
    
        if ((r2 & 2048) != 0) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final y7.n2 f(y7.u r77, boolean r78) {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.y1.f(y7.u, boolean):y7.n2");
    }
}
