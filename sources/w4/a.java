package w4;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.NoSuchElementException;
import r8.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {
    public static String a(List list, String str, c cVar, int i10) {
        String str2;
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        int i11 = i10 & 2;
        String str3 = BuildConfig.FLAVOR;
        if (i11 != 0) {
            str2 = BuildConfig.FLAVOR;
        } else {
            str2 = "[\n\t";
        }
        if ((i10 & 4) == 0) {
            str3 = "\n]";
        }
        if ((i10 & 32) != 0) {
            cVar = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Object obj = list.get(i13);
            boolean z3 = true;
            i12++;
            if (i12 > 1) {
                sb2.append((CharSequence) str);
            }
            if (cVar != null) {
                sb2.append((CharSequence) cVar.g(obj));
            } else {
                if (obj != null) {
                    z3 = obj instanceof CharSequence;
                }
                if (z3) {
                    sb2.append((CharSequence) obj);
                } else if (obj instanceof Character) {
                    sb2.append(((Character) obj).charValue());
                } else {
                    sb2.append((CharSequence) obj.toString());
                }
            }
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    public static final Void b(String str) {
        throw new NoSuchElementException(str);
    }

    public static final void c(String str) {
        throw new UnsupportedOperationException(str);
    }
}
