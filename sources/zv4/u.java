package zv4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public final class u {

    /* renamed from: a */
    public static final u f447749a = new u();

    public static final boolean e(WxUdrResource wxUdrResource) {
        if (wxUdrResource != null) {
            try {
                m2.j("MicroMsg.UDRPath", "projectId:%s,name:%s,version:%d,path:%s,postPath:%s", wxUdrResource.g(), wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version), wxUdrResource.getPath(), wxUdrResource.postPath);
                if (w6.k(wxUdrResource.getPath())) {
                    String str = wxUdrResource.postPath;
                    if (str != null) {
                        if (str.length() > 0) {
                            r6 r6Var = new r6(z7.a(str));
                            r6Var.E();
                            if (r6Var.m()) {
                                m2.j("MicroMsg.UDRPath", "resource & postPathFile exist", null);
                                return true;
                            }
                            m2.j("MicroMsg.UDRPath", "postPathFile not exist " + wxUdrResource.postPath, null);
                            return false;
                        }
                    }
                    m2.j("MicroMsg.UDRPath", "resource exist", null);
                    return true;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.UDRPath", e16, "resourceExist", new Object[0]);
            }
        }
        m2.j("MicroMsg.UDRPath", "resource info is null", null);
        return false;
    }

    public final String a(String projectId, String name) {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        String strI = w6.i(q7.b("UDRPath"), true);
        if (x8.K0(strI)) {
            str = null;
        } else {
            str = strI + "/resource";
        }
        if (x8.K0(str)) {
            str2 = null;
        } else {
            str2 = str + "/project/" + projectId;
        }
        if (x8.K0(str2)) {
            return null;
        }
        String str3 = str2 + '/' + name;
        m2.j("MicroMsg.UDRPath", "getResourcePath path:%s", str3);
        return str3;
    }

    public final String b(WxUdrResource wxUdrResource) {
        if (wxUdrResource == null || x8.K0(wxUdrResource.g()) || x8.K0(wxUdrResource.getName()) || x8.K0(wxUdrResource.getMd5())) {
            return null;
        }
        String str = a(wxUdrResource.g(), wxUdrResource.getName()) + '/' + wxUdrResource.getMd5() + '/';
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        return str;
    }

    public final String c(String projectId, String name) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        return a(projectId, name) + "/temp";
    }

    public final String d(String projectId, String name, String md52, String str) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(md52, "md5");
        if (str != null) {
            return "udrfile://" + projectId + '/' + name + '/' + str;
        }
        return "udrfile://" + projectId + '/' + name + '/' + md52 + ".udr";
    }
}
