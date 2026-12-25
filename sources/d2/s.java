package d2;

import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassifier;
import com.oxprobabillity.hardtack.wd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final h8.h f2732a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2733b;

    /* renamed from: c, reason: collision with root package name */
    public final v f2734c;

    /* renamed from: d, reason: collision with root package name */
    public final p4.b f2735d;

    /* renamed from: f, reason: collision with root package name */
    public TextClassifier f2736f;
    public final l9.c e = new l9.c();

    /* renamed from: g, reason: collision with root package name */
    public final k2.j1 f2737g = k2.s.x(null);

    /* renamed from: h, reason: collision with root package name */
    public final Object f2738h = new Object();

    public s(h8.h hVar, Context context, v vVar, p4.b bVar) {
        this.f2732a = hVar;
        this.f2733b = context;
        this.f2734c = vVar;
        this.f2735d = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:24:0x0073, B:26:0x007b, B:28:0x0085), top: B:23:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(d2.s r16, java.lang.CharSequence r17, long r18, android.view.textclassifier.TextClassifier r20, j8.c r21) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.s.a(d2.s, java.lang.CharSequence, long, android.view.textclassifier.TextClassifier, j8.c):java.lang.Object");
    }

    public final LocaleList b() {
        p4.b bVar = this.f2735d;
        if (bVar != null) {
            ArrayList arrayList = new ArrayList(d8.p.T(bVar, 10));
            Iterator it = bVar.P.iterator();
            while (it.hasNext()) {
                arrayList.add(((p4.a) it.next()).f7574a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        return new LocaleList(((p4.a) p4.c.f7575a.p().P.get(0)).f7574a);
    }

    public final Object c(CharSequence charSequence, long j7, j8.i iVar) {
        if (charSequence.length() == 0 || i4.o0.c(j7)) {
            return c8.a0.f1343a;
        }
        return d9.z.z(this.f2732a, new b1.f(this, new wd(j7, this, (h8.c) null, charSequence), (h8.c) null), iVar);
    }
}
