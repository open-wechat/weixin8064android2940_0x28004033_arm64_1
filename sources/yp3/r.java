package yp3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public final class r {

    /* renamed from: a */
    public static final r f438387a = new r();

    /* renamed from: b */
    public static final r6 f438388b;

    /* renamed from: c */
    public static final List f438389c;

    static {
        r6 r6Var = new r6(q7.b("qrcode"));
        if (!r6Var.m()) {
            r6Var.H();
        }
        r6 r6Var2 = new r6(r6Var.o() + '/' + j1.b().h());
        if (!r6Var2.m()) {
            r6Var2.H();
        }
        f438388b = r6Var2;
        f438389c = ph5.c0.i(995, 996, 997, 800, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX), 802, 803, 804, 805);
    }

    public final boolean a(int i16) {
        r6[] r6VarArrE;
        if (i(i16) && (r6VarArrE = f438388b.E()) != null) {
            for (r6 r6Var : r6VarArrE) {
                if (r6Var.getName().equals(String.valueOf(i16)) && r6Var.z() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(int i16) {
        m2.j("MicroMsg.QRCodeCacheManager", "clearCache() called with: style = " + i16, null);
        c(i16);
        r6[] r6VarArrE = f438388b.E();
        if (r6VarArrE != null) {
            for (r6 r6Var : r6VarArrE) {
                if (r6Var.getName().equals(String.valueOf(i16))) {
                    r6Var.l();
                    m2.j("MicroMsg.QRCodeCacheManager", "clearCache success: style = " + i16, null);
                }
            }
        }
    }

    public final void c(int i16) {
        r4.H("qrcode_url").remove(String.valueOf(i16));
        r4.H("qrcode_url_style").remove(String.valueOf(i16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.vfs.r6[]] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.tencent.mm.vfs.r6] */
    public final byte[] d(int i16) throws Throwable {
        u6 u6Var;
        InputStream inputStream = null;
        if (!i(i16)) {
            return null;
        }
        ?? E = f438388b.E();
        if (E != 0) {
            for (?? r46 : E) {
                if (r46.getName().equals(String.valueOf(i16)) && r46.h()) {
                    try {
                        if (r46.z() > 0) {
                            try {
                                u6Var = new u6((r6) r46);
                            } catch (IOException unused) {
                                u6Var = null;
                            } catch (Throwable th6) {
                                th = th6;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                throw th;
                            }
                            try {
                                byte[] bArrC = ai5.a.c(u6Var);
                                try {
                                    u6Var.close();
                                } catch (IOException unused3) {
                                }
                                return bArrC;
                            } catch (IOException unused4) {
                                f438387a.c(i16);
                                if (u6Var != null) {
                                    try {
                                        u6Var.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                return null;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        inputStream = E;
                    }
                }
            }
        }
        c(i16);
        return null;
    }

    public final String e(int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.b().h());
        sb6.append('_');
        sb6.append(i16);
        return sb6.toString();
    }

    public final String f(int i16) {
        if (!i(i16) || !a(i16)) {
            b(i16);
            return "";
        }
        String string = r4.H("qrcode_url").getString(e(i16), "");
        String str = string != null ? string : "";
        m2.j("MicroMsg.QRCodeCacheManager", "getUrl() called return : ".concat(str), null);
        return str;
    }

    public final void g(int i16, String url, byte[] bArr) {
        kotlin.jvm.internal.o.g(url, "url");
        StringBuilder sb6 = new StringBuilder("saveCache() called with: style = ");
        sb6.append(i16);
        sb6.append(", url = ");
        sb6.append(url);
        sb6.append(", qrData = ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        m2.j("MicroMsg.QRCodeCacheManager", sb6.toString(), null);
        if (bArr != null) {
            if ((bArr.length == 0) || !i(i16)) {
                return;
            }
            b(i16);
            String strValueOf = String.valueOf(i16);
            r4.H("qrcode_url").putString(e(i16), url);
            if (w6.T(f438388b.o() + File.separator + strValueOf, bArr, 0, bArr.length) != 0) {
                c(i16);
            }
        }
    }

    public final void h(int i16, String urlWithStyle) {
        kotlin.jvm.internal.o.g(urlWithStyle, "urlWithStyle");
        r4.H("qrcode_url_style").putString(e(i16), urlWithStyle);
    }

    public final boolean i(int i16) {
        return f438389c.contains(Integer.valueOf(i16));
    }
}
