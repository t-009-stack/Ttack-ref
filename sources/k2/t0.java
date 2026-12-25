package k2;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.maplibre.android.style.layers.Layer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5672a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5673b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5674c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5675d;

    public t0(org.maplibre.android.maps.j0 j0Var, String str, String str2, Boolean bool) {
        this.f5673b = j0Var;
        this.f5674c = str;
        this.f5675d = str2;
        this.f5672a = bool.booleanValue();
    }

    public static void a(x7.d[][][] dVarArr, int i10, x7.d dVar) {
        x7.d[] dVarArr2 = dVarArr[i10 + dVar.f9512d][dVar.f9511c];
        v7.d dVar2 = dVar.f9509a;
        int ordinal = dVar2.ordinal();
        char c10 = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c10 = 0;
                    } else {
                        throw new IllegalStateException("Illegal mode " + dVar2);
                    }
                } else {
                    c10 = 3;
                }
            } else {
                c10 = 1;
            }
        }
        x7.d dVar3 = dVarArr2[c10];
        if (dVar3 != null && dVar3.f9513f <= dVar.f9513f) {
            return;
        }
        dVarArr2[c10] = dVar;
    }

    public static boolean d(v7.d dVar, char c10) {
        int i10;
        int ordinal = dVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return x7.b.b(String.valueOf(c10));
                    }
                    return false;
                }
            } else {
                int[] iArr = x7.b.f9503a;
                if (c10 < '`') {
                    i10 = iArr[c10];
                } else {
                    i10 = -1;
                }
                if (i10 == -1) {
                    return false;
                }
            }
        } else if (c10 < '0' || c10 > '9') {
            return false;
        }
        return true;
    }

    public static v7.f g(int i10) {
        int h6 = s.y.h(i10);
        if (h6 != 0) {
            if (h6 != 1) {
                return v7.f.c(40);
            }
            return v7.f.c(26);
        }
        return v7.f.c(9);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(v7.f r13, x7.d[][][] r14, int r15, x7.d r16) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.t0.b(v7.f, x7.d[][][], int, x7.d):void");
    }

    public void c(Layer layer) {
        org.maplibre.android.maps.j0 j0Var = (org.maplibre.android.maps.j0) this.f5673b;
        String str = (String) this.f5674c;
        if (str != null) {
            j0Var.c(layer, str);
            return;
        }
        String str2 = (String) this.f5675d;
        if (str2 != null) {
            j0Var.d(layer, str2);
        } else {
            j0Var.b(layer);
        }
    }

    public int e(int i10, int i11, int i12) {
        boolean b10;
        e7.b bVar = (e7.b) this.f5673b;
        if (this.f5672a) {
            b10 = bVar.b(i11, i10);
        } else {
            b10 = bVar.b(i10, i11);
        }
        if (b10) {
            return (i12 << 1) | 1;
        }
        return i12 << 1;
    }

    public v2.h f(v7.f fVar) {
        int i10;
        String str = (String) this.f5673b;
        int length = str.length();
        e7.e eVar = (e7.e) this.f5674c;
        CharsetEncoder[] charsetEncoderArr = eVar.f3086a;
        CharsetEncoder[] charsetEncoderArr2 = eVar.f3086a;
        x7.d[][][] dVarArr = (x7.d[][][]) Array.newInstance((Class<?>) x7.d.class, length + 1, charsetEncoderArr.length, 4);
        b(fVar, dVarArr, 0, null);
        for (int i11 = 1; i11 <= length; i11++) {
            for (int i12 = 0; i12 < charsetEncoderArr2.length; i12++) {
                for (int i13 = 0; i13 < 4; i13++) {
                    x7.d dVar = dVarArr[i11][i12][i13];
                    if (dVar != null && i11 < length) {
                        b(fVar, dVarArr, i11, dVar);
                    }
                }
            }
        }
        int i14 = -1;
        int i15 = Integer.MAX_VALUE;
        int i16 = -1;
        for (int i17 = 0; i17 < charsetEncoderArr2.length; i17++) {
            for (int i18 = 0; i18 < 4; i18++) {
                x7.d dVar2 = dVarArr[length][i17][i18];
                if (dVar2 != null && (i10 = dVar2.f9513f) < i15) {
                    i14 = i17;
                    i16 = i18;
                    i15 = i10;
                }
            }
        }
        if (i14 >= 0) {
            return new v2.h(this, fVar, dVarArr[length][i14][i16]);
        }
        throw new a7.q(e2.a.t("Internal error: failed to encode \"", str, "\""), 0);
    }

    public v7.c h() {
        v7.c cVar = (v7.c) this.f5675d;
        if (cVar != null) {
            return cVar;
        }
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            i11 = e(i12, 8, i11);
        }
        int e = e(8, 7, e(8, 8, e(7, 8, i11)));
        for (int i13 = 5; i13 >= 0; i13--) {
            e = e(8, i13, e);
        }
        int i14 = ((e7.b) this.f5673b).Q;
        int i15 = i14 - 7;
        for (int i16 = i14 - 1; i16 >= i15; i16--) {
            i10 = e(8, i16, i10);
        }
        for (int i17 = i14 - 8; i17 < i14; i17++) {
            i10 = e(i17, 8, i10);
        }
        v7.c a10 = v7.c.a(e, i10);
        if (a10 == null) {
            a10 = v7.c.a(e ^ 21522, i10 ^ 21522);
        }
        this.f5675d = a10;
        if (a10 != null) {
            return a10;
        }
        throw a7.f.a();
    }

    public v7.f i() {
        v7.f fVar = (v7.f) this.f5674c;
        if (fVar != null) {
            return fVar;
        }
        int i10 = ((e7.b) this.f5673b).Q;
        int i11 = (i10 - 17) / 4;
        if (i11 <= 6) {
            return v7.f.c(i11);
        }
        int i12 = i10 - 11;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = i10 - 9; i16 >= i12; i16--) {
                i14 = e(i16, i15, i14);
            }
        }
        v7.f b10 = v7.f.b(i14);
        if (b10 != null && (b10.f9102a * 4) + 17 == i10) {
            this.f5674c = b10;
            return b10;
        }
        for (int i17 = 5; i17 >= 0; i17--) {
            for (int i18 = i10 - 9; i18 >= i12; i18--) {
                i13 = e(i17, i18, i13);
            }
        }
        v7.f b11 = v7.f.b(i13);
        if (b11 != null && (b11.f9102a * 4) + 17 == i10) {
            this.f5674c = b11;
            return b11;
        }
        throw a7.f.a();
    }

    public void j() {
        if (((v7.c) this.f5675d) != null) {
            int i10 = s.y.k(8)[((v7.c) this.f5675d).f9098b];
            e7.b bVar = (e7.b) this.f5673b;
            int i11 = bVar.Q;
            for (int i12 = 0; i12 < i11; i12++) {
                for (int i13 = 0; i13 < i11; i13++) {
                    if (e2.a.a(i10, i12, i13)) {
                        bVar.a(i13, i12);
                    }
                }
            }
        }
    }

    public t0() {
        this.f5673b = new Object();
        this.f5674c = new ArrayList();
        this.f5675d = new ArrayList();
        this.f5672a = true;
    }

    public t0(e7.b bVar) {
        int i10 = bVar.Q;
        if (i10 >= 21 && (i10 & 3) == 1) {
            this.f5673b = bVar;
            return;
        }
        throw a7.f.a();
    }

    public t0(String str, Charset charset, boolean z3, v7.b bVar) {
        this.f5673b = str;
        this.f5672a = z3;
        this.f5674c = new e7.e(str, charset);
        this.f5675d = bVar;
    }

    public t0(n1.z zVar, v3.m1 m1Var, n1.c1 c1Var) {
        this.f5673b = zVar;
        this.f5674c = m1Var;
        this.f5675d = c1Var;
        this.f5672a = true;
    }
}
