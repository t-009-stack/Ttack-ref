package x3;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 implements u4.c {
    public boolean P;
    public long Q = 9223372034707292159L;
    public long R = 0;
    public final /* synthetic */ n0 S;

    public k0(n0 n0Var) {
        this.S = n0Var;
    }

    public final void a(v3.m mVar, float f10) {
        n0 n0Var = this.S;
        m.n nVar = n0Var.f9364b0;
        if (nVar == null) {
            nVar = new m.n();
            n0Var.f9364b0 = nVar;
        }
        int j02 = d8.l.j0((v3.m[]) nVar.f6398b, mVar);
        if (j02 < 0) {
            int i10 = nVar.f6397a;
            v3.m[] mVarArr = (v3.m[]) nVar.f6398b;
            if (i10 == mVarArr.length) {
                int i11 = i10 * 2;
                Object[] copyOf = Arrays.copyOf(mVarArr, i11);
                s8.j.e("copyOf(...)", copyOf);
                nVar.f6398b = (v3.m[]) copyOf;
                float[] copyOf2 = Arrays.copyOf((float[]) nVar.f6399c, i11);
                s8.j.e("copyOf(...)", copyOf2);
                nVar.f6399c = copyOf2;
                byte[] copyOf3 = Arrays.copyOf((byte[]) nVar.f6400d, i11);
                s8.j.e("copyOf(...)", copyOf3);
                nVar.f6400d = copyOf3;
            }
            ((v3.m[]) nVar.f6398b)[i10] = mVar;
            ((byte[]) nVar.f6400d)[i10] = 3;
            ((float[]) nVar.f6399c)[i10] = f10;
            nVar.f6397a++;
            return;
        }
        float[] fArr = (float[]) nVar.f6399c;
        if (fArr[j02] == f10) {
            byte[] bArr = (byte[]) nVar.f6400d;
            if (bArr[j02] == 2) {
                bArr[j02] = 0;
                return;
            }
            return;
        }
        fArr[j02] = f10;
        ((byte[]) nVar.f6400d)[j02] = 1;
    }

    @Override // u4.c
    public final float b() {
        return this.S.b();
    }

    @Override // u4.c
    public final float j() {
        return this.S.j();
    }
}
