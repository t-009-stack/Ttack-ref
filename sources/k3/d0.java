package k3;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.kp;
import k2.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 extends b0 {

    /* renamed from: b, reason: collision with root package name */
    public final b f5772b;

    /* renamed from: c, reason: collision with root package name */
    public String f5773c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5774d;
    public final kp e;

    /* renamed from: f, reason: collision with root package name */
    public s8.k f5775f;

    /* renamed from: g, reason: collision with root package name */
    public final j1 f5776g;

    /* renamed from: h, reason: collision with root package name */
    public f3.m f5777h;

    /* renamed from: i, reason: collision with root package name */
    public final j1 f5778i;

    /* renamed from: j, reason: collision with root package name */
    public long f5779j;

    /* renamed from: k, reason: collision with root package name */
    public float f5780k;

    /* renamed from: l, reason: collision with root package name */
    public float f5781l;

    /* renamed from: m, reason: collision with root package name */
    public final c0 f5782m;

    public d0(b bVar) {
        this.f5772b = bVar;
        bVar.f5741i = new c0(this, 0);
        this.f5773c = BuildConfig.FLAVOR;
        this.f5774d = true;
        this.e = new kp();
        this.f5775f = f.S;
        this.f5776g = k2.s.x(null);
        this.f5778i = k2.s.x(new e3.e(0L));
        this.f5779j = 9205357640488583168L;
        this.f5780k = 1.0f;
        this.f5781l = 1.0f;
        this.f5782m = new c0(this, 1);
    }

    @Override // k3.b0
    public final void a(h3.e eVar) {
        e(eVar, 1.0f, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r3 != r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (r9.f1886b == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(h3.e r31, float r32, f3.m r33) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.d0.e(h3.e, float, f3.m):void");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Params: \tname: ");
        sb2.append(this.f5773c);
        sb2.append("\n\tviewportWidth: ");
        j1 j1Var = this.f5778i;
        sb2.append(Float.intBitsToFloat((int) (((e3.e) j1Var.getValue()).f3053a >> 32)));
        sb2.append("\n\tviewportHeight: ");
        sb2.append(Float.intBitsToFloat((int) (((e3.e) j1Var.getValue()).f3053a & 4294967295L)));
        sb2.append("\n");
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }
}
