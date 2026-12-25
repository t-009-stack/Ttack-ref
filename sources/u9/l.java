package u9;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public String f8889a;

    /* renamed from: d, reason: collision with root package name */
    public String f8892d;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f8893f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f8894g;

    /* renamed from: h, reason: collision with root package name */
    public String f8895h;

    /* renamed from: b, reason: collision with root package name */
    public String f8890b = BuildConfig.FLAVOR;

    /* renamed from: c, reason: collision with root package name */
    public String f8891c = BuildConfig.FLAVOR;
    public int e = -1;

    public l() {
        ArrayList arrayList = new ArrayList();
        this.f8893f = arrayList;
        arrayList.add(BuildConfig.FLAVOR);
    }

    public final m a() {
        ArrayList arrayList;
        String str;
        String str2 = this.f8889a;
        if (str2 != null) {
            String e = b.e(0, 0, 7, this.f8890b);
            String e10 = b.e(0, 0, 7, this.f8891c);
            String str3 = this.f8892d;
            if (str3 != null) {
                int b10 = b();
                ArrayList arrayList2 = this.f8893f;
                ArrayList arrayList3 = new ArrayList(d8.p.T(arrayList2, 10));
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    arrayList3.add(b.e(0, 0, 7, (String) obj));
                }
                ArrayList arrayList4 = this.f8894g;
                String str4 = null;
                if (arrayList4 != null) {
                    arrayList = new ArrayList(d8.p.T(arrayList4, 10));
                    int size2 = arrayList4.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = arrayList4.get(i11);
                        i11++;
                        String str5 = (String) obj2;
                        if (str5 != null) {
                            str = b.e(0, 0, 3, str5);
                        } else {
                            str = null;
                        }
                        arrayList.add(str);
                    }
                } else {
                    arrayList = null;
                }
                String str6 = this.f8895h;
                if (str6 != null) {
                    str4 = b.e(0, 0, 7, str6);
                }
                return new m(str2, e, e10, str3, b10, arrayList3, arrayList, str4, toString());
            }
            throw new IllegalStateException("host == null");
        }
        throw new IllegalStateException("scheme == null");
    }

    public final int b() {
        int i10 = this.e;
        if (i10 != -1) {
            return i10;
        }
        String str = this.f8889a;
        s8.j.c(str);
        if (str.equals("http")) {
            return 80;
        }
        if (!str.equals("https")) {
            return -1;
        }
        return 443;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0208, code lost:
    
        if (r9 < 65536) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        if (r12 == ':') goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(u9.m r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.l.c(u9.m, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0089, code lost:
    
        if (r1 != r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.l.toString():java.lang.String");
    }
}
