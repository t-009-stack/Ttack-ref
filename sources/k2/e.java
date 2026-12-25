package k2;

import android.view.Choreographer;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements h8.f {
    public final /* synthetic */ int P;
    public final Object Q;
    public final Object R;

    public e(Choreographer choreographer, y3.p0 p0Var) {
        this.P = 2;
        this.Q = choreographer;
        this.R = p0Var;
    }

    @Override // h8.h
    public final h8.f C(h8.g gVar) {
        switch (this.P) {
            case 0:
                return f2.f.m(this, gVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                return f2.f.m(this, gVar);
            default:
                return f2.f.m(this, gVar);
        }
    }

    @Override // h8.h
    public final h8.h G(h8.h hVar) {
        switch (this.P) {
            case 0:
                return f2.f.H(this, hVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                return f2.f.H(this, hVar);
            default:
                return f2.f.H(this, hVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
    
        if (r9 == r3) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [s2.b, java.lang.Object, k2.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(r8.c r8, h8.c r9) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.e.a(r8.c, h8.c):java.lang.Object");
    }

    @Override // h8.f
    public h8.g getKey() {
        return f.R;
    }

    @Override // h8.h
    public final h8.h l(h8.g gVar) {
        switch (this.P) {
            case 0:
                return f2.f.D(this, gVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                return f2.f.D(this, gVar);
            default:
                return f2.f.D(this, gVar);
        }
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        switch (this.P) {
            case 0:
                return eVar.e(obj, this);
            case BuildConfig.VERSION_CODE /* 1 */:
                return eVar.e(obj, this);
            default:
                return eVar.e(obj, this);
        }
    }

    public e(e eVar) {
        this.P = 1;
        this.Q = eVar;
        this.R = new t0();
    }

    public e(u1 u1Var) {
        this.P = 0;
        this.Q = u1Var;
        this.R = new cc.a(9);
    }
}
