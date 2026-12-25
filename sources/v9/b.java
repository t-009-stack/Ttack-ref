package v9;

import a9.l;
import a9.n;
import c8.r;
import d8.o;
import f2.f;
import ha.h;
import ha.i;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import s8.j;
import u9.k;
import u9.m;
import u9.t;
import u9.u;
import z.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f9108a;

    /* renamed from: b, reason: collision with root package name */
    public static final k f9109b = f.E(new String[0]);

    /* renamed from: c, reason: collision with root package name */
    public static final u f9110c;

    /* renamed from: d, reason: collision with root package name */
    public static final TimeZone f9111d;
    public static final l e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f9112f;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0114, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r2v2, types: [ha.f, ha.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ha.f, java.lang.Object] */
    static {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.b.<clinit>():void");
    }

    public static final boolean a(m mVar, m mVar2) {
        j.f("<this>", mVar);
        j.f("other", mVar2);
        if (j.b(mVar.f8900d, mVar2.f8900d) && mVar.e == mVar2.e && j.b(mVar.f8897a, mVar2.f8897a)) {
            return true;
        }
        return false;
    }

    public static final int b(long j7) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (j7 >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j7);
                if (millis <= 2147483647L) {
                    if (millis == 0 && j7 > 0) {
                        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
                    }
                    return (int) millis;
                }
                throw new IllegalArgumentException("timeout".concat(" too large.").toString());
            }
            throw new IllegalStateException("unit == null");
        }
        throw new IllegalStateException("timeout".concat(" < 0").toString());
    }

    public static final void c(long j7, long j9, long j10) {
        if ((j9 | j10) >= 0 && j9 <= j7 && j7 - j9 >= j10) {
        } else {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        j.f("<this>", closeable);
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        j.f("<this>", socket);
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (j.b(e11.getMessage(), "bio == null")) {
            } else {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i10, int i11, String str, String str2) {
        while (i10 < i11) {
            if (n.W(str2, str.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int g(String str, char c10, int i10, int i11) {
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final String h(String str, Object... objArr) {
        j.f("format", str);
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        j.f("<this>", strArr);
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                r i10 = j.i(strArr2);
                while (i10.hasNext()) {
                    if (comparator.compare(str, (String) i10.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(t tVar) {
        String a10 = tVar.U.a("Content-Length");
        if (a10 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(a10);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        j.f("elements", objArr);
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(c.K(Arrays.copyOf(objArr2, objArr2.length)));
        j.e("unmodifiableList(listOf(*elements.clone()))", unmodifiableList);
        return unmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (j.g(charAt, 31) <= 0 || j.g(charAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int m(int i10, int i11, String str) {
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                i10++;
            } else {
                return i10;
            }
        }
        return i11;
    }

    public static final int n(int i10, int i11, String str) {
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char charAt = str.charAt(i12);
                if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                    if (i12 == i10) {
                        break;
                    }
                    i12--;
                } else {
                    return i12 + 1;
                }
            }
        }
        return i10;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        j.f("other", strArr2);
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i10]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i10++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        j.f("name", str);
        if (!str.equalsIgnoreCase("Authorization") && !str.equalsIgnoreCase("Cookie") && !str.equalsIgnoreCase("Proxy-Authorization") && !str.equalsIgnoreCase("Set-Cookie")) {
            return false;
        }
        return true;
    }

    public static final int q(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        return -1;
    }

    public static final int r(h hVar) {
        j.f("<this>", hVar);
        return (hVar.readByte() & 255) | ((hVar.readByte() & 255) << 16) | ((hVar.readByte() & 255) << 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [ha.f, java.lang.Object] */
    public static final boolean s(ha.u uVar, int i10) {
        long j7;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        j.f("timeUnit", timeUnit);
        long nanoTime = System.nanoTime();
        if (uVar.d().e()) {
            j7 = uVar.d().c() - nanoTime;
        } else {
            j7 = Long.MAX_VALUE;
        }
        uVar.d().d(Math.min(j7, timeUnit.toNanos(i10)) + nanoTime);
        try {
            ?? obj = new Object();
            while (uVar.s(obj, 8192L) != -1) {
                obj.skip(obj.Q);
            }
            if (j7 == Long.MAX_VALUE) {
                uVar.d().a();
                return true;
            }
            uVar.d().d(nanoTime + j7);
            return true;
        } catch (InterruptedIOException unused) {
            if (j7 == Long.MAX_VALUE) {
                uVar.d().a();
                return false;
            }
            uVar.d().d(nanoTime + j7);
            return false;
        } catch (Throwable th) {
            if (j7 == Long.MAX_VALUE) {
                uVar.d().a();
            } else {
                uVar.d().d(nanoTime + j7);
            }
            throw th;
        }
    }

    public static final k t(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ba.b bVar = (ba.b) it.next();
            i iVar = bVar.f1075a;
            i iVar2 = bVar.f1076b;
            String h6 = iVar.h();
            String h10 = iVar2.h();
            arrayList.add(h6);
            arrayList.add(n.y0(h10).toString());
        }
        return new k((String[]) arrayList.toArray(new String[0]));
    }

    public static final String u(m mVar, boolean z3) {
        int i10;
        j.f("<this>", mVar);
        int i11 = mVar.e;
        String str = mVar.f8900d;
        if (n.V(str, ":", false)) {
            str = "[" + str + ']';
        }
        if (!z3) {
            String str2 = mVar.f8897a;
            j.f("scheme", str2);
            if (str2.equals("http")) {
                i10 = 80;
            } else if (str2.equals("https")) {
                i10 = 443;
            } else {
                i10 = -1;
            }
            if (i11 == i10) {
                return str;
            }
        }
        return str + ':' + i11;
    }

    public static final List v(List list) {
        j.f("<this>", list);
        List unmodifiableList = Collections.unmodifiableList(o.I0(list));
        j.e("unmodifiableList(toMutableList())", unmodifiableList);
        return unmodifiableList;
    }

    public static final int w(int i10, String str) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
                return i10;
            }
        }
        return i10;
    }

    public static final String x(int i10, int i11, String str) {
        int m10 = m(i10, i11, str);
        String substring = str.substring(m10, n(m10, i11, str));
        j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }
}
