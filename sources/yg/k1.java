package yg;

import android.os.Process;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class k1 extends g {

    /* renamed from: k, reason: collision with root package name */
    public dh.n1 f436425k;

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
        if (z16 || this.f436425k != null) {
            return;
        }
        this.f436284a.f423266f.post(new d1(this));
    }

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // yg.g, yg.a, yg.e3
    public void c() {
        super.c();
        z();
    }

    @Override // yg.g, yg.a
    public String i() {
        return "Matrix.battery.CpuStatFeature";
    }

    public f1 w() {
        return x(Process.myPid());
    }

    public f1 x(int i16) throws IOException {
        f1 f1Var = new f1();
        try {
        } catch (Exception e16) {
            vi.j.f("Matrix.battery.CpuStatFeature", "Read cpu core state fail: " + e16.getMessage(), new Object[0]);
            f1Var.f436355c = false;
        }
        if (!y()) {
            throw new IOException("PowerProfile not supported");
        }
        synchronized (this) {
            if (!y()) {
                throw new IOException("PowerProfile not supported");
            }
            if (i16 == Process.myPid()) {
                f1Var.f436375d = new ArrayList();
                for (int i17 = 0; i17 < this.f436425k.g(); i17++) {
                    dh.n1 n1Var = this.f436425k;
                    f1Var.f436375d.add(y2.a(new dh.v0(i17, n1Var.i(n1Var.f(i17))).a()));
                }
            }
            int length = this.f436425k.f211415a.length;
            int[] iArr = new int[length];
            for (int i18 = 0; i18 < length; i18++) {
                iArr[i18] = this.f436425k.i(i18);
            }
            List listA = new dh.w0(i16, iArr).a();
            f1Var.f436376e = new ArrayList();
            Iterator it = ((ArrayList) listA).iterator();
            while (it.hasNext()) {
                f1Var.f436376e.add(y2.a((long[]) it.next()));
            }
        }
        return f1Var;
    }

    public boolean y() {
        return this.f436425k != null;
    }

    public final void z() {
        if (this.f436425k != null) {
            return;
        }
        synchronized (this) {
            if (this.f436425k != null) {
                return;
            }
            try {
                this.f436425k = dh.n1.j(this.f436284a.d());
                for (int i16 = 0; i16 < this.f436425k.g(); i16++) {
                    dh.n1 n1Var = this.f436425k;
                    new dh.v0(i16, n1Var.i(n1Var.f(i16))).b();
                }
                int length = this.f436425k.f211415a.length;
                int[] iArr = new int[length];
                for (int i17 = 0; i17 < length; i17++) {
                    iArr[i17] = this.f436425k.i(i17);
                }
                new dh.w0(Process.myPid(), iArr).b();
            } catch (IOException e16) {
                vi.j.f("Matrix.battery.CpuStatFeature", "Init cpuStat failed: " + e16.getMessage(), new Object[0]);
                this.f436425k = null;
            }
        }
    }
}
