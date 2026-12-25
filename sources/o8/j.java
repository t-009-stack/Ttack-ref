package o8;

import d8.l;
import d8.n;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j extends f2.e {
    public static boolean U(File file) {
        s8.j.f("<this>", file);
        i iVar = i.P;
        f fVar = new f(new h(file));
        while (true) {
            boolean z3 = true;
            while (fVar.hasNext()) {
                File file2 = (File) fVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z3) {
                        break;
                    }
                }
                z3 = false;
            }
            return z3;
        }
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, o8.a] */
    public static byte[] V(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length <= 2147483647L) {
                int i10 = (int) length;
                byte[] bArr = new byte[i10];
                int i11 = i10;
                int i12 = 0;
                while (i11 > 0) {
                    int read = fileInputStream.read(bArr, i12, i11);
                    if (read < 0) {
                        break;
                    }
                    i11 -= read;
                    i12 += read;
                }
                if (i11 > 0) {
                    bArr = Arrays.copyOf(bArr, i12);
                    s8.j.e("copyOf(...)", bArr);
                } else {
                    int read2 = fileInputStream.read();
                    if (read2 != -1) {
                        ?? byteArrayOutputStream = new ByteArrayOutputStream(8193);
                        byteArrayOutputStream.write(read2);
                        f2.c.p(fileInputStream, byteArrayOutputStream, 8192);
                        int size = byteArrayOutputStream.size() + i10;
                        if (size >= 0) {
                            byte[] c10 = byteArrayOutputStream.c();
                            bArr = Arrays.copyOf(bArr, size);
                            s8.j.e("copyOf(...)", bArr);
                            l.R(i10, 0, byteArrayOutputStream.size(), c10, bArr);
                        } else {
                            throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                        }
                    }
                }
                fileInputStream.close();
                return bArr;
            }
            throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                f2.d.j(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static ArrayList W(File file) {
        Charset charset = a9.b.f263a;
        s8.j.f("charset", charset);
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        try {
            Iterator it = new z8.a(new n(2, bufferedReader)).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                s8.j.f("it", str);
                arrayList.add(str);
            }
            bufferedReader.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                f2.d.j(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static String X(File file) {
        Charset charset = a9.b.f263a;
        s8.j.f("charset", charset);
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int read = inputStreamReader.read(cArr); read >= 0; read = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, read);
            }
            String stringWriter2 = stringWriter.toString();
            s8.j.e("toString(...)", stringWriter2);
            inputStreamReader.close();
            return stringWriter2;
        } finally {
        }
    }

    public static final void Y(FileOutputStream fileOutputStream, String str, Charset charset) {
        boolean z3;
        s8.j.f("charset", charset);
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            s8.j.e("getBytes(...)", bytes);
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        s8.j.c(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        s8.j.e("allocate(...)", allocate2);
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            int min = Math.min(8192 - i11, str.length() - i10);
            int i12 = i10 + min;
            char[] array = allocate.array();
            s8.j.e("array(...)", array);
            str.getChars(i10, i12, array, i11);
            allocate.limit(min + i11);
            i11 = 1;
            if (i12 == str.length()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (onUnmappableCharacter.encode(allocate, allocate2, z3).isUnderflow()) {
                fileOutputStream.write(allocate2.array(), 0, allocate2.position());
                if (allocate.position() != allocate.limit()) {
                    allocate.put(0, allocate.get());
                } else {
                    i11 = 0;
                }
                allocate.clear();
                allocate2.clear();
                i10 = i12;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
    }
}
