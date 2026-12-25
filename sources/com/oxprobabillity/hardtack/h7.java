package com.oxprobabillity.hardtack;

import android.app.Application;
import com.github.luben.zstd.BuildConfig;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h7 {

    /* renamed from: a, reason: collision with root package name */
    public static HardtackApp f1717a;

    /* renamed from: b, reason: collision with root package name */
    public static final i9.d f1718b;

    /* renamed from: c, reason: collision with root package name */
    public static final r9.q f1719c;

    /* renamed from: d, reason: collision with root package name */
    public static final a9.l f1720d;

    /* JADX WARN: Type inference failed for: r1v5, types: [r9.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [r9.c, r9.q] */
    static {
        d9.d1 d1Var = new d9.d1(null);
        k9.e eVar = d9.j0.f2961a;
        f1718b = d9.z.a(f2.f.H(d1Var, i9.n.f4879a.U));
        r9.b bVar = r9.c.f8009d;
        s8.j.f("from", bVar);
        ?? obj = new Object();
        r9.j jVar = bVar.f8010a;
        obj.f8020a = jVar.f8024a;
        obj.f8021b = jVar.f8027d;
        obj.f8022c = jVar.f8025b;
        obj.f8023d = jVar.f8026c;
        String str = jVar.e;
        String str2 = jVar.f8028f;
        r9.a aVar = jVar.f8030h;
        boolean z3 = jVar.f8029g;
        t6.e eVar2 = bVar.f8011b;
        obj.f8022c = true;
        obj.f8020a = true;
        obj.f8021b = false;
        obj.f8023d = true;
        if (s8.j.b(str, "    ")) {
            r9.j jVar2 = new r9.j(obj.f8020a, obj.f8022c, obj.f8023d, obj.f8021b, str, str2, z3, aVar);
            s8.j.f("module", eVar2);
            ?? cVar = new r9.c(jVar2, eVar2);
            if (!eVar2.equals(t9.a.f8613a)) {
                r9.a aVar2 = r9.a.P;
            }
            f1719c = cVar;
            f1720d = new a9.l("[\\p{Mn}&&[^\\u0900-\\u097F\\u3099\\u309A]]");
            return;
        }
        throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
    }

    public static final cc.a a(String str, boolean z3) {
        return new cc.a(str, new e7(0, z3), new s6(23), new s6(24));
    }

    public static final cc.a b(String str, double d10) {
        return new cc.a(str, new g6(d10, 2), new s6(21), new s6(22));
    }

    public static final cc.a c(String str, r8.a aVar) {
        return new cc.a(str, aVar, new s6(25), new s6(26));
    }

    public static final cc.a d(final long j7, String str) {
        return new cc.a(str, new r8.a() { // from class: com.oxprobabillity.hardtack.f7
            @Override // r8.a
            public final Object a() {
                return Long.valueOf(j7);
            }
        }, new s6(29), new g7(0));
    }

    public static final String e(String str, Object... objArr) {
        Locale locale = Locale.ENGLISH;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final String f(String str) {
        Normalizer.Form form;
        s8.j.f("<this>", str);
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        s8.j.e("toLowerCase(...)", lowerCase);
        int i10 = 0;
        for (int i11 = 0; i11 < lowerCase.length(); i11++) {
            if (lowerCase.charAt(i11) >= 128) {
                while (true) {
                    if (i10 < lowerCase.length()) {
                        char charAt = lowerCase.charAt(i10);
                        if (65280 <= charAt && charAt < 65520) {
                            form = Normalizer.Form.NFKD;
                            break;
                        }
                        i10++;
                    } else {
                        form = Normalizer.Form.NFD;
                        break;
                    }
                }
                String normalize = Normalizer.normalize(lowerCase, form);
                s8.j.e("normalize(...)", normalize);
                a9.l lVar = f1720d;
                lVar.getClass();
                String replaceAll = ((Pattern) lVar.Q).matcher(normalize).replaceAll(BuildConfig.FLAVOR);
                s8.j.e("replaceAll(...)", replaceAll);
                String normalize2 = Normalizer.normalize(replaceAll, Normalizer.Form.NFC);
                s8.j.e("normalize(...)", normalize2);
                return normalize2;
            }
        }
        return lowerCase;
    }

    public static final Application g() {
        HardtackApp hardtackApp = f1717a;
        if (hardtackApp != null) {
            return hardtackApp;
        }
        s8.j.k("app");
        throw null;
    }

    public static final String h(long j7) {
        double d10 = j7;
        if (d10 >= 1.0E12d) {
            return e9.F1("{0} TB", new Object[]{e9.q1(d10 / 1.0E12d, 1)}, null, null, 28);
        }
        if (d10 >= 1.0E11d) {
            return e9.F1("{0} GB", new Object[]{e9.q1(d10 / 1.0E9d, 0)}, null, null, 28);
        }
        if (d10 >= 1.0E9d) {
            return e9.F1("{0} GB", new Object[]{e9.q1(d10 / 1.0E9d, 1)}, null, null, 28);
        }
        if (d10 >= 1000000.0d) {
            return e9.F1("{0} MB", new Object[]{e9.q1(d10 / 1000000.0d, 0)}, null, null, 28);
        }
        if (d10 >= 1000.0d) {
            return e9.F1("{0} KB", new Object[]{e9.q1(d10 / 1000.0d, 0)}, null, null, 28);
        }
        return e9.F1("{0} B", new Object[]{Long.valueOf(j7)}, null, null, 28);
    }

    public static final String i(Throwable th) {
        if (th instanceof bj) {
            String message = th.getMessage();
            s8.j.c(message);
            return message;
        }
        if (!(th instanceof UnknownHostException) && !(th instanceof ConnectException)) {
            if (th instanceof SocketTimeoutException) {
                return e9.F1("The server took too long to answer.", new Object[0], null, null, 28);
            }
            String message2 = th.getMessage();
            if (message2 != null) {
                if (a9.n.h0(message2)) {
                    message2 = null;
                }
                if (message2 != null) {
                    return message2;
                }
            }
            return e9.F1("Something went wrong.", new Object[0], null, null, 28);
        }
        return e9.F1("No internet connection.", new Object[0], null, null, 28);
    }
}
