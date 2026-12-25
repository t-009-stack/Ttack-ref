package a8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import b1.e2;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.cp;
import com.oxprobabillity.hardtack.zl;
import f0.k1;
import f0.r1;
import f0.s1;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import k2.u1;
import k2.u2;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 implements s1, z4.j, i0.c {
    public final /* synthetic */ int P;
    public Object Q;
    public Object R;
    public Object S;

    public u0(int i10, byte b10) {
        this.P = i10;
        int i11 = 26;
        switch (i10) {
            case Logger.INFO /* 4 */:
                this.S = StandardCharsets.ISO_8859_1;
                this.R = new StringBuilder();
                return;
            case 5:
                this.R = new androidx.lifecycle.z();
                this.Q = new HashMap();
                return;
            case 8:
                this.R = new y0.s(96);
                return;
            case 14:
                this.R = new y0.s(16);
                long[] jArr = y0.o0.f9596a;
                this.Q = new y0.h0();
                this.S = new e0.g(i11);
                return;
            case 16:
                long[] jArr2 = y0.o0.f9596a;
                this.R = new y0.h0();
                return;
            case 19:
                this.S = new e0.g(i11);
                return;
            case 22:
                this.R = new WeakHashMap();
                this.Q = new WeakHashMap();
                this.S = new WeakHashMap();
                return;
            case 24:
                this.R = new AtomicReference(s2.i.f8474b);
                this.Q = new Object();
                return;
            case 29:
                this.R = new int[10];
                this.Q = new int[10];
                this.S = new int[10];
                return;
            default:
                return;
        }
    }

    public static u0 D(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        return new u0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, 0));
    }

    public static void F(u0 u0Var, m4.n nVar, m4.b bVar, Object obj) {
        u0Var.getClass();
        bVar.getClass();
        m4.i iVar = new m4.i(nVar);
        synchronized (((e0.g) u0Var.S)) {
            try {
                if (obj == null) {
                    ((y0.h0) u0Var.Q).m(iVar, new m4.h(null));
                } else {
                    ((y0.s) u0Var.R).b(iVar, new m4.h(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void P(List list, Size size, boolean z3) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z3) {
            list.addAll(arrayList);
        }
    }

    public static void Q(List list, Size size, boolean z3) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = (Size) list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z3) {
            list.addAll(arrayList);
        }
    }

    public static int l(int i10, int i11, e7.a aVar) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (aVar.d(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    public static ArrayList t(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(g0.b.f3745a);
        arrayList2.add(g0.b.f3747c);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Size size2 = (Size) obj;
            Rational rational = new Rational(size2.getWidth(), size2.getHeight());
            if (!arrayList2.contains(rational)) {
                int size3 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size3) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        if (g0.b.a((Rational) obj2, size2)) {
                            break;
                        }
                    } else {
                        arrayList2.add(rational);
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static Rational y(int i10, boolean z3) {
        if (i10 == -1) {
            return null;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                f2.c.u("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
                return null;
            }
            if (z3) {
                return g0.b.f3747c;
            }
            return g0.b.f3748d;
        }
        if (z3) {
            return g0.b.f3745a;
        }
        return g0.b.f3746b;
    }

    public static HashMap z(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList t3 = t(arrayList);
        int size = t3.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = t3.get(i11);
            i11++;
            hashMap.put((Rational) obj, new ArrayList());
        }
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            Size size3 = (Size) obj2;
            for (Rational rational : hashMap.keySet()) {
                if (g0.b.a(rational, size3)) {
                    ((List) hashMap.get(rational)).add(size3);
                }
            }
        }
        return hashMap;
    }

    public boolean A(CharSequence charSequence, int i10, int i11, u5.s sVar) {
        int i12;
        if ((sVar.f8722c & 3) == 0) {
            u5.f fVar = (u5.f) this.S;
            v5.a b10 = sVar.b();
            int a10 = b10.a(8);
            if (a10 != 0) {
                ((ByteBuffer) b10.S).getShort(a10 + b10.P);
            }
            u5.c cVar = (u5.c) fVar;
            cVar.getClass();
            ThreadLocal threadLocal = u5.c.f8686b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i10 < i11) {
                sb2.append(charSequence.charAt(i10));
                i10++;
            }
            TextPaint textPaint = cVar.f8687a;
            String sb3 = sb2.toString();
            int i13 = e5.c.f3071a;
            boolean hasGlyph = textPaint.hasGlyph(sb3);
            int i14 = sVar.f8722c & 4;
            if (hasGlyph) {
                i12 = i14 | 2;
            } else {
                i12 = i14 | 1;
            }
            sVar.f8722c = i12;
        }
        if ((sVar.f8722c & 3) != 2) {
            return false;
        }
        return true;
    }

    public boolean B(int i10) {
        int i11;
        int i12 = i10 + 1;
        e7.a aVar = (e7.a) this.R;
        if (i12 > aVar.Q) {
            return false;
        }
        for (int i13 = 0; i13 < 5 && (i11 = i13 + i10) < aVar.Q; i13++) {
            if (i13 == 2) {
                if (!aVar.d(i10 + 2)) {
                    return false;
                }
            } else if (aVar.d(i11)) {
                return false;
            }
        }
        return true;
    }

    public boolean C() {
        if (((u2) this.R).getValue() == this.S) {
            u0 u0Var = (u0) this.Q;
            if (u0Var == null || !u0Var.C()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public Object E(CharSequence charSequence, int i10, int i11, int i12, boolean z3, u5.m mVar) {
        int i13;
        u5.r rVar;
        char c10;
        u5.o oVar = new u5.o((u5.r) ((e2) this.Q).R);
        int codePointAt = Character.codePointAt(charSequence, i10);
        int i14 = 0;
        boolean z10 = true;
        int i15 = i10;
        loop0: while (true) {
            i13 = i15;
            while (i15 < i11 && i14 < i12 && z10) {
                SparseArray sparseArray = oVar.f8703c.f8717a;
                if (sparseArray == null) {
                    rVar = null;
                } else {
                    rVar = (u5.r) sparseArray.get(codePointAt);
                }
                if (oVar.f8701a != 2) {
                    if (rVar == null) {
                        oVar.a();
                        c10 = 1;
                    } else {
                        oVar.f8701a = 2;
                        oVar.f8703c = rVar;
                        oVar.f8705f = 1;
                        c10 = 2;
                    }
                } else {
                    if (rVar != null) {
                        oVar.f8703c = rVar;
                        oVar.f8705f++;
                    } else {
                        if (codePointAt == 65038) {
                            oVar.a();
                        } else if (codePointAt != 65039) {
                            u5.r rVar2 = oVar.f8703c;
                            if (rVar2.f8718b != null) {
                                if (oVar.f8705f == 1) {
                                    if (oVar.b()) {
                                        oVar.f8704d = oVar.f8703c;
                                        oVar.a();
                                    } else {
                                        oVar.a();
                                    }
                                } else {
                                    oVar.f8704d = rVar2;
                                    oVar.a();
                                }
                                c10 = 3;
                            } else {
                                oVar.a();
                            }
                        }
                        c10 = 1;
                    }
                    c10 = 2;
                }
                oVar.e = codePointAt;
                if (c10 != 1) {
                    if (c10 != 2) {
                        if (c10 == 3) {
                            if (z3 || !A(charSequence, i13, i15, oVar.f8704d.f8718b)) {
                                z10 = mVar.j(charSequence, i13, i15, oVar.f8704d.f8718b);
                                i14++;
                            }
                        }
                    } else {
                        int charCount = Character.charCount(codePointAt) + i15;
                        if (charCount < i11) {
                            codePointAt = Character.codePointAt(charSequence, charCount);
                        }
                        i15 = charCount;
                    }
                } else {
                    i15 = Character.charCount(Character.codePointAt(charSequence, i13)) + i13;
                    if (i15 < i11) {
                        codePointAt = Character.codePointAt(charSequence, i15);
                    }
                }
            }
        }
        if (oVar.f8701a == 2 && oVar.f8703c.f8718b != null && ((oVar.f8705f > 1 || oVar.b()) && i14 < i12 && z10 && (z3 || !A(charSequence, i13, i15, oVar.f8703c.f8718b)))) {
            mVar.j(charSequence, i13, i15, oVar.f8703c.f8718b);
        }
        return mVar.d();
    }

    public boolean G(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            i10 += i12;
            i11 += 4 - ((i12 + 4) & 7);
        }
        if (i11 < 0) {
            i11 += i13;
            i10 += 4 - ((i13 + 4) & 7);
        }
        if (i10 >= i12) {
            i10 -= i12;
        }
        ((e7.b) this.Q).h(i11, i10);
        return ((e7.b) this.R).b(i11, i10);
    }

    public int H(int i10, int i11, int i12, int i13) {
        int i14 = i10 - 2;
        int i15 = i11 - 2;
        int i16 = (G(i14, i15, i12, i13) ? 1 : 0) << 1;
        int i17 = i11 - 1;
        if (G(i14, i17, i12, i13)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        int i19 = i10 - 1;
        if (G(i19, i15, i12, i13)) {
            i18 |= 1;
        }
        int i20 = i18 << 1;
        if (G(i19, i17, i12, i13)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (G(i19, i11, i12, i13)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (G(i10, i15, i12, i13)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (G(i10, i17, i12, i13)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        if (G(i10, i11, i12, i13)) {
            return i24 | 1;
        }
        return i24;
    }

    public void I() {
        ((TypedArray) this.Q).recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object J(m4.n r6, m4.b r7, i2.k r8, j8.c r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof m4.j
            if (r0 == 0) goto L13
            r0 = r9
            m4.j r0 = (m4.j) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            m4.j r0 = new m4.j
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            m4.i r6 = r0.S
            za.b.H(r9)
            goto L6f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            za.b.H(r9)
            m4.i r9 = new m4.i
            r7.getClass()
            r9.<init>(r6)
            java.lang.Object r6 = r5.S
            e0.g r6 = (e0.g) r6
            monitor-enter(r6)
            java.lang.Object r7 = r5.R     // Catch: java.lang.Throwable -> L58
            y0.s r7 = (y0.s) r7     // Catch: java.lang.Throwable -> L58
            java.lang.Object r7 = r7.a(r9)     // Catch: java.lang.Throwable -> L58
            m4.h r7 = (m4.h) r7     // Catch: java.lang.Throwable -> L58
            if (r7 != 0) goto L5a
            java.lang.Object r7 = r5.Q     // Catch: java.lang.Throwable -> L58
            y0.h0 r7 = (y0.h0) r7     // Catch: java.lang.Throwable -> L58
            java.lang.Object r7 = r7.g(r9)     // Catch: java.lang.Throwable -> L58
            m4.h r7 = (m4.h) r7     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r5 = move-exception
            goto L96
        L5a:
            if (r7 == 0) goto L60
            java.lang.Object r5 = r7.f6578a     // Catch: java.lang.Throwable -> L58
            monitor-exit(r6)
            return r5
        L60:
            monitor-exit(r6)
            r0.S = r9
            r0.V = r3
            java.lang.Object r6 = r8.g(r0)
            if (r6 != r1) goto L6c
            return r1
        L6c:
            r4 = r9
            r9 = r6
            r6 = r4
        L6f:
            java.lang.Object r7 = r5.S
            e0.g r7 = (e0.g) r7
            monitor-enter(r7)
            if (r9 != 0) goto L86
            java.lang.Object r5 = r5.Q     // Catch: java.lang.Throwable -> L84
            y0.h0 r5 = (y0.h0) r5     // Catch: java.lang.Throwable -> L84
            m4.h r8 = new m4.h     // Catch: java.lang.Throwable -> L84
            r0 = 0
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L84
            r5.m(r6, r8)     // Catch: java.lang.Throwable -> L84
            goto L92
        L84:
            r5 = move-exception
            goto L94
        L86:
            java.lang.Object r5 = r5.R     // Catch: java.lang.Throwable -> L84
            y0.s r5 = (y0.s) r5     // Catch: java.lang.Throwable -> L84
            m4.h r8 = new m4.h     // Catch: java.lang.Throwable -> L84
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L84
            r5.b(r6, r8)     // Catch: java.lang.Throwable -> L84
        L92:
            monitor-exit(r7)
            return r9
        L94:
            monitor-exit(r7)
            throw r5
        L96:
            monitor-exit(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.u0.J(m4.n, m4.b, i2.k, j8.c):java.lang.Object");
    }

    public void K(Object obj) {
        long b10 = s2.i.b();
        if (b10 == s2.l.f8488a) {
            this.S = obj;
            return;
        }
        synchronized (this.Q) {
            s2.k kVar = (s2.k) ((AtomicReference) this.R).get();
            int a10 = kVar.a(b10);
            if (a10 < 0) {
                ((AtomicReference) this.R).set(kVar.b(b10, obj));
            } else {
                kVar.f8487c[a10] = obj;
            }
        }
    }

    public void L(f3.r rVar) {
        ((h3.b) this.S).P.f4491c = rVar;
    }

    public void M(u4.c cVar) {
        ((h3.b) this.S).P.f4489a = cVar;
    }

    public void N(u4.m mVar) {
        ((h3.b) this.S).P.f4490b = mVar;
    }

    public void O(long j7) {
        ((h3.b) this.S).P.f4492d = j7;
    }

    public cp R(cp cpVar) {
        s8.j.f("v", cpVar);
        return new cp(((cp) this.R).b(cpVar), ((cp) this.Q).b(cpVar), ((cp) this.S).b(cpVar));
    }

    public u0 S() {
        cp cpVar = (cp) this.R;
        double d10 = cpVar.f1546a;
        cp cpVar2 = (cp) this.Q;
        double d11 = cpVar2.f1546a;
        cp cpVar3 = (cp) this.S;
        return new u0(new cp(d10, d11, cpVar3.f1546a), new cp(cpVar.f1547b, cpVar2.f1547b, cpVar3.f1547b), new cp(cpVar.f1548c, cpVar2.f1548c, cpVar3.f1548c), 2);
    }

    @Override // f0.s1
    public void a(r1 r1Var) {
        synchronized (((HashMap) this.Q)) {
            ((HashMap) this.Q).remove(r1Var);
            if (((HashMap) this.Q).isEmpty()) {
                f2.g.N().execute(new k1(this, 0));
            }
        }
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        androidx.lifecycle.x xVar = new androidx.lifecycle.x(1, this);
        h0.a w10 = f2.g.w();
        z4.m mVar = iVar.f10612c;
        if (mVar != null) {
            mVar.a(xVar, w10);
        }
        ((h0.d) this.S).P.set(iVar);
        return "HandlerScheduledFuture-" + ((Callable) this.Q).toString();
    }

    @Override // f0.s1
    public void c(Executor executor, r1 r1Var) {
        synchronized (((HashMap) this.Q)) {
            boolean isEmpty = ((HashMap) this.Q).isEmpty();
            ((HashMap) this.Q).put(r1Var, executor);
            if (isEmpty) {
                f2.g.N().execute(new k1(this, 1));
            } else {
                executor.execute(new a3.d(9, this, (u0.c) r1Var));
            }
        }
    }

    public void d(char c10) {
        ((StringBuilder) this.R).append((char) (c10 & 255));
    }

    public void e(int i10) {
        j();
        e7.c a10 = e7.c.a(i10);
        if (a10 != null) {
            this.S = Charset.forName(a10.name());
            return;
        }
        throw a7.f.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(n0.k kVar, Map.Entry entry) {
        f0.c0 c0Var;
        n0.k kVar2 = (n0.k) entry.getValue();
        f2.c.q("SurfaceProcessorNode", "     -> outputEdge = " + kVar2);
        Size size = kVar.f6698g.f3225a;
        Rect rect = ((p0.b) entry.getKey()).f7513d;
        z.g gVar = null;
        if (kVar.f6695c) {
            c0Var = (f0.c0) this.Q;
        } else {
            c0Var = null;
        }
        z.g gVar2 = new z.g(size, rect, c0Var, ((p0.b) entry.getKey()).f7514f, ((p0.b) entry.getKey()).f7515g);
        int i10 = ((p0.b) entry.getKey()).f7512c;
        kVar2.getClass();
        f2.a.e();
        kVar2.a();
        f2.c.m("Consumer can only be linked once.", !kVar2.f6701j);
        kVar2.f6701j = true;
        n0.j jVar = kVar2.f6703l;
        i0.b g5 = i0.i.g(jVar.c(), new n0.h(kVar2, jVar, i10, gVar2, gVar), f2.g.N());
        g5.a(new i0.h(0 == true ? 1 : 0, g5, new l0.a(5, this, kVar2, false)), f2.g.N());
    }

    public String g(StringBuilder sb2, int i10) {
        String str;
        String str2 = null;
        while (true) {
            p7.i h6 = h(i10, str2);
            String a10 = p7.m.a(h6.f7594b);
            if (a10 != null) {
                sb2.append(a10);
            }
            if (h6.f7596d) {
                str = String.valueOf(h6.f7595c);
            } else {
                str = null;
            }
            int i11 = h6.f7599a;
            if (i10 == i11) {
                return sb2.toString();
            }
            i10 = i11;
            str2 = str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0211, code lost:
    
        if (r6 <= r2.Q) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0214, code lost:
    
        if (r5 >= r6) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x021a, code lost:
    
        if (r2.d(r5) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0236, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0239, code lost:
    
        r3.f2920b += 3;
        r3.f2921c = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0244, code lost:
    
        r6 = new e0.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0222, code lost:
    
        if (B(r3.f2920b) == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0224, code lost:
    
        r5 = r3.f2920b;
        r6 = r5 + 5;
        r7 = r2.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x022a, code lost:
    
        if (r6 >= r7) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x022c, code lost:
    
        r3.f2920b = r5 + 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0233, code lost:
    
        r3.f2921c = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0231, code lost:
    
        r3.f2920b = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p7.i h(int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.u0.h(int, java.lang.String):p7.i");
    }

    public Object i() {
        Object removeLast;
        synchronized (this.Q) {
            removeLast = ((ArrayDeque) this.R).removeLast();
        }
        return removeLast;
    }

    public void j() {
        Charset charset = (Charset) this.S;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (((StringBuilder) this.R).length() > 0) {
                StringBuilder sb2 = (StringBuilder) this.Q;
                if (sb2 == null) {
                    this.Q = (StringBuilder) this.R;
                    this.R = new StringBuilder();
                    return;
                } else {
                    sb2.append((CharSequence) this.R);
                    this.R = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (((StringBuilder) this.R).length() > 0) {
            byte[] bytes = ((StringBuilder) this.R).toString().getBytes(charset2);
            this.R = new StringBuilder();
            StringBuilder sb3 = (StringBuilder) this.Q;
            if (sb3 == null) {
                this.Q = new StringBuilder(new String(bytes, (Charset) this.S));
            } else {
                sb3.append(new String(bytes, (Charset) this.S));
            }
        }
    }

    public void k(z.x0 x0Var) {
        f0.t tVar;
        z.s0 k10 = x0Var.k();
        Object obj = null;
        if (k10 instanceof j0.c) {
            tVar = ((j0.c) k10).f4906a;
        } else {
            tVar = null;
        }
        if (tVar == null || ((tVar.m() != f0.r.U && tVar.m() != f0.r.S) || tVar.g() != f0.q.T || tVar.i() != f0.s.S)) {
            ((b1.z) this.S).getClass();
            x0Var.close();
            return;
        }
        synchronized (this.Q) {
            try {
                if (((ArrayDeque) this.R).size() >= 3) {
                    obj = i();
                }
                ((ArrayDeque) this.R).addFirst(x0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((b1.z) this.S) != null && obj != null) {
            ((z.x0) obj).close();
        }
    }

    public Object m() {
        long b10 = s2.i.b();
        if (b10 == s2.l.f8488a) {
            return this.S;
        }
        s2.k kVar = (s2.k) ((AtomicReference) this.R).get();
        int a10 = kVar.a(b10);
        if (a10 >= 0) {
            return kVar.f8487c[a10];
        }
        return null;
    }

    public f3.r n() {
        return ((h3.b) this.S).P.f4491c;
    }

    public ColorStateList o(int i10) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.Q;
        if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
            Context context = (Context) this.R;
            Object obj = j.a.f4892a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i10);
    }

    public p4.b p() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((e0.g) this.S)) {
            try {
                p4.b bVar = (p4.b) this.Q;
                if (bVar != null && localeList == ((LocaleList) this.R)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(new p4.a(localeList.get(i10)));
                }
                p4.b bVar2 = new p4.b(arrayList);
                this.R = localeList;
                this.Q = bVar2;
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Drawable q(int i10) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.Q;
        if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
            return j.a.a((Context) this.R, resourceId);
        }
        return typedArray.getDrawable(i10);
    }

    public Typeface r(int i10, int i11, m.s sVar) {
        int resourceId = ((TypedArray) this.Q).getResourceId(i10, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.S) == null) {
                this.S = new TypedValue();
            }
            Context context = (Context) this.R;
            TypedValue typedValue = (TypedValue) this.S;
            Object obj = d5.i.f2881a;
            if (context.isRestricted()) {
                return null;
            }
            return d5.i.a(context, resourceId, typedValue, i11, sVar, true);
        }
        return null;
    }

    public Size[] s(int i10) {
        ArrayList arrayList;
        List list;
        Size[] sizeArr;
        HashMap hashMap = (HashMap) this.S;
        Size[] sizeArr2 = null;
        if (hashMap.containsKey(Integer.valueOf(i10))) {
            if (((Size[]) hashMap.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) hashMap.get(Integer.valueOf(i10))).clone();
        }
        try {
            sizeArr2 = ((StreamConfigurationMap) ((s.r0) this.R).Q).getOutputSizes(i10);
        } catch (Throwable th) {
            f2.c.U("StreamConfigurationMapCompat", "Failed to get output sizes for " + i10, th);
        }
        if (sizeArr2 != null && sizeArr2.length != 0) {
            l0.a aVar = (l0.a) this.Q;
            aVar.getClass();
            ArrayList arrayList2 = new ArrayList(Arrays.asList(sizeArr2));
            if (((ExtraSupportedOutputSizeQuirk) aVar.Q) != null) {
                if (i10 == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                    sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                } else {
                    sizeArr = new Size[0];
                }
                if (sizeArr.length > 0) {
                    arrayList2.addAll(Arrays.asList(sizeArr));
                }
            }
            i9.t tVar = (i9.t) aVar.R;
            tVar.getClass();
            if (((ExcludedSupportedSizesQuirk) v.a.f8981a.j(ExcludedSupportedSizesQuirk.class)) == null) {
                list = new ArrayList();
            } else {
                String str = tVar.Q;
                String str2 = Build.BRAND;
                if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && i10 == 256) {
                        arrayList.add(new Size(4160, 3120));
                        arrayList.add(new Size(4000, 3000));
                    }
                } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && i10 == 256) {
                        arrayList.add(new Size(4160, 3120));
                        arrayList.add(new Size(4000, 3000));
                    }
                } else if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && (i10 == 34 || i10 == 35)) {
                        arrayList.add(new Size(720, 720));
                        arrayList.add(new Size(400, 400));
                    }
                } else if ("SAMSUNG".equalsIgnoreCase(str2) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0")) {
                        if (i10 != 34) {
                            if (i10 == 35) {
                                arrayList.add(new Size(4128, 2322));
                                arrayList.add(new Size(3088, 3088));
                                arrayList.add(new Size(3264, 2448));
                                arrayList.add(new Size(3264, 1836));
                                arrayList.add(new Size(2048, 1536));
                                arrayList.add(new Size(2048, 1152));
                                arrayList.add(new Size(1920, 1080));
                            }
                        } else {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str.equals("1") && (i10 == 34 || i10 == 35)) {
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2448, 2448));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if ("SAMSUNG".equalsIgnoreCase(str2) && "J7XELTE".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0")) {
                        if (i10 != 34) {
                            if (i10 == 35) {
                                arrayList.add(new Size(2048, 1536));
                                arrayList.add(new Size(2048, 1152));
                                arrayList.add(new Size(1920, 1080));
                            }
                        } else {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str.equals("1") && (i10 == 34 || i10 == 35)) {
                        arrayList.add(new Size(2576, 1932));
                        arrayList.add(new Size(2560, 1440));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && i10 == 256) {
                        arrayList.add(new Size(9280, 6944));
                    }
                } else if (ExcludedSupportedSizesQuirk.c()) {
                    ArrayList arrayList3 = new ArrayList();
                    list = arrayList3;
                    if (i10 == 35) {
                        arrayList3.add(new Size(3840, 2160));
                        arrayList3.add(new Size(3264, 2448));
                        arrayList3.add(new Size(3200, 2400));
                        arrayList3.add(new Size(2688, 1512));
                        arrayList3.add(new Size(2592, 1944));
                        arrayList3.add(new Size(2592, 1940));
                        arrayList3.add(new Size(1920, 1440));
                        list = arrayList3;
                    }
                } else if (ExcludedSupportedSizesQuirk.b()) {
                    ArrayList arrayList4 = new ArrayList();
                    list = arrayList4;
                    if (i10 == 35) {
                        arrayList4.add(new Size(4032, 3024));
                        arrayList4.add(new Size(4000, 3000));
                        arrayList4.add(new Size(3264, 2448));
                        arrayList4.add(new Size(3200, 2400));
                        arrayList4.add(new Size(3024, 3024));
                        arrayList4.add(new Size(2976, 2976));
                        arrayList4.add(new Size(2448, 2448));
                        list = arrayList4;
                    }
                } else {
                    f2.c.T("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                    list = Collections.EMPTY_LIST;
                }
                list = arrayList;
            }
            if (!list.isEmpty()) {
                arrayList2.removeAll(list);
            }
            if (arrayList2.isEmpty()) {
                f2.c.T("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
            }
            Size[] sizeArr3 = (Size[]) arrayList2.toArray(new Size[0]);
            hashMap.put(Integer.valueOf(i10), sizeArr3);
            return (Size[]) sizeArr3.clone();
        }
        f2.c.T("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArr2;
    }

    public String toString() {
        switch (this.P) {
            case Logger.INFO /* 4 */:
                j();
                StringBuilder sb2 = (StringBuilder) this.Q;
                if (sb2 == null) {
                    return BuildConfig.FLAVOR;
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public long u() {
        return ((h3.b) this.S).P.f4492d;
    }

    @Override // i0.c
    public void v(Throwable th) {
        Object obj;
        switch (this.P) {
            case 26:
                gb.a aVar = (gb.a) this.R;
                t0.c cVar = new t0.c(0, aVar);
                if (f2.a.E()) {
                    cVar.run();
                } else {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    f2.c.m("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new a3.d(12, cVar, countDownLatch)));
                    try {
                        if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("Timeout to wait main thread execution");
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                z.s sVar = (z.s) aVar.e;
                if (sVar != null) {
                    synchronized (sVar.f10547b) {
                        try {
                            sVar.e.removeCallbacksAndMessages("retry_token");
                            int h6 = s.y.h(sVar.f10559o);
                            if (h6 != 0) {
                                if (h6 != 1) {
                                    if (h6 == 2 || h6 == 3) {
                                        sVar.f10559o = 5;
                                        z.s.a(sVar.f10561q);
                                        sVar.f10560p = f2.a.o(new b.y(16, sVar));
                                    }
                                    obj = sVar.f10560p;
                                } else {
                                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                                }
                            } else {
                                sVar.f10559o = 5;
                                obj = i0.k.R;
                            }
                        } finally {
                        }
                    }
                } else {
                    obj = i0.k.R;
                }
                s8.j.c(obj);
                synchronized (aVar.f3942a) {
                    aVar.f3943b = null;
                    aVar.f3944c = obj;
                    ((HashMap) aVar.f3947g).clear();
                    ((HashSet) aVar.f3948h).clear();
                }
                aVar.e = null;
                aVar.f3946f = null;
                return;
            default:
                ((u0.c) this.S).e = null;
                ArrayList arrayList = (ArrayList) this.R;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((f0.a0) this.Q).j((f0.n) obj2);
                    }
                    arrayList.clear();
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ce, code lost:
    
        if (m0.a.a(r5) < (r2.getHeight() * r2.getWidth())) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList w(f0.u2 r15) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.u0.w(f0.u2):java.util.ArrayList");
    }

    @Override // i0.c
    public void x(Object obj) {
        switch (this.P) {
            case 26:
                gb.a aVar = (gb.a) this.R;
                aVar.e = (z.s) this.Q;
                aVar.f3946f = f2.g.A((Context) this.S);
                return;
            default:
                ((u0.c) this.S).e = null;
                return;
        }
    }

    public /* synthetic */ u0(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = obj2;
        this.S = obj3;
    }

    public /* synthetic */ u0(Object obj, Object obj2, Object obj3, int i10, boolean z3) {
        this.P = i10;
        this.S = obj;
        this.R = obj2;
        this.Q = obj3;
    }

    public u0(u1 u1Var) {
        this.P = 11;
        this.R = new AtomicInteger(0);
        this.Q = new cc.a(9);
        this.S = new zl(13, this, u1Var);
    }

    public u0(b bVar, byte[] bArr) {
        this.P = 1;
        this.R = bVar;
        this.Q = bArr;
        SecureRandom secureRandom = f.f189a;
        byte[] bytes = "hardtack-user-1".getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        byte[] copyOf = Arrays.copyOf(f.c(bytes, bArr), 16);
        s8.j.e("copyOf(...)", copyOf);
        this.S = new g1(u8.b.G(copyOf));
    }

    public u0(e7.b bVar) {
        int i10;
        int i11;
        this.P = 9;
        int i12 = bVar.Q;
        if (i12 >= 8 && i12 <= 144 && (i10 = i12 & 1) == 0) {
            int i13 = bVar.P;
            i7.c[] cVarArr = i7.c.f4854h;
            if (i10 == 0 && (i13 & 1) == 0) {
                i7.c[] cVarArr2 = i7.c.f4854h;
                for (int i14 = 0; i14 < 48; i14++) {
                    i7.c cVar = cVarArr2[i14];
                    int i15 = cVar.f4856b;
                    if (i15 == i12 && (i11 = cVar.f4857c) == i13) {
                        this.S = cVar;
                        if (bVar.Q == i15) {
                            int i16 = cVar.f4858d;
                            int i17 = cVar.e;
                            int i18 = i15 / i16;
                            int i19 = i11 / i17;
                            e7.b bVar2 = new e7.b(i19 * i17, i18 * i16);
                            for (int i20 = 0; i20 < i18; i20++) {
                                int i21 = i20 * i16;
                                for (int i22 = 0; i22 < i19; i22++) {
                                    int i23 = i22 * i17;
                                    for (int i24 = 0; i24 < i16; i24++) {
                                        int i25 = ((i16 + 2) * i20) + 1 + i24;
                                        int i26 = i21 + i24;
                                        for (int i27 = 0; i27 < i17; i27++) {
                                            if (bVar.b(((i17 + 2) * i22) + 1 + i27, i25)) {
                                                bVar2.h(i23 + i27, i26);
                                            }
                                        }
                                    }
                                }
                            }
                            this.R = bVar2;
                            this.Q = new e7.b(bVar2.P, bVar2.Q);
                            return;
                        }
                        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                    }
                }
                throw a7.f.a();
            }
            throw a7.f.a();
        }
        throw a7.f.a();
    }

    public u0(int i10) {
        this.P = 4;
        this.S = StandardCharsets.ISO_8859_1;
        this.R = new StringBuilder(i10);
    }

    public u0(e7.a aVar) {
        this.P = 20;
        d7.a aVar2 = new d7.a(3);
        aVar2.f2920b = 0;
        aVar2.f2921c = 1;
        this.Q = aVar2;
        this.S = new StringBuilder();
        this.R = aVar;
    }

    public u0(b1.z zVar) {
        this.P = 13;
        this.Q = new Object();
        this.R = new ArrayDeque(3);
        this.S = zVar;
    }

    public u0(StreamConfigurationMap streamConfigurationMap, l0.a aVar) {
        this.P = 25;
        this.S = new HashMap();
        new HashMap();
        new HashMap();
        this.R = new s.r0(11, streamConfigurationMap);
        this.Q = aVar;
    }

    public u0(View view) {
        this.P = 17;
        this.R = view;
        this.Q = z.c.H(c8.h.Q, new a1.c0(4, this));
        this.S = new h3.c(view);
    }

    public u0(h3.b bVar) {
        this.P = 7;
        this.S = bVar;
        this.R = new h3.c(0, this);
    }

    public u0(Context context, TypedArray typedArray) {
        this.P = 12;
        this.R = context;
        this.Q = typedArray;
    }

    public u0(f0.a0 a0Var, Size size) {
        Rational rational;
        this.P = 10;
        this.R = a0Var;
        a0Var.e();
        a0Var.f();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List o10 = a0Var.o(256);
            if (o10.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(o10, new g0.c(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.Q = rational;
        this.S = new j0.k(a0Var, rational);
    }

    public u0(f0.c0 c0Var, n0.d dVar) {
        this.P = 15;
        this.Q = c0Var;
        this.R = dVar;
    }

    public u0(e2 e2Var, t6.e eVar, u5.c cVar, Set set) {
        this.P = 28;
        this.R = eVar;
        this.Q = e2Var;
        this.S = cVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            E(str, 0, str.length(), 1, true, new i9.t(str, 4));
        }
    }

    public u0(m4.k0 k0Var, u0 u0Var) {
        this.P = 21;
        this.R = k0Var;
        this.Q = u0Var;
        this.S = k0Var.getValue();
    }

    public u0(l0.a aVar) {
        this.P = 23;
        this.S = aVar;
        this.Q = new AtomicBoolean(false);
        this.R = ((s.b0) aVar.R).S.schedule(new s.x(this, 0), 2000L, TimeUnit.MILLISECONDS);
    }
}
