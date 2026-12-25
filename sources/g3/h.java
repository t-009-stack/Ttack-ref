package g3;

import y0.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final w f3844a;

    static {
        q qVar = d.e;
        int i10 = qVar.f3813c;
        g gVar = new g(qVar, qVar, 1);
        int i11 = qVar.f3813c;
        l lVar = d.f3836x;
        int i12 = (lVar.f3813c << 6) | i11;
        g gVar2 = new g(qVar, lVar, 0);
        int i13 = (i11 << 6) | lVar.f3813c;
        g gVar3 = new g(lVar, qVar, 0);
        w wVar = y0.l.f9588a;
        w wVar2 = new w();
        wVar2.i(i10 | (i10 << 6), gVar);
        wVar2.i(i12, gVar2);
        wVar2.i(i13, gVar3);
        f3844a = wVar2;
    }
}
