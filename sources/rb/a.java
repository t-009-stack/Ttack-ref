package rb;

import android.content.Context;
import android.os.AsyncTask;
import java.util.concurrent.locks.ReentrantLock;
import org.maplibre.android.storage.FileSource;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends AsyncTask {
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Context[] contextArr = (Context[]) objArr;
        FileSource.c(contextArr[0]);
        Context context = contextArr[0];
        ReentrantLock reentrantLock = FileSource.f7502b;
        reentrantLock.lock();
        try {
            if (FileSource.f7504d == null) {
                FileSource.f7504d = context.getCacheDir().getAbsolutePath();
            }
            reentrantLock.unlock();
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
