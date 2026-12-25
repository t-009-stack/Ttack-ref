package u6;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends r6.u {

    /* renamed from: c, reason: collision with root package name */
    public static final a f8727c = new a(1);

    /* renamed from: d, reason: collision with root package name */
    public static final l f8728d = new l(0, new d(r6.t.Q));

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8729a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Serializable f8730b;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.f8730b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (t6.i.f8602a >= 9) {
            arrayList.add(t6.d.h(2, 2));
        }
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        Date b10;
        switch (this.f8729a) {
            case 0:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M = bVar.M();
                synchronized (((ArrayList) this.f8730b)) {
                    try {
                        ArrayList arrayList = (ArrayList) this.f8730b;
                        int size = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                try {
                                    b10 = ((DateFormat) obj).parse(M);
                                } catch (ParseException unused) {
                                }
                            } else {
                                try {
                                    b10 = v6.a.b(M, new ParsePosition(0));
                                } catch (ParseException e) {
                                    StringBuilder m10 = e2.a.m("Failed parsing '", M, "' as Date; at path ");
                                    m10.append(bVar.u());
                                    throw new RuntimeException(m10.toString(), e);
                                }
                            }
                        }
                    } finally {
                    }
                }
                return b10;
            default:
                int O = bVar.O();
                int h6 = y.h(O);
                if (h6 != 5 && h6 != 6) {
                    if (h6 == 8) {
                        bVar.K();
                        return null;
                    }
                    throw new RuntimeException("Expecting number, got: " + e2.a.v(O) + "; at path " + bVar.o());
                }
                return ((r6.t) this.f8730b).a(bVar);
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        String format;
        switch (this.f8729a) {
            case 0:
                Date date = (Date) obj;
                if (date == null) {
                    cVar.p();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.f8730b).get(0);
                synchronized (((ArrayList) this.f8730b)) {
                    format = dateFormat.format(date);
                }
                cVar.E(format);
                return;
            default:
                cVar.C((Number) obj);
                return;
        }
    }

    public d(r6.t tVar) {
        this.f8730b = tVar;
    }
}
