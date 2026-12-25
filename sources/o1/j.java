package o1;

import java.util.List;
import n1.n0;
import n1.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final y0.w f6993a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.w f6994b;

    /* renamed from: c, reason: collision with root package name */
    public int f6995c;

    /* renamed from: d, reason: collision with root package name */
    public int f6996d;

    public j(g gVar, o0 o0Var, w wVar) {
        y0.w wVar2 = y0.l.f9588a;
        this.f6993a = new y0.w();
        new y0.x();
        this.f6994b = new y0.w();
        this.f6995c = Integer.MAX_VALUE;
        this.f6996d = Integer.MIN_VALUE;
    }

    public final boolean a() {
        if (this.f6995c != Integer.MAX_VALUE && this.f6996d != Integer.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public final void b() {
        this.f6995c = Integer.MAX_VALUE;
        this.f6996d = Integer.MIN_VALUE;
        this.f6994b.c();
        y0.w wVar = this.f6993a;
        long[] jArr = wVar.f9584a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            int i14 = wVar.f9585b[i13];
                            List list = (List) wVar.f9586c[i13];
                            int size = list.size();
                            for (int i15 = 0; i15 < size; i15++) {
                                ((n0) list.get(i15)).cancel();
                            }
                            wVar.h(i13);
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }
}
