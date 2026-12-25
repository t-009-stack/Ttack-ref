package s9;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.zl;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final j f8517a = new Object();

    public static final g a(String str, Number number) {
        return new g("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) h(str, -1)), 1);
    }

    public static final g b(int i10, CharSequence charSequence, String str) {
        s8.j.f("message", str);
        s8.j.f("input", charSequence);
        String str2 = str + "\nJSON input: " + ((Object) h(charSequence, i10));
        s8.j.f("message", str2);
        if (i10 >= 0) {
            str2 = "Unexpected JSON token at offset " + i10 + ": " + str2;
        }
        return new g(str2, 0);
    }

    public static final o9.e c(o9.e eVar, t6.e eVar2) {
        s8.j.f("<this>", eVar);
        s8.j.f("module", eVar2);
        if (s8.j.b(eVar.c(), o9.g.f7128h)) {
            f2.f.p(eVar);
            return eVar;
        }
        if (eVar.f()) {
            return c(eVar.j(0), eVar2);
        }
        return eVar;
    }

    public static final byte d(char c10) {
        if (c10 < '~') {
            return c.f8513b[c10];
        }
        return (byte) 0;
    }

    public static final int e(o9.e eVar, r9.c cVar, String str) {
        Object obj;
        s8.j.f("<this>", eVar);
        s8.j.f("json", cVar);
        s8.j.f("name", str);
        i(eVar, cVar);
        int a10 = eVar.a(str);
        if (a10 != -3 || !cVar.f8010a.f8029g) {
            return a10;
        }
        r0 r0Var = cVar.f8012c;
        zl zlVar = new zl(23, eVar, cVar);
        r0Var.getClass();
        r0Var.getClass();
        s8.j.f("descriptor", eVar);
        Map map = (Map) ((ConcurrentHashMap) r0Var.Q).get(eVar);
        j jVar = f8517a;
        Object obj2 = null;
        if (map != null) {
            obj = map.get(jVar);
        } else {
            obj = null;
        }
        if (obj != null) {
            obj2 = obj;
        }
        if (obj2 == null) {
            obj2 = zlVar.a();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) r0Var.Q;
            Object obj3 = concurrentHashMap.get(eVar);
            if (obj3 == null) {
                obj3 = new ConcurrentHashMap(2);
                concurrentHashMap.put(eVar, obj3);
            }
            ((Map) obj3).put(jVar, obj2);
        }
        Integer num = (Integer) ((Map) obj2).get(str);
        if (num == null) {
            return -3;
        }
        return num.intValue();
    }

    public static final boolean f(o9.e eVar, r9.c cVar) {
        s8.j.f("<this>", eVar);
        s8.j.f("json", cVar);
        if (!cVar.f8010a.f8025b) {
            List annotations = eVar.getAnnotations();
            if (annotations == null || !annotations.isEmpty()) {
                Iterator it = annotations.iterator();
                while (it.hasNext()) {
                    if (((Annotation) it.next()) instanceof r9.p) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static final void g(f3.g gVar, String str) {
        gVar.m(gVar.f3529b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final CharSequence h(CharSequence charSequence, int i10) {
        String str;
        s8.j.f("<this>", charSequence);
        if (charSequence.length() >= 200) {
            String str2 = ".....";
            if (i10 == -1) {
                int length = charSequence.length() - 60;
                if (length > 0) {
                    return "....." + charSequence.subSequence(length, charSequence.length()).toString();
                }
            } else {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                if (i11 > 0) {
                    str = ".....";
                } else {
                    str = BuildConfig.FLAVOR;
                }
                if (i12 >= charSequence.length()) {
                    str2 = BuildConfig.FLAVOR;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                if (i11 < 0) {
                    i11 = 0;
                }
                int length2 = charSequence.length();
                if (i12 > length2) {
                    i12 = length2;
                }
                sb2.append(charSequence.subSequence(i11, i12).toString());
                sb2.append(str2);
                return sb2.toString();
            }
        }
        return charSequence;
    }

    public static final void i(o9.e eVar, r9.c cVar) {
        s8.j.f("<this>", eVar);
        s8.j.f("json", cVar);
        s8.j.b(eVar.c(), o9.i.f7130h);
    }

    public static final r j(o9.e eVar, r9.c cVar) {
        s8.j.f("desc", eVar);
        f2.h c10 = eVar.c();
        if (c10 instanceof o9.b) {
            return r.U;
        }
        if (s8.j.b(c10, o9.i.f7131i)) {
            return r.S;
        }
        if (s8.j.b(c10, o9.i.f7132j)) {
            o9.e c11 = c(eVar.j(0), cVar.f8011b);
            f2.h c12 = c11.c();
            if (!(c12 instanceof o9.d) && !s8.j.b(c12, o9.h.f7129h)) {
                throw new g("Value of type '" + c11.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + c11.c() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.", 1);
            }
            return r.T;
        }
        return r.R;
    }

    public static final void k(f3.g gVar, Number number) {
        f3.g.n(gVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
        throw null;
    }

    public static final String l(byte b10) {
        if (b10 == 1) {
            return "quotation mark '\"'";
        }
        if (b10 == 2) {
            return "string escape sequence '\\'";
        }
        if (b10 == 4) {
            return "comma ','";
        }
        if (b10 == 5) {
            return "colon ':'";
        }
        if (b10 == 6) {
            return "start of the object '{'";
        }
        if (b10 == 7) {
            return "end of the object '}'";
        }
        if (b10 == 8) {
            return "start of the array '['";
        }
        if (b10 == 9) {
            return "end of the array ']'";
        }
        if (b10 == 10) {
            return "end of the input";
        }
        if (b10 == Byte.MAX_VALUE) {
            return "invalid token";
        }
        return "valid token";
    }
}
