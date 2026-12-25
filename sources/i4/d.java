package i4;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements Appendable {
    public final StringBuilder P;
    public final ArrayList Q;
    public final ArrayList R;

    public d() {
        this.P = new StringBuilder(16);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        new ArrayList();
    }

    public final void a(g gVar) {
        StringBuilder sb2 = this.P;
        int length = sb2.length();
        sb2.append(gVar.Q);
        List list = gVar.P;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = (e) list.get(i10);
                this.R.add(new c(eVar.f4692a, eVar.f4693b + length, eVar.f4694c + length, eVar.f4695d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i10, int i11) {
        c(charSequence, i10, i11);
        return this;
    }

    public final void b(g gVar, int i10, int i11) {
        StringBuilder sb2 = this.P;
        int length = sb2.length();
        sb2.append((CharSequence) gVar.Q, i10, i11);
        List a10 = h.a(gVar, i10, i11, null);
        if (a10 != null) {
            int size = a10.size();
            for (int i12 = 0; i12 < size; i12++) {
                e eVar = (e) a10.get(i12);
                this.R.add(new c(eVar.f4692a, eVar.f4693b + length, eVar.f4694c + length, eVar.f4695d));
            }
        }
    }

    public final void c(CharSequence charSequence, int i10, int i11) {
        if (charSequence instanceof g) {
            b((g) charSequence, i10, i11);
        } else {
            this.P.append(charSequence, i10, i11);
        }
    }

    public final void d(int i10) {
        ArrayList arrayList = this.Q;
        if (i10 >= arrayList.size()) {
            o4.a.b(i10 + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i10) {
            if (arrayList.isEmpty()) {
                o4.a.b("Nothing to pop.");
            }
            ((c) arrayList.remove(arrayList.size() - 1)).f4690c = this.P.length();
        }
    }

    public final int e(g0 g0Var) {
        c cVar = new c(g0Var, this.P.length(), 0, 12);
        this.Q.add(cVar);
        this.R.add(cVar);
        return r5.size() - 1;
    }

    public final g f() {
        StringBuilder sb2 = this.P;
        String sb3 = sb2.toString();
        ArrayList arrayList = this.R;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(((c) arrayList.get(i10)).a(sb2.length()));
        }
        return new g(sb3, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof g) {
            a((g) charSequence);
            return this;
        }
        this.P.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c10) {
        this.P.append(c10);
        return this;
    }

    public d(g gVar) {
        this();
        a(gVar);
    }
}
