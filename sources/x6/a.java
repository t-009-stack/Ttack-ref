package x6;

import com.github.luben.zstd.BuildConfig;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import r6.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends u {

    /* renamed from: c, reason: collision with root package name */
    public static final u6.a f9491c = new u6.a(3);

    /* renamed from: d, reason: collision with root package name */
    public static final u6.a f9492d = new u6.a(4);
    public static final u6.a e = new u6.a(5);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9493a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9494b;

    public a(int i10) {
        this.f9493a = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f9494b = new SimpleDateFormat("hh:mm:ss a");
                return;
            default:
                this.f9494b = new SimpleDateFormat("MMM d, yyyy");
                return;
        }
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        Date parse;
        Time time;
        switch (this.f9493a) {
            case 0:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M = bVar.M();
                try {
                    synchronized (this) {
                        parse = ((SimpleDateFormat) this.f9494b).parse(M);
                    }
                    return new java.sql.Date(parse.getTime());
                } catch (ParseException e10) {
                    StringBuilder m10 = e2.a.m("Failed parsing '", M, "' as SQL Date; at path ");
                    m10.append(bVar.u());
                    throw new RuntimeException(m10.toString(), e10);
                }
            case BuildConfig.VERSION_CODE /* 1 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M2 = bVar.M();
                try {
                    synchronized (this) {
                        time = new Time(((SimpleDateFormat) this.f9494b).parse(M2).getTime());
                    }
                    return time;
                } catch (ParseException e11) {
                    StringBuilder m11 = e2.a.m("Failed parsing '", M2, "' as SQL Time; at path ");
                    m11.append(bVar.u());
                    throw new RuntimeException(m11.toString(), e11);
                }
            default:
                Date date = (Date) ((u) this.f9494b).read(bVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        String format;
        String format2;
        switch (this.f9493a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    cVar.p();
                    return;
                }
                synchronized (this) {
                    format = ((SimpleDateFormat) this.f9494b).format((Date) date);
                }
                cVar.E(format);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                Time time = (Time) obj;
                if (time == null) {
                    cVar.p();
                    return;
                }
                synchronized (this) {
                    format2 = ((SimpleDateFormat) this.f9494b).format((Date) time);
                }
                cVar.E(format2);
                return;
            default:
                ((u) this.f9494b).write(cVar, (Timestamp) obj);
                return;
        }
    }

    public a(u uVar) {
        this.f9493a = 2;
        this.f9494b = uVar;
    }
}
