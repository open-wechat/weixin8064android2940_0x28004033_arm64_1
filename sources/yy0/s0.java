package yy0;

import android.graphics.Bitmap;
import com.tencent.mm.modelimage.o2;
import com.tencent.mm.network.f2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import nt0.x7;
import tq4.lf;

/* loaded from: classes10.dex */
public class s0 implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public int f440484d = 0;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f440485e = null;

    /* renamed from: f, reason: collision with root package name */
    public final o0 f440486f;

    public s0(o0 o0Var) {
        if (!w0.b(o0Var)) {
            throw new IllegalArgumentException("from net, picture strategy here must be validity");
        }
        this.f440486f = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws Throwable {
        Throwable th6;
        OutputStream outputStreamL;
        InputStream inputStream;
        Bitmap bitmapB;
        Bitmap bitmapK;
        InputStream inputStream2 = null;
        Bitmap bitmap = null;
        str = null;
        str = null;
        inputStream2 = null;
        String str = null;
        o0 o0Var = this.f440486f;
        if (o0Var == null) {
            m2.e("MicroMsg.MMPictureLogic", "picStrategy == null", null);
            return true;
        }
        try {
            o0Var.g();
            r6 r6Var = new r6(o0Var.l());
            outputStreamL = w6.L(r6Var.o() + "_tmp", false);
            try {
                f2 f2VarD = com.tencent.mm.network.n.d(o0Var.h(), null);
                if (o2.g() && o2.h(o0Var.h())) {
                    f2VarD.c(o2.a(lf.f366626g));
                }
                f2VarD.d(10000);
                f2VarD.h(20000);
                f2VarD.k("GET");
                inputStream = com.tencent.mm.network.n.a(f2VarD) == 0 ? f2VarD.getInputStream() : null;
                try {
                    try {
                        String strA = f2VarD.a();
                        try {
                            if (inputStream == null) {
                                m2.s("MicroMsg.MMPictureLogic", "download %s error, can not open http stream", o0Var.h());
                                o0Var.j(strA, false);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e16) {
                                        boolean z16 = x8.f182599a;
                                        m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e16));
                                    }
                                }
                                if (outputStreamL != null) {
                                    try {
                                        outputStreamL.close();
                                    } catch (IOException e17) {
                                        boolean z17 = x8.f182599a;
                                        m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e17));
                                    }
                                }
                                return true;
                            }
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i16 = inputStream.read(bArr);
                                if (i16 == -1) {
                                    break;
                                }
                                this.f440484d += i16;
                                outputStreamL.write(bArr, 0, i16);
                            }
                            m2.j("MicroMsg.MMPictureLogic", "get url[%s] ok, bufSize[%d]", o0Var.h(), Integer.valueOf(this.f440484d));
                            o0Var.j(strA, true);
                            try {
                                inputStream.close();
                            } catch (IOException e18) {
                                boolean z18 = x8.f182599a;
                                m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e18));
                            }
                            if (outputStreamL != null) {
                                try {
                                    outputStreamL.close();
                                } catch (IOException e19) {
                                    boolean z19 = x8.f182599a;
                                    m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e19));
                                }
                            }
                            try {
                                w6.q(r6Var.o() + "_tmp");
                                n0 n0VarC = o0Var.c();
                                if (n0VarC != null) {
                                    bitmapB = n0VarC.a(r6Var.o() + "_tmp");
                                } else {
                                    bitmapB = v0.b(r6Var.o() + "_tmp");
                                }
                                m0 m0Var = m0.NET;
                                if (bitmapB != null) {
                                    bitmapK = o0Var.k(bitmapB, m0Var, r6Var.o() + "_tmp");
                                } else {
                                    o0Var.b(m0Var, strA);
                                    bitmapK = null;
                                }
                                if (bitmapK != bitmapB && !bitmapB.isRecycled()) {
                                    m2.j("MicroMsg.MMPictureLogic", "recycle bitmap:%s", bitmapB.toString());
                                    bitmapB.recycle();
                                }
                                v0.INSTANCE.e(o0Var, bitmapK);
                                z7 z7VarA = z7.a(r6Var.o() + "_tmp");
                                String str2 = z7VarA.f199965f;
                                if (str2 != null) {
                                    String strK = e8.k(str2, false, false);
                                    if (!str2.equals(strK)) {
                                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                    }
                                }
                                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                                if (z2VarO.a()) {
                                    z2VarO.f199952a.e(z2VarO.f199953b);
                                }
                                bitmap = bitmapK;
                            } catch (Exception e26) {
                                m2.s("MicroMsg.MMPictureLogic", "update pic for %s, error", o0Var.h());
                                boolean z26 = x8.f182599a;
                                m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e26));
                            }
                            this.f440485e = bitmap;
                            return true;
                        } catch (Exception e27) {
                            e = e27;
                            str = strA;
                            boolean z27 = x8.f182599a;
                            m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e));
                            m2.s("MicroMsg.MMPictureLogic", "get url:%s failed.", o0Var.h());
                            o0Var.j(str, false);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e28) {
                                    m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e28));
                                }
                            }
                            if (outputStreamL != null) {
                                try {
                                    outputStreamL.close();
                                } catch (IOException e29) {
                                    m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e29));
                                }
                            }
                            return true;
                        }
                    } catch (Throwable th7) {
                        th6 = th7;
                        inputStream2 = inputStream;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e36) {
                                boolean z28 = x8.f182599a;
                                m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e36));
                            }
                        }
                        if (outputStreamL == null) {
                            throw th6;
                        }
                        try {
                            outputStreamL.close();
                            throw th6;
                        } catch (IOException e37) {
                            boolean z29 = x8.f182599a;
                            m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e37));
                            throw th6;
                        }
                    }
                } catch (Exception e38) {
                    e = e38;
                }
            } catch (Exception e39) {
                e = e39;
                inputStream = null;
            } catch (Throwable th8) {
                th6 = th8;
            }
        } catch (Exception e46) {
            e = e46;
            outputStreamL = null;
            inputStream = null;
        } catch (Throwable th9) {
            th6 = th9;
            outputStreamL = null;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        try {
            ((com.tencent.mm.modelstat.v0) x7.f314543a).a(this.f440484d, 0, 0);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MMPictureLogic", "exception:%s", c4.c(e16));
        }
        v0 v0Var = v0.INSTANCE;
        o0 o0Var = this.f440486f;
        v0.a(v0Var, o0Var.h(), o0Var.d(), this.f440485e);
        this.f440485e = null;
        return false;
    }
}
