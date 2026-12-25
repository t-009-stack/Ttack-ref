package u6;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends r6.u {

    /* renamed from: d, reason: collision with root package name */
    public static final a f8723d = new a(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8724a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8725b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8726c;

    public b(r6.l lVar, Type type, r6.u uVar, t6.p pVar) {
        this.f8725b = new k(lVar, uVar, type);
        this.f8726c = pVar;
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        Date b10;
        switch (this.f8724a) {
            case 0:
                Class cls = (Class) this.f8726c;
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                bVar.c();
                while (bVar.v()) {
                    arrayList.add(((r6.u) ((k) this.f8725b).f8746c).read(bVar));
                }
                bVar.l();
                int size = arrayList.size();
                if (cls.isPrimitive()) {
                    Object newInstance = Array.newInstance((Class<?>) cls, size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Array.set(newInstance, i10, arrayList.get(i10));
                    }
                    return newInstance;
                }
                return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
            case BuildConfig.VERSION_CODE /* 1 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                Collection collection = (Collection) ((t6.p) this.f8726c).A();
                bVar.c();
                while (bVar.v()) {
                    collection.add(((r6.u) ((k) this.f8725b).f8746c).read(bVar));
                }
                bVar.l();
                return collection;
            case Logger.VERBOSE /* 2 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M = bVar.M();
                synchronized (((ArrayList) this.f8725b)) {
                    try {
                        ArrayList arrayList2 = (ArrayList) this.f8725b;
                        int size2 = arrayList2.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                Object obj = arrayList2.get(i11);
                                i11++;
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
                return ((f) this.f8726c).a(b10);
            default:
                Class cls2 = (Class) this.f8726c;
                Object read = ((s) this.f8725b).R.read(bVar);
                if (read != null && !cls2.isInstance(read)) {
                    throw new RuntimeException("Expected a " + cls2.getName() + " but was " + read.getClass().getName() + "; at path " + bVar.u());
                }
                return read;
        }
    }

    public String toString() {
        switch (this.f8724a) {
            case Logger.VERBOSE /* 2 */:
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.f8725b).get(0);
                if (dateFormat instanceof SimpleDateFormat) {
                    return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
                }
                return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
            default:
                return super.toString();
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        String format;
        switch (this.f8724a) {
            case 0:
                if (obj == null) {
                    cVar.p();
                    return;
                }
                cVar.e();
                int length = Array.getLength(obj);
                for (int i10 = 0; i10 < length; i10++) {
                    ((k) this.f8725b).write(cVar, Array.get(obj, i10));
                }
                cVar.l();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    cVar.p();
                    return;
                }
                cVar.e();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((k) this.f8725b).write(cVar, it.next());
                }
                cVar.l();
                return;
            case Logger.VERBOSE /* 2 */:
                Date date = (Date) obj;
                if (date == null) {
                    cVar.p();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.f8725b).get(0);
                synchronized (((ArrayList) this.f8725b)) {
                    format = dateFormat.format(date);
                }
                cVar.E(format);
                return;
            default:
                ((s) this.f8725b).R.write(cVar, obj);
                return;
        }
    }

    public b(r6.l lVar, r6.u uVar, Class cls) {
        this.f8725b = new k(lVar, uVar, cls);
        this.f8726c = cls;
    }

    public b(f fVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f8725b = arrayList;
        Objects.requireNonNull(fVar);
        this.f8726c = fVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (t6.i.f8602a >= 9) {
            arrayList.add(t6.d.h(i10, i11));
        }
    }

    public b(s sVar, Class cls) {
        this.f8725b = sVar;
        this.f8726c = cls;
    }
}
