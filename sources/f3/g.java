package f3;

import android.graphics.BlendModeColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Shader;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3528a;

    /* renamed from: b, reason: collision with root package name */
    public int f3529b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3530c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3531d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3532f;

    public g(m1.g gVar) {
        this.f3528a = 1;
        this.f3530c = gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new m1.s(0, 0));
        this.f3531d = arrayList;
        this.e = new ArrayList();
        this.f3532f = d8.v.P;
    }

    public static /* synthetic */ void n(g gVar, String str, int i10, int i11) {
        String str2;
        if ((i11 & 2) != 0) {
            i10 = gVar.f3529b;
        }
        if ((i11 & 4) != 0) {
            str2 = BuildConfig.FLAVOR;
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        gVar.m(i10, str, str2);
        throw null;
    }

    public void A(int i10) {
        if (this.f3529b == i10) {
            return;
        }
        this.f3529b = i10;
        ((Paint) this.f3530c).setBlendMode(y.u(i10));
    }

    public void B(long j7) {
        ((Paint) this.f3530c).setColor(y.x(j7));
    }

    public void C(m mVar) {
        BlendModeColorFilter blendModeColorFilter;
        this.e = mVar;
        Paint paint = (Paint) this.f3530c;
        if (mVar != null) {
            blendModeColorFilter = mVar.f3553a;
        } else {
            blendModeColorFilter = null;
        }
        paint.setColorFilter(blendModeColorFilter);
    }

    public void D(int i10) {
        boolean z3;
        Paint paint = (Paint) this.f3530c;
        if (i10 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        paint.setFilterBitmap(!z3);
    }

    public void E(j jVar) {
        DashPathEffect dashPathEffect;
        Paint paint = (Paint) this.f3530c;
        if (jVar != null) {
            dashPathEffect = jVar.f3541a;
        } else {
            dashPathEffect = null;
        }
        paint.setPathEffect(dashPathEffect);
        this.f3532f = jVar;
    }

    public void F(Shader shader) {
        this.f3531d = shader;
        ((Paint) this.f3530c).setShader(shader);
    }

    public void G(int i10) {
        Paint.Cap cap;
        Paint paint = (Paint) this.f3530c;
        if (i10 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i10 == 1) {
            cap = Paint.Cap.ROUND;
        } else if (i10 == 0) {
            cap = Paint.Cap.BUTT;
        } else {
            cap = Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public void H(int i10) {
        Paint.Join join;
        Paint paint = (Paint) this.f3530c;
        if (i10 == 0) {
            join = Paint.Join.MITER;
        } else if (i10 == 2) {
            join = Paint.Join.BEVEL;
        } else if (i10 == 1) {
            join = Paint.Join.ROUND;
        } else {
            join = Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public void I(float f10) {
        ((Paint) this.f3530c).setStrokeWidth(f10);
    }

    public void J(int i10) {
        Paint.Style style;
        Paint paint = (Paint) this.f3530c;
        if (i10 == 1) {
            style = Paint.Style.STROKE;
        } else {
            style = Paint.Style.FILL;
        }
        paint.setStyle(style);
    }

    public int K() {
        char charAt;
        int i10 = this.f3529b;
        if (i10 == -1) {
            return i10;
        }
        String str = (String) this.f3532f;
        while (i10 < str.length() && ((charAt = str.charAt(i10)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i10++;
        }
        this.f3529b = i10;
        return i10;
    }

    public int L(int i10) {
        n1.i b10 = ((m1.g) this.f3530c).f6473c.b(i10);
        int i11 = i10 - b10.f6745a;
        return (int) ((m1.b) ((m1.f) b10.f6747c).f6468a.e(m1.t.f6540a, Integer.valueOf(i11))).f6462a;
    }

    public boolean M() {
        int K = K();
        String str = (String) this.f3532f;
        if (K >= str.length() || K == -1 || str.charAt(K) != ',') {
            return false;
        }
        this.f3529b++;
        return true;
    }

    public void N(char c10) {
        String str;
        String str2 = (String) this.f3532f;
        int i10 = this.f3529b;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.f3529b = i10 - 1;
                String j7 = j();
                this.f3529b = i10;
                if (s8.j.b(j7, "null")) {
                    m(this.f3529b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f3529b = i10;
                throw th;
            }
        }
        String l10 = s9.i.l(s9.i.d(c10));
        int i11 = this.f3529b;
        int i12 = i11 - 1;
        if (i11 != str2.length() && i12 >= 0) {
            str = String.valueOf(str2.charAt(i12));
        } else {
            str = "EOF";
        }
        n(this, s.y.d("Expected ", l10, ", but had '", str, "' instead"), i12, 4);
        throw null;
    }

    public int a(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 >= charSequence.length()) {
            this.f3529b = i10;
            if (i11 < charSequence.length()) {
                return a(charSequence, this.f3529b);
            }
            n(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (q(charSequence, i10 + 3) + (q(charSequence, i10) << 12) + (q(charSequence, i10 + 1) << 8) + (q(charSequence, i10 + 2) << 4)));
        return i11;
    }

    public boolean b() {
        int i10 = this.f3529b;
        if (i10 == -1) {
            return false;
        }
        String str = (String) this.f3532f;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f3529b = i10;
                if (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') {
                    return false;
                }
                return true;
            }
            i10++;
        }
        this.f3529b = i10;
        return false;
    }

    public void c(int i10, String str) {
        String str2 = (String) this.f3532f;
        if (str2.length() - i10 >= str.length()) {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                if (str.charAt(i11) != (str2.charAt(i10 + i11) | ' ')) {
                    n(this, "Expected valid boolean literal prefix, but had '" + j() + '\'', 0, 6);
                    throw null;
                }
            }
            this.f3529b = str.length() + i10;
            return;
        }
        n(this, "Unexpected end of boolean literal", 0, 6);
        throw null;
    }

    public String d() {
        String l10;
        char c10;
        String str;
        StringBuilder sb2 = (StringBuilder) this.e;
        String str2 = (String) this.f3532f;
        g('\"');
        int i10 = this.f3529b;
        int e02 = a9.n.e0(str2, '\"', i10, 4);
        if (e02 == -1) {
            j();
            int i11 = this.f3529b;
            if (i11 != str2.length() && i11 >= 0) {
                str = String.valueOf(str2.charAt(i11));
            } else {
                str = "EOF";
            }
            n(this, e2.a.t("Expected quotation mark '\"', but had '", str, "' instead"), i11, 4);
            throw null;
        }
        int i12 = i10;
        while (i12 < e02) {
            if (str2.charAt(i12) == '\\') {
                int i13 = this.f3529b;
                char charAt = str2.charAt(i12);
                boolean z3 = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        sb2.append((CharSequence) str2, i13, i12);
                        int x10 = x(i12 + 1);
                        if (x10 != -1) {
                            int i14 = x10 + 1;
                            char charAt2 = str2.charAt(x10);
                            if (charAt2 == 'u') {
                                i14 = a(str2, i14);
                            } else {
                                if (charAt2 < 'u') {
                                    c10 = s9.c.f8512a[charAt2];
                                } else {
                                    c10 = 0;
                                }
                                if (c10 != 0) {
                                    sb2.append(c10);
                                } else {
                                    n(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                    throw null;
                                }
                            }
                            i13 = x(i14);
                            if (i13 == -1) {
                                n(this, "Unexpected EOF", i13, 4);
                                throw null;
                            }
                        } else {
                            n(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                    } else {
                        i12++;
                        if (i12 >= str2.length()) {
                            sb2.append((CharSequence) str2, i13, i12);
                            i13 = x(i12);
                            if (i13 == -1) {
                                n(this, "Unexpected EOF", i13, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str2.charAt(i12);
                        }
                    }
                    i12 = i13;
                    z3 = true;
                    charAt = str2.charAt(i12);
                }
                if (!z3) {
                    l10 = str2.subSequence(i13, i12).toString();
                } else {
                    l10 = l(i13, i12);
                }
                this.f3529b = i12 + 1;
                return l10;
            }
            i12++;
        }
        this.f3529b = e02 + 1;
        String substring = str2.substring(i10, e02);
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public byte e() {
        String str = (String) this.f3532f;
        int i10 = this.f3529b;
        while (i10 != -1 && i10 < str.length()) {
            int i11 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f3529b = i11;
                return s9.i.d(charAt);
            }
            i10 = i11;
        }
        this.f3529b = str.length();
        return (byte) 10;
    }

    public byte f(byte b10) {
        String str;
        String str2 = (String) this.f3532f;
        byte e = e();
        if (e != b10) {
            String l10 = s9.i.l(b10);
            int i10 = this.f3529b;
            int i11 = i10 - 1;
            if (i10 != str2.length() && i11 >= 0) {
                str = String.valueOf(str2.charAt(i11));
            } else {
                str = "EOF";
            }
            n(this, s.y.d("Expected ", l10, ", but had '", str, "' instead"), i11, 4);
            throw null;
        }
        return e;
    }

    public void g(char c10) {
        int i10 = this.f3529b;
        if (i10 != -1) {
            String str = (String) this.f3532f;
            while (i10 < str.length()) {
                int i11 = i10 + 1;
                char charAt = str.charAt(i10);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.f3529b = i11;
                    if (charAt == c10) {
                        return;
                    }
                    N(c10);
                    throw null;
                }
                i10 = i11;
            }
            this.f3529b = -1;
            N(c10);
            throw null;
        }
        N(c10);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x018e, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0191, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0192, code lost:
    
        n(r22, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0197, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0161, code lost:
    
        n(r22, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0179, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x017a, code lost:
    
        n(r22, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0143, code lost:
    
        if (r11 != 1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0145, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0185, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0186, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0198, code lost:
    
        n(r22, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x019d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0105, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e9, code lost:
    
        n(r22, "Unexpected symbol '" + r5 + "' in numeric literal", r7, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0100, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        if (r12 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0103, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0106, code lost:
    
        if (r1 == r12) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0108, code lost:
    
        if (r14 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010c, code lost:
    
        if (r1 == (r12 - 1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0113, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0115, code lost:
    
        if (r5 == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011d, code lost:
    
        if (r2.charAt(r12) != '\"') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x011f, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0122, code lost:
    
        n(r22, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0129, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x012a, code lost:
    
        n(r22, "EOF", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0130, code lost:
    
        r22.f3529b = r12;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0134, code lost:
    
        if (r13 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0136, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0139, code lost:
    
        if (r11 != 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x013b, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x014a, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x014f, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0155, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015d, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x015f, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0187, code lost:
    
        if (r14 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0189, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long h() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.g.h():long");
    }

    public String i() {
        String str = (String) this.f3531d;
        if (str != null) {
            s8.j.c(str);
            this.f3531d = null;
            return str;
        }
        return d();
    }

    public String j() {
        String l10;
        String str = (String) this.f3532f;
        String str2 = (String) this.f3531d;
        if (str2 != null) {
            s8.j.c(str2);
            this.f3531d = null;
            return str2;
        }
        int K = K();
        if (K < str.length() && K != -1) {
            byte d10 = s9.i.d(str.charAt(K));
            if (d10 == 1) {
                return i();
            }
            if (d10 == 0) {
                boolean z3 = false;
                while (s9.i.d(str.charAt(K)) == 0) {
                    K++;
                    if (K >= str.length()) {
                        ((StringBuilder) this.e).append((CharSequence) str, this.f3529b, K);
                        int x10 = x(K);
                        if (x10 == -1) {
                            this.f3529b = K;
                            return l(0, 0);
                        }
                        K = x10;
                        z3 = true;
                    }
                }
                if (!z3) {
                    l10 = str.subSequence(this.f3529b, K).toString();
                } else {
                    l10 = l(this.f3529b, K);
                }
                this.f3529b = K;
                return l10;
            }
            n(this, "Expected beginning of the string, but got " + str.charAt(K), 0, 6);
            throw null;
        }
        n(this, "EOF", K, 4);
        throw null;
    }

    public String k() {
        String j7 = j();
        if (s8.j.b(j7, "null") && ((String) this.f3532f).charAt(this.f3529b - 1) != '\"') {
            n(this, "Unexpected 'null' value instead of string literal", 0, 6);
            throw null;
        }
        return j7;
    }

    public String l(int i10, int i11) {
        StringBuilder sb2 = (StringBuilder) this.e;
        sb2.append((CharSequence) this.f3532f, i10, i11);
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        sb2.setLength(0);
        return sb3;
    }

    public void m(int i10, String str, String str2) {
        String concat;
        s8.j.f("message", str);
        s8.j.f("hint", str2);
        if (str2.length() == 0) {
            concat = BuildConfig.FLAVOR;
        } else {
            concat = "\n".concat(str2);
        }
        throw s9.i.b(i10, (String) this.f3532f, str + " at path: " + ((d2.h) this.f3530c).e() + concat);
    }

    public void o(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        y();
    }

    public void p(y9.f fVar) {
        fVar.Q.decrementAndGet();
        o((ArrayDeque) this.e, fVar);
    }

    public int q(CharSequence charSequence, int i10) {
        char charAt = charSequence.charAt(i10);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        n(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, java.lang.Object] */
    public i5.i r(int i10) {
        ArrayList arrayList;
        int i11 = this.f3529b;
        int i12 = i10 * i11;
        int v10 = v() - i12;
        if (i11 > v10) {
            i11 = v10;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if (i11 == this.f3532f.size()) {
            arrayList = this.f3532f;
        } else {
            ArrayList arrayList2 = new ArrayList(i11);
            for (int i13 = 0; i13 < i11; i13++) {
                arrayList2.add(new m1.b(1));
            }
            this.f3532f = arrayList2;
            arrayList = arrayList2;
        }
        return new i5.i(arrayList, i12);
    }

    public int s(int i10) {
        if (v() <= 0) {
            return 0;
        }
        if (i10 >= v()) {
            i1.b.a("ItemIndex > total count");
        }
        return i10 / this.f3529b;
    }

    public int t() {
        int i10;
        Paint.Cap strokeCap = ((Paint) this.f3530c).getStrokeCap();
        if (strokeCap == null) {
            i10 = -1;
        } else {
            i10 = h.f3535a[strokeCap.ordinal()];
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 3) {
                return 2;
            }
            return 0;
        }
        return 0;
    }

    public String toString() {
        switch (this.f3528a) {
            case Logger.VERBOSE /* 2 */:
                StringBuilder sb2 = new StringBuilder("JsonReader(source='");
                sb2.append(this.f3532f);
                sb2.append("', currentPosition=");
                return a1.a.o(sb2, this.f3529b, ')');
            default:
                return super.toString();
        }
    }

    public int u() {
        int i10;
        Paint.Join strokeJoin = ((Paint) this.f3530c).getStrokeJoin();
        if (strokeJoin == null) {
            i10 = -1;
        } else {
            i10 = h.f3536b[strokeJoin.ordinal()];
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return 2;
            }
            if (i10 == 3) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    public int v() {
        return ((m1.g) this.f3530c).f6473c.f2680b;
    }

    public byte w() {
        String str = (String) this.f3532f;
        int i10 = this.f3529b;
        while (true) {
            int x10 = x(i10);
            if (x10 != -1) {
                char charAt = str.charAt(x10);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    this.f3529b = x10;
                    return s9.i.d(charAt);
                }
                i10 = x10 + 1;
            } else {
                this.f3529b = x10;
                return (byte) 10;
            }
        }
    }

    public int x(int i10) {
        if (i10 < ((String) this.f3532f).length()) {
            return i10;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void y() {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.g.y():void");
    }

    public void z(float f10) {
        ((Paint) this.f3530c).setAlpha((int) Math.rint(f10 * 255.0f));
    }

    public g(Paint paint) {
        this.f3528a = 0;
        this.f3530c = paint;
        this.f3529b = 3;
    }

    public g() {
        this.f3528a = 3;
        this.f3529b = 5;
        this.f3531d = new ArrayDeque();
        this.e = new ArrayDeque();
        this.f3532f = new ArrayDeque();
    }

    public g(String str) {
        this.f3528a = 2;
        s8.j.f("source", str);
        d2.h hVar = new d2.h(5);
        hVar.f2681c = new Object[8];
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        hVar.f2682d = iArr;
        hVar.f2680b = -1;
        this.f3530c = hVar;
        this.e = new StringBuilder();
        this.f3532f = str;
    }
}
