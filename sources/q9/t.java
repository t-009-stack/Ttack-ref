package q9;

import com.oxprobabillity.hardtack.xc;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {
    public static final long[] e = new long[0];

    /* renamed from: a, reason: collision with root package name */
    public final o9.e f7796a;

    /* renamed from: b, reason: collision with root package name */
    public final xc f7797b;

    /* renamed from: c, reason: collision with root package name */
    public long f7798c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f7799d;

    public t(o9.e eVar, xc xcVar) {
        s8.j.f("descriptor", eVar);
        this.f7796a = eVar;
        this.f7797b = xcVar;
        int d10 = eVar.d();
        if (d10 <= 64) {
            this.f7798c = d10 != 64 ? (-1) << d10 : 0L;
            this.f7799d = e;
            return;
        }
        this.f7798c = 0L;
        int i10 = (d10 - 1) >>> 6;
        long[] jArr = new long[i10];
        if ((d10 & 63) != 0) {
            jArr[i10 - 1] = (-1) << d10;
        }
        this.f7799d = jArr;
    }
}
