package u9;

import com.github.luben.zstd.BuildConfig;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: j, reason: collision with root package name */
    public static final char[] f8896j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final String f8897a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8898b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8899c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8900d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final List f8901f;

    /* renamed from: g, reason: collision with root package name */
    public final String f8902g;

    /* renamed from: h, reason: collision with root package name */
    public final String f8903h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f8904i;

    public m(String str, String str2, String str3, String str4, int i10, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        s8.j.f("scheme", str);
        s8.j.f("host", str4);
        this.f8897a = str;
        this.f8898b = str2;
        this.f8899c = str3;
        this.f8900d = str4;
        this.e = i10;
        this.f8901f = arrayList2;
        this.f8902g = str5;
        this.f8903h = str6;
        this.f8904i = str.equals("https");
    }

    public final String a() {
        if (this.f8899c.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int length = this.f8897a.length() + 3;
        String str = this.f8903h;
        String substring = str.substring(a9.n.e0(str, ':', length, 4) + 1, a9.n.e0(str, '@', 0, 6));
        s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public final String b() {
        int length = this.f8897a.length() + 3;
        String str = this.f8903h;
        int e02 = a9.n.e0(str, '/', length, 4);
        String substring = str.substring(e02, v9.b.f(e02, str.length(), str, "?#"));
        s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public final ArrayList c() {
        int length = this.f8897a.length() + 3;
        String str = this.f8903h;
        int e02 = a9.n.e0(str, '/', length, 4);
        int f10 = v9.b.f(e02, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (e02 < f10) {
            int i10 = e02 + 1;
            int g5 = v9.b.g(str, '/', i10, f10);
            String substring = str.substring(i10, g5);
            s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
            arrayList.add(substring);
            e02 = g5;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f8901f == null) {
            return null;
        }
        String str = this.f8903h;
        int e02 = a9.n.e0(str, '?', 0, 6) + 1;
        String substring = str.substring(e02, v9.b.g(str, '#', e02, str.length()));
        s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public final String e() {
        if (this.f8898b.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int length = this.f8897a.length() + 3;
        String str = this.f8903h;
        String substring = str.substring(length, v9.b.f(length, str.length(), str, ":@"));
        s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof m) && s8.j.b(((m) obj).f8903h, this.f8903h)) {
            return true;
        }
        return false;
    }

    public final String f() {
        l lVar;
        try {
            lVar = new l();
            lVar.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            lVar = null;
        }
        s8.j.c(lVar);
        lVar.f8890b = b.b(BuildConfig.FLAVOR, 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        lVar.f8891c = b.b(BuildConfig.FLAVOR, 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return lVar.a().f8903h;
    }

    public final URI g() {
        int i10;
        ArrayList arrayList;
        String substring;
        String str;
        String str2;
        l lVar = new l();
        String str3 = this.f8897a;
        lVar.f8889a = str3;
        lVar.f8890b = e();
        lVar.f8891c = a();
        lVar.f8892d = this.f8900d;
        s8.j.f("scheme", str3);
        int i11 = -1;
        if (str3.equals("http")) {
            i10 = 80;
        } else if (str3.equals("https")) {
            i10 = 443;
        } else {
            i10 = -1;
        }
        int i12 = this.e;
        if (i12 != i10) {
            i11 = i12;
        }
        lVar.e = i11;
        ArrayList arrayList2 = lVar.f8893f;
        arrayList2.clear();
        arrayList2.addAll(c());
        String d10 = d();
        String str4 = null;
        if (d10 != null) {
            arrayList = b.f(b.b(d10, 0, 0, " \"'<>#", 211));
        } else {
            arrayList = null;
        }
        lVar.f8894g = arrayList;
        if (this.f8902g == null) {
            substring = null;
        } else {
            String str5 = this.f8903h;
            substring = str5.substring(a9.n.e0(str5, '#', 0, 6) + 1);
            s8.j.e("this as java.lang.String).substring(startIndex)", substring);
        }
        lVar.f8895h = substring;
        String str6 = lVar.f8892d;
        if (str6 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            s8.j.e("compile(...)", compile);
            str = compile.matcher(str6).replaceAll(BuildConfig.FLAVOR);
            s8.j.e("replaceAll(...)", str);
        } else {
            str = null;
        }
        lVar.f8892d = str;
        int size = arrayList2.size();
        for (int i13 = 0; i13 < size; i13++) {
            arrayList2.set(i13, b.b((String) arrayList2.get(i13), 0, 0, "[]", 227));
        }
        ArrayList arrayList3 = lVar.f8894g;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String str7 = (String) arrayList3.get(i14);
                if (str7 != null) {
                    str2 = b.b(str7, 0, 0, "\\^`{|}", 195);
                } else {
                    str2 = null;
                }
                arrayList3.set(i14, str2);
            }
        }
        String str8 = lVar.f8895h;
        if (str8 != null) {
            str4 = b.b(str8, 0, 0, " \"#<>\\^`{|}", 163);
        }
        lVar.f8895h = str4;
        String lVar2 = lVar.toString();
        try {
            return new URI(lVar2);
        } catch (URISyntaxException e) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                s8.j.e("compile(...)", compile2);
                String replaceAll = compile2.matcher(lVar2).replaceAll(BuildConfig.FLAVOR);
                s8.j.e("replaceAll(...)", replaceAll);
                URI create = URI.create(replaceAll);
                s8.j.e("{\n      // Unlikely edge…Unexpected!\n      }\n    }", create);
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.f8903h.hashCode();
    }

    public final String toString() {
        return this.f8903h;
    }
}
