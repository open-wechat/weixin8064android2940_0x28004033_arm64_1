package y91;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class g extends c {

    /* renamed from: f, reason: collision with root package name */
    public OutputStream f432967f;

    /* renamed from: g, reason: collision with root package name */
    public r6 f432968g;

    @Override // y91.e
    public boolean a(boolean z16, byte[] bArr, int i16) throws IOException {
        b(bArr, i16, z16);
        try {
            OutputStream outputStream = this.f432967f;
            if (outputStream == null) {
                return true;
            }
            outputStream.write(bArr);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // y91.e
    public void close() throws IOException {
        OutputStream outputStream = this.f432967f;
        if (outputStream != null) {
            try {
                outputStream.flush();
                this.f432967f.close();
            } catch (IOException unused) {
            }
            this.f432967f = null;
        }
    }

    @Override // y91.e
    public void flush() {
        b(new byte[0], 0, true);
    }

    @Override // y91.e
    public boolean init(String str, int i16, int i17, int i18) {
        try {
            r6 r6Var = new r6(z7.a(str));
            this.f432968g = r6Var;
            if (r6Var.m()) {
                this.f432968g.l();
            }
            this.f432968g.k();
            this.f432967f = new DataOutputStream(w6.L(str, false));
            return true;
        } catch (Exception e16) {
            m2.o("Luggage.PCMAudioEncoder", "", e16);
            return true;
        }
    }
}
