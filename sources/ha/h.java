package ha;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface h extends u, ReadableByteChannel {
    void B(long j7);

    long F();

    InputStream H();

    i i(long j7);

    String q();

    byte[] r();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j7);

    String x(long j7);
}
