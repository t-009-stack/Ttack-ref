package d1;

import android.text.Layout;
import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r implements r8.c {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Serializable S;
    public final /* synthetic */ Object T;

    public /* synthetic */ r(long j7, float[] fArr, s8.s sVar, s8.r rVar) {
        this.Q = j7;
        this.R = fArr;
        this.S = sVar;
        this.T = rVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // r8.c
    public final Object g(Object obj) {
        int f10;
        float[] fArr;
        long j7;
        boolean z3;
        boolean z10;
        float a10;
        float a11;
        switch (this.P) {
            case 0:
                e3.c cVar = (e3.c) this.R;
                a9.l lVar = (a9.l) this.S;
                long j9 = this.Q;
                f3.m mVar = (f3.m) this.T;
                x3.h0 h0Var = (x3.h0) obj;
                h0Var.a();
                float f11 = cVar.f3042a;
                float f12 = cVar.f3043b;
                h3.b bVar = h0Var.P;
                ((h3.c) bVar.Q.R).x(f11, f12);
                try {
                    h3.e.s(h0Var, (f3.f) lVar.Q, j9, 0L, 0.0f, mVar, 0, 890);
                    return c8.a0.f1343a;
                } finally {
                    ((h3.c) bVar.Q.R).x(-f11, -f12);
                }
            default:
                float[] fArr2 = (float[]) this.R;
                s8.s sVar = (s8.s) this.S;
                s8.r rVar = (s8.r) this.T;
                i4.r rVar2 = (i4.r) obj;
                int i10 = rVar2.f4792b;
                i4.a aVar = rVar2.f4791a;
                int i11 = rVar2.f4793c;
                long j10 = this.Q;
                if (i10 > i4.o0.f(j10)) {
                    f10 = rVar2.f4792b;
                } else {
                    f10 = i4.o0.f(j10);
                }
                if (i11 >= i4.o0.e(j10)) {
                    i11 = i4.o0.e(j10);
                }
                long b10 = i4.f0.b(rVar2.d(f10), rVar2.d(i11));
                int i12 = sVar.P;
                j4.j jVar = aVar.f4686d;
                int f13 = i4.o0.f(b10);
                int e = i4.o0.e(b10);
                Layout layout = jVar.f5473f;
                int length = layout.getText().length();
                if (f13 < 0) {
                    o4.a.a("startOffset must be > 0");
                }
                if (f13 >= length) {
                    o4.a.a("startOffset must be less than text length");
                }
                if (e <= f13) {
                    o4.a.a("endOffset must be greater than startOffset");
                }
                if (e > length) {
                    o4.a.a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i12 < (e - f13) * 4) {
                    o4.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(f13);
                int lineForOffset2 = layout.getLineForOffset(e - 1);
                e4.g gVar = new e4.g(jVar);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int f14 = jVar.f(lineForOffset);
                        int max = Math.max(f13, lineStart);
                        int min = Math.min(e, f14);
                        float g5 = jVar.g(lineForOffset);
                        float e10 = jVar.e(lineForOffset);
                        int i13 = i12;
                        fArr = fArr2;
                        j7 = b10;
                        boolean z11 = false;
                        if (layout.getParagraphDirection(lineForOffset) == 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i14 = i13;
                        while (max < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(max);
                            if (z3 && !isRtlCharAt) {
                                a10 = gVar.a(max, z11, z11, true);
                                z10 = z3;
                                a11 = gVar.a(max + 1, true, true, true);
                            } else {
                                if (z3 && isRtlCharAt) {
                                    z11 = false;
                                    float a12 = gVar.a(max, false, false, false);
                                    z10 = z3;
                                    a10 = gVar.a(max + 1, true, true, false);
                                    a11 = a12;
                                } else {
                                    z10 = z3;
                                    z11 = false;
                                    if (!z10 && isRtlCharAt) {
                                        a11 = gVar.a(max, false, false, true);
                                        a10 = gVar.a(max + 1, true, true, true);
                                    } else {
                                        a10 = gVar.a(max, false, false, false);
                                        a11 = gVar.a(max + 1, true, true, false);
                                    }
                                }
                                fArr[i14] = a10;
                                fArr[i14 + 1] = g5;
                                fArr[i14 + 2] = a11;
                                fArr[i14 + 3] = e10;
                                i14 += 4;
                                max++;
                                z3 = z10;
                            }
                            z11 = false;
                            fArr[i14] = a10;
                            fArr[i14 + 1] = g5;
                            fArr[i14 + 2] = a11;
                            fArr[i14 + 3] = e10;
                            i14 += 4;
                            max++;
                            z3 = z10;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i12 = i14;
                            fArr2 = fArr;
                            b10 = j7;
                        }
                    }
                } else {
                    fArr = fArr2;
                    j7 = b10;
                }
                int d10 = (i4.o0.d(j7) * 4) + sVar.P;
                for (int i15 = sVar.P; i15 < d10; i15 += 4) {
                    int i16 = i15 + 1;
                    float f15 = fArr[i16];
                    float f16 = rVar.P;
                    fArr[i16] = f15 + f16;
                    int i17 = i15 + 3;
                    fArr[i17] = fArr[i17] + f16;
                }
                sVar.P = d10;
                rVar.P = aVar.b() + rVar.P;
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ r(e3.c cVar, a9.l lVar, long j7, f3.m mVar) {
        this.R = cVar;
        this.S = lVar;
        this.Q = j7;
        this.T = mVar;
    }
}
