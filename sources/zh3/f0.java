package zh3;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes13.dex */
public final class f0 {

    /* renamed from: a */
    public int f444890a;

    /* renamed from: b */
    public int f444891b;

    /* renamed from: c */
    public long f444892c;

    /* renamed from: d */
    public long f444893d = 33;

    /* renamed from: e */
    public final e0 f444894e = new e0();

    /* renamed from: f */
    public final b0 f444895f = new b0();

    /* renamed from: g */
    public int f444896g;

    public final void a(List imageList) {
        kotlin.jvm.internal.o.g(imageList, "imageList");
        yw4.j jVar = new yw4.j(a3.f181960a);
        Iterator it = imageList.iterator();
        while (it.hasNext()) {
            String path = (String) it.next();
            e0 e0Var = this.f444894e;
            e0Var.getClass();
            kotlin.jvm.internal.o.g(path, "path");
            m2.j("MicroMsg.Story.StoryImagePlayer", "addImage", null);
            d0 d0Var = new d0(e0Var);
            d0Var.f444874g = path;
            e0Var.f444880a.add(d0Var);
        }
        jVar.destroy();
    }

    public final void b() {
        int i16;
        int i17;
        int i18;
        d0 d0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        GLES20.glViewport(0, 0, this.f444890a, this.f444891b);
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        GLES20.glClear(16384);
        e0 e0Var = this.f444894e;
        long j16 = this.f444892c;
        int i19 = this.f444890a;
        int i26 = this.f444891b;
        synchronized (e0Var) {
            c0 c0VarA = e0Var.a(j16);
            if (c0VarA != null && c0VarA.f444862a >= 0) {
                GLES20.glUseProgram(e0Var.f444881b.f444817a);
                if (c0VarA.f444863b > 0.0f) {
                    int i27 = c0VarA.f444862a;
                    if (i27 - 1 >= 0) {
                        Object obj = e0Var.f444880a.get(i27 - 1);
                        kotlin.jvm.internal.o.f(obj, "get(...)");
                        d0Var = (d0) obj;
                    } else {
                        d0Var = (d0) n0.g0(e0Var.f444880a);
                    }
                    e0Var.b(d0Var);
                    i16 = 3553;
                    e0Var.f444881b.c(i19, i26, d0Var.f444870c, d0Var.f444871d, c0VarA.f444865d[0]);
                    GLES20.glUniform1f(e0Var.f444881b.f444852i, c0VarA.f444863b);
                    GLES20.glActiveTexture(33984);
                    b bVar = e0Var.f444881b;
                    Bitmap bitmap = d0Var.f444868a;
                    int iB = d0Var.f444872e;
                    if (iB > 0) {
                        bVar.getClass();
                    } else {
                        iB = bVar.b(bitmap, iB, false);
                    }
                    d0Var.f444872e = iB;
                    b bVar2 = e0Var.f444881b;
                    bVar2.getClass();
                    GLES20.glBindTexture(3553, iB);
                    GLES20.glUniform1i(bVar2.f444849f, 0);
                    GLES20.glActiveTexture(33985);
                    b bVar3 = e0Var.f444881b;
                    Bitmap bitmap2 = d0Var.f444869b;
                    int iB2 = d0Var.f444873f;
                    if (iB2 > 0) {
                        bVar3.getClass();
                    } else {
                        iB2 = bVar3.b(bitmap2, iB2, false);
                    }
                    d0Var.f444873f = iB2;
                    b bVar4 = e0Var.f444881b;
                    bVar4.getClass();
                    GLES20.glBindTexture(3553, iB2);
                    GLES20.glUniform1i(bVar4.f444850g, 1);
                    GLES20.glUniformMatrix4fv(e0Var.f444881b.f444851h, 1, false, c0VarA.f444865d, 0);
                    e0Var.f444881b.getClass();
                    i17 = 5;
                    GLES20.glDrawArrays(5, 0, 4);
                    i18 = 2;
                } else {
                    i16 = 3553;
                    i17 = 5;
                    i18 = 0;
                }
                if (c0VarA.f444864c > 0.0f) {
                    Object obj2 = e0Var.f444880a.get(c0VarA.f444862a);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    d0 d0Var2 = (d0) obj2;
                    e0Var.b(d0Var2);
                    int i28 = i18;
                    e0Var.f444881b.c(i19, i26, d0Var2.f444870c, d0Var2.f444871d, c0VarA.f444866e[0]);
                    GLES20.glUniform1f(e0Var.f444881b.f444852i, c0VarA.f444864c);
                    GLES20.glActiveTexture(i28 + 33984);
                    b bVar5 = e0Var.f444881b;
                    Bitmap bitmap3 = d0Var2.f444868a;
                    int iB3 = d0Var2.f444872e;
                    if (iB3 > 0) {
                        bVar5.getClass();
                    } else {
                        iB3 = bVar5.b(bitmap3, iB3, false);
                    }
                    d0Var2.f444872e = iB3;
                    b bVar6 = e0Var.f444881b;
                    int i29 = i28 + 1;
                    bVar6.getClass();
                    GLES20.glBindTexture(i16, iB3);
                    GLES20.glUniform1i(bVar6.f444849f, i28);
                    GLES20.glActiveTexture(33984 + i29);
                    b bVar7 = e0Var.f444881b;
                    Bitmap bitmap4 = d0Var2.f444869b;
                    int iB4 = d0Var2.f444873f;
                    if (iB4 > 0) {
                        bVar7.getClass();
                    } else {
                        iB4 = bVar7.b(bitmap4, iB4, false);
                    }
                    d0Var2.f444873f = iB4;
                    b bVar8 = e0Var.f444881b;
                    bVar8.getClass();
                    GLES20.glBindTexture(i16, iB4);
                    GLES20.glUniform1i(bVar8.f444850g, i29);
                    GLES20.glUniformMatrix4fv(e0Var.f444881b.f444851h, 1, false, c0VarA.f444866e, 0);
                    e0Var.f444881b.getClass();
                    GLES20.glDrawArrays(i17, 0, 4);
                }
            }
        }
        this.f444892c += this.f444893d;
        m2.j("MicroMsg.Story.StoryImageVideoRender", "draw cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    public final void c() {
        e0 e0Var = this.f444894e;
        synchronized (e0Var) {
            ArrayList arrayList = e0Var.f444880a;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d0 d0Var = (d0) it.next();
                    d0Var.f444872e = 0;
                    d0Var.f444873f = 0;
                }
            }
        }
        e0 e0Var2 = this.f444894e;
        e0Var2.getClass();
        try {
            yw4.j jVar = e0Var2.f444882c;
            if (jVar != null) {
                jVar.destroy();
            }
            e0Var2.f444882c = null;
        } catch (Exception unused) {
            e0Var2.f444882c = null;
        }
        this.f444896g = 0;
    }
}
