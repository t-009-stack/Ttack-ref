package a3;

import a1.p1;
import a8.c1;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import b2.s;
import d8.o;
import f4.r;
import f4.u;
import f4.v;
import f4.z;
import java.util.ArrayList;
import java.util.List;
import y0.h0;
import y0.k;
import y0.l;
import y0.w;
import y3.d2;
import y3.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements androidx.lifecycle.e, View.OnAttachStateChangeListener {
    public final t P;
    public final c1 Q;
    public s R;
    public final ArrayList S = new ArrayList();
    public final long T = 100;
    public b U = b.P;
    public boolean V = true;
    public final f9.c W = f9.j.a(1, 6, null);
    public final Handler X = new Handler(Looper.getMainLooper());
    public w Y;
    public long Z;

    /* renamed from: a0, reason: collision with root package name */
    public final w f114a0;

    /* renamed from: b0, reason: collision with root package name */
    public d2 f115b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f116c0;

    /* renamed from: d0, reason: collision with root package name */
    public final a f117d0;

    public h(t tVar, c1 c1Var) {
        this.P = tVar;
        this.Q = c1Var;
        w wVar = l.f9588a;
        s8.j.d("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", wVar);
        this.Y = wVar;
        this.f114a0 = new w();
        r a10 = tVar.getSemanticsOwner().a();
        s8.j.d("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", wVar);
        this.f115b0 = new d2(a10, wVar);
        this.f117d0 = new a(0, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
    
        if (d9.z.g(r7.T, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007d -> B:11:0x0047). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(j8.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof a3.e
            if (r0 == 0) goto L13
            r0 = r8
            a3.e r0 = (a3.e) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            a3.e r0 = new a3.e
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            f9.b r2 = r0.S
            za.b.H(r8)
            goto L47
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            f9.b r2 = r0.S
            za.b.H(r8)
            goto L52
        L3a:
            za.b.H(r8)
            f9.c r8 = r7.W
            r8.getClass()
            f9.b r2 = new f9.b
            r2.<init>(r8)
        L47:
            r0.S = r2
            r0.V = r4
            java.lang.Object r8 = r2.b(r0)
            if (r8 != r1) goto L52
            goto L7f
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            r2.c()
            boolean r8 = r7.d()
            if (r8 == 0) goto L66
            r7.e()
        L66:
            boolean r8 = r7.f116c0
            if (r8 != 0) goto L73
            r7.f116c0 = r4
            android.os.Handler r8 = r7.X
            a3.a r5 = r7.f117d0
            r8.post(r5)
        L73:
            r0.S = r2
            r0.V = r3
            long r5 = r7.T
            java.lang.Object r8 = d9.z.g(r5, r0)
            if (r8 != r1) goto L47
        L7f:
            return r1
        L80:
            c8.a0 r7 = c8.a0.f1343a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.h.a(j8.c):java.lang.Object");
    }

    public final void b(k kVar) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j7;
        char c10;
        long j9;
        int i10;
        int i11;
        r rVar;
        long[] jArr3;
        d2 d2Var;
        int i12;
        long[] jArr4;
        d2 d2Var2;
        i4.g gVar;
        i4.g gVar2;
        String str;
        long j10;
        String str2;
        int i13;
        i4.g gVar3;
        k kVar2 = kVar;
        int[] iArr3 = kVar2.f9585b;
        long[] jArr5 = kVar2.f9584a;
        int length = jArr5.length - 2;
        if (length >= 0) {
            int i14 = 0;
            while (true) {
                long j11 = jArr5[i14];
                char c11 = 7;
                long j12 = -9187201950435737472L;
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8;
                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j11 & 255) < 128) {
                            int i18 = iArr3[(i14 << 3) + i17];
                            c10 = c11;
                            d2 d2Var3 = (d2) this.f114a0.b(i18);
                            f4.s sVar = (f4.s) kVar2.b(i18);
                            if (sVar != null) {
                                rVar = sVar.f3670a;
                            } else {
                                rVar = null;
                            }
                            if (rVar != null) {
                                j9 = j12;
                                int i19 = rVar.f3669g;
                                h0 h0Var = rVar.f3667d.P;
                                String str3 = "Invalid content capture ID";
                                if (d2Var3 == null) {
                                    Object[] objArr = h0Var.f9571b;
                                    long[] jArr6 = h0Var.f9570a;
                                    int i20 = i15;
                                    int length2 = jArr6.length - 2;
                                    iArr2 = iArr3;
                                    jArr2 = jArr5;
                                    if (length2 >= 0) {
                                        int i21 = 0;
                                        while (true) {
                                            long j13 = jArr6[i21];
                                            j7 = j11;
                                            if ((((~j13) << c10) & j13 & j9) != j9) {
                                                int i22 = 8 - ((~(i21 - length2)) >>> 31);
                                                int i23 = 0;
                                                while (i23 < i22) {
                                                    if ((j13 & 255) < 128) {
                                                        j10 = j13;
                                                        z zVar = (z) objArr[(i21 << 3) + i23];
                                                        z zVar2 = v.B;
                                                        if (s8.j.b(zVar, zVar2)) {
                                                            Object g5 = h0Var.g(zVar2);
                                                            if (g5 == null) {
                                                                g5 = null;
                                                            }
                                                            List list = (List) g5;
                                                            if (list != null) {
                                                                gVar3 = (i4.g) o.j0(list);
                                                            } else {
                                                                gVar3 = null;
                                                            }
                                                            String valueOf = String.valueOf(gVar3);
                                                            s sVar2 = this.R;
                                                            if (sVar2 != null) {
                                                                str2 = str3;
                                                                i13 = i17;
                                                                AutofillId s10 = sVar2.s(i19);
                                                                if (s10 != null) {
                                                                    ((ContentCaptureSession) sVar2.R).notifyViewTextChanged(s10, valueOf);
                                                                    j13 = j10 >> i20;
                                                                    i23++;
                                                                    i17 = i13;
                                                                    str3 = str2;
                                                                } else {
                                                                    throw e2.a.c(str2);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        j10 = j13;
                                                    }
                                                    str2 = str3;
                                                    i13 = i17;
                                                    j13 = j10 >> i20;
                                                    i23++;
                                                    i17 = i13;
                                                    str3 = str2;
                                                }
                                                str = str3;
                                                i10 = i17;
                                                if (i22 != i20) {
                                                    break;
                                                }
                                            } else {
                                                str = str3;
                                                i10 = i17;
                                            }
                                            if (i21 == length2) {
                                                break;
                                            }
                                            i21++;
                                            j11 = j7;
                                            i17 = i10;
                                            str3 = str;
                                            i20 = 8;
                                        }
                                    } else {
                                        j7 = j11;
                                        i10 = i17;
                                    }
                                } else {
                                    iArr2 = iArr3;
                                    jArr2 = jArr5;
                                    j7 = j11;
                                    i10 = i17;
                                    Object[] objArr2 = h0Var.f9571b;
                                    long[] jArr7 = h0Var.f9570a;
                                    int length3 = jArr7.length - 2;
                                    if (length3 >= 0) {
                                        int i24 = 0;
                                        while (true) {
                                            long j14 = jArr7[i24];
                                            Object[] objArr3 = objArr2;
                                            long[] jArr8 = jArr7;
                                            if ((((~j14) << c10) & j14 & j9) != j9) {
                                                int i25 = 8 - ((~(i24 - length3)) >>> 31);
                                                int i26 = 0;
                                                while (i26 < i25) {
                                                    if ((j14 & 255) < 128) {
                                                        z zVar3 = (z) objArr3[(i24 << 3) + i26];
                                                        i12 = i26;
                                                        z zVar4 = v.B;
                                                        if (s8.j.b(zVar3, zVar4)) {
                                                            Object g10 = d2Var3.f9689a.P.g(zVar4);
                                                            if (g10 == null) {
                                                                g10 = null;
                                                            }
                                                            List list2 = (List) g10;
                                                            if (list2 != null) {
                                                                gVar = (i4.g) o.j0(list2);
                                                            } else {
                                                                gVar = null;
                                                            }
                                                            Object g11 = h0Var.g(zVar4);
                                                            if (g11 == null) {
                                                                g11 = null;
                                                            }
                                                            List list3 = (List) g11;
                                                            if (list3 != null) {
                                                                gVar2 = (i4.g) o.j0(list3);
                                                            } else {
                                                                gVar2 = null;
                                                            }
                                                            if (!s8.j.b(gVar, gVar2)) {
                                                                String valueOf2 = String.valueOf(gVar2);
                                                                s sVar3 = this.R;
                                                                if (sVar3 != null) {
                                                                    jArr4 = jArr8;
                                                                    d2Var2 = d2Var3;
                                                                    AutofillId s11 = sVar3.s(i19);
                                                                    if (s11 != null) {
                                                                        ((ContentCaptureSession) sVar3.R).notifyViewTextChanged(s11, valueOf2);
                                                                        j14 >>= 8;
                                                                        i26 = i12 + 1;
                                                                        d2Var3 = d2Var2;
                                                                        jArr8 = jArr4;
                                                                    } else {
                                                                        throw e2.a.c("Invalid content capture ID");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        i12 = i26;
                                                    }
                                                    jArr4 = jArr8;
                                                    d2Var2 = d2Var3;
                                                    j14 >>= 8;
                                                    i26 = i12 + 1;
                                                    d2Var3 = d2Var2;
                                                    jArr8 = jArr4;
                                                }
                                                jArr3 = jArr8;
                                                d2Var = d2Var3;
                                                if (i25 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr3 = jArr8;
                                                d2Var = d2Var3;
                                            }
                                            if (i24 == length3) {
                                                break;
                                            }
                                            i24++;
                                            objArr2 = objArr3;
                                            d2Var3 = d2Var;
                                            jArr7 = jArr3;
                                        }
                                    }
                                }
                                i11 = 8;
                            } else {
                                throw e2.a.c("no value for specified key");
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr5;
                            j7 = j11;
                            c10 = c11;
                            j9 = j12;
                            i10 = i17;
                            i11 = i15;
                        }
                        j11 = j7 >> i11;
                        i17 = i10 + 1;
                        kVar2 = kVar;
                        i15 = i11;
                        c11 = c10;
                        j12 = j9;
                        iArr3 = iArr2;
                        jArr5 = jArr2;
                    }
                    iArr = iArr3;
                    jArr = jArr5;
                    if (i16 != i15) {
                        return;
                    }
                } else {
                    iArr = iArr3;
                    jArr = jArr5;
                }
                if (i14 != length) {
                    i14++;
                    kVar2 = kVar;
                    iArr3 = iArr;
                    jArr5 = jArr;
                } else {
                    return;
                }
            }
        }
    }

    public final k c() {
        if (this.V) {
            this.V = false;
            this.Y = u.b(this.P.getSemanticsOwner(), f.Q);
            this.Z = System.currentTimeMillis();
        }
        return this.Y;
    }

    public final boolean d() {
        if (this.R != null) {
            return true;
        }
        return false;
    }

    public final void e() {
        s sVar = this.R;
        if (sVar != null) {
            ContentCaptureSession contentCaptureSession = (ContentCaptureSession) sVar.R;
            ArrayList arrayList = this.S;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    i iVar = (i) arrayList.get(i10);
                    int ordinal = iVar.f120c.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            AutofillId s10 = sVar.s(iVar.f118a);
                            if (s10 != null) {
                                contentCaptureSession.notifyViewDisappeared(s10);
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        p1 p1Var = iVar.f121d;
                        if (p1Var != null) {
                            contentCaptureSession.notifyViewAppeared((ViewStructure) p1Var.Q);
                        }
                    }
                }
                contentCaptureSession.notifyViewsDisappeared(((View) sVar.Q).getAutofillId(), new long[]{Long.MIN_VALUE});
                arrayList.clear();
            }
        }
    }

    public final void f(r rVar, d2 d2Var) {
        g gVar = new g(0, d2Var, this);
        rVar.getClass();
        List j7 = r.j(4, rVar);
        int size = j7.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = j7.get(i11);
            if (c().a(((r) obj).f3669g)) {
                gVar.e(Integer.valueOf(i10), obj);
                i10++;
            }
        }
        List j9 = r.j(4, rVar);
        int size2 = j9.size();
        for (int i12 = 0; i12 < size2; i12++) {
            r rVar2 = (r) j9.get(i12);
            k c10 = c();
            int i13 = rVar2.f3669g;
            if (c10.a(i13)) {
                w wVar = this.f114a0;
                if (wVar.a(i13)) {
                    Object b10 = wVar.b(i13);
                    if (b10 != null) {
                        f(rVar2, (d2) b10);
                    } else {
                        throw e2.a.c("node not present in pruned tree before this change");
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r19, f4.r r20) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.h.h(int, f4.r):void");
    }

    public final void i(r rVar) {
        if (d()) {
            this.S.add(new i(rVar.f3669g, this.Z, j.Q, null));
            List j7 = r.j(4, rVar);
            int size = j7.size();
            for (int i10 = 0; i10 < size; i10++) {
                i((r) j7.get(i10));
            }
        }
    }

    public final void j() {
        w wVar = this.f114a0;
        wVar.c();
        k c10 = c();
        int[] iArr = c10.f9585b;
        Object[] objArr = c10.f9586c;
        long[] jArr = c10.f9584a;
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
                            wVar.i(iArr[i13], new d2(((f4.s) objArr[i13]).f3670a, c()));
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f115b0 = new d2(this.P.getSemanticsOwner().a(), c());
    }

    @Override // androidx.lifecycle.e
    public final void onStart(androidx.lifecycle.t tVar) {
        this.R = (s) this.Q.a();
        h(-1, this.P.getSemanticsOwner().a());
        e();
    }

    @Override // androidx.lifecycle.e
    public final void onStop(androidx.lifecycle.t tVar) {
        i(this.P.getSemanticsOwner().a());
        e();
        this.R = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.X.removeCallbacks(this.f117d0);
        this.R = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
