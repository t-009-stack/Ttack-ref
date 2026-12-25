package z6;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class b implements Closeable {
    public final Reader P;
    public long X;
    public int Y;
    public String Z;

    /* renamed from: a0, reason: collision with root package name */
    public int[] f10617a0;

    /* renamed from: c0, reason: collision with root package name */
    public String[] f10619c0;

    /* renamed from: d0, reason: collision with root package name */
    public int[] f10620d0;
    public boolean Q = false;
    public final char[] R = new char[1024];
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public int V = 0;
    public int W = 0;

    /* renamed from: b0, reason: collision with root package name */
    public int f10618b0 = 1;

    /* JADX WARN: Type inference failed for: r0v0, types: [z6.a, java.lang.Object] */
    static {
        a.f10616a = new Object();
    }

    public b(Reader reader) {
        int[] iArr = new int[32];
        this.f10617a0 = iArr;
        iArr[0] = 6;
        this.f10619c0 = new String[32];
        this.f10620d0 = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.P = reader;
    }

    public boolean A() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 5) {
            this.W = 0;
            int[] iArr = this.f10620d0;
            int i11 = this.f10618b0 - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (i10 == 6) {
            this.W = 0;
            int[] iArr2 = this.f10620d0;
            int i12 = this.f10618b0 - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + e2.a.v(O()) + z());
    }

    public double C() {
        char c10;
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 15) {
            this.W = 0;
            int[] iArr = this.f10620d0;
            int i11 = this.f10618b0 - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.X;
        }
        if (i10 == 16) {
            this.Z = new String(this.R, this.S, this.Y);
            this.S += this.Y;
        } else if (i10 != 8 && i10 != 9) {
            if (i10 == 10) {
                this.Z = N();
            } else if (i10 != 11) {
                throw new IllegalStateException("Expected a double but was " + e2.a.v(O()) + z());
            }
        } else {
            if (i10 == 8) {
                c10 = '\'';
            } else {
                c10 = '\"';
            }
            this.Z = L(c10);
        }
        this.W = 11;
        double parseDouble = Double.parseDouble(this.Z);
        if (!this.Q && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new IOException("JSON forbids NaN and infinities: " + parseDouble + z());
        }
        this.Z = null;
        this.W = 0;
        int[] iArr2 = this.f10620d0;
        int i12 = this.f10618b0 - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return parseDouble;
    }

    public int E() {
        char c10;
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 15) {
            long j7 = this.X;
            int i11 = (int) j7;
            if (j7 == i11) {
                this.W = 0;
                int[] iArr = this.f10620d0;
                int i12 = this.f10618b0 - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new NumberFormatException("Expected an int but was " + this.X + z());
        }
        if (i10 == 16) {
            this.Z = new String(this.R, this.S, this.Y);
            this.S += this.Y;
        } else {
            if (i10 != 8 && i10 != 9 && i10 != 10) {
                throw new IllegalStateException("Expected an int but was " + e2.a.v(O()) + z());
            }
            if (i10 == 10) {
                this.Z = N();
            } else {
                if (i10 == 8) {
                    c10 = '\'';
                } else {
                    c10 = '\"';
                }
                this.Z = L(c10);
            }
            try {
                int parseInt = Integer.parseInt(this.Z);
                this.W = 0;
                int[] iArr2 = this.f10620d0;
                int i13 = this.f10618b0 - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.W = 11;
        double parseDouble = Double.parseDouble(this.Z);
        int i14 = (int) parseDouble;
        if (i14 == parseDouble) {
            this.Z = null;
            this.W = 0;
            int[] iArr3 = this.f10620d0;
            int i15 = this.f10618b0 - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        }
        throw new NumberFormatException("Expected an int but was " + this.Z + z());
    }

    public long G() {
        char c10;
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 15) {
            this.W = 0;
            int[] iArr = this.f10620d0;
            int i11 = this.f10618b0 - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.X;
        }
        if (i10 == 16) {
            this.Z = new String(this.R, this.S, this.Y);
            this.S += this.Y;
        } else {
            if (i10 != 8 && i10 != 9 && i10 != 10) {
                throw new IllegalStateException("Expected a long but was " + e2.a.v(O()) + z());
            }
            if (i10 == 10) {
                this.Z = N();
            } else {
                if (i10 == 8) {
                    c10 = '\'';
                } else {
                    c10 = '\"';
                }
                this.Z = L(c10);
            }
            try {
                long parseLong = Long.parseLong(this.Z);
                this.W = 0;
                int[] iArr2 = this.f10620d0;
                int i12 = this.f10618b0 - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.W = 11;
        double parseDouble = Double.parseDouble(this.Z);
        long j7 = (long) parseDouble;
        if (j7 == parseDouble) {
            this.Z = null;
            this.W = 0;
            int[] iArr3 = this.f10620d0;
            int i13 = this.f10618b0 - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return j7;
        }
        throw new NumberFormatException("Expected a long but was " + this.Z + z());
    }

    public String I() {
        String L;
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 14) {
            L = N();
        } else if (i10 == 12) {
            L = L('\'');
        } else if (i10 == 13) {
            L = L('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + e2.a.v(O()) + z());
        }
        this.W = 0;
        this.f10619c0[this.f10618b0 - 1] = L;
        return L;
    }

    public final int J(boolean z3) {
        char c10;
        int i10 = this.S;
        int i11 = this.T;
        while (true) {
            if (i10 == i11) {
                this.S = i10;
                if (!n(1)) {
                    if (!z3) {
                        return -1;
                    }
                    throw new EOFException("End of input" + z());
                }
                i10 = this.S;
                i11 = this.T;
            }
            int i12 = i10 + 1;
            char[] cArr = this.R;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.U++;
                this.V = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.S = i12;
                    if (i12 == i11) {
                        this.S = i10;
                        boolean n9 = n(2);
                        this.S++;
                        if (!n9) {
                            break;
                        }
                    }
                    g();
                    int i13 = this.S;
                    char c11 = cArr[i13];
                    if (c11 != '*') {
                        if (c11 != '/') {
                            break;
                        }
                        this.S = i13 + 1;
                        S();
                        i10 = this.S;
                        i11 = this.T;
                    } else {
                        this.S = i13 + 1;
                        while (true) {
                            if (this.S + 2 > this.T && !n(2)) {
                                V("Unterminated comment");
                                throw null;
                            }
                            int i14 = this.S;
                            if (cArr[i14] == '\n') {
                                this.U++;
                                this.V = i14 + 1;
                            } else {
                                for (int i15 = 0; i15 < 2; i15++) {
                                    if (cArr[this.S + i15] != "*/".charAt(i15)) {
                                        break;
                                    }
                                }
                                i10 = this.S + 2;
                                i11 = this.T;
                                break;
                            }
                            this.S++;
                        }
                    }
                } else if (c10 == '#') {
                    this.S = i12;
                    g();
                    S();
                    i10 = this.S;
                    i11 = this.T;
                } else {
                    this.S = i12;
                    return c10;
                }
            }
            i10 = i12;
        }
        return c10;
    }

    public void K() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 7) {
            this.W = 0;
            int[] iArr = this.f10620d0;
            int i11 = this.f10618b0 - 1;
            iArr[i11] = iArr[i11] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + e2.a.v(O()) + z());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.S = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r1.append(r7, r3, r2 - r3);
        r10.S = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String L(char r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.S
            int r3 = r10.T
        L6:
            r4 = r3
            r3 = r2
        L8:
            r5 = 16
            r6 = 1
            char[] r7 = r10.R
            if (r2 >= r4) goto L5b
            int r8 = r2 + 1
            char r2 = r7[r2]
            if (r2 != r11) goto L29
            r10.S = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L21
            java.lang.String r10 = new java.lang.String
            r10.<init>(r7, r3, r8)
            return r10
        L21:
            r1.append(r7, r3, r8)
            java.lang.String r10 = r1.toString()
            return r10
        L29:
            r9 = 92
            if (r2 != r9) goto L4e
            r10.S = r8
            int r8 = r8 - r3
            int r2 = r8 + (-1)
            if (r1 != 0) goto L3f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r5)
            r1.<init>(r4)
        L3f:
            r1.append(r7, r3, r2)
            char r2 = r10.Q()
            r1.append(r2)
            int r2 = r10.S
            int r3 = r10.T
            goto L6
        L4e:
            r5 = 10
            if (r2 != r5) goto L59
            int r2 = r10.U
            int r2 = r2 + r6
            r10.U = r2
            r10.V = r8
        L59:
            r2 = r8
            goto L8
        L5b:
            if (r1 != 0) goto L6b
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6b:
            int r4 = r2 - r3
            r1.append(r7, r3, r4)
            r10.S = r2
            boolean r2 = r10.n(r6)
            if (r2 == 0) goto L79
            goto L2
        L79:
            java.lang.String r11 = "Unterminated string"
            r10.V(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.b.L(char):java.lang.String");
    }

    public String M() {
        String str;
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 10) {
            str = N();
        } else if (i10 == 8) {
            str = L('\'');
        } else if (i10 == 9) {
            str = L('\"');
        } else if (i10 == 11) {
            str = this.Z;
            this.Z = null;
        } else if (i10 == 15) {
            str = Long.toString(this.X);
        } else if (i10 == 16) {
            str = new String(this.R, this.S, this.Y);
            this.S += this.Y;
        } else {
            throw new IllegalStateException("Expected a string but was " + e2.a.v(O()) + z());
        }
        this.W = 0;
        int[] iArr = this.f10620d0;
        int i11 = this.f10618b0 - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String N() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r7.S
            int r4 = r3 + r2
            int r5 = r7.T
            char[] r6 = r7.R
            if (r4 >= r5) goto L4e
            int r3 = r3 + r2
            char r3 = r6[r3]
            r4 = 9
            if (r3 == r4) goto L5a
            r4 = 10
            if (r3 == r4) goto L5a
            r4 = 12
            if (r3 == r4) goto L5a
            r4 = 13
            if (r3 == r4) goto L5a
            r4 = 32
            if (r3 == r4) goto L5a
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5a
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5a
            r4 = 58
            if (r3 == r4) goto L5a
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5a;
                case 92: goto L4a;
                case 93: goto L5a;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r7.g()
            goto L5a
        L4e:
            int r3 = r6.length
            if (r2 >= r3) goto L5c
            int r3 = r2 + 1
            boolean r3 = r7.n(r3)
            if (r3 == 0) goto L5a
            goto L3
        L5a:
            r1 = r2
            goto L7a
        L5c:
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L69:
            int r3 = r7.S
            r0.append(r6, r3, r2)
            int r3 = r7.S
            int r3 = r3 + r2
            r7.S = r3
            r2 = 1
            boolean r2 = r7.n(r2)
            if (r2 != 0) goto L2
        L7a:
            if (r0 != 0) goto L84
            java.lang.String r0 = new java.lang.String
            int r2 = r7.S
            r0.<init>(r6, r2, r1)
            goto L8d
        L84:
            int r2 = r7.S
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L8d:
            int r2 = r7.S
            int r2 = r2 + r1
            r7.S = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.b.N():java.lang.String");
    }

    public int O() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return 3;
            case Logger.VERBOSE /* 2 */:
                return 4;
            case Logger.DEBUG /* 3 */:
                return 1;
            case Logger.INFO /* 4 */:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case j1.d.f4947d /* 9 */:
            case j1.d.f4948f /* 10 */:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case j1.d.f4950h /* 15 */:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void P(int i10) {
        int i11 = this.f10618b0;
        int[] iArr = this.f10617a0;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f10617a0 = Arrays.copyOf(iArr, i12);
            this.f10620d0 = Arrays.copyOf(this.f10620d0, i12);
            this.f10619c0 = (String[]) Arrays.copyOf(this.f10619c0, i12);
        }
        int[] iArr2 = this.f10617a0;
        int i13 = this.f10618b0;
        this.f10618b0 = i13 + 1;
        iArr2[i13] = i10;
    }

    public final char Q() {
        int i10;
        if (this.S == this.T && !n(1)) {
            V("Unterminated escape sequence");
            throw null;
        }
        int i11 = this.S;
        int i12 = i11 + 1;
        this.S = i12;
        char[] cArr = this.R;
        char c10 = cArr[i11];
        if (c10 != '\n') {
            if (c10 != '\"' && c10 != '\'' && c10 != '/' && c10 != '\\') {
                if (c10 != 'b') {
                    if (c10 != 'f') {
                        if (c10 == 'n') {
                            return '\n';
                        }
                        if (c10 != 'r') {
                            if (c10 != 't') {
                                if (c10 == 'u') {
                                    if (i11 + 5 > this.T && !n(4)) {
                                        V("Unterminated escape sequence");
                                        throw null;
                                    }
                                    int i13 = this.S;
                                    int i14 = i13 + 4;
                                    char c11 = 0;
                                    while (i13 < i14) {
                                        char c12 = cArr[i13];
                                        char c13 = (char) (c11 << 4);
                                        if (c12 >= '0' && c12 <= '9') {
                                            i10 = c12 - '0';
                                        } else if (c12 >= 'a' && c12 <= 'f') {
                                            i10 = c12 - 'W';
                                        } else if (c12 >= 'A' && c12 <= 'F') {
                                            i10 = c12 - '7';
                                        } else {
                                            throw new NumberFormatException("\\u".concat(new String(cArr, this.S, 4)));
                                        }
                                        c11 = (char) (i10 + c13);
                                        i13++;
                                    }
                                    this.S += 4;
                                    return c11;
                                }
                                V("Invalid escape sequence");
                                throw null;
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return c10;
        }
        this.U++;
        this.V = i12;
        return c10;
    }

    public final void R(char c10) {
        do {
            int i10 = this.S;
            int i11 = this.T;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = this.R[i10];
                if (c11 == c10) {
                    this.S = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.S = i12;
                    Q();
                    i10 = this.S;
                    i11 = this.T;
                } else {
                    if (c11 == '\n') {
                        this.U++;
                        this.V = i12;
                    }
                    i10 = i12;
                }
            }
            this.S = i10;
        } while (n(1));
        V("Unterminated string");
        throw null;
    }

    public final void S() {
        char c10;
        do {
            if (this.S < this.T || n(1)) {
                int i10 = this.S;
                int i11 = i10 + 1;
                this.S = i11;
                c10 = this.R[i10];
                if (c10 == '\n') {
                    this.U++;
                    this.V = i11;
                    return;
                }
            } else {
                return;
            }
        } while (c10 != '\r');
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:242)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public final void T() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.S
            int r2 = r1 + r0
            int r3 = r4.T
            if (r2 >= r3) goto L51
            char[] r2 = r4.R
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.g()
        L4b:
            int r1 = r4.S
            int r1 = r1 + r0
            r4.S = r1
            return
        L51:
            int r1 = r1 + r0
            r4.S = r1
            r0 = 1
            boolean r0 = r4.n(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.b.T():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    public void U() {
        int i10 = 0;
        do {
            int i11 = this.W;
            if (i11 == 0) {
                i11 = j();
            }
            switch (i11) {
                case BuildConfig.VERSION_CODE /* 1 */:
                    P(3);
                    i10++;
                    this.W = 0;
                    break;
                case Logger.VERBOSE /* 2 */:
                    if (i10 == 0) {
                        this.f10619c0[this.f10618b0 - 1] = null;
                    }
                    this.f10618b0--;
                    i10--;
                    this.W = 0;
                    break;
                case Logger.DEBUG /* 3 */:
                    P(1);
                    i10++;
                    this.W = 0;
                    break;
                case Logger.INFO /* 4 */:
                    this.f10618b0--;
                    i10--;
                    this.W = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case j1.d.f4950h /* 15 */:
                default:
                    this.W = 0;
                    break;
                case 8:
                    R('\'');
                    this.W = 0;
                    break;
                case j1.d.f4947d /* 9 */:
                    R('\"');
                    this.W = 0;
                    break;
                case j1.d.f4948f /* 10 */:
                    T();
                    this.W = 0;
                    break;
                case 12:
                    R('\'');
                    if (i10 == 0) {
                        this.f10619c0[this.f10618b0 - 1] = "<skipped>";
                    }
                    this.W = 0;
                    break;
                case 13:
                    R('\"');
                    if (i10 == 0) {
                        this.f10619c0[this.f10618b0 - 1] = "<skipped>";
                    }
                    this.W = 0;
                    break;
                case 14:
                    T();
                    if (i10 == 0) {
                        this.f10619c0[this.f10618b0 - 1] = "<skipped>";
                    }
                    this.W = 0;
                    break;
                case 16:
                    this.S += this.Y;
                    this.W = 0;
                    break;
                case 17:
                    return;
            }
        } while (i10 > 0);
        int[] iArr = this.f10620d0;
        int i12 = this.f10618b0 - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    public final void V(String str) {
        throw new IOException(str + z());
    }

    public void c() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 3) {
            P(1);
            this.f10620d0[this.f10618b0 - 1] = 0;
            this.W = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + e2.a.v(O()) + z());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.W = 0;
        this.f10617a0[0] = 8;
        this.f10618b0 = 1;
        this.P.close();
    }

    public void e() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 1) {
            P(3);
            this.W = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + e2.a.v(O()) + z());
        }
    }

    public final void g() {
        if (this.Q) {
            return;
        }
        V("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x020f, code lost:
    
        if (y(r12) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01a0, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0212, code lost:
    
        if (r5 != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0214, code lost:
    
        if (r10 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x021a, code lost:
    
        if (r1 != Long.MIN_VALUE) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x021c, code lost:
    
        if (r17 == 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0223, code lost:
    
        if (r1 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0225, code lost:
    
        if (r17 != 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0227, code lost:
    
        if (r17 == 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022a, code lost:
    
        r1 = -r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022b, code lost:
    
        r24.X = r1;
        r24.S += r7;
        r9 = 15;
        r24.W = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x021f, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0237, code lost:
    
        if (r5 == r13) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x023a, code lost:
    
        if (r5 == 4) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023d, code lost:
    
        if (r5 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x023f, code lost:
    
        r24.Y = r7;
        r9 = 16;
        r24.W = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0267 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j() {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.b.j():int");
    }

    public void l() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 4) {
            int i11 = this.f10618b0;
            this.f10618b0 = i11 - 1;
            int[] iArr = this.f10620d0;
            int i12 = i11 - 2;
            iArr[i12] = iArr[i12] + 1;
            this.W = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + e2.a.v(O()) + z());
    }

    public void m() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 == 2) {
            int i11 = this.f10618b0;
            int i12 = i11 - 1;
            this.f10618b0 = i12;
            this.f10619c0[i12] = null;
            int[] iArr = this.f10620d0;
            int i13 = i11 - 2;
            iArr[i13] = iArr[i13] + 1;
            this.W = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + e2.a.v(O()) + z());
    }

    public final boolean n(int i10) {
        int i11;
        int i12;
        int i13 = this.V;
        int i14 = this.S;
        this.V = i13 - i14;
        int i15 = this.T;
        char[] cArr = this.R;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.T = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.T = 0;
        }
        this.S = 0;
        do {
            int i17 = this.T;
            int read = this.P.read(cArr, i17, cArr.length - i17);
            if (read == -1) {
                return false;
            }
            i11 = this.T + read;
            this.T = i11;
            if (this.U == 0 && (i12 = this.V) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.S++;
                this.V = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    public String o() {
        return p(false);
    }

    public final String p(boolean z3) {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = 0;
        while (true) {
            int i11 = this.f10618b0;
            if (i10 < i11) {
                int i12 = this.f10617a0[i10];
                if (i12 != 1 && i12 != 2) {
                    if (i12 == 3 || i12 == 4 || i12 == 5) {
                        sb2.append('.');
                        String str = this.f10619c0[i10];
                        if (str != null) {
                            sb2.append(str);
                        }
                    }
                } else {
                    int i13 = this.f10620d0[i10];
                    if (z3 && i13 > 0 && i10 == i11 - 1) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                }
                i10++;
            } else {
                return sb2.toString();
            }
        }
    }

    public String toString() {
        return getClass().getSimpleName() + z();
    }

    public String u() {
        return p(true);
    }

    public boolean v() {
        int i10 = this.W;
        if (i10 == 0) {
            i10 = j();
        }
        if (i10 != 2 && i10 != 4 && i10 != 17) {
            return true;
        }
        return false;
    }

    public final boolean y(char c10) {
        if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
            if (c10 != '#') {
                if (c10 != ',') {
                    if (c10 != '/' && c10 != '=') {
                        if (c10 != '{' && c10 != '}' && c10 != ':') {
                            if (c10 != ';') {
                                switch (c10) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            g();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String z() {
        return " at line " + (this.U + 1) + " column " + ((this.S - this.V) + 1) + " path " + o();
    }
}
