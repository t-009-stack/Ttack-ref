package z6;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class c implements Closeable, Flushable {
    public static final Pattern X = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] Y = new String[128];
    public static final String[] Z;
    public final Writer P;
    public int[] Q;
    public int R;
    public final String S;
    public boolean T;
    public boolean U;
    public String V;
    public boolean W;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            Y[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = Y;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        Z = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[32];
        this.Q = iArr;
        this.R = 0;
        if (iArr.length == 0) {
            this.Q = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.Q;
        int i10 = this.R;
        this.R = i10 + 1;
        iArr2[i10] = 6;
        this.S = ":";
        this.W = true;
        Objects.requireNonNull(writer, "out == null");
        this.P = writer;
    }

    public void A(Boolean bool) {
        String str;
        if (bool == null) {
            p();
            return;
        }
        I();
        c();
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        this.P.write(str);
    }

    public void C(Number number) {
        if (number == null) {
            p();
            return;
        }
        I();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !X.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.T) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        c();
        this.P.append((CharSequence) obj);
    }

    public void E(String str) {
        if (str == null) {
            p();
            return;
        }
        I();
        c();
        v(str);
    }

    public void G(boolean z3) {
        String str;
        I();
        c();
        if (z3) {
            str = "true";
        } else {
            str = "false";
        }
        this.P.write(str);
    }

    public final void I() {
        if (this.V != null) {
            int u10 = u();
            if (u10 == 5) {
                this.P.write(44);
            } else if (u10 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            o();
            this.Q[this.R - 1] = 4;
            v(this.V);
            this.V = null;
        }
    }

    public final void c() {
        int u10 = u();
        if (u10 != 1) {
            Writer writer = this.P;
            if (u10 != 2) {
                if (u10 != 4) {
                    if (u10 != 6) {
                        if (u10 == 7) {
                            if (!this.T) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.Q[this.R - 1] = 7;
                    return;
                }
                writer.append((CharSequence) this.S);
                this.Q[this.R - 1] = 5;
                return;
            }
            writer.append(',');
            o();
            return;
        }
        this.Q[this.R - 1] = 2;
        o();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.P.close();
        int i10 = this.R;
        if (i10 <= 1 && (i10 != 1 || this.Q[i10 - 1] == 7)) {
            this.R = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public void e() {
        I();
        c();
        int i10 = this.R;
        int[] iArr = this.Q;
        if (i10 == iArr.length) {
            this.Q = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.Q;
        int i11 = this.R;
        this.R = i11 + 1;
        iArr2[i11] = 1;
        this.P.write(91);
    }

    public void flush() {
        if (this.R != 0) {
            this.P.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public void g() {
        I();
        c();
        int i10 = this.R;
        int[] iArr = this.Q;
        if (i10 == iArr.length) {
            this.Q = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.Q;
        int i11 = this.R;
        this.R = i11 + 1;
        iArr2[i11] = 3;
        this.P.write(123);
    }

    public final void j(int i10, int i11, char c10) {
        int u10 = u();
        if (u10 != i11 && u10 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.V == null) {
            this.R--;
            if (u10 == i11) {
                o();
            }
            this.P.write(c10);
            return;
        }
        throw new IllegalStateException("Dangling name: " + this.V);
    }

    public void l() {
        j(1, 2, ']');
    }

    public void m() {
        j(3, 5, '}');
    }

    public void n(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.V == null) {
            if (this.R != 0) {
                this.V = str;
                return;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public c p() {
        if (this.V != null) {
            if (this.W) {
                I();
            } else {
                this.V = null;
                return this;
            }
        }
        c();
        this.P.write("null");
        return this;
    }

    public final int u() {
        int i10 = this.R;
        if (i10 != 0) {
            return this.Q[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(java.lang.String r8) {
        /*
            r7 = this;
            boolean r0 = r7.U
            if (r0 == 0) goto L7
            java.lang.String[] r0 = z6.c.Z
            goto L9
        L7:
            java.lang.String[] r0 = z6.c.Y
        L9:
            java.io.Writer r7 = r7.P
            r1 = 34
            r7.write(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r2) goto L41
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L3e
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L3e
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L39
            int r6 = r3 - r4
            r7.write(r8, r4, r6)
        L39:
            r7.write(r5)
            int r4 = r3 + 1
        L3e:
            int r3 = r3 + 1
            goto L16
        L41:
            if (r4 >= r2) goto L47
            int r2 = r2 - r4
            r7.write(r8, r4, r2)
        L47:
            r7.write(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.c.v(java.lang.String):void");
    }

    public void y(double d10) {
        I();
        if (!this.T && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
        }
        c();
        this.P.append((CharSequence) Double.toString(d10));
    }

    public void z(long j7) {
        I();
        c();
        this.P.write(Long.toString(j7));
    }

    public final void o() {
    }
}
