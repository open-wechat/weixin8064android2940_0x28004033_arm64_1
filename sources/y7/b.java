package y7;

import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import w7.g;

/* loaded from: classes8.dex */
public class b extends FilterInputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f432686d;

    public b(FileInputStream fileInputStream) {
        super(fileInputStream);
        this.f432686d = 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i16) {
        try {
            this.f432686d = ((FileInputStream) ((FilterInputStream) this).in).getChannel().position();
        } catch (Exception e16) {
            g.c("MicroMsg.FileSeekingInputStream", e16, "Failed seeking FileChannel.", new Object[0]);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        ((FileInputStream) ((FilterInputStream) this).in).getChannel().position(this.f432686d);
    }
}
