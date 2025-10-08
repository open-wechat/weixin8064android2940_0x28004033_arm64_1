package yg4;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import rg0.j1;
import wq4.wt4;
import wq4.xt4;

/* loaded from: classes10.dex */
public abstract class i {

    /* renamed from: a */
    public static long f436637a = -1;

    public static l a() throws IOException {
        Object objL;
        r2 r2VarD = j1.u().d();
        if (r2VarD != null && (objL = r2VarD.l(339969, null)) != null) {
            l lVar = new l();
            lVar.a(j.h((String) objL));
            return lVar;
        }
        return new l();
    }

    public static wt4 b() {
        r2 r2VarD = j1.u().d();
        if (r2VarD == null) {
            return null;
        }
        String str = (String) r2VarD.l(339989, null);
        if (x8.K0(str)) {
            return null;
        }
        try {
            return (wt4) new wt4().parseFrom(Base64.decode(str, 2));
        } catch (IOException e16) {
            m2.n("MicroMsg.GestureGuardInfoManager", e16, "", new Object[0]);
            return null;
        } catch (IllegalArgumentException e17) {
            m2.n("MicroMsg.GestureGuardInfoManager", e17, "", new Object[0]);
            return null;
        }
    }

    public static xt4 c() {
        r2 r2VarD = j1.u().d();
        if (r2VarD == null) {
            m2.e("MicroMsg.GestureGuardInfoManager", "configstg is null", null);
            return null;
        }
        String str = (String) r2VarD.l(339990, null);
        if (x8.K0(str)) {
            return null;
        }
        try {
            return (xt4) new xt4().parseFrom(Base64.decode(str, 2));
        } catch (IOException e16) {
            m2.n("MicroMsg.GestureGuardInfoManager", e16, "", new Object[0]);
            return null;
        } catch (IllegalArgumentException e17) {
            m2.n("MicroMsg.GestureGuardInfoManager", e17, "", new Object[0]);
            return null;
        }
    }

    public static int d() {
        Object objL;
        r2 r2VarD = j1.u().d();
        if (r2VarD == null || (objL = r2VarD.l(339972, null)) == null) {
            return -1;
        }
        return ((Integer) objL).intValue();
    }

    public static void e() {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            r2VarD.w(339969, null);
            r2VarD.i(true);
        }
    }

    public static void f() {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            r2VarD.w(339971, null);
            r2VarD.i(true);
        }
    }

    public static void g() {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            r2VarD.w(339972, null);
            r2VarD.i(true);
        }
    }

    public static void h(long j16, long j17) {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeLong(j16);
                dataOutputStream.writeLong(j17);
                dataOutputStream.close();
            } catch (IOException e16) {
                m2.n("MicroMsg.TimeInfo", e16, "", new Object[0]);
            }
            r2VarD.w(339969, j.a(byteArrayOutputStream.toByteArray()));
            r2VarD.i(true);
        }
    }

    public static void i(long j16, long j17) {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeLong(j16);
                dataOutputStream.writeLong(j17);
                dataOutputStream.close();
            } catch (IOException e16) {
                m2.n("MicroMsg.TimeInfo", e16, "", new Object[0]);
            }
            r2VarD.w(339971, j.a(byteArrayOutputStream.toByteArray()));
            r2VarD.i(true);
        }
    }

    public static void j(wt4 wt4Var) {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            try {
                r2VarD.w(339989, Base64.encodeToString(wt4Var.toByteArray(), 2));
                r2VarD.i(true);
                j.g();
            } catch (IOException e16) {
                m2.n("MicroMsg.GestureGuardInfoManager", e16, "", new Object[0]);
            }
        }
    }
}
