package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements y4.y {
    public final y2.e P;
    public final p Q;
    public long R = 0;

    public l(y2.e eVar, p pVar) {
        this.P = eVar;
        this.Q = pVar;
    }

    @Override // y4.y
    public final long t(u4.k kVar, long j7, u4.m mVar, long j9) {
        long a10 = this.Q.a();
        if ((9223372034707292159L & a10) == 9205357640488583168L) {
            a10 = this.R;
        }
        this.R = a10;
        return u4.j.c(u4.j.c(kVar.c(), f2.h.l0(a10)), this.P.a(j9, 0L, mVar));
    }
}
