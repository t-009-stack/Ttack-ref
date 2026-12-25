package i2;

import h2.g3;
import h2.k8;
import h2.l8;
import h2.z6;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4573a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4574b = 4;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4575c = 2;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4576d = 24;
    public static final float e;

    /* renamed from: f, reason: collision with root package name */
    public static final float f4577f;

    static {
        float f10 = 16;
        f4573a = f10;
        e = f10;
        f4577f = f10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x03b9, code lost:
    
        if (r8 != false) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x031e, code lost:
    
        if (r8 != false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x02ef, code lost:
    
        if (r8 != false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0412 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x068d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0346  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final java.lang.CharSequence r45, final r8.e r46, final h2.z6 r47, final r8.f r48, final r8.e r49, final r8.e r50, final boolean r51, final boolean r52, final boolean r53, final h1.k r54, final j1.j1 r55, final h2.w6 r56, final s2.d r57, k2.r r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.d1.a(java.lang.CharSequence, r8.e, h2.z6, r8.f, r8.e, r8.e, boolean, boolean, boolean, h1.k, j1.j1, h2.w6, s2.d, k2.r, int, int):void");
    }

    public static final void b(long j7, i4.p0 p0Var, r8.e eVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        long j9;
        i4.p0 p0Var2;
        r8.e eVar2;
        k2.r rVar2;
        int i13;
        rVar.d0(396611577);
        if (rVar.f(j7)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar.g(p0Var)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if ((i10 & 384) == 0) {
            if (rVar.i(eVar)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i15 |= i13;
        }
        if ((i15 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i15 & 1, z3)) {
            rVar2 = rVar;
            h.c(j7, p0Var, eVar, rVar2, i15 & 1022);
            j9 = j7;
            p0Var2 = p0Var;
            eVar2 = eVar;
        } else {
            j9 = j7;
            p0Var2 = p0Var;
            eVar2 = eVar;
            rVar2 = rVar;
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new v0(j9, p0Var2, eVar2, i10, 1);
        }
    }

    public static final y2.d c(z6 z6Var) {
        if (z6Var instanceof z6) {
            return z6Var.f4486a;
        }
        throw new IllegalArgumentException("Unknown position: " + z6Var);
    }

    public static final float d(k2.r rVar) {
        long j7 = ((k8) rVar.k(l8.f4296a)).f4258l.f4788b.f4803c;
        long j9 = j2.b0.f5157l;
        if ((1095216660480L & j7) != 4294967296L) {
            j7 = j9;
        }
        return ((u4.c) rVar.k(y3.e1.f9699h)).J(j7) / 2;
    }

    public static final float e(k2.r rVar) {
        float f10 = ((u4.f) rVar.k(g3.f4148c)).P;
        if (Float.isNaN(f10)) {
            f10 = 0;
        }
        float f11 = (f10 - j2.v.f5415d) / 2;
        float f12 = 0;
        if (f11 < f12) {
            return f12;
        }
        return f11;
    }
}
