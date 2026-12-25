package f2;

import a1.q1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageReader;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import b.y;
import b1.w;
import c8.a0;
import com.oxprobabillity.hardtack.i1;
import d1.n1;
import d2.s1;
import d8.l;
import d8.v;
import f1.k;
import f1.t0;
import f3.q0;
import f3.s;
import j1.i;
import j1.j1;
import java.lang.reflect.Method;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.List;
import k2.m;
import k2.t;
import k2.t1;
import k3.g0;
import l2.l0;
import m1.o;
import s8.j;
import y2.r;
import z.p;
import z.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f3478a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3479b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3480c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3481d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3482f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f3483g;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Typeface A(android.graphics.Typeface r6, m4.y r7, android.content.Context r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.ThreadLocal r1 = m4.g0.f6577a
            r1 = 0
            if (r6 != 0) goto L8
            return r1
        L8:
            java.util.ArrayList r7 = r7.f6598a
            boolean r2 = r7.isEmpty()
            if (r2 == 0) goto L11
            return r6
        L11:
            java.lang.ThreadLocal r2 = m4.g0.f6577a
            java.lang.Object r3 = r2.get()
            android.graphics.Paint r3 = (android.graphics.Paint) r3
            if (r3 != 0) goto L23
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r2.set(r3)
        L23:
            r3.setFontVariationSettings(r1)
            r3.setTypeface(r6)
            u4.e r6 = f2.d.a(r8)
            r2 = 31
            r4 = 0
            if (r0 < r2) goto L43
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = a3.c.a(r0)
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r5) goto L45
        L43:
            r8 = r4
            goto L51
        L45:
            android.content.res.Resources r8 = r8.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            int r8 = a3.c.a(r8)
        L51:
            if (r8 != 0) goto L5d
            j1.g2 r8 = new j1.g2
            r8.<init>(r6)
            java.lang.String r6 = w4.a.a(r7, r1, r8, r2)
            goto L8e
        L5d:
            int r6 = r7.size()
            if (r6 > 0) goto L96
            r6 = 1137180672(0x43c80000, float:400.0)
            float r8 = (float) r8
            float r8 = r8 + r6
            r6 = 1065353216(0x3f800000, float:1.0)
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r6 = f2.e.k(r8, r6, r0)
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L78
            java.lang.String r7 = ","
            goto L7a
        L78:
            java.lang.String r7 = ""
        L7a:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            java.lang.String r7 = "'wght' "
            r8.append(r7)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
        L8e:
            r3.setFontVariationSettings(r6)
            android.graphics.Typeface r6 = r3.getTypeface()
            return r6
        L96:
            java.lang.Object r6 = r7.get(r4)
            r6.getClass()
            java.lang.ClassCastException r6 = new java.lang.ClassCastException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.b.A(android.graphics.Typeface, m4.y, android.content.Context):android.graphics.Typeface");
    }

    public static void B(EditorInfo editorInfo, CharSequence charSequence) {
        int i10;
        int i11;
        CharSequence subSequence;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 30) {
            b4.a.i(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i12 >= 30) {
            b4.a.i(editorInfo, charSequence);
            return;
        }
        int i13 = editorInfo.initialSelStart;
        int i14 = editorInfo.initialSelEnd;
        if (i13 > i14) {
            i10 = i14;
        } else {
            i10 = i13;
        }
        if (i13 <= i14) {
            i13 = i14;
        }
        int length = charSequence.length();
        if (i10 >= 0 && i13 <= length) {
            int i15 = editorInfo.inputType & 4095;
            if (i15 != 129 && i15 != 225 && i15 != 18) {
                if (length <= 2048) {
                    F(editorInfo, charSequence, i10, i13);
                    return;
                }
                int i16 = i13 - i10;
                if (i16 > 1024) {
                    i11 = 0;
                } else {
                    i11 = i16;
                }
                int i17 = 2048 - i11;
                int min = Math.min(charSequence.length() - i13, i17 - Math.min(i10, (int) (i17 * 0.8d)));
                int min2 = Math.min(i10, i17 - min);
                int i18 = i10 - min2;
                if (Character.isLowSurrogate(charSequence.charAt(i18))) {
                    i18++;
                    min2--;
                }
                if (Character.isHighSurrogate(charSequence.charAt((i13 + min) - 1))) {
                    min--;
                }
                int i19 = min2 + i11;
                int i20 = i19 + min;
                if (i11 != i16) {
                    subSequence = TextUtils.concat(charSequence.subSequence(i18, i18 + min2), charSequence.subSequence(i13, min + i13));
                } else {
                    subSequence = charSequence.subSequence(i18, i20 + i18);
                }
                F(editorInfo, subSequence, min2, i19);
                return;
            }
            F(editorInfo, null, 0, 0);
            return;
        }
        F(editorInfo, null, 0, 0);
    }

    public static final void C(l0 l0Var, int i10, Object obj) {
        l0Var.f6145l[(l0Var.f6146m - l0Var.f6141h[l0Var.f6142i - 1].f6138b) + i10] = obj;
    }

    public static final void D(l0 l0Var, int i10, Object obj, int i11, Object obj2) {
        int i12 = l0Var.f6146m - l0Var.f6141h[l0Var.f6142i - 1].f6138b;
        Object[] objArr = l0Var.f6145l;
        objArr[i10 + i12] = obj;
        objArr[i12 + i11] = obj2;
    }

    public static void E(EditorInfo editorInfo, boolean z3) {
        if (Build.VERSION.SDK_INT >= 35) {
            n5.a.b(editorInfo, z3);
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z3);
    }

    public static void F(EditorInfo editorInfo, CharSequence charSequence, int i10, int i11) {
        SpannableStringBuilder spannableStringBuilder;
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        if (charSequence != null) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = null;
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", spannableStringBuilder);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i10);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i11);
    }

    public static final long G(long j7) {
        return (Float.floatToRawIntBits((int) (j7 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j7 >> 32)) << 32);
    }

    public static final boolean H(Throwable th, r8.a aVar) {
        List M;
        Object invoke;
        j.f("<this>", th);
        Integer num = m8.a.f6661a;
        x2.f fVar = null;
        if (num != null && num.intValue() < 19) {
            Method method = l8.a.f6251b;
            if (method != null && (invoke = method.invoke(th, null)) != null) {
                M = l.M((Throwable[]) invoke);
            } else {
                M = v.P;
            }
        } else {
            Throwable[] suppressed = th.getSuppressed();
            j.e("getSuppressed(...)", suppressed);
            M = l.M(suppressed);
        }
        int size = M.size();
        boolean z3 = false;
        for (int i10 = 0; i10 < size; i10++) {
            if (((Throwable) M.get(i10)) instanceof x2.f) {
                return false;
            }
        }
        try {
            x2.a aVar2 = (x2.a) aVar.a();
            if (aVar2 != null && !aVar2.f9252a.isEmpty()) {
                z3 = true;
            }
            if (z3) {
                j.c(aVar2);
                fVar = new x2.f(aVar2);
            }
        } catch (Throwable th2) {
            fVar = th2;
        }
        if (fVar != null) {
            u8.b.a(th, fVar);
        }
        return z3;
    }

    public static final void a(final m1.a aVar, final r rVar, final m1.v vVar, j1 j1Var, final i iVar, final j1.g gVar, t0 t0Var, boolean z3, d1.i iVar2, final r8.c cVar, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        final j1 j1Var2;
        final t0 t0Var2;
        final boolean z11;
        final d1.i iVar3;
        j1 j1Var3;
        d1.i a10;
        int i15;
        t0 t0Var3;
        int i16;
        boolean z12;
        boolean z13;
        j1.g gVar2;
        rVar2.d0(-2072102870);
        if (rVar2.g(aVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i17 = i10 | i11;
        if (rVar2.g(rVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i18 = i17 | i12;
        if (rVar2.g(vVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i19 = i18 | i13 | 373320704;
        if (rVar2.i(cVar)) {
            i14 = 4;
        } else {
            i14 = 2;
        }
        if ((306783379 & i19) == 306783378 && (i14 & 3) == 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (rVar2.T(i19 & 1, z10)) {
            rVar2.Y();
            int i20 = i10 & 1;
            Object obj = m.f5607a;
            if (i20 != 0 && !rVar2.C()) {
                rVar2.W();
                j1Var3 = j1Var;
                a10 = iVar2;
                i16 = i19 & (-1908408321);
                i15 = i14;
                t0Var3 = t0Var;
                z12 = z3;
            } else {
                float f10 = 0;
                j1Var3 = new j1(f10, f10, f10, f10);
                w a11 = q1.a(rVar2);
                boolean g5 = rVar2.g(a11);
                Object Q = rVar2.Q();
                if (g5 || Q == obj) {
                    Q = new k(a11);
                    rVar2.m0(Q);
                }
                a10 = n1.a(rVar2);
                i15 = i14;
                t0Var3 = (k) Q;
                i16 = i19 & (-1908408321);
                z12 = true;
            }
            rVar2.r();
            int i21 = (i16 & 14) | 48;
            if ((((i21 & 14) ^ 6) > 4 && rVar2.g(aVar)) || (i21 & 6) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            Object Q2 = rVar2.Q();
            if (!z13 && Q2 != obj) {
                gVar2 = gVar;
            } else {
                gVar2 = gVar;
                Q2 = new m1.c(new t(aVar, gVar2));
                rVar2.m0(Q2);
            }
            int i22 = i16 >> 3;
            j1 j1Var4 = j1Var3;
            boolean z14 = z12;
            c.a(rVar, vVar, (m1.c) Q2, j1Var4, t0Var3, z14, a10, iVar, gVar2, cVar, rVar2, (i22 & 112) | (i22 & 14) | 196608 | 817916928, 6 | ((i15 << 3) & 112));
            j1Var2 = j1Var4;
            iVar3 = a10;
            z11 = z14;
            t0Var2 = t0Var3;
        } else {
            rVar2.W();
            j1Var2 = j1Var;
            t0Var2 = t0Var;
            z11 = z3;
            iVar3 = iVar2;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(rVar, vVar, j1Var2, iVar, gVar, t0Var2, z11, iVar3, cVar, i10) { // from class: m1.e
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ v R;
                public final /* synthetic */ j1 S;
                public final /* synthetic */ j1.i T;
                public final /* synthetic */ j1.g U;
                public final /* synthetic */ t0 V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ d1.i X;
                public final /* synthetic */ r8.c Y;

                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(1769473);
                    f2.b.a(a.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, (k2.r) obj2, G);
                    return a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [ha.u, ha.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [ha.u, ha.f, java.lang.Object] */
    public static void b(long j7, ha.f fVar, int i10, ArrayList arrayList, int i11, int i12, ArrayList arrayList2) {
        int i13;
        int i14;
        ArrayList arrayList3;
        long j9;
        int i15;
        int i16 = i10;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i11 < i12) {
            for (int i17 = i11; i17 < i12; i17++) {
                if (((ha.i) arrayList4.get(i17)).a() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ha.i iVar = (ha.i) arrayList.get(i11);
            ha.i iVar2 = (ha.i) arrayList4.get(i12 - 1);
            if (i16 == iVar.a()) {
                int intValue = ((Number) arrayList5.get(i11)).intValue();
                int i18 = i11 + 1;
                ha.i iVar3 = (ha.i) arrayList4.get(i18);
                i13 = i18;
                i14 = intValue;
                iVar = iVar3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (iVar.d(i16) != iVar2.d(i16)) {
                int i19 = 1;
                for (int i20 = i13 + 1; i20 < i12; i20++) {
                    if (((ha.i) arrayList4.get(i20 - 1)).d(i16) != ((ha.i) arrayList4.get(i20)).d(i16)) {
                        i19++;
                    }
                }
                long j10 = 4;
                long j11 = (fVar.Q / j10) + j7 + 2 + (i19 * 2);
                fVar.C(i19);
                fVar.C(i14);
                for (int i21 = i13; i21 < i12; i21++) {
                    byte d10 = ((ha.i) arrayList4.get(i21)).d(i16);
                    if (i21 == i13 || d10 != ((ha.i) arrayList4.get(i21 - 1)).d(i16)) {
                        fVar.C(d10 & 255);
                    }
                }
                ?? obj = new Object();
                int i22 = i13;
                while (i22 < i12) {
                    byte d11 = ((ha.i) arrayList4.get(i22)).d(i16);
                    int i23 = i22 + 1;
                    int i24 = i23;
                    while (true) {
                        if (i24 < i12) {
                            if (d11 != ((ha.i) arrayList4.get(i24)).d(i16)) {
                                break;
                            } else {
                                i24++;
                            }
                        } else {
                            i24 = i12;
                            break;
                        }
                    }
                    if (i23 == i24 && i16 + 1 == ((ha.i) arrayList4.get(i22)).a()) {
                        fVar.C(((Number) arrayList5.get(i22)).intValue());
                        arrayList3 = arrayList5;
                        j9 = j11;
                        i15 = i24;
                    } else {
                        fVar.C(((int) ((obj.Q / j10) + j11)) * (-1));
                        arrayList3 = arrayList5;
                        j9 = j11;
                        i15 = i24;
                        b(j9, obj, i16 + 1, arrayList, i22, i15, arrayList3);
                        arrayList4 = arrayList;
                    }
                    j11 = j9;
                    i22 = i15;
                    arrayList5 = arrayList3;
                }
                fVar.y(obj);
                return;
            }
            int min = Math.min(iVar.a(), iVar2.a());
            int i25 = 0;
            for (int i26 = i16; i26 < min && iVar.d(i26) == iVar2.d(i26); i26++) {
                i25++;
            }
            long j12 = 4;
            long j13 = (fVar.Q / j12) + j7 + 2 + i25 + 1;
            fVar.C(-i25);
            fVar.C(i14);
            int i27 = i16 + i25;
            while (i16 < i27) {
                fVar.C(iVar.d(i16) & 255);
                i16++;
            }
            if (i13 + 1 == i12) {
                if (i27 == ((ha.i) arrayList4.get(i13)).a()) {
                    fVar.C(((Number) arrayList5.get(i13)).intValue());
                    return;
                }
                throw new IllegalStateException("Check failed.");
            }
            ?? obj2 = new Object();
            fVar.C(((int) ((obj2.Q / j12) + j13)) * (-1));
            b(j13, obj2, i27, arrayList4, i13, i12, arrayList5);
            fVar.y(obj2);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static s1 c(int i10, int i11, int i12, int i13) {
        return new s1(ImageReader.newInstance(i10, i11, i12, i13));
    }

    public static String d(t.d dVar, Integer num, ArrayList arrayList) {
        if (num != null && arrayList.contains("0") && arrayList.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) dVar.a("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
                return null;
            }
            if (num.intValue() == 0 && ((Integer) dVar.a("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
            return null;
        }
        return null;
    }

    public static final ArrayList e(x2.a aVar) {
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = aVar.f9252a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            x2.b bVar = (x2.b) list.get(i10);
            if (!l.N(bVar.f9253a, iArr)) {
                if (bVar.f9253a == 100) {
                    int i12 = i10 + 2;
                    if (i12 < size && ((x2.b) list.get(i12)).f9253a == 1000) {
                        break;
                    }
                    if (!arrayList.isEmpty()) {
                        arrayList.remove(z.c.v(arrayList));
                    }
                } else {
                    arrayList.add(bVar);
                }
            }
            i10 = i11;
        }
        return arrayList;
    }

    public static u9.w f(String str) {
        j.f("javaName", str);
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return u9.w.S;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return u9.w.R;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return u9.w.Q;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return u9.w.T;
            }
        } else if (str.equals("SSLv3")) {
            return u9.w.U;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static Bitmap g(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return null;
        }
        Drawable mutate = constantState.newDrawable().mutate();
        Bitmap createBitmap = Bitmap.createBitmap(mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        mutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        mutate.draw(canvas);
        return createBitmap;
    }

    public static final long h(long j7) {
        return (((j7 << 32) >> 33) & 4294967295L) | ((j7 >> 33) << 32);
    }

    public static Drawable i(Context context, int i10, Integer num) {
        Drawable drawable = context.getDrawable(i10);
        if (drawable == null) {
            return null;
        }
        if (num == null) {
            return drawable;
        }
        drawable.setTint(num.intValue());
        return drawable;
    }

    public static final Class j(s8.e eVar) {
        Class a10 = eVar.a();
        j.d("null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>", a10);
        return a10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    public static final Class k(y8.b bVar) {
        j.f("<this>", bVar);
        Class a10 = ((s8.d) bVar).a();
        if (a10.isPrimitive()) {
            String name = a10.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return a10;
    }

    public static Object l(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return h5.a.a(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (f.a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static ArrayList m(s.m mVar, p pVar, ArrayList arrayList) {
        String str;
        try {
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            if (pVar == null) {
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    arrayList2.add((String) obj);
                }
            } else {
                try {
                    str = d(mVar.e, pVar.b(), arrayList);
                } catch (IllegalStateException unused) {
                    str = null;
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    String str2 = (String) obj2;
                    if (!str2.equals(str)) {
                        arrayList3.add(mVar.d(str2));
                    }
                }
                ArrayList a10 = pVar.a(arrayList3);
                int size3 = a10.size();
                while (i10 < size3) {
                    Object obj3 = a10.get(i10);
                    i10++;
                    arrayList2.add(((f0.a0) obj3).g());
                }
            }
            return arrayList2;
        } catch (t.a e10) {
            throw new Exception(new Exception(e10));
        } catch (q e11) {
            throw new Exception(e11);
        }
    }

    public static final k3.e n() {
        k3.e eVar = f3478a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(11.3f, 2.26f, -6.0f, 2.25f);
        e10.h(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        e10.w(4.7f);
        e10.i(0.0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f);
        e10.i(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0.0f);
        e10.i(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f);
        e10.w(-4.7f);
        e10.i(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        e10.p(-6.0f, -2.25f);
        e10.h(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3478a = b10;
        return b10;
    }

    public static final k3.e o() {
        k3.e eVar = f3479b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Speed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i1Var = new i1(3);
        i1Var.q(19.46f, 10.0f);
        i1Var.b(1.0f, 1.0f, -0.07f, 1.0f, false);
        i1Var.b(7.55f, 7.55f, 0.52f, 1.81f, true);
        i1Var.b(8.0f, 8.0f, -0.69f, 4.73f, true);
        i1Var.b(1.0f, 1.0f, -0.89f, 0.53f, true);
        i1Var.l(5.68f);
        i1Var.b(1.0f, 1.0f, -0.89f, -0.54f, true);
        k3.h hVar = new k3.h(8.0f, 8.0f, 0.0f, false, true, 13.0f, 6.06f);
        ArrayList arrayList = i1Var.P;
        arrayList.add(hVar);
        i1Var.b(7.69f, 7.69f, 2.11f, 0.56f, true);
        i1Var.b(1.0f, 1.0f, 1.0f, -0.07f, false);
        i1Var.b(1.0f, 1.0f, -0.17f, -1.76f, false);
        arrayList.add(new k3.h(10.0f, 10.0f, 0.0f, false, false, 3.35f, 19.0f));
        i1Var.b(2.0f, 2.0f, 1.72f, 1.0f, false);
        i1Var.m(13.85f);
        i1Var.b(2.0f, 2.0f, 1.74f, -1.0f, false);
        i1Var.b(10.0f, 10.0f, 0.55f, -8.89f, false);
        i1Var.b(1.0f, 1.0f, -1.75f, -0.11f, false);
        i1Var.e();
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new k3.m(10.59f, 12.59f));
        arrayList2.add(new k3.q(2.0f, 2.0f, 0.0f, false, false, 2.83f, 2.83f));
        arrayList2.add(new k3.t(5.66f, -8.49f));
        arrayList2.add(k3.i.f5820c);
        k3.d.a(dVar, arrayList2, q0Var2);
        k3.e b10 = dVar.b();
        f3479b = b10;
        return b10;
    }

    public static final k3.e p() {
        k3.e eVar = f3480c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Straight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(13.0f, 6.83f, 0.88f, 0.88f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e10.p(-2.59f, -2.59f);
        e10.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e10.o(8.71f, 6.29f);
        e10.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.o(11.0f, 6.83f);
        e10.v(20.0f);
        e10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e10.m(0.0f);
        e10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e10.v(6.83f);
        e10.o(13.0f, 6.83f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3480c = b10;
        return b10;
    }

    public static final k3.e q() {
        k3.e eVar = f3481d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TextIncrease", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(2.61f, 19.0f, 2.61f, 19.0f);
        i11.i(0.48f, 0.0f, 0.91f, -0.3f, 1.06f, -0.75f);
        i11.p(1.01f, -2.83f);
        i11.m(5.65f);
        i11.p(0.99f, 2.82f);
        i11.h(11.48f, 18.7f, 11.91f, 19.0f, 12.39f, 19.0f);
        i11.i(0.79f, 0.0f, 1.33f, -0.79f, 1.05f, -1.52f);
        i11.o(9.19f, 6.17f);
        i11.h(8.93f, 5.47f, 8.25f, 5.0f, 7.5f, 5.0f);
        i11.r(6.07f, 5.47f, 5.81f, 6.17f);
        i11.o(1.56f, 17.48f);
        i11.h(1.28f, 18.21f, 1.83f, 19.0f, 2.61f, 19.0f);
        a1.a.t(i11, 7.44f, 7.6f, 0.12f);
        i11.p(2.03f, 5.79f);
        i11.l(5.41f);
        i11.o(7.44f, 7.6f);
        i11.e();
        i11.q(15.0f, 12.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.m(2.0f);
        i11.v(9.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.s(1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(2.0f);
        i11.m(2.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.s(-0.45f, 1.0f, -1.0f, 1.0f);
        i11.m(-2.0f);
        i11.w(2.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-2.0f);
        i11.m(-2.0f);
        i11.h(15.45f, 13.0f, 15.0f, 12.55f, 15.0f, 12.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3481d = b10;
        return b10;
    }

    public static final k3.e r() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TurnRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(16.29f, 13.29f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(2.59f, -2.59f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        h6.p(-2.59f, -2.59f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(17.17f, 9.0f);
        h6.o(9.0f, 9.0f);
        h6.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        h6.w(8.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-8.0f);
        h6.p(8.17f, 0.0f);
        h6.p(-0.88f, 0.88f);
        h6.h(15.9f, 12.27f, 15.9f, 12.9f, 16.29f, 13.29f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f3482f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Verified", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(23.0f, 12.0f, -2.44f, -2.79f);
        e10.p(0.34f, -3.69f);
        e10.p(-3.61f, -0.82f);
        e10.o(15.4f, 1.5f);
        e10.o(12.0f, 2.96f);
        e10.o(8.6f, 1.5f);
        e10.o(6.71f, 4.69f);
        e10.o(3.1f, 5.5f);
        e10.o(3.44f, 9.2f);
        e10.o(1.0f, 12.0f);
        e10.p(2.44f, 2.79f);
        e10.p(-0.34f, 3.7f);
        e10.p(3.61f, 0.82f);
        e10.o(8.6f, 22.5f);
        e10.p(3.4f, -1.47f);
        e10.p(3.4f, 1.46f);
        e10.p(1.89f, -3.19f);
        e10.p(3.61f, -0.82f);
        e10.p(-0.34f, -3.69f);
        e10.o(23.0f, 12.0f);
        e10.e();
        e10.q(9.38f, 16.01f);
        e10.o(7.0f, 13.61f);
        e10.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        e10.p(0.07f, -0.07f);
        e10.i(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0.0f);
        e10.p(1.61f, 1.62f);
        e10.p(5.15f, -5.16f);
        e10.i(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0.0f);
        e10.p(0.07f, 0.07f);
        e10.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        e10.p(-5.92f, 5.94f);
        e10.h(10.41f, 16.4f, 9.78f, 16.4f, 9.38f, 16.01f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3482f = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f3483g;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.WifiOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(20.06f, 10.14f);
        h6.i(0.56f, 0.46f, 1.38f, 0.42f, 1.89f, -0.09f);
        h6.i(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
        h6.i(-3.59f, -2.94f, -8.2f, -4.03f, -12.55f, -3.26f);
        h6.p(2.59f, 2.59f);
        h6.i(2.89f, -0.03f, 5.8f, 0.92f, 8.17f, 2.86f);
        h6.e();
        h6.q(17.79f, 11.97f);
        h6.i(-0.78f, -0.57f, -1.63f, -1.0f, -2.52f, -1.3f);
        h6.p(2.95f, 2.95f);
        h6.i(0.24f, -0.58f, 0.1f, -1.27f, -0.43f, -1.65f);
        h6.e();
        h6.q(13.95f, 16.23f);
        h6.i(-1.22f, -0.63f, -2.68f, -0.63f, -3.91f, 0.0f);
        h6.i(-0.59f, 0.31f, -0.7f, 1.12f, -0.23f, 1.59f);
        h6.p(1.47f, 1.47f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(1.47f, -1.47f);
        h6.i(0.49f, -0.47f, 0.39f, -1.28f, -0.21f, -1.59f);
        a1.a.u(h6, 19.68f, 17.9f, 4.12f, 2.34f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(5.05f, 6.1f);
        h6.i(-1.01f, 0.5f, -1.99f, 1.11f, -2.89f, 1.85f);
        h6.i(-0.65f, 0.53f, -0.69f, 1.51f, -0.1f, 2.1f);
        h6.i(0.51f, 0.51f, 1.32f, 0.56f, 1.87f, 0.1f);
        h6.i(1.0f, -0.82f, 2.1f, -1.46f, 3.25f, -1.93f);
        h6.p(2.23f, 2.23f);
        h6.i(-1.13f, 0.3f, -2.21f, 0.8f, -3.19f, 1.51f);
        h6.i(-0.69f, 0.5f, -0.73f, 1.51f, -0.13f, 2.11f);
        h6.p(0.01f, 0.01f);
        h6.i(0.49f, 0.49f, 1.26f, 0.54f, 1.83f, 0.13f);
        h6.i(1.19f, -0.84f, 2.58f, -1.26f, 3.97f, -1.29f);
        h6.p(6.37f, 6.37f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.i(0.39f, -0.37f, 0.39f, -1.0f, 0.0f, -1.39f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3483g = b10;
        return b10;
    }

    public static final int u(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    public static boolean v(y yVar) {
        Boolean bool;
        try {
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_INFO_AVAILABLE;
            yVar.getClass();
            bool = (Boolean) ((t.b) yVar.Q).a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException e10) {
            if (v.a.f8981a.j(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                c.q("FlashAvailability", String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)));
            } else {
                c.v("FlashAvailability", String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)), e10);
            }
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            c.T("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean w(int i10) {
        int type = Character.getType(i10);
        if (type != 23 && type != 20 && type != 22 && type != 30 && type != 29 && type != 24 && type != 21) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [z8.i, h8.c, java.lang.Object] */
    public static z8.i x(r8.e eVar) {
        ?? obj = new Object();
        obj.R = f.k(obj, obj, eVar);
        return obj;
    }

    public static final long y(float f10, long j7) {
        if (!Float.isNaN(f10) && f10 < 1.0f) {
            return s.b(s.d(j7) * f10, j7);
        }
        return j7;
    }

    public static final int z(o oVar, f1.n1 n1Var) {
        long j7;
        if (n1Var == f1.n1.P) {
            j7 = oVar.f6528o & 4294967295L;
        } else {
            j7 = oVar.f6528o >> 32;
        }
        return (int) j7;
    }
}
