package ha;

import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface g extends s, WritableByteChannel {
    g D(String str);

    @Override // ha.s, java.io.Flushable
    void flush();

    g h(long j7);

    g t(i iVar);

    g write(byte[] bArr);

    g writeByte(int i10);

    g writeInt(int i10);

    g writeShort(int i10);
}
