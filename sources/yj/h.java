package yj;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class h extends FileInputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f437143d;

    public h(File file) {
        super(file);
        this.f437143d = 0L;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i16) {
        try {
            this.f437143d = getChannel().position();
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        getChannel().position(this.f437143d);
    }
}
