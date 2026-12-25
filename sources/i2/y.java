package i2;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y extends w {
    public static final ZoneId e = ZoneId.of("UTC");

    /* renamed from: c, reason: collision with root package name */
    public final int f4634c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f4635d;

    public y(Locale locale) {
        super(locale);
        this.f4634c = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        k8.b bVar = x.f4633a;
        ArrayList arrayList = new ArrayList(bVar.a());
        int a10 = bVar.a();
        for (int i10 = 0; i10 < a10; i10++) {
            DayOfWeek dayOfWeek = (DayOfWeek) bVar.get(i10);
            arrayList.add(new c8.j(dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, locale), dayOfWeek.getDisplayName(TextStyle.NARROW_STANDALONE, locale)));
        }
        this.f4635d = arrayList;
    }

    @Override // i2.w
    public final z a(long j7) {
        return e(Instant.ofEpochMilli(j7).atZone(e).withDayOfMonth(1).toLocalDate());
    }

    @Override // i2.w
    public final v b() {
        LocalDate now = LocalDate.now();
        return new v(now.getYear(), now.getMonthValue(), now.getDayOfMonth(), now.atTime(LocalTime.MIDNIGHT).atZone(e).toInstant().toEpochMilli());
    }

    @Override // i2.w
    public final v c(String str, String str2, Locale locale) {
        try {
            LocalDate parse = LocalDate.parse(str, h.j(str2, locale, this.f4628b));
            return new v(parse.getYear(), parse.getMonth().getValue(), parse.getDayOfMonth(), parse.atTime(LocalTime.MIDNIGHT).atZone(e).toInstant().toEpochMilli());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    public final v d(long j7) {
        LocalDate localDate = Instant.ofEpochMilli(j7).atZone(e).toLocalDate();
        return new v(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth(), 1000 * localDate.atStartOfDay().toEpochSecond(ZoneOffset.UTC));
    }

    public final z e(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.f4634c;
        if (value < 0) {
            value += 7;
        }
        return new z(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), value, localDate.atTime(LocalTime.MIDNIGHT).atZone(e).toInstant().toEpochMilli());
    }

    public final String toString() {
        return "CalendarModel";
    }
}
