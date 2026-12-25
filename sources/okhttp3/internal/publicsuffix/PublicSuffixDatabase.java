package okhttp3.internal.publicsuffix;

import a9.n;
import com.github.luben.zstd.BuildConfig;
import d8.o;
import ha.d;
import ha.k;
import ha.m;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import s8.j;
import z.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};

    /* renamed from: f, reason: collision with root package name */
    public static final List f7140f = c.J("*");

    /* renamed from: g, reason: collision with root package name */
    public static final PublicSuffixDatabase f7141g = new PublicSuffixDatabase();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f7142a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final CountDownLatch f7143b = new CountDownLatch(1);

    /* renamed from: c, reason: collision with root package name */
    public byte[] f7144c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f7145d;

    public static List c(String str) {
        List q02 = n.q0(str, new char[]{'.'}, 6);
        if (j.b(o.o0(q02), BuildConfig.FLAVOR)) {
            return o.g0(q02);
        }
        return q02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00c2, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        if (r2 <= 1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a1, code lost:
    
        r6 = (byte[][]) r5.clone();
        r10 = r6.length - 1;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00aa, code lost:
    
        if (r11 >= r10) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ac, code lost:
    
        r6[r11] = okhttp3.internal.publicsuffix.PublicSuffixDatabase.e;
        r12 = r13.f7144c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        if (r12 == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b4, code lost:
    
        r12 = e0.g.b(r12, r6, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
    
        if (r12 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
    
        if (r12 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c5, code lost:
    
        r2 = r2 - 1;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c7, code lost:
    
        if (r6 >= r2) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
    
        r8 = r13.f7145d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r8 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cd, code lost:
    
        r8 = e0.g.b(r8, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
    
        if (r8 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        if (r8 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e3, code lost:
    
        r13 = a9.n.q0("!".concat(r8), new char[]{'.'}, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0126, code lost:
    
        if (r0.size() != r13.size()) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0132, code lost:
    
        if (((java.lang.String) r13.get(0)).charAt(0) == '!') goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0134, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013f, code lost:
    
        if (((java.lang.String) r13.get(0)).charAt(0) != '!') goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
    
        r0 = r0.size();
        r13 = r13.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0149, code lost:
    
        r0 = r0 - r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0155, code lost:
    
        r14 = new d8.n(1, c(r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015e, code lost:
    
        if (r0 < 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r0 != 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0165, code lost:
    
        if ((r14 instanceof z8.c) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0167, code lost:
    
        r14 = ((z8.c) r14).b(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016e, code lost:
    
        r14 = new z8.b(r14, r0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0174, code lost:
    
        r13 = new java.lang.StringBuilder();
        r13.append((java.lang.CharSequence) com.github.luben.zstd.BuildConfig.FLAVOR);
        r14 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0186, code lost:
    
        if (r14.hasNext() == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0188, code lost:
    
        r1 = r14.next();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018d, code lost:
    
        if (r3 <= 1) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x018f, code lost:
    
        r13.append((java.lang.CharSequence) ".");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0194, code lost:
    
        a.a.b(r13, r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0198, code lost:
    
        r13.append((java.lang.CharSequence) com.github.luben.zstd.BuildConfig.FLAVOR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019f, code lost:
    
        return r13.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b1, code lost:
    
        throw new java.lang.IllegalArgumentException(e2.a.h(r0, "Requested element count ", " is less than zero.").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014b, code lost:
    
        r0 = r0.size();
        r13 = r13.size() + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f2, code lost:
    
        if (r9 != null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f4, code lost:
    
        if (r12 != null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f6, code lost:
    
        r13 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f7140f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f9, code lost:
    
        if (r9 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00fb, code lost:
    
        r5 = a9.n.q0(r9, new char[]{'.'}, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0105, code lost:
    
        if (r12 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0107, code lost:
    
        r1 = a9.n.q0(r12, new char[]{'.'}, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0117, code lost:
    
        if (r5.size() <= r1.size()) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0119, code lost:
    
        r13 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x011b, code lost:
    
        r13 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0104, code lost:
    
        r5 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00d7, code lost:
    
        s8.j.k("publicSuffixExceptionListBytes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00dc, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00dd, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00be, code lost:
    
        s8.j.k("publicSuffixListBytes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00c1, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.a(java.lang.String):java.lang.String");
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                Logger logger = m.f4513a;
                ha.o oVar = new ha.o(new k(new d(1, resourceAsStream, new Object())));
                try {
                    long readInt = oVar.readInt();
                    oVar.B(readInt);
                    byte[] l10 = oVar.Q.l(readInt);
                    long readInt2 = oVar.readInt();
                    oVar.B(readInt2);
                    byte[] l11 = oVar.Q.l(readInt2);
                    oVar.close();
                    synchronized (this) {
                        this.f7144c = l10;
                        this.f7145d = l11;
                    }
                } finally {
                }
            }
        } finally {
            this.f7143b.countDown();
        }
    }
}
