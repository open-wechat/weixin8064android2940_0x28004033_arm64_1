package zi3;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dl.s2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;
import zi3.a;
import zi3.b;
import zi3.r;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a */
    public final IListener f445065a;

    /* renamed from: b */
    public boolean f445066b;

    public b() {
        final b0 b0Var = b0.f50648d;
        this.f445065a = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.recordvideo.res.BaseVideoResLogic$checkResUpdateCacheFileEventListener$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
                o.g(event, "event");
                s2 s2Var = event.f51400g;
                int i16 = s2Var.f214046a;
                b bVar = this.f146646d;
                if (i16 != bVar.g() || s2Var.f214047b != 1) {
                    return false;
                }
                m2.j(bVar.h(), "download res finish, path: %s, fileVersion: %s, fileUpdated: %s", s2Var.f214048c, Integer.valueOf(s2Var.f214049d), Boolean.valueOf(s2Var.f214050e));
                j1.e().j(new a(bVar, event));
                r rVar = (r) bVar.d();
                rVar.a(rVar.f445098a + 5);
                return false;
            }
        };
    }

    public void a() {
        m2.j(h(), "checkRes " + g(), null);
        ((qw.a) ((rw.r) n0.c(rw.r.class))).aa(g());
        r rVar = (r) d();
        rVar.a(rVar.f445098a + 4);
    }

    public abstract String b();

    public abstract String[] c();

    public abstract g d();

    public abstract String e();

    public final String f() {
        return e() + "temp/";
    }

    public abstract int g();

    public abstract String h();

    public final void i(String str) {
        String str2 = f() + b() + str;
        String str3 = e() + str;
        m2.j(h(), "file tmp:" + str2 + "  real:" + str3, null);
        if (!w6.k(str2)) {
            m2.e(h(), "Config does not matching file list!!!!!!!!", null);
            return;
        }
        if (!w6.k(str3)) {
            m2.j(h(), "move file " + str, null);
            w6.x(str2, str3);
            return;
        }
        if (kotlin.jvm.internal.o.b(yj.k.b(str2), yj.k.b(str3))) {
            m2.j(h(), "already has file " + str, null);
            return;
        }
        w6.h(str3);
        w6.x(str2, str3);
        m2.j(h(), "replace file " + str, null);
    }

    public final void j() {
        if (this.f445066b) {
            r rVar = (r) d();
            rVar.a(rVar.f445098a + 2);
        } else {
            r rVar2 = (r) d();
            rVar2.a(rVar2.f445098a + 3);
        }
    }

    public final int k(String str, String str2) throws Throwable {
        ZipInputStream zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(w6.F(str));
                ZipEntry zipEntry = null;
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry != null) {
                            zipEntry = nextEntry;
                        } else {
                            nextEntry = null;
                        }
                        if (nextEntry == null) {
                            e8.c(zipInputStream2);
                            return 0;
                        }
                        kotlin.jvm.internal.o.d(zipEntry);
                        String name = zipEntry.getName();
                        kotlin.jvm.internal.o.f(name, "getName(...)");
                        if (!wk5.n0.y(name, "../", false) && !wk5.n0.y(name, "..\\", false)) {
                            if (zipEntry.isDirectory()) {
                                String strSubstring = name.substring(0, name.length() - 1);
                                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                                z7 z7VarA = z7.a(str2 + '/' + strSubstring);
                                String str3 = z7VarA.f199965f;
                                if (str3 != null) {
                                    String strK = e8.k(str3, false, false);
                                    if (!str3.equals(strK)) {
                                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                    }
                                }
                                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                                if (z2VarO.a()) {
                                    z2VarO.f199952a.t(z2VarO.f199953b);
                                }
                            } else {
                                r6 r6Var = new r6(str2 + '/' + name);
                                r6 r6VarR = r6Var.r();
                                if (r6VarR != null) {
                                    r6VarR.H();
                                }
                                OutputStream outputStreamI = w6.I(r6Var);
                                kotlin.jvm.internal.o.f(outputStreamI, "openWrite(...)");
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i16 = zipInputStream2.read(bArr);
                                    if (i16 == -1) {
                                        break;
                                    }
                                    outputStreamI.write(bArr, 0, i16);
                                }
                                outputStreamI.close();
                            }
                        }
                    } catch (FileNotFoundException e16) {
                        e = e16;
                        zipInputStream = zipInputStream2;
                        m2.n(h(), e, "", new Object[0]);
                        e8.c(zipInputStream);
                        return -1;
                    } catch (IOException e17) {
                        e = e17;
                        zipInputStream = zipInputStream2;
                        m2.n(h(), e, "", new Object[0]);
                        e8.c(zipInputStream);
                        return -2;
                    } catch (Throwable th6) {
                        th = th6;
                        zipInputStream = zipInputStream2;
                        e8.c(zipInputStream);
                        throw th;
                    }
                }
            } catch (FileNotFoundException e18) {
                e = e18;
            } catch (IOException e19) {
                e = e19;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final synchronized void l(String filePath, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j(h(), "unzipRes: %s", filePath);
        if (w6.k(filePath)) {
            w6.v(f());
            int iK = k(filePath, f());
            m2.j(h(), "unzip file ret:" + iK + "  " + f(), null);
            boolean z16 = false;
            Iterable<x1> iterableT = w6.t(f() + b(), false);
            if (iterableT != null) {
                for (x1 x1Var : iterableT) {
                    m2.j(h(), "unzip file path:" + x1Var.f199917a + " name:" + x1Var.f199918b + " size:" + x1Var.f199919c, null);
                }
            }
            if (iK == 0) {
                try {
                    try {
                        if (w6.k(f() + b() + "config.json")) {
                            String strN = w6.N(f() + b() + "config.json");
                            m2.j(h(), "meta json: %s", strN);
                            JSONArray jSONArray = new JSONArray(strN);
                            int length = jSONArray.length();
                            for (int i19 = 0; i19 < length; i19++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i19);
                                for (String str : c()) {
                                    String strOptString = jSONObject.optString(str);
                                    kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                                    i(strOptString);
                                }
                            }
                            w6.h(e() + "config.json");
                            w6.x(f() + b() + "config.json", e() + "config.json");
                            z16 = true;
                        }
                        if (z16) {
                            r rVar = (r) d();
                            rVar.a(rVar.f445098a + 6);
                            m2.j(h(), "unzip success", null);
                            ((qw.a) ((rw.r) n0.c(rw.r.class))).sa(i16, i17, i18);
                            this.f445066b = true;
                        } else {
                            r rVar2 = (r) d();
                            rVar2.a(rVar2.f445098a + 7);
                            m2.j(h(), "unzip failed", null);
                        }
                    } catch (Exception e16) {
                        m2.n(h(), e16, "unzipRes error: %s", e16.getMessage());
                        r rVar3 = (r) d();
                        rVar3.a(rVar3.f445098a + 7);
                        m2.j(h(), "unzip failed", null);
                    }
                    w6.g(f(), true);
                } catch (Throwable th6) {
                    r rVar4 = (r) d();
                    rVar4.a(rVar4.f445098a + 7);
                    m2.j(h(), "unzip failed", null);
                    w6.g(f(), true);
                    throw th6;
                }
            }
        }
    }
}
