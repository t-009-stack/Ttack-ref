package b8;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements Closeable {
    public final File P;
    public final Object Q = new Object();
    public volatile FileChannel R;
    public boolean S;
    public final long T;

    public m(File file) {
        this.P = file;
        if (file.exists() && !file.isFile()) {
            throw new a1(2);
        }
        this.R = g();
        try {
            this.T = this.R.size();
        } catch (IOException e) {
            this.R.close();
            String message = e.getMessage();
            throw new a1(message == null ? "size" : message, (Throwable) e);
        }
    }

    public final byte[] c(long j7, long j9) {
        if (j9 <= 0) {
            return new byte[0];
        }
        if (j7 >= 0) {
            long j10 = this.T;
            if (j7 <= j10 && j9 <= j10 - j7) {
                byte[] c10 = d1.c(j9);
                if (j(j7, c10, 0, c10.length) == c10.length) {
                    return c10;
                }
                throw new a1("short read", (Exception) null);
            }
        }
        throw new a1("offset outside the file", (Exception) null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.Q) {
            this.S = true;
            this.R.close();
        }
    }

    public final byte[] e(long j7, int i10) {
        if (j7 >= 0) {
            long j9 = this.T;
            if (j7 < j9 && i10 > 0) {
                int min = (int) Math.min(i10, j9 - j7);
                byte[] c10 = d1.c(min);
                int j10 = j(j7, c10, 0, min);
                if (j10 == min) {
                    return c10;
                }
                byte[] copyOf = Arrays.copyOf(c10, j10);
                s8.j.e("copyOf(...)", copyOf);
                return copyOf;
            }
        }
        return new byte[0];
    }

    public final FileChannel g() {
        try {
            FileChannel open = FileChannel.open(this.P.toPath(), StandardOpenOption.READ);
            s8.j.c(open);
            return open;
        } catch (IOException e) {
            throw new a1(e.toString(), (Throwable) e);
        } catch (RuntimeException e10) {
            throw new a1(e10.toString(), (Throwable) e10);
        }
    }

    public final int j(long j7, byte[] bArr, int i10, int i11) {
        int read;
        if (j7 >= 0 && i11 >= 0) {
            int i12 = 0;
            boolean z3 = false;
            while (i12 < i11) {
                try {
                    FileChannel fileChannel = this.R;
                    try {
                        read = fileChannel.read(ByteBuffer.wrap(bArr, i10 + i12, Math.min(i11 - i12, 262144)), i12 + j7);
                    } catch (ClosedChannelException unused) {
                        if (Thread.interrupted()) {
                            z3 = true;
                        }
                        synchronized (this.Q) {
                            if (!this.S) {
                                if (this.R == fileChannel) {
                                    this.R = g();
                                }
                            } else {
                                throw new a1("closed", (Throwable) null);
                            }
                        }
                    } catch (IOException e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = "read";
                        }
                        throw new a1(message, (Throwable) e);
                    }
                    if (read <= 0) {
                        break;
                    }
                    i12 += read;
                } finally {
                    if (z3) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            return i12;
        }
        throw new a1("negative offset", (Exception) null);
    }
}
