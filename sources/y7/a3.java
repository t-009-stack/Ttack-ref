package y7;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.wd;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a3 {

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f9932j;

    /* renamed from: k, reason: collision with root package name */
    public static final c8.o f9933k;

    /* renamed from: a, reason: collision with root package name */
    public final d2.s1 f9934a;

    /* renamed from: b, reason: collision with root package name */
    public final File f9935b;

    /* renamed from: c, reason: collision with root package name */
    public final i9.d f9936c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9937d;
    public u2 e;

    /* renamed from: f, reason: collision with root package name */
    public long f9938f;

    /* renamed from: g, reason: collision with root package name */
    public d9.d0 f9939g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f9940h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f9941i;

    static {
        byte[] bytes = "versatiles_v02".getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        f9932j = bytes;
        f9933k = z.c.I(new s1.i1(11));
    }

    public a3(File file, int i10) {
        String str;
        if ((i10 & 1) != 0) {
            str = "https://download.versatiles.org/osm-vector/osm-vector.versatiles";
        } else {
            str = "https://download.versatiles.org/satellite-raster/satellite-raster.versatiles";
        }
        u9.q qVar = (u9.q) f9933k.getValue();
        file = (i10 & 4) != 0 ? null : file;
        s8.j.f("client", qVar);
        d2.s1 s1Var = new d2.s1(str, qVar);
        this.f9934a = s1Var;
        if (s1Var.Q) {
            file = null;
        } else if (file == null) {
            String property = System.getProperty("java.io.tmpdir");
            file = new File(property == null ? "." : property, "AtlasTileIndex");
        }
        this.f9935b = file;
        d9.d1 d1Var = new d9.d1(null);
        k9.e eVar = d9.j0.f2961a;
        this.f9936c = d9.z.a(f2.f.H(d1Var, k9.d.R));
        this.f9937d = new Object();
        this.f9940h = new LinkedHashMap(16, 0.75f, true);
        this.f9941i = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x005f, code lost:
    
        if (r1 == r2) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x024e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(y7.a3 r28, y7.u2 r29, j8.c r30) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.a3.a(y7.a3, y7.u2, j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(y7.a3 r10, long r11, y7.t2 r13, java.lang.String r14, j8.c r15) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.a3.b(y7.a3, long, y7.t2, java.lang.String, j8.c):java.lang.Object");
    }

    public static String c(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (!Character.isLetterOrDigit(charAt)) {
                charAt = '_';
            }
            arrayList.add(Character.valueOf(charAt));
        }
        return d8.o.n0(arrayList, BuildConfig.FLAVOR, null, null, null, 62);
    }

    public final void d() {
        synchronized (this.f9937d) {
            this.e = null;
            this.f9940h.clear();
            this.f9941i.clear();
        }
    }

    public final d9.c0 e(long j7, u2 u2Var) {
        synchronized (this.f9937d) {
            w2 w2Var = (w2) this.f9940h.get(Long.valueOf(j7));
            if (w2Var != null) {
                d9.p pVar = new d9.p();
                pVar.W(w2Var);
                return pVar;
            }
            d9.c0 c0Var = (d9.c0) this.f9941i.get(Long.valueOf(j7));
            if (c0Var != null) {
                return c0Var;
            }
            d9.d0 b10 = d9.z.b(this.f9936c, null, new wd(this, j7, u2Var, u2Var.f10223a.f10238a, null, 7), 3);
            this.f9941i.put(Long.valueOf(j7), b10);
            return b10;
        }
    }
}
