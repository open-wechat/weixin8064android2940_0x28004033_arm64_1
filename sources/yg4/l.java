package yg4;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

/* loaded from: classes10.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public long f436641a = -1;

    /* renamed from: b, reason: collision with root package name */
    public long f436642b = 0;

    public l a(byte[] bArr) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            this.f436641a = dataInputStream.readLong();
            this.f436642b = dataInputStream.readLong();
            dataInputStream.close();
        } catch (IOException e16) {
            m2.n("MicroMsg.TimeInfo", e16, "", new Object[0]);
        }
        return this;
    }
}
