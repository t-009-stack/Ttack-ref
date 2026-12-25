package d2;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f2753a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2754b;

    /* renamed from: c, reason: collision with root package name */
    public final v3.u f2755c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2756d;
    public final x e;

    /* renamed from: f, reason: collision with root package name */
    public final b8.a f2757f;

    /* renamed from: g, reason: collision with root package name */
    public final y0.y f2758g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f2759h;

    /* renamed from: i, reason: collision with root package name */
    public int f2760i;

    /* renamed from: j, reason: collision with root package name */
    public int f2761j;

    /* renamed from: k, reason: collision with root package name */
    public int f2762k;

    public u0(long j7, long j9, v3.u uVar, boolean z3, x xVar, b8.a aVar) {
        this.f2753a = j7;
        this.f2754b = j9;
        this.f2755c = uVar;
        this.f2756d = z3;
        this.e = xVar;
        this.f2757f = aVar;
        int i10 = y0.n.f9593a;
        this.f2758g = new y0.y(6);
        this.f2759h = new ArrayList();
        this.f2760i = -1;
        this.f2761j = -1;
        this.f2762k = -1;
    }

    public final int a(int i10, j jVar, j jVar2) {
        if (i10 == -1) {
            int ordinal = f1.y(jVar, jVar2).ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                } else {
                    return this.f2762k;
                }
            } else {
                return this.f2762k - 1;
            }
        }
        return i10;
    }
}
