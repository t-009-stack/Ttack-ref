package hb;

import android.content.res.AssetManager;
import android.os.AsyncTask;
import java.util.concurrent.locks.ReentrantLock;
import org.maplibre.android.http.NativeHttpRequest;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager f4528a;

    /* renamed from: b, reason: collision with root package name */
    public final c f4529b;

    public b(AssetManager assetManager, c cVar) {
        this.f4528a = assetManager;
        this.f4529b = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doInBackground(java.lang.Object[] r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Mbgl-LocalRequestTask"
            java.lang.String r1 = "Load file failed"
            java.lang.String[] r7 = (java.lang.String[]) r7
            android.content.res.AssetManager r6 = r6.f4528a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "integration/"
            r2.<init>(r3)
            r3 = 0
            r7 = r7[r3]
            r3 = 8
            java.lang.String r7 = r7.substring(r3)
            java.lang.String r3 = "%20"
            java.lang.String r4 = " "
            java.lang.String r7 = r7.replaceAll(r3, r4)
            java.lang.String r3 = "%2c"
            java.lang.String r4 = ","
            java.lang.String r7 = r7.replaceAll(r3, r4)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r2 = 0
            java.io.InputStream r6 = r6.open(r7)     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L53
            int r7 = r6.available()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            byte[] r2 = new byte[r7]     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            r6.read(r2)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            r6.close()     // Catch: java.io.IOException -> L41
            goto L69
        L41:
            r6 = move-exception
            org.maplibre.android.log.Logger.e(r0, r1, r6)
            za.b.G(r1, r6)
            goto L69
        L49:
            r7 = move-exception
            r2 = r6
            goto L6c
        L4c:
            r7 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
            goto L55
        L51:
            r7 = move-exception
            goto L6c
        L53:
            r7 = move-exception
            r6 = r2
        L55:
            org.maplibre.android.log.Logger.e(r0, r1, r7)     // Catch: java.lang.Throwable -> L6a
            za.b.G(r1, r7)     // Catch: java.lang.Throwable -> L6a
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.io.IOException -> L61
            goto L68
        L61:
            r7 = move-exception
            org.maplibre.android.log.Logger.e(r0, r1, r7)
            za.b.G(r1, r7)
        L68:
            r2 = r6
        L69:
            return r2
        L6a:
            r6 = move-exception
            r7 = r6
        L6c:
            if (r2 == 0) goto L79
            r2.close()     // Catch: java.io.IOException -> L72
            goto L79
        L72:
            r6 = move-exception
            org.maplibre.android.log.Logger.e(r0, r1, r6)
            za.b.G(r1, r6)
        L79:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: hb.b.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        c cVar;
        ReentrantLock reentrantLock;
        long j7;
        ReentrantLock reentrantLock2;
        byte[] bArr = (byte[]) obj;
        super.onPostExecute(bArr);
        if (bArr != null && (cVar = this.f4529b) != null) {
            NativeHttpRequest nativeHttpRequest = cVar.f4530a;
            reentrantLock = nativeHttpRequest.lock;
            reentrantLock.lock();
            j7 = nativeHttpRequest.nativePtr;
            if (j7 != 0) {
                nativeHttpRequest.nativeOnResponse(200, null, null, null, null, null, null, bArr);
            }
            reentrantLock2 = nativeHttpRequest.lock;
            reentrantLock2.unlock();
        }
    }
}
