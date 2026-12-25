package f2;

import a9.u;
import android.content.Context;
import android.graphics.Paint;
import android.os.LocaleList;
import android.os.Looper;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import androidx.lifecycle.t;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.i1;
import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.se;
import com.oxprobabillity.hardtack.z3;
import f0.k2;
import f0.l2;
import f0.n2;
import f0.o2;
import f1.n1;
import f3.q0;
import f3.y;
import j4.k;
import java.io.Closeable;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k2.j1;
import k2.m;
import k2.r;
import k2.r1;
import k2.s;
import k2.t1;
import k2.z0;
import k3.g0;
import k3.l;
import m1.n;
import n1.x;
import q9.o0;
import s2.i;
import s8.j;
import u4.o;
import u4.p;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static k3.e f3490a;

    /* renamed from: b, reason: collision with root package name */
    public static k3.e f3491b;

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f3492c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f3493d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f3494f;

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f3495g;

    public static final float A(long j7, float f10, u4.c cVar) {
        float c10;
        long b10 = o.b(j7);
        if (p.a(b10, 4294967296L)) {
            if (cVar.j() > 1.05d) {
                c10 = o.c(j7) / o.c(cVar.l0(f10));
            } else {
                return cVar.b0(j7);
            }
        } else if (p.a(b10, 8589934592L)) {
            c10 = o.c(j7);
        } else {
            return Float.NaN;
        }
        return c10 * f10;
    }

    public static final void B(Spannable spannable, long j7, int i10, int i11) {
        if (j7 != 16) {
            spannable.setSpan(new ForegroundColorSpan(y.x(j7)), i10, i11, 33);
        }
    }

    public static final void C(Spannable spannable, long j7, u4.c cVar, int i10, int i11) {
        long b10 = o.b(j7);
        if (p.a(b10, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(u8.b.I(cVar.b0(j7)), false), i10, i11, 33);
        } else if (p.a(b10, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(o.c(j7)), i10, i11, 33);
        }
    }

    public static final void D(Spannable spannable, p4.b bVar, int i10, int i11) {
        if (bVar != null) {
            ArrayList arrayList = new ArrayList(d8.p.T(bVar, 10));
            Iterator it = bVar.P.iterator();
            while (it.hasNext()) {
                arrayList.add(((p4.a) it.next()).f7574a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i10, i11, 33);
        }
    }

    public static String E(String str) {
        if (str.length() <= 127) {
            return str;
        }
        return str.substring(0, 127);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List, java.lang.Object] */
    public static final int F(boolean z3, n nVar, int i10) {
        if (z3) {
            return ((m1.o) nVar.f6508m.get(i10)).f6529p;
        }
        return ((m1.o) nVar.f6508m.get(i10)).f6530q;
    }

    public static final u4.e a(Context context) {
        float f10 = context.getResources().getConfiguration().fontScale;
        float f11 = context.getResources().getDisplayMetrics().density;
        v4.a a10 = v4.b.a(f10);
        if (a10 == null) {
            a10 = new u4.n(f10);
        }
        return new u4.e(f11, f10, a10);
    }

    public static final void b(t tVar, r8.c cVar, r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(1220373486);
        int i12 = i10 | 16;
        if (rVar.i(cVar)) {
            i11 = 256;
        } else {
            i11 = 128;
        }
        int i13 = i12 | i11;
        if ((i13 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
            } else {
                tVar = (t) rVar.k(x5.e.f9490a);
            }
            int i14 = i13 & (-113);
            rVar.r();
            boolean g5 = rVar.g(a0.f1343a) | rVar.g(tVar);
            Object Q = rVar.Q();
            if (g5 || Q == m.f5607a) {
                Q = new x5.c(tVar.g());
                rVar.m0(Q);
            }
            c(tVar, (x5.c) Q, cVar, rVar, i14 & 896);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new x(tVar, cVar, i10, 7);
        }
    }

    public static final void c(t tVar, x5.c cVar, r8.c cVar2, r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar.d0(912823238);
        if ((i10 & 6) == 0) {
            if (rVar.i(tVar)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(cVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(cVar2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        boolean z10 = false;
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            boolean i15 = rVar.i(cVar);
            if ((i11 & 896) == 256) {
                z10 = true;
            }
            boolean i16 = i15 | z10 | rVar.i(tVar);
            Object Q = rVar.Q();
            if (i16 || Q == m.f5607a) {
                Q = new q2(tVar, cVar, cVar2, 24);
                rVar.m0(Q);
            }
            s.c(tVar, cVar, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(tVar, cVar, cVar2, i10, 13);
        }
    }

    public static final void d(Boolean bool, Object obj, t tVar, r8.c cVar, r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        rVar.d0(696924721);
        if ((i10 & 6) == 0) {
            if (rVar.i(bool)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if (rVar.i(obj)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i11 | i12 | 128;
        if (rVar.i(cVar)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i16 = i15 | i13;
        if ((i16 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
            } else {
                tVar = (t) rVar.k(x5.e.f9490a);
            }
            int i17 = i16 & (-897);
            rVar.r();
            boolean g5 = rVar.g(bool) | rVar.g(obj) | rVar.g(tVar);
            Object Q = rVar.Q();
            if (g5 || Q == m.f5607a) {
                Q = new x5.d(tVar.g());
                rVar.m0(Q);
            }
            e(tVar, (x5.d) Q, cVar, rVar, (i17 >> 3) & 896);
        } else {
            rVar.W();
        }
        t tVar2 = tVar;
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new z3(bool, obj, tVar2, cVar, i10, 9);
        }
    }

    public static final void e(t tVar, x5.d dVar, r8.c cVar, r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar.d0(228371534);
        if ((i10 & 6) == 0) {
            if (rVar.i(tVar)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(dVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(cVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        boolean z10 = false;
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            boolean i15 = rVar.i(dVar);
            if ((i11 & 896) == 256) {
                z10 = true;
            }
            boolean i16 = i15 | z10 | rVar.i(tVar);
            Object Q = rVar.Q();
            if (i16 || Q == m.f5607a) {
                Q = new q2(tVar, dVar, cVar, 25);
                rVar.m0(Q);
            }
            s.c(tVar, dVar, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(tVar, dVar, cVar, i10, 14);
        }
    }

    public static final void f(y2.r rVar, r1 r1Var, s2.d dVar, r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar2.d0(-714464401);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(r1Var)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        int i16 = i10 & 384;
        s2.d dVar2 = x1.g.f9246a;
        if (i16 == 0) {
            if (rVar2.i(dVar2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            if (Q == m.f5607a) {
                Object j1Var = new j1(null, k2.f.S);
                rVar2.m0(j1Var);
                Q = j1Var;
            }
            z1.c h6 = h(dVar2, rVar2, (i11 >> 6) & 14);
            s.a(r1Var.a(h6), i.c(274270255, new se(rVar, (z0) Q, dVar, h6, 5), rVar2), rVar2, 56);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new j2(rVar, r1Var, dVar, i10, 15);
        }
    }

    public static final long g(float f10, float f11) {
        return (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public static final z1.c h(s2.d dVar, r rVar, int i10) {
        boolean z3;
        if ((((i10 & 14) ^ 6) > 4 && rVar.g(dVar)) || (i10 & 6) == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        Object Q = rVar.Q();
        Object obj = m.f5607a;
        if (z3 || Q == obj) {
            Q = new z1.c(dVar);
            rVar.m0(Q);
        }
        z1.c cVar = (z1.c) Q;
        boolean g5 = rVar.g(cVar);
        Object Q2 = rVar.Q();
        if (g5 || Q2 == obj) {
            Q2 = new z1.d(0, cVar);
            rVar.m0(Q2);
        }
        s.d(cVar, (r8.c) Q2, rVar);
        return cVar;
    }

    public static void i(String str) {
        Boolean bool = f3495g;
        if (bool != null) {
            if (bool.booleanValue() && Looper.myLooper() != Looper.getMainLooper()) {
                throw new RuntimeException(str.concat(" interactions should happen on the UI thread."));
            }
            return;
        }
        throw new IllegalStateException("ThreadUtils isn't correctly initialised");
    }

    public static final void j(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                u8.b.a(th, th2);
            }
        }
    }

    public static int k(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static ArrayList l(l2 l2Var, l2 l2Var2) {
        ArrayList arrayList = new ArrayList();
        n2 n2Var = n2.P;
        arrayList.add(new k2(o2.a(n2Var, l2Var), o2.a(n2.R, l2Var2)));
        arrayList.add(new k2(o2.a(n2Var, l2Var), o2.a(n2.S, l2Var2)));
        return arrayList;
    }

    public static int m(String str, int i10, int i11, boolean z3) {
        boolean z10;
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if ((charAt >= ' ' || charAt == '\t') && charAt < 127 && (('0' > charAt || charAt >= ':') && (('a' > charAt || charAt >= '{') && (('A' > charAt || charAt >= '[') && charAt != ':')))) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 == (!z3)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final float n(o1.b bVar) {
        if (bVar.l().e == n1.Q) {
            return Float.intBitsToFloat((int) (bVar.p() >> 32));
        }
        return Float.intBitsToFloat((int) (bVar.p() & 4294967295L));
    }

    public static final float o(Layout layout, int i10, Paint paint) {
        int i11;
        float abs;
        float width;
        float lineLeft = layout.getLineLeft(i10);
        ThreadLocal threadLocal = k.f5485a;
        if (layout.getEllipsisCount(i10) <= 0 || layout.getParagraphDirection(i10) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i10) + layout.getLineStart(i10)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if (paragraphAlignment == null) {
            i11 = -1;
        } else {
            i11 = l4.d.f6171a[paragraphAlignment.ordinal()];
        }
        if (i11 == 1) {
            abs = Math.abs(lineLeft);
            width = (layout.getWidth() - measureText) / 2.0f;
        } else {
            abs = Math.abs(lineLeft);
            width = layout.getWidth() - measureText;
        }
        return width + abs;
    }

    public static final float p(Layout layout, int i10, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = k.f5485a;
        if (layout.getEllipsisCount(i10) > 0) {
            int i11 = -1;
            if (layout.getParagraphDirection(i10) == -1 && layout.getWidth() < layout.getLineRight(i10)) {
                float measureText = paint.measureText("…") + (layout.getLineRight(i10) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i10) + layout.getLineStart(i10)));
                Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
                if (paragraphAlignment != null) {
                    i11 = l4.d.f6171a[paragraphAlignment.ordinal()];
                }
                if (i11 == 1) {
                    width = layout.getWidth() - layout.getLineRight(i10);
                    width2 = (layout.getWidth() - measureText) / 2.0f;
                } else {
                    width = layout.getWidth() - layout.getLineRight(i10);
                    width2 = layout.getWidth() - measureText;
                }
                return width - width2;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public static final m9.a q(m9.a aVar) {
        j.f("<this>", aVar);
        if (aVar.d().h()) {
            return aVar;
        }
        return new o0(aVar);
    }

    public static final k3.e r() {
        k3.e eVar = f3490a;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Shuffle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(10.59f, 9.17f, 6.12f, 4.7f);
        i11.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.p(4.46f, 4.46f);
        i11.p(1.42f, -1.4f);
        i11.e();
        i11.q(15.35f, 4.85f);
        i11.p(1.19f, 1.19f);
        i11.o(4.7f, 17.88f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i11.o(17.96f, 7.46f);
        i11.p(1.19f, 1.19f);
        i11.i(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
        i11.o(20.0f, 4.5f);
        i11.i(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        i11.m(-3.79f);
        i11.i(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
        a1.a.A(i11, 14.83f, 13.41f, -1.41f, 1.41f);
        i11.p(3.13f, 3.13f);
        i11.p(-1.2f, 1.2f);
        i11.i(-0.31f, 0.31f, -0.09f, 0.85f, 0.36f, 0.85f);
        i11.m(3.79f);
        i11.i(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        i11.w(-3.79f);
        i11.i(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        i11.p(-1.19f, 1.19f);
        i11.p(-3.13f, -3.14f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f3490a = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f3491b;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SportsScore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(11.0f, 6.0f);
        i1Var.l(9.0f);
        i1Var.v(4.0f);
        i1Var.m(2.0f);
        i1Var.v(6.0f);
        i1Var.e();
        i1Var.q(15.0f, 4.0f);
        i1Var.m(-2.0f);
        i1Var.w(2.0f);
        i1Var.m(2.0f);
        i1Var.v(4.0f);
        i1Var.e();
        i1Var.q(9.0f, 14.0f);
        i1Var.m(2.0f);
        i1Var.w(-2.0f);
        i1Var.l(9.0f);
        i1Var.v(14.0f);
        i1Var.e();
        i1Var.q(19.0f, 10.0f);
        i1Var.v(8.0f);
        i1Var.m(-2.0f);
        i1Var.w(2.0f);
        i1Var.l(19.0f);
        i1Var.e();
        i1Var.q(19.0f, 14.0f);
        i1Var.w(-2.0f);
        i1Var.m(-2.0f);
        i1Var.w(2.0f);
        i1Var.l(19.0f);
        i1Var.e();
        i1Var.q(13.0f, 14.0f);
        i1Var.m(2.0f);
        i1Var.w(-2.0f);
        i1Var.m(-2.0f);
        i1Var.v(14.0f);
        i1Var.e();
        i1Var.q(19.0f, 4.0f);
        i1Var.m(-2.0f);
        i1Var.w(2.0f);
        i1Var.m(2.0f);
        i1Var.v(4.0f);
        i1Var.e();
        i1Var.q(13.0f, 8.0f);
        i1Var.v(6.0f);
        i1Var.m(-2.0f);
        i1Var.w(2.0f);
        i1Var.l(13.0f);
        i1Var.e();
        i1Var.q(7.0f, 10.0f);
        i1Var.v(8.0f);
        i1Var.m(2.0f);
        i1Var.v(6.0f);
        i1Var.l(7.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.m(0.0f);
        i1Var.h(5.45f, 4.0f, 5.0f, 4.45f, 5.0f, 5.0f);
        i1Var.w(14.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-7.0f);
        i1Var.m(2.0f);
        i1Var.w(-2.0f);
        i1Var.l(7.0f);
        i1Var.e();
        i1Var.q(15.0f, 12.0f);
        i1Var.m(2.0f);
        i1Var.w(-2.0f);
        i1Var.m(-2.0f);
        i1Var.v(12.0f);
        i1Var.e();
        i1Var.q(11.0f, 10.0f);
        i1Var.w(2.0f);
        i1Var.m(2.0f);
        i1Var.w(-2.0f);
        i1Var.l(11.0f);
        i1Var.e();
        i1Var.q(9.0f, 8.0f);
        i1Var.w(2.0f);
        i1Var.m(2.0f);
        i1Var.v(8.0f);
        i1Var.l(9.0f);
        i1Var.e();
        i1Var.q(13.0f, 10.0f);
        i1Var.m(2.0f);
        i1Var.v(8.0f);
        i1Var.m(-2.0f);
        i1Var.v(10.0f);
        i1Var.e();
        i1Var.q(15.0f, 6.0f);
        i1Var.w(2.0f);
        i1Var.m(2.0f);
        i1Var.v(6.0f);
        i1Var.l(15.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        f3491b = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f3492c;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SubdirectoryArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(18.29f, 15.71f, -4.58f, 4.58f);
        e10.i(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0.0f);
        e10.i(-0.39f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        e10.o(15.17f, 16.0f);
        e10.l(5.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.v(5.0f);
        e10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        e10.s(1.0f, 0.45f, 1.0f, 1.0f);
        e10.w(9.0f);
        e10.m(9.17f);
        e10.p(-2.88f, -2.87f);
        e10.i(-0.39f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        e10.i(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0.0f);
        e10.p(4.58f, 4.58f);
        e10.i(0.39f, 0.39f, 0.39f, 1.03f, 0.0f, 1.42f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        f3492c = b10;
        return b10;
    }

    public static final k3.e u() {
        k3.e eVar = f3493d;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Tornado", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(20.11f, 8.0f));
        arrayList.add(new k3.t(1.16f, -2.0f));
        arrayList.add(new k3.r(0.77f, -1.33f, -0.19f, -3.0f, -1.73f, -3.0f));
        arrayList.add(new k3.k(4.47f));
        arrayList.add(new k3.r(-1.54f, 0.0f, -2.5f, 1.67f, -1.73f, 3.0f));
        arrayList.add(new k3.t(1.16f, 2.0f));
        arrayList.add(new k3.k(20.11f));
        k3.i iVar = k3.i.f5820c;
        arrayList.add(iVar);
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new k3.m(7.95f, 15.0f));
        arrayList2.add(new k3.t(2.32f, 4.01f));
        arrayList2.add(new k3.r(0.77f, 1.33f, 2.69f, 1.33f, 3.46f, 0.0f));
        arrayList2.add(new l(16.05f, 15.0f));
        arrayList2.add(new k3.k(7.95f));
        arrayList2.add(iVar);
        k3.d.a(dVar, arrayList2, q0Var2);
        q0 q0Var3 = new q0(j7);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new k3.m(18.95f, 10.0f));
        arrayList3.add(new k3.t(-13.9f, 0.0f));
        arrayList3.add(new k3.t(1.74f, 3.0f));
        arrayList3.add(new k3.t(10.42f, 0.0f));
        arrayList3.add(iVar);
        k3.d.a(dVar, arrayList3, q0Var3);
        k3.e b10 = dVar.b();
        f3493d = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TurnSharpRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 e10 = e2.a.e(16.0f, 6.83f, -0.88f, 0.88f);
        e10.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        e10.i(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        e10.p(2.59f, -2.59f);
        e10.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        e10.p(2.59f, 2.59f);
        e10.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        e10.i(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        e10.o(18.0f, 6.83f);
        e10.v(13.0f);
        e10.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        e10.l(8.0f);
        e10.w(5.0f);
        e10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        e10.m(0.0f);
        e10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        e10.w(-5.0f);
        e10.i(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        e10.m(8.0f);
        e10.v(6.83f);
        e10.o(16.0f, 6.83f);
        e10.e();
        k3.d.a(dVar, e10.P, q0Var);
        k3.e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = f3494f;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(12.0f, 4.0f);
        h6.h(7.0f, 4.0f, 2.73f, 7.11f, 1.0f, 11.5f);
        h6.h(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        h6.s(9.27f, -3.11f, 11.0f, -7.5f);
        h6.h(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        h6.e();
        h6.q(12.0f, 16.5f);
        h6.i(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        h6.s(2.24f, -5.0f, 5.0f, -5.0f);
        h6.s(5.0f, 2.24f, 5.0f, 5.0f);
        h6.s(-2.24f, 5.0f, -5.0f, 5.0f);
        h6.e();
        h6.q(12.0f, 8.5f);
        h6.i(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        h6.s(1.34f, 3.0f, 3.0f, 3.0f);
        h6.s(3.0f, -1.34f, 3.0f, -3.0f);
        h6.s(-1.34f, -3.0f, -3.0f, -3.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f3494f = b10;
        return b10;
    }

    public static final boolean x(o1.b bVar, float f10) {
        float n9;
        boolean z3;
        bVar.l().getClass();
        if (bVar.q()) {
            n9 = -f10;
        } else {
            n9 = n(bVar);
        }
        if (n9 > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return false;
        }
        return true;
    }

    public static d2.h y(String str) {
        int i10;
        String str2;
        j.f("statusLine", str);
        boolean R = u.R(str, "HTTP/1.", false);
        u9.r rVar = u9.r.Q;
        if (R) {
            i10 = 9;
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int charAt = str.charAt(7) - '0';
                if (charAt != 0) {
                    if (charAt == 1) {
                        rVar = u9.r.R;
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                }
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (u.R(str, "ICY ", false)) {
            i10 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i11 = i10 + 3;
        if (str.length() >= i11) {
            try {
                String substring = str.substring(i10, i11);
                j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
                int parseInt = Integer.parseInt(substring);
                if (str.length() > i11) {
                    if (str.charAt(i11) == ' ') {
                        str2 = str.substring(i10 + 4);
                        j.e("this as java.lang.String).substring(startIndex)", str2);
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                } else {
                    str2 = BuildConfig.FLAVOR;
                }
                return new d2.h(rVar, parseInt, str2, 11);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        }
        throw new ProtocolException("Unexpected status line: ".concat(str));
    }

    public static long z(int i10, String str) {
        int m10 = m(str, 0, i10, false);
        Matcher matcher = u9.i.f8876m.matcher(str);
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        while (m10 < i10) {
            int m11 = m(str, m10 + 1, i10, true);
            matcher.region(m10, m11);
            if (i12 == -1 && matcher.usePattern(u9.i.f8876m).matches()) {
                String group = matcher.group(1);
                j.e("matcher.group(1)", group);
                i12 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                j.e("matcher.group(2)", group2);
                i15 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                j.e("matcher.group(3)", group3);
                i16 = Integer.parseInt(group3);
            } else if (i13 == -1 && matcher.usePattern(u9.i.f8875l).matches()) {
                String group4 = matcher.group(1);
                j.e("matcher.group(1)", group4);
                i13 = Integer.parseInt(group4);
            } else {
                if (i14 == -1) {
                    Pattern pattern = u9.i.f8874k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        j.e("matcher.group(1)", group5);
                        Locale locale = Locale.US;
                        j.e("US", locale);
                        String lowerCase = group5.toLowerCase(locale);
                        j.e("this as java.lang.String).toLowerCase(locale)", lowerCase);
                        String pattern2 = pattern.pattern();
                        j.e("MONTH_PATTERN.pattern()", pattern2);
                        i14 = a9.n.f0(pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i11 == -1 && matcher.usePattern(u9.i.f8873j).matches()) {
                    String group6 = matcher.group(1);
                    j.e("matcher.group(1)", group6);
                    i11 = Integer.parseInt(group6);
                }
            }
            m10 = m(str, m11 + 1, i10, false);
        }
        if (70 <= i11 && i11 < 100) {
            i11 += 1900;
        }
        if (i11 >= 0 && i11 < 70) {
            i11 += 2000;
        }
        if (i11 >= 1601) {
            if (i14 != -1) {
                if (1 <= i13 && i13 < 32) {
                    if (i12 >= 0 && i12 < 24) {
                        if (i15 >= 0 && i15 < 60) {
                            if (i16 >= 0 && i16 < 60) {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar(v9.b.f9111d);
                                gregorianCalendar.setLenient(false);
                                gregorianCalendar.set(1, i11);
                                gregorianCalendar.set(2, i14 - 1);
                                gregorianCalendar.set(5, i13);
                                gregorianCalendar.set(11, i12);
                                gregorianCalendar.set(12, i15);
                                gregorianCalendar.set(13, i16);
                                gregorianCalendar.set(14, 0);
                                return gregorianCalendar.getTimeInMillis();
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
