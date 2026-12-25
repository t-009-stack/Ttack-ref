package da;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2983a = new Handler();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i10;
        int min;
        s8.j.f("record", logRecord);
        CopyOnWriteArraySet copyOnWriteArraySet = c.f2981a;
        String loggerName = logRecord.getLoggerName();
        s8.j.e("record.loggerName", loggerName);
        int intValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (intValue > level.intValue()) {
            i10 = 5;
        } else if (logRecord.getLevel().intValue() == level.intValue()) {
            i10 = 4;
        } else {
            i10 = 3;
        }
        String message = logRecord.getMessage();
        s8.j.e("record.message", message);
        Throwable thrown = logRecord.getThrown();
        String str = (String) c.f2982b.get(loggerName);
        if (str == null) {
            str = a9.n.x0(23, loggerName);
        }
        if (Log.isLoggable(str, i10)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i11 = 0;
            while (i11 < length) {
                int e02 = a9.n.e0(message, '\n', i11, 4);
                if (e02 == -1) {
                    e02 = length;
                }
                while (true) {
                    min = Math.min(e02, i11 + 4000);
                    String substring = message.substring(i11, min);
                    s8.j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
                    Log.println(i10, str, substring);
                    if (min >= e02) {
                        break;
                    } else {
                        i11 = min;
                    }
                }
                i11 = min + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
