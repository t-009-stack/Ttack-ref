package e8;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends f implements Iterator, t8.a {
    public final /* synthetic */ int T;

    public d(g gVar, int i10) {
        this.T = i10;
        j.f("map", gVar);
        this.S = gVar;
        this.Q = -1;
        this.R = gVar.W;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.T) {
            case 0:
                b();
                int i10 = this.P;
                g gVar = (g) this.S;
                if (i10 < gVar.U) {
                    this.P = i10 + 1;
                    this.Q = i10;
                    e eVar = new e(gVar, i10);
                    c();
                    return eVar;
                }
                throw new NoSuchElementException();
            case BuildConfig.VERSION_CODE /* 1 */:
                b();
                int i11 = this.P;
                g gVar2 = (g) this.S;
                if (i11 < gVar2.U) {
                    this.P = i11 + 1;
                    this.Q = i11;
                    Object obj = gVar2.P[i11];
                    c();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                b();
                int i12 = this.P;
                g gVar3 = (g) this.S;
                if (i12 < gVar3.U) {
                    this.P = i12 + 1;
                    this.Q = i12;
                    Object[] objArr = gVar3.Q;
                    j.c(objArr);
                    Object obj2 = objArr[this.Q];
                    c();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }
}
