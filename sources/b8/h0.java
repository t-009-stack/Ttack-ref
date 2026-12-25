package b8;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f912a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f913b;

    /* renamed from: c, reason: collision with root package name */
    public int f914c;

    /* renamed from: d, reason: collision with root package name */
    public int f915d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public Object f916f;

    public /* synthetic */ h0() {
    }

    public void a(int i10, int i11) {
        long b10 = i4.f0.b(i10, i11);
        ((b) this.f916f).l(i10, i11, BuildConfig.FLAVOR);
        long Y = f2.g.Y(i4.f0.b(this.f913b, this.f914c), b10);
        q(i4.o0.f(Y));
        p(i4.o0.e(Y));
        int i12 = this.f915d;
        if (i12 != -1) {
            long Y2 = f2.g.Y(i4.f0.b(i12, this.e), b10);
            if (i4.o0.c(Y2)) {
                this.f915d = -1;
                this.e = -1;
            } else {
                this.f915d = i4.o0.f(Y2);
                this.e = i4.o0.e(Y2);
            }
        }
    }

    public void b(int i10) {
        this.f913b = Math.max(this.f913b - i10, 0);
    }

    public boolean c(int i10, String str) {
        if (this.f913b - str.length() >= i10 && d(this.f913b, str)) {
            b(str.length());
            return true;
        }
        return false;
    }

    public boolean d(int i10, String str) {
        s8.j.f("suffix", str);
        int length = i10 - str.length();
        if (length < 0) {
            return false;
        }
        int length2 = str.length();
        for (int i11 = 0; i11 < length2; i11++) {
            if (((int[]) this.f916f)[length + i11] != str.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    public int e(int i10, String str, boolean z3) {
        int i11 = this.f913b;
        while (i10 < i11) {
            if (j0.b(((int[]) this.f916f)[i10], str) == z3) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public char f(int i10) {
        b bVar = (b) this.f916f;
        dc.a aVar = (dc.a) bVar.e;
        if (aVar == null) {
            return ((String) bVar.f869d).charAt(i10);
        }
        if (i10 < bVar.f867b) {
            return ((String) bVar.f869d).charAt(i10);
        }
        int c10 = aVar.f2998b - aVar.c();
        int i11 = bVar.f867b;
        if (i10 < c10 + i11) {
            int i12 = i10 - i11;
            int i13 = aVar.f2999c;
            if (i12 < i13) {
                return ((char[]) aVar.e)[i12];
            }
            return ((char[]) aVar.e)[(i12 - i13) + aVar.f3000d];
        }
        return ((String) bVar.f869d).charAt(i10 - ((c10 - bVar.f868c) + i11));
    }

    public i4.o0 g() {
        int i10 = this.f915d;
        if (i10 != -1) {
            return new i4.o0(i4.f0.b(i10, this.e));
        }
        return null;
    }

    public String h() {
        return new String((int[]) this.f916f, 0, this.f913b);
    }

    public String i(String[] strArr, int i10) {
        s8.j.f("suffixes", strArr);
        String str = null;
        int i11 = 0;
        for (String str2 : strArr) {
            if (str2.length() > i11 && this.f913b - str2.length() >= i10 && d(this.f913b, str2)) {
                i11 = str2.length();
                str = str2;
            }
        }
        return str;
    }

    public void j() {
        int i10 = this.f913b;
        for (int i11 = 0; i11 < i10; i11++) {
            int[] iArr = (int[]) this.f916f;
            int i12 = iArr[i11];
            if (65 <= i12 && i12 < 91) {
                iArr[i11] = i12 + 32;
            }
        }
    }

    public int k(int i10, String str) {
        while (i10 < this.f913b && !j0.b(((int[]) this.f916f)[i10], str)) {
            i10++;
        }
        while (i10 < this.f913b && j0.b(((int[]) this.f916f)[i10], str)) {
            i10++;
        }
        return Math.min(i10 + 1, this.f913b);
    }

    public void l(int i10, String str) {
        s8.j.f("new", str);
        b(i10);
        int length = str.length() + this.f913b;
        int[] iArr = (int[]) this.f916f;
        if (length > iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, str.length() + this.f913b);
            s8.j.e("copyOf(...)", copyOf);
            this.f916f = copyOf;
        }
        int length2 = str.length();
        for (int i11 = 0; i11 < length2; i11++) {
            char charAt = str.charAt(i11);
            int[] iArr2 = (int[]) this.f916f;
            int i12 = this.f913b;
            this.f913b = i12 + 1;
            iArr2[i12] = charAt;
        }
    }

    public void m(int i10, int i11, String str) {
        b bVar = (b) this.f916f;
        if (i10 >= 0 && i10 <= bVar.b()) {
            if (i11 >= 0 && i11 <= bVar.b()) {
                if (i10 <= i11) {
                    bVar.l(i10, i11, str);
                    q(str.length() + i10);
                    p(str.length() + i10);
                    this.f915d = -1;
                    this.e = -1;
                    return;
                }
                throw new IllegalArgumentException(e2.a.g(i10, i11, "Do not set reversed range: ", " > "));
            }
            StringBuilder l10 = e2.a.l(i11, "end (", ") offset is outside of text region ");
            l10.append(bVar.b());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        StringBuilder l11 = e2.a.l(i10, "start (", ") offset is outside of text region ");
        l11.append(bVar.b());
        throw new IndexOutOfBoundsException(l11.toString());
    }

    public void n(int i10, int i11) {
        b bVar = (b) this.f916f;
        if (i10 >= 0 && i10 <= bVar.b()) {
            if (i11 >= 0 && i11 <= bVar.b()) {
                if (i10 < i11) {
                    this.f915d = i10;
                    this.e = i11;
                    return;
                }
                throw new IllegalArgumentException(e2.a.g(i10, i11, "Do not set reversed or empty range: ", " > "));
            }
            StringBuilder l10 = e2.a.l(i11, "end (", ") offset is outside of text region ");
            l10.append(bVar.b());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        StringBuilder l11 = e2.a.l(i10, "start (", ") offset is outside of text region ");
        l11.append(bVar.b());
        throw new IndexOutOfBoundsException(l11.toString());
    }

    public void o(int i10, int i11) {
        b bVar = (b) this.f916f;
        if (i10 >= 0 && i10 <= bVar.b()) {
            if (i11 >= 0 && i11 <= bVar.b()) {
                if (i10 <= i11) {
                    q(i10);
                    p(i11);
                    return;
                }
                throw new IllegalArgumentException(e2.a.g(i10, i11, "Do not set reversed range: ", " > "));
            }
            StringBuilder l10 = e2.a.l(i11, "end (", ") offset is outside of text region ");
            l10.append(bVar.b());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        StringBuilder l11 = e2.a.l(i10, "start (", ") offset is outside of text region ");
        l11.append(bVar.b());
        throw new IndexOutOfBoundsException(l11.toString());
    }

    public void p(int i10) {
        boolean z3;
        if (i10 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            o4.a.a("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.f914c = i10;
    }

    public void q(int i10) {
        boolean z3;
        if (i10 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            o4.a.a("Cannot set selectionStart to a negative value: " + i10);
        }
        this.f913b = i10;
    }

    public String toString() {
        switch (this.f912a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((b) this.f916f).toString();
            default:
                return super.toString();
        }
    }

    public h0(i4.g gVar, long j7) {
        String str = gVar.Q;
        b bVar = new b();
        bVar.f869d = str;
        bVar.f867b = -1;
        bVar.f868c = -1;
        this.f916f = bVar;
        this.f913b = i4.o0.f(j7);
        this.f914c = i4.o0.e(j7);
        this.f915d = -1;
        this.e = -1;
        int f10 = i4.o0.f(j7);
        int e = i4.o0.e(j7);
        if (f10 >= 0 && f10 <= str.length()) {
            if (e < 0 || e > str.length()) {
                StringBuilder l10 = e2.a.l(e, "end (", ") offset is outside of text region ");
                l10.append(str.length());
                throw new IndexOutOfBoundsException(l10.toString());
            }
            if (f10 > e) {
                throw new IllegalArgumentException(e2.a.g(f10, e, "Do not set reversed range: ", " > "));
            }
            return;
        }
        StringBuilder l11 = e2.a.l(f10, "start (", ") offset is outside of text region ");
        l11.append(str.length());
        throw new IndexOutOfBoundsException(l11.toString());
    }
}
