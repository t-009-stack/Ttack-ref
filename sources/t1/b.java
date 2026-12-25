package t1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import c8.a0;
import i4.o0;
import j1.g2;
import java.util.List;
import v1.d;
import v1.g;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final g2 f8558a = new g2(28);

    /* renamed from: b, reason: collision with root package name */
    public static final a f8559b = new a(0);

    public static final void a(u1.a aVar, final Context context, final boolean z3, final CharSequence charSequence, final long j7) {
        if (!o0.c(j7) && charSequence.length() != 0) {
            PackageManager packageManager = context.getPackageManager();
            List list = (List) f8558a.g(context);
            if (!list.isEmpty()) {
                aVar.a();
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    final ResolveInfo resolveInfo = (ResolveInfo) list.get(i10);
                    aVar.f8667a.a(new d(new v1.a(i10), resolveInfo.loadLabel(packageManager).toString(), 0, new r8.c() { // from class: t1.c
                        @Override // r8.c
                        public final Object g(Object obj) {
                            b.f8559b.i(context, resolveInfo, Boolean.valueOf(z3), charSequence, new o0(j7));
                            ((g) obj).close();
                            return a0.f1343a;
                        }
                    }));
                }
                aVar.a();
            }
        }
    }
}
