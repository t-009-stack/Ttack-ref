package b8;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f1013a;

    /* renamed from: b, reason: collision with root package name */
    public int f1014b;

    public v(String str) {
        this.f1013a = str;
        this.f1014b = 1;
    }

    public void a() {
        int i10;
        while (true) {
            int i11 = this.f1014b;
            String str = this.f1013a;
            if (i11 < str.length()) {
                if (!z.c.G(str.charAt(this.f1014b)) && str.charAt(this.f1014b) != 65279) {
                    if (a9.u.Q(str, "//", this.f1014b, false)) {
                        while (this.f1014b < str.length() && str.charAt(this.f1014b) != '\n') {
                            this.f1014b++;
                        }
                    } else if (a9.u.Q(str, "/*", this.f1014b, false)) {
                        int f02 = a9.n.f0(str, "*/", this.f1014b, false, 4);
                        if (f02 < 0) {
                            i10 = str.length();
                        } else {
                            i10 = f02 + 2;
                        }
                    } else {
                        return;
                    }
                } else {
                    i10 = this.f1014b + 1;
                }
                this.f1014b = i10;
            } else {
                return;
            }
        }
    }

    public String b() {
        int i10;
        int i11 = this.f1014b;
        this.f1014b = i11 + 1;
        String str = this.f1013a;
        char charAt = str.charAt(i11);
        StringBuilder sb2 = new StringBuilder();
        while (str.charAt(this.f1014b) != charAt) {
            int i12 = this.f1014b;
            this.f1014b = i12 + 1;
            char charAt2 = str.charAt(i12);
            if (charAt2 != '\\') {
                sb2.append(charAt2);
            } else {
                int i13 = this.f1014b;
                this.f1014b = i13 + 1;
                char charAt3 = str.charAt(i13);
                if (charAt3 != '\n') {
                    if (charAt3 != 'b') {
                        if (charAt3 != 'f') {
                            if (charAt3 != 'n') {
                                if (charAt3 != 'r') {
                                    if (charAt3 != 'x') {
                                        if (charAt3 != 't') {
                                            if (charAt3 == 'u') {
                                                int i14 = this.f1014b;
                                                String substring = str.substring(i14, i14 + 4);
                                                s8.j.e("substring(...)", substring);
                                                z.c.d(16);
                                                sb2.append((char) Integer.parseInt(substring, 16));
                                                i10 = this.f1014b + 4;
                                            }
                                        } else {
                                            charAt3 = '\t';
                                        }
                                    } else {
                                        int i15 = this.f1014b;
                                        String substring2 = str.substring(i15, i15 + 2);
                                        s8.j.e("substring(...)", substring2);
                                        z.c.d(16);
                                        sb2.append((char) Integer.parseInt(substring2, 16));
                                        i10 = this.f1014b + 2;
                                    }
                                    this.f1014b = i10;
                                } else {
                                    charAt3 = '\r';
                                }
                            } else {
                                sb2.append('\n');
                            }
                        } else {
                            charAt3 = '\f';
                        }
                    } else {
                        charAt3 = '\b';
                    }
                    sb2.append(charAt3);
                }
            }
        }
        this.f1014b++;
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public Serializable c() {
        String b10;
        a();
        int i10 = this.f1014b;
        String str = this.f1013a;
        if (i10 < str.length()) {
            char charAt = str.charAt(this.f1014b);
            if (charAt != '\"' && charAt != '\'') {
                if (charAt != '[') {
                    if (charAt != '`') {
                        if (charAt != '{') {
                            String d10 = d();
                            if (d10.length() != 0) {
                                switch (d10.hashCode()) {
                                    case -1038130864:
                                        if (d10.equals("undefined")) {
                                            return null;
                                        }
                                        break;
                                    case 3392903:
                                        if (d10.equals("null")) {
                                            return null;
                                        }
                                        break;
                                    case 3569038:
                                        if (d10.equals("true")) {
                                            return Boolean.TRUE;
                                        }
                                        break;
                                    case 97196323:
                                        if (d10.equals("false")) {
                                            return Boolean.FALSE;
                                        }
                                        break;
                                }
                                Double G = a9.t.G(d10);
                                if (G == null) {
                                    return d10;
                                }
                                return G;
                            }
                            throw new IllegalStateException(("unexpected " + charAt).toString());
                        }
                        this.f1014b++;
                        HashMap hashMap = new HashMap();
                        while (true) {
                            a();
                            if (str.charAt(this.f1014b) == '}') {
                                this.f1014b++;
                                return hashMap;
                            }
                            if (str.charAt(this.f1014b) == ',') {
                                this.f1014b++;
                            } else {
                                if (str.charAt(this.f1014b) != '\"' && str.charAt(this.f1014b) != '\'') {
                                    b10 = d();
                                } else {
                                    b10 = b();
                                }
                                a();
                                if (str.charAt(this.f1014b) == ':') {
                                    this.f1014b++;
                                    hashMap.put(b10, c());
                                } else {
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                        }
                    }
                } else {
                    this.f1014b++;
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        a();
                        if (str.charAt(this.f1014b) == ']') {
                            this.f1014b++;
                            return arrayList;
                        }
                        if (str.charAt(this.f1014b) == ',') {
                            this.f1014b++;
                        } else {
                            arrayList.add(c());
                        }
                    }
                }
            }
            return b();
        }
        throw new IllegalStateException("end");
    }

    public String d() {
        String str;
        int i10 = this.f1014b;
        while (true) {
            int i11 = this.f1014b;
            str = this.f1013a;
            if (i11 >= str.length() || !(Character.isLetterOrDigit(str.charAt(this.f1014b)) || a9.n.W("_$.+-", str.charAt(this.f1014b)))) {
                break;
            }
            this.f1014b++;
        }
        String substring = str.substring(i10, this.f1014b);
        s8.j.e("substring(...)", substring);
        return substring;
    }

    public v(String str, int i10) {
        this.f1013a = str;
        this.f1014b = i10;
    }
}
